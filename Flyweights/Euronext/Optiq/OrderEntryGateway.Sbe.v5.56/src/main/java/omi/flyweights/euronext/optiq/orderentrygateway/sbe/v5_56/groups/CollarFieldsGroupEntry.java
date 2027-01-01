package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.enums.CollarRejType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_56.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Collar Fields Group.
 *
 * <p>
 * CollarFields
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class CollarFieldsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #collarRejType()} starts, from the entry's start.
     */
    public static final int COLLAR_REJ_TYPE_OFFSET = 0;

    /**
     * Where {@link #breachedCollarPrice()} starts, from the entry's start.
     */
    public static final int BREACHED_COLLAR_PRICE_OFFSET = 1;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public CollarFieldsGroupEntry() {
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
     * collarRejType
     *
     * @return the value, or null when the protocol declares none for {@link #collarRejTypeRaw()}
     */
    public CollarRejType collarRejType() {
        return CollarRejType.get(collarRejTypeRaw());
    }

    /**
     * collarRejType
     *
     * @return the value as it was sent
     */
    public short collarRejTypeRaw() {
        return (short) (buffer.getByte(offset + COLLAR_REJ_TYPE_OFFSET) & 0xFF);
    }

    /**
     * breachedCollarPrice
     *
     * @return the value
     */
    public long breachedCollarPrice() {
        return Codec.getLongLE(buffer, offset + BREACHED_COLLAR_PRICE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        CollarRejType collarRejType = collarRejType();
        if (collarRejType == null) {
            builder.append("collarRejType=").append(collarRejTypeRaw());
        }
        else {
            builder.append("collarRejType=").append(collarRejType.name());
        }
        builder.append(", breachedCollarPrice=").append(breachedCollarPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
