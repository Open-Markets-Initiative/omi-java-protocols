package omi.flyweights.eurex.t7.edci.fbe.v14_0.messages.application;

import omi.flyweights.eurex.t7.edci.fbe.v14_0.groups.PartitionGrpCompEntry;
import omi.flyweights.eurex.t7.edci.fbe.v14_0.groups.PartitionGrpCompList;
import omi.flyweights.eurex.t7.edci.fbe.v14_0.types.Codec;
import omi.flyweights.eurex.t7.edci.fbe.v14_0.types.Flyweight;
import omi.flyweights.eurex.t7.edci.fbe.v14_0.types.Message;

/**
 * Represents the PartitionListNotification message from the Edci protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PartitionListNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Partition List Notification";

    /**
     * The least length of the message in bytes, with no Partition Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 18;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #noPartitions()} starts, from the message's start.
     */
    public static final int NO_PARTITIONS_OFFSET = 10;

    /**
     * Where {@link #partitionGrpComp()} starts, from the message's start.
     */
    public static final int PARTITION_GRP_COMP_OFFSET = 18;

    private final PartitionGrpCompList partitionGrpCompList = new PartitionGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PartitionListNotification() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Partition Grp Comp entries as {@link #noPartitions()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = PARTITION_GRP_COMP_OFFSET + (long) noPartitions() * PartitionGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * No Partitions
     *
     * @return the value
     */
    public short noPartitions() {
        return (short) (buffer.getByte(offset + NO_PARTITIONS_OFFSET) & 0xFF);
    }

    /**
     * Partition Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noPartitions()} counts
     */
    public PartitionGrpCompList partitionGrpComp() {
        return partitionGrpCompList.wrap(buffer, offset + PARTITION_GRP_COMP_OFFSET, (int) noPartitions());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", noPartitions=").append(noPartitions());
        builder.append(", partitionGrpComp=[");
        PartitionGrpCompList entries = partitionGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
