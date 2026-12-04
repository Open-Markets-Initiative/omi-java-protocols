package omi.flyweights.eurex.t7.edci.fbe.v13_1.groups;

import omi.flyweights.eurex.t7.edci.fbe.v13_1.types.Codec;
import omi.flyweights.eurex.t7.edci.fbe.v13_1.types.Flyweight;

/**
 * One entry of Partition Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class PartitionGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #partitionId()} starts, from the entry's start.
     */
    public static final int PARTITION_ID_OFFSET = 0;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public PartitionGrpCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Partition Id
     *
     * @return the value
     */
    public int partitionId() {
        return Codec.getShortLE(buffer, offset + PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("partitionId=").append(partitionId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
