package omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.messages.application;

import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.groups.StatisticGroupEntry;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.groups.StatisticGroupList;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Codec;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.DecodeException;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Flyweight;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Message;

/**
 * Represents the MdStatistic message from the MarketData protocol.
 *
 * <p>
 * Market Data Statistics
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdStatistic extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Statistic";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 40;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #lastUpdateTime()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_TIME_OFFSET = 4;

    /**
     * Where {@link #globalSeqNum()} starts, from the message's start.
     */
    public static final int GLOBAL_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #year()} starts, from the message's start.
     */
    public static final int YEAR_OFFSET = 16;

    /**
     * Where {@link #month()} starts, from the message's start.
     */
    public static final int MONTH_OFFSET = 18;

    /**
     * Where {@link #day()} starts, from the message's start.
     */
    public static final int DAY_OFFSET = 19;

    /**
     * Where {@link #mdStatisticStartDate()} starts, from the message's start.
     */
    public static final int MD_STATISTIC_START_DATE_OFFSET = 20;

    /**
     * Where {@link #mdStatisticEndDate()} starts, from the message's start.
     */
    public static final int MD_STATISTIC_END_DATE_OFFSET = 28;

    /**
     * Where {@link #statisticGroupsBlockLength()} starts, from the message's start.
     */
    public static final int STATISTIC_GROUPS_BLOCK_LENGTH_OFFSET = 36;

    /**
     * Where {@link #statisticGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int STATISTIC_GROUPS_NUM_IN_GROUP_OFFSET = 38;

    /**
     * Where {@link #statisticGroup()} starts, from the message's start.
     */
    public static final int STATISTIC_GROUP_OFFSET = 40;

    private final StatisticGroupList statisticGroupList = new StatisticGroupList();

    private int statisticGroupStart;

    private int statisticGroupCount;

    private int statisticGroupStride;

    private int statisticGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdStatistic() {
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

        at = STATISTIC_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = statisticGroupsNumInGroup();
        stride = statisticGroupsBlockLength();
        if (stride < StatisticGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Statistic states its Statistic Group entries are " + stride + " bytes, fewer than the " + StatisticGroupEntry.BYTE_LENGTH + " this library reads");
        }
        statisticGroupStart = (int) at;
        statisticGroupCount = (int) count;
        statisticGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        statisticGroupEnd = (int) at;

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
     * Date and Time of the Last Security Definition Add/Modify or Delete for the instrument
     *
     * @return nanoseconds since the Unix epoch
     */
    public long lastUpdateTime() {
        return Codec.getLongLE(buffer, offset + LAST_UPDATE_TIME_OFFSET);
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
     * Start time of range for which statistical data is collected
     *
     * @return nanoseconds since the Unix epoch
     */
    public long mdStatisticStartDate() {
        return Codec.getLongLE(buffer, offset + MD_STATISTIC_START_DATE_OFFSET);
    }

    /**
     * End time of range for which statistical data is collected
     *
     * @return nanoseconds since the Unix epoch
     */
    public long mdStatisticEndDate() {
        return Codec.getLongLE(buffer, offset + MD_STATISTIC_END_DATE_OFFSET);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int statisticGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + STATISTIC_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public int statisticGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + STATISTIC_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * Number of entries in Market Data message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #statisticGroupsNumInGroup()} counts
     */
    public StatisticGroupList statisticGroup() {
        return statisticGroupList.wrap(buffer, offset + statisticGroupStart, statisticGroupCount, statisticGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", lastUpdateTime=").append(lastUpdateTime());
        builder.append(", globalSeqNum=").append(globalSeqNum());
        builder.append(", year=").append(year());
        builder.append(", month=").append(month());
        builder.append(", day=").append(day());
        builder.append(", mdStatisticStartDate=").append(mdStatisticStartDate());
        builder.append(", mdStatisticEndDate=").append(mdStatisticEndDate());
        builder.append(", statisticGroupsBlockLength=").append(statisticGroupsBlockLength());
        builder.append(", statisticGroupsNumInGroup=").append(statisticGroupsNumInGroup());
        builder.append(", statisticGroup=[");
        StatisticGroupList entries = statisticGroup();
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
