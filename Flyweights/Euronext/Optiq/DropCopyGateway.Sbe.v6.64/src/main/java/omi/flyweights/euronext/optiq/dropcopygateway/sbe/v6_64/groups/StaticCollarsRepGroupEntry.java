package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.groups;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.enums.UpdateType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_64.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Static Collars Rep Group.
 *
 * <p>
 * StaticCollarsrep
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class StaticCollarsRepGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #updateType()} starts, from the entry's start.
     */
    public static final int UPDATE_TYPE_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 1;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public StaticCollarsRepGroupEntry() {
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
     * updateType
     *
     * @return the value, or null when the protocol declares none for {@link #updateTypeRaw()}
     */
    public UpdateType updateType() {
        return UpdateType.get(updateTypeRaw());
    }

    /**
     * updateType
     *
     * @return the value as it was sent
     */
    public short updateTypeRaw() {
        return (short) (buffer.getByte(offset + UPDATE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * price
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        UpdateType updateType = updateType();
        if (updateType == null) {
            builder.append("updateType=").append(updateTypeRaw());
        }
        else {
            builder.append("updateType=").append(updateType.name());
        }
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
