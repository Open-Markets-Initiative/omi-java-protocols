package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;

/**
 * A field whose width is read at runtime rather than fixed by the protocol.
 *
 * <p>It holds a copy of its bytes, so a reused buffer cannot change what encodes. Its record's
 * encode writes any length field from this width. A field its terminator ends runs through the first
 * byte that is it, which it holds as its last. A field its delimiters end stops before the first byte
 * that is one of them, which the element after it reads, or at its maximum where none comes sooner.</p>
 */
public final class SizedField extends Field {

    /** This field's declared name. */
    private final String name;

    /** Whether this field carries text rather than raw bytes. */
    private final boolean text;

    /** The byte this field runs through, or -1 where a length gives its width. */
    private final int terminator;

    /** The bytes this field stops before, empty where none ends it. */
    private final byte[] delimiters;

    /** The most bytes a delimited field holds, or -1 where it states no maximum. */
    private final int maximum;

    /** This field's bytes. */
    private byte[] value = new byte[0];

    /**
     * Creates an empty field a length gives its width.
     *
     * @param name this field's declared name
     * @param text whether it carries text
     */
    public SizedField(String name, boolean text) {
        this(name, text, -1, new byte[0], -1);
    }


    /**
     * Creates an empty field running through its terminator.
     *
     * @param name       this field's declared name
     * @param text       whether it carries text
     * @param terminator the byte it runs through, or -1 where a length gives its width
     */
    public SizedField(String name, boolean text, int terminator) {
        this(name, text, terminator, new byte[0], -1);
    }


    /**
     * Creates an empty field stopping before its delimiters.
     *
     * @param name       this field's declared name
     * @param text       whether it carries text
     * @param delimiters the bytes it stops before
     * @param maximum    the most bytes it holds, or -1 where it states no maximum
     */
    public SizedField(String name, boolean text, byte[] delimiters, int maximum) {
        this(name, text, -1, delimiters, maximum);
    }


    private SizedField(String name, boolean text, int terminator, byte[] delimiters, int maximum) {
        this.name = name;
        this.text = text;
        this.terminator = terminator;
        this.delimiters = delimiters.clone();
        this.maximum = maximum;
    }


    @Override
    public String name() {
        return name;
    }


    @Override
    public FieldKind kind() {
        return text ? FieldKind.STRING : FieldKind.STRUCT;
    }


    @Override
    public int byteLength() {
        return value.length;
    }


    @Override
    public boolean parse(byte[] data, int offset) {
        return parse(data, offset, (long) data.length - offset, data.length);
    }


    /**
     * Decodes this field from the bytes a length gives it.
     *
     * @param data   the buffer to decode from
     * @param offset the index of this field's first byte
     * @param length the width to read
     * @param end    the index just past the last byte this field may read
     * @return true when the field decoded; a negative length, or one past the end, is refused
     */
    public boolean parse(byte[] data, int offset, long length, int end) {
        if (offset < 0 || end > data.length || length < 0 || length > end - offset) {
            return false;
        }
        value = Arrays.copyOfRange(data, offset, offset + (int) length);
        markDecoded(data, offset);
        return true;
    }

    /**
     * Returns the byte this field runs through.
     *
     * @return the byte, or -1 where a length gives its width
     */
    public int terminator() {
        return terminator;
    }

    /**
     * Measures this field through its terminator.
     *
     * @param data   the buffer to measure
     * @param offset the index of this field's first byte
     * @param end    the index just past the last byte this field may read
     * @return the width through the first terminator, or -1 where none lies before the end
     */
    public long through(byte[] data, int offset, int end) {
        for (int index = Math.max(offset, 0); index < Math.min(end, data.length); index++) {
            if (data[index] == (byte) terminator) {
                return (long) index - offset + 1;
            }
        }
        return -1;
    }

    /**
     * Returns the bytes this field stops before.
     *
     * @return a copy of the bytes, empty where none ends it
     */
    public byte[] delimiters() {
        return delimiters.clone();
    }

    /**
     * Returns the most bytes a delimited field holds.
     *
     * @return the maximum, or -1 where it states none
     */
    public int maximum() {
        return maximum;
    }

    /**
     * Measures this field up to the first of its delimiters, which it leaves for the element after it.
     *
     * @param data   the buffer to measure
     * @param offset the index of this field's first byte
     * @param end    the index just past the last byte this field may read
     * @return the width before the first delimiter, its maximum where none comes sooner, or -1 where none lies before the end
     */
    public long before(byte[] data, int offset, int end) {
        int limit = maximum >= 0 && (long) offset + maximum < end ? offset + maximum : end;
        for (int index = Math.max(offset, 0); index < Math.min(limit, data.length); index++) {
            if (delimits(data[index])) {
                return (long) index - offset;
            }
        }
        return limit < end ? limit - offset : -1;
    }

    @Override
    public int encode(byte[] data, int offset) {
        if (!holdable(value)) {
            throw new IllegalStateException(name + (terminator >= 0 ? " holds no bytes ending in its terminator" : " holds a delimiter, or more bytes than its maximum"));
        }
        Objects.checkFromIndexSize(offset, value.length, data.length);
        System.arraycopy(value, 0, data, offset, value.length);
        return offset + value.length;
    }


    /**
     * Returns a copy of this field's bytes.
     *
     * @return the bytes, empty when the field holds none
     */
    public byte[] value() {
        return value.clone();
    }

    /**
     * Sets the bytes to encode, copying them.
     *
     * @param value the bytes to encode
     * @throws IllegalArgumentException where this field runs through a terminator its bytes do not end at, first, or stops before a delimiter they hold or a maximum they pass
     */
    public void value(byte[] value) {
        if (!holdable(value)) {
            throw new IllegalArgumentException(name + (terminator >= 0 ? " must end at the first byte that is its terminator" : " must hold no delimiter, nor more bytes than its maximum"));
        }
        this.value = value.clone();
        markSet(true);
    }

    // bytes that decode back to themselves: ending in the terminator and holding it nowhere before, or holding no delimiter
    // and no more than the maximum
    private boolean holdable(byte[] bytes) {
        if (terminator >= 0) {
            return bytes.length > 0 && through(bytes, 0, bytes.length) == bytes.length;
        }
        if (maximum >= 0 && bytes.length > maximum) {
            return false;
        }
        for (byte b : bytes) {
            if (delimits(b)) {
                return false;
            }
        }
        return true;
    }

    private boolean delimits(byte b) {
        for (byte delimiter : delimiters) {
            if (b == delimiter) {
                return true;
            }
        }
        return false;
    }


    /**
     * Returns this field's bytes as text.
     *
     * @return the text, one character per byte
     */
    public String text() {
        return new String(value, StandardCharsets.ISO_8859_1);
    }

    @Override
    public void reset() {
        super.reset();
        value = new byte[0];
    }


    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        builder.append(name).append(": ");
        if (!hasValue()) {
            builder.append("<unset>");
            return;
        }

        if (text) {
            builder.append('\'').append(text()).append('\'');
            return;
        }

        builder.append(ByteOps.hex(value, 0, value.length));
    }


    @Override
    public boolean equals(Object other) {
        return other instanceof SizedField field && hasValue() == field.hasValue() && Arrays.equals(value, field.value);
    }


    @Override
    public int hashCode() {
        return Arrays.hashCode(value);
    }

}
