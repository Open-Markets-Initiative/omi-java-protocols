package omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_48.groups;

import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_48.enums.Type;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_48.types.Codec;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_48.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Bq Item.
 *
 * <p>
 * Broker queue repeating item.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class BqItemEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #item()} starts, from the entry's start.
     */
    public static final int ITEM_OFFSET = 0;

    /**
     * Where {@link #type()} starts, from the entry's start.
     */
    public static final int TYPE_OFFSET = 2;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public BqItemEntry() {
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
     * Either the broker number or the number of spreads away from the best price.
     *
     * @return the value
     */
    public int item() {
        return Codec.getShortLE(buffer, offset + ITEM_OFFSET) & 0xFFFF;
    }

    /**
     * Indicates the type of information contained in the item.
     *
     * @return the value, or null when the protocol declares none for {@link #typeRaw()}
     */
    public Type type() {
        return Type.get(typeRaw());
    }

    /**
     * Indicates the type of information contained in the item.
     *
     * @return the value as it was sent
     */
    public char typeRaw() {
        return (char) (buffer.getByte(offset + TYPE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("item=").append(item());
        Type type = type();
        if (type == null) {
            builder.append(", type=").append(typeRaw());
        }
        else {
            builder.append(", type=").append(type.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
