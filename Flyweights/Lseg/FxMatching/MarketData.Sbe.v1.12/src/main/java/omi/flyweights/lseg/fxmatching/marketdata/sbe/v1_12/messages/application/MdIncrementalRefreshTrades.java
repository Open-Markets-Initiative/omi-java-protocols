package omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.messages.application;

import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.groups.IncrementalRefreshTradesGroupEntry;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.groups.IncrementalRefreshTradesGroupList;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Codec;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.DecodeException;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Flyweight;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Message;

/**
 * Represents the MdIncrementalRefreshTrades message from the MarketData protocol.
 *
 * <p>
 * Trade
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdIncrementalRefreshTrades extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Incremental Refresh Trades";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 16;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 4;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 6;

    /**
     * Where {@link #day()} starts, from the message's start.
     */
    public static final int DAY_OFFSET = 7;

    /**
     * Where {@link #globalSeqNum()} starts, from the message's start.
     */
    public static final int GLOBAL_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #incrementalRefreshTradesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_TRADES_GROUPS_BLOCK_LENGTH_OFFSET = 12;

    /**
     * Where {@link #incrementalRefreshTradesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_TRADES_GROUPS_NUM_IN_GROUP_OFFSET = 14;

    /**
     * Where {@link #incrementalRefreshTradesGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_TRADES_GROUP_OFFSET = 16;

    private final IncrementalRefreshTradesGroupList incrementalRefreshTradesGroupList = new IncrementalRefreshTradesGroupList();

    private int incrementalRefreshTradesGroupStart;

    private int incrementalRefreshTradesGroupCount;

    private int incrementalRefreshTradesGroupStride;

    private int incrementalRefreshTradesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdIncrementalRefreshTrades() {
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

        at = INCREMENTAL_REFRESH_TRADES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = incrementalRefreshTradesGroupsNumInGroup();
        stride = incrementalRefreshTradesGroupsBlockLength();
        if (stride < IncrementalRefreshTradesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Incremental Refresh Trades states its Incremental Refresh Trades Group entries are " + stride + " bytes, fewer than the " + IncrementalRefreshTradesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        incrementalRefreshTradesGroupStart = (int) at;
        incrementalRefreshTradesGroupCount = (int) count;
        incrementalRefreshTradesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        incrementalRefreshTradesGroupEnd = (int) at;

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
     * YYYY
     *
     * @return the value
     */
    public int year() {
        return Codec.getShortLE(buffer, offset + YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * MM
     *
     * @return the value
     */
    public short month() {
        return (short) (buffer.getByte(offset + MONTH_OFFSET) & 0xFF);
    }

    /**
     * DD
     *
     * @return the value
     */
    public short day() {
        return (short) (buffer.getByte(offset + DAY_OFFSET) & 0xFF);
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
    public int incrementalRefreshTradesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + INCREMENTAL_REFRESH_TRADES_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public int incrementalRefreshTradesGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + INCREMENTAL_REFRESH_TRADES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * Number of entries in Market Data message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #incrementalRefreshTradesGroupsNumInGroup()} counts
     */
    public IncrementalRefreshTradesGroupList incrementalRefreshTradesGroup() {
        return incrementalRefreshTradesGroupList.wrap(buffer, offset + incrementalRefreshTradesGroupStart, incrementalRefreshTradesGroupCount, incrementalRefreshTradesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", year=").append(year());
        builder.append(", month=").append(month());
        builder.append(", day=").append(day());
        builder.append(", globalSeqNum=").append(globalSeqNum());
        builder.append(", incrementalRefreshTradesGroupsBlockLength=").append(incrementalRefreshTradesGroupsBlockLength());
        builder.append(", incrementalRefreshTradesGroupsNumInGroup=").append(incrementalRefreshTradesGroupsNumInGroup());
        builder.append(", incrementalRefreshTradesGroup=[");
        IncrementalRefreshTradesGroupList entries = incrementalRefreshTradesGroup();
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
