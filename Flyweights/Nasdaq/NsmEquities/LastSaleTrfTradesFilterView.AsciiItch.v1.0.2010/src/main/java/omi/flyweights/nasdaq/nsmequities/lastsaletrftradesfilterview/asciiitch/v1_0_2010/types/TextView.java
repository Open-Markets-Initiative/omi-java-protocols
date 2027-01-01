package omi.flyweights.nasdaq.nsmequities.lastsaletrftradesfilterview.asciiitch.v1_0_2010.types;

import java.nio.charset.StandardCharsets;
import org.agrona.DirectBuffer;

/**
 * Fixed-width ASCII text read where it lies, without copying it into a String.
 *
 * <p>Each text field of a flyweight owns one view and repoints it at every read, so the view is valid only as long
 * as the flyweight that returned it. The fill the field is padded with is left out. {@link #toString()} copies the
 * text, for when it is needed for longer.</p>
 *
 * <p>A field of up to eight bytes is read in one read and held as a {@code long}, its first byte most significant, as
 * its raw getter reads it: the padding is found by counting the bytes equal to the fill at its end, and each character
 * is shifted out of the value, so trimming and reading touch the bytes once. A wider field is read where it lies.</p>
 */
public final class TextView implements CharSequence {

    private final int width;

    private final byte fill;

    private final boolean rightJustified;

    private final boolean trims;

    // the fill byte in each of the field's bytes, which an exclusive or turns each padding byte of a packed field to zero
    private final long fills;

    private DirectBuffer buffer;

    private int start;

    private int length;

    // the field's bytes, its first most significant, while it is held packed
    private long packed;

    private boolean held;

    private boolean wrapped;

    /**
     * Creates a view of a field.
     *
     * @param width the field's width in bytes
     * @param fill the byte the field is padded with
     * @param rightJustified whether the padding comes before the text rather than after it
     * @param trims whether the padding is left out of the text
     */
    public TextView(int width, byte fill, boolean rightJustified, boolean trims) {
        this.width = width;
        this.fill = fill;
        this.rightJustified = rightJustified;
        this.trims = trims;
        long repeated = 0;
        for (int at = 0; at < Math.min(width, 8); at++) {
            repeated = repeated << 8 | fill & 0xFF;
        }
        this.fills = repeated;
    }

    /**
     * Points the view at the field.
     *
     * @param buffer the bytes holding the field
     * @param index where the field starts
     * @return this view
     */
    public TextView wrap(DirectBuffer buffer, int index) {
        if (width > 8) {
            return wrap(buffer, index, width);
        }
        long bytes = read(buffer, index, width);
        int first = 0;
        int last = width;
        if (trims) {
            long padding = bytes ^ fills;
            if (padding == 0) {
                first = width;
            } else if (rightJustified) {
                first = Long.numberOfLeadingZeros(padding) - (64 - 8 * width) >>> 3;
            } else {
                last = width - (Long.numberOfTrailingZeros(padding) >>> 3);
            }
        }
        this.packed = bytes;
        this.held = true;
        this.wrapped = true;
        this.start = first;
        this.length = Math.max(0, last - first);
        return this;
    }

    // the field's bytes, its first most significant, in as few reads as its width allows
    private static long read(DirectBuffer buffer, int index, int width) {
        switch (width) {
            case 1:
                return buffer.getByte(index) & 0xFFL;
            case 2:
                return Codec.getShortBE(buffer, index) & 0xFFFFL;
            case 3:
                return Codec.getUnsigned3BE(buffer, index);
            case 4:
                return Codec.getIntBE(buffer, index) & 0xFFFFFFFFL;
            case 5:
                return Codec.getUnsigned5BE(buffer, index);
            case 6:
                return Codec.getUnsigned6BE(buffer, index);
            case 7:
                return Codec.getUnsigned7BE(buffer, index);
            default:
                return Codec.getLongBE(buffer, index);
        }
    }

    /**
     * Points the view at a field as wide as its message states, as a payload is.
     *
     * @param buffer the bytes holding the field
     * @param index where the field starts
     * @param width the field's width in bytes
     * @return this view
     */
    public TextView wrap(DirectBuffer buffer, int index, int width) {
        int first = index;
        int last = index + width;
        if (trims && rightJustified) {
            while (first < last && buffer.getByte(first) == fill) {
                first++;
            }
        } else if (trims) {
            while (last > first && buffer.getByte(last - 1) == fill) {
                last--;
            }
        }
        // a getter repoints its view at every read, and storing even the same reference pays the GC's write
        // barrier, which comparing first skips
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
        this.held = false;
        this.wrapped = true;
        this.start = first;
        this.length = last - first;
        return this;
    }

    @Override
    public int length() {
        return length;
    }

    @Override
    public char charAt(int index) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundsException(index);
        }
        if (held) {
            return (char) (packed >>> (width - 1 - start - index << 3) & 0xFF);
        }
        return (char) (buffer.getByte(start + index) & 0xFF);
    }

    @Override
    public CharSequence subSequence(int from, int to) {
        return toString().substring(from, to);
    }

    /**
     * Compares the text with other characters, allocating nothing.
     *
     * @param other the characters compared
     * @return whether they are the same characters
     */
    public boolean contentEquals(CharSequence other) {
        if (other == null || other.length() != length) {
            return false;
        }
        for (int index = 0; index < length; index++) {
            if (charAt(index) != other.charAt(index)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Copies the text into a String, each byte one character, as {@link #charAt(int)} reads it.
     *
     * @return the text, or an empty string before the view is first pointed at a field
     */
    @Override
    public String toString() {
        if (!wrapped) {
            return "";
        }
        byte[] bytes = new byte[length];
        if (held) {
            for (int index = 0; index < length; index++) {
                bytes[index] = (byte) charAt(index);
            }
        } else {
            buffer.getBytes(start, bytes);
        }
        return new String(bytes, StandardCharsets.ISO_8859_1);
    }
}
