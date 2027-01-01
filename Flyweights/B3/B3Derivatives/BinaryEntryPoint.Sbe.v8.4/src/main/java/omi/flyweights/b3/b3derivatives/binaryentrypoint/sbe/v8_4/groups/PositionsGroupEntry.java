package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.groups;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.PosType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Positions Group.
 *
 * <p>
 * noPositions
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class PositionsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #posType()} starts, from the entry's start.
     */
    public static final int POS_TYPE_OFFSET = 0;

    /**
     * Where {@link #longQtyOptional()} starts, from the entry's start.
     */
    public static final int LONG_QTY_OPTIONAL_OFFSET = 1;

    /**
     * Where {@link #shortQty()} starts, from the entry's start.
     */
    public static final int SHORT_QTY_OFFSET = 9;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public PositionsGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Used to identify the type of quantity.
     *
     * @return the value, or null when the protocol declares none for {@link #posTypeRaw()}
     */
    public PosType posType() {
        return PosType.get(posTypeRaw());
    }

    /**
     * Used to identify the type of quantity.
     *
     * @return the value as it was sent
     */
    public char posTypeRaw() {
        return (char) (buffer.getByte(offset + POS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Long Quantity.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long longQtyOptional() {
        return Codec.getLongLE(buffer, offset + LONG_QTY_OPTIONAL_OFFSET);
    }

    /**
     * Short Quantity.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long shortQty() {
        return Codec.getLongLE(buffer, offset + SHORT_QTY_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        PosType posType = posType();
        if (posType == null) {
            builder.append("posType=").append(posTypeRaw());
        }
        else {
            builder.append("posType=").append(posType.name());
        }
        builder.append(", longQtyOptional=").append(Long.toUnsignedString(longQtyOptional()));
        builder.append(", shortQty=").append(Long.toUnsignedString(shortQty()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
