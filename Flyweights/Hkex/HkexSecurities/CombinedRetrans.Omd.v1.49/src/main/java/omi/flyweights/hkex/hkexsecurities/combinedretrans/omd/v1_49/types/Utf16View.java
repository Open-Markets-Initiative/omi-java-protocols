package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_49.types;

import org.agrona.DirectBuffer;

/**
 * Fixed-width text in two-byte UTF-16 code units, read where it lies without copying it into a String.
 *
 * <p>Each code unit is one {@code char} as it stands, so an unpaired surrogate reads as it was sent. Each UTF-16 field
 * of a flyweight owns one view and repoints it at every read, so the view is valid only as long as the flyweight that
 * returned it. The code unit the field is padded with is left out. {@link #toString()} copies the text, for when it
 * is needed for longer.</p>
 */
public final class Utf16View implements CharSequence {

    private final int units;

    private final char padding;

    private final boolean rightJustified;

    private final boolean trims;

    private final boolean littleEndian;

    private DirectBuffer buffer;

    private int index;

    private int start;

    private int length;

    /**
     * Creates a view of a field.
     *
     * @param width the field's width in bytes, two to each code unit
     * @param padding the code unit the field is padded with
     * @param rightJustified whether the padding comes before the text rather than after it
     * @param trims whether the padding is left out of the text
     * @param littleEndian whether each code unit is least significant byte first
     */
    public Utf16View(int width, char padding, boolean rightJustified, boolean trims, boolean littleEndian) {
        this.units = width / 2;
        this.padding = padding;
        this.rightJustified = rightJustified;
        this.trims = trims;
        this.littleEndian = littleEndian;
    }

    /**
     * Points the view at the field.
     *
     * @param buffer the bytes holding the field
     * @param index where the field starts
     * @return this view
     */
    public Utf16View wrap(DirectBuffer buffer, int index) {
        // a getter repoints its view at every read, and storing even the same reference pays the GC's write
        // barrier, which comparing first skips
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
        this.index = index;
        int first = 0;
        int last = units;
        if (trims && rightJustified) {
            while (first < last && unit(first) == padding) {
                first++;
            }
        } else if (trims) {
            while (last > first && unit(last - 1) == padding) {
                last--;
            }
        }
        this.start = first;
        this.length = last - first;
        return this;
    }

    private char unit(int at) {
        int first = buffer.getByte(index + 2 * at) & 0xFF;
        int second = buffer.getByte(index + 2 * at + 1) & 0xFF;
        return (char) (littleEndian ? first | second << 8 : first << 8 | second);
    }

    @Override
    public int length() {
        return length;
    }

    @Override
    public char charAt(int at) {
        if (at < 0 || at >= length) {
            throw new IndexOutOfBoundsException(at);
        }
        return unit(start + at);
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
        for (int at = 0; at < length; at++) {
            if (charAt(at) != other.charAt(at)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Copies the text into a String, each code unit one character.
     *
     * @return the text, or an empty string before the view is first pointed at a field
     */
    @Override
    public String toString() {
        if (buffer == null) {
            return "";
        }
        char[] characters = new char[length];
        for (int at = 0; at < length; at++) {
            characters[at] = unit(start + at);
        }
        return new String(characters);
    }
}
