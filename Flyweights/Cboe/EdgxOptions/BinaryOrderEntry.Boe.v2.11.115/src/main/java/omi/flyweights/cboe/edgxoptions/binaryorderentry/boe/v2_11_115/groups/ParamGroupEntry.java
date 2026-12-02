package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.groups;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.types.Flyweight;

/**
 * One entry of Param Group.
 *
 * <p>
 * Repeating group stated NumberOfParamGroups times.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ParamGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 3;

    /**
     * Where {@link #paramGroupLength()} starts, from the entry's start.
     */
    public static final int PARAM_GROUP_LENGTH_OFFSET = 0;

    /**
     * Where {@link #paramGroupType()} starts, from the entry's start.
     */
    public static final int PARAM_GROUP_TYPE_OFFSET = 2;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ParamGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Number of bytes for the parameter group, including this field.
     *
     * @return the value
     */
    public int paramGroupLength() {
        return Codec.getShortLE(buffer, offset + PARAM_GROUP_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * 0x80
     *
     * @return the value
     */
    public short paramGroupType() {
        return (short) (buffer.getByte(offset + PARAM_GROUP_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("paramGroupLength=").append(paramGroupLength());
        builder.append(", paramGroupType=").append(paramGroupType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
