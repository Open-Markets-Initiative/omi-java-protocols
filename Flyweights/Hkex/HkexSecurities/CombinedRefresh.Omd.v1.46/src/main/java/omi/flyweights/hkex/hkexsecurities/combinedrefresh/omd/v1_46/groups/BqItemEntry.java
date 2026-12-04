package omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.groups;

import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.enums.Type;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.types.Codec;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_46.types.Flyweight;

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
