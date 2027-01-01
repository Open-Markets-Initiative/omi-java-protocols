package omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.messages.application;

import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.groups.IncrementalRefreshGroupEntry;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.groups.IncrementalRefreshGroupList;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Codec;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.DecodeException;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Flyweight;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Message;

/**
 * Represents the MdIncrementalRefresh message from the MarketData protocol.
 *
 * <p>
 * MDIncrementalRefreshBook
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdIncrementalRefresh extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Incremental Refresh";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 28;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 4;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 12;

    /**
     * Where {@link #globalSeqNum()} starts, from the message's start.
     */
    public static final int GLOBAL_SEQ_NUM_OFFSET = 20;

    /**
     * Where {@link #incrementalRefreshGroupsBlockLength()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_GROUPS_BLOCK_LENGTH_OFFSET = 24;

    /**
     * Where {@link #incrementalRefreshGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_GROUPS_NUM_IN_GROUP_OFFSET = 26;

    /**
     * Where {@link #incrementalRefreshGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_GROUP_OFFSET = 28;

    private final IncrementalRefreshGroupList incrementalRefreshGroupList = new IncrementalRefreshGroupList();

    private int incrementalRefreshGroupStart;

    private int incrementalRefreshGroupCount;

    private int incrementalRefreshGroupStride;

    private int incrementalRefreshGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdIncrementalRefresh() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = INCREMENTAL_REFRESH_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = incrementalRefreshGroupsNumInGroup();
        stride = incrementalRefreshGroupsBlockLength();
        if (stride < IncrementalRefreshGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Incremental Refresh states its Incremental Refresh Group entries are " + stride + " bytes, fewer than the " + IncrementalRefreshGroupEntry.BYTE_LENGTH + " this library reads");
        }
        incrementalRefreshGroupStart = (int) at;
        incrementalRefreshGroupCount = (int) count;
        incrementalRefreshGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        incrementalRefreshGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Instrument ID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Instrument sequence number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sequenceNumber() {
        return Codec.getLongLE(buffer, offset + SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Start of event processing time in number of nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Global Seq Num
     *
     * @return the value
     */
    public int globalSeqNum() {
        return Codec.getIntLE(buffer, offset + GLOBAL_SEQ_NUM_OFFSET);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int incrementalRefreshGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + INCREMENTAL_REFRESH_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public int incrementalRefreshGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + INCREMENTAL_REFRESH_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * Number of entries in Market Data message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #incrementalRefreshGroupsNumInGroup()} counts
     */
    public IncrementalRefreshGroupList incrementalRefreshGroup() {
        return incrementalRefreshGroupList.wrap(buffer, offset + incrementalRefreshGroupStart, incrementalRefreshGroupCount, incrementalRefreshGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", sequenceNumber=").append(Long.toUnsignedString(sequenceNumber()));
        builder.append(", transactTime=").append(transactTime());
        builder.append(", globalSeqNum=").append(globalSeqNum());
        builder.append(", incrementalRefreshGroupsBlockLength=").append(incrementalRefreshGroupsBlockLength());
        builder.append(", incrementalRefreshGroupsNumInGroup=").append(incrementalRefreshGroupsNumInGroup());
        builder.append(", incrementalRefreshGroup=[");
        IncrementalRefreshGroupList entries = incrementalRefreshGroup();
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
