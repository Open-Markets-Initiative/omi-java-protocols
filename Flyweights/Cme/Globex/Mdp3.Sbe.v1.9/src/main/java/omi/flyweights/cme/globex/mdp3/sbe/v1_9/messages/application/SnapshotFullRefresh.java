package omi.flyweights.cme.globex.mdp3.sbe.v1_9.messages.application;

import omi.flyweights.cme.globex.mdp3.sbe.v1_9.enums.MdSecurityTradingStatus;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.groups.SnapshotFullRefreshGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.groups.SnapshotFullRefreshGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.DecodeException;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Message;

/**
 * Represents the SnapshotFullRefresh message from the Mdp3 protocol.
 *
 * <p>
 * SnapshotFullRefresh
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotFullRefresh extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Full Refresh";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 62;

    /**
     * Where {@link #lastMsgSeqNumProcessed()} starts, from the message's start.
     */
    public static final int LAST_MSG_SEQ_NUM_PROCESSED_OFFSET = 0;

    /**
     * Where {@link #totNumReports()} starts, from the message's start.
     */
    public static final int TOT_NUM_REPORTS_OFFSET = 4;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #rptSeq()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OFFSET = 12;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 16;

    /**
     * Where {@link #lastUpdateTime()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_TIME_OFFSET = 24;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 32;

    /**
     * Where {@link #mdSecurityTradingStatus()} starts, from the message's start.
     */
    public static final int MD_SECURITY_TRADING_STATUS_OFFSET = 34;

    /**
     * Where {@link #highLimitPriceEx()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PRICE_EX_OFFSET = 35;

    /**
     * The decimal places of {@link #highLimitPriceEx()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PRICE_EX_DECIMALS = 9;

    /**
     * Where {@link #lowLimitPriceEx()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PRICE_EX_OFFSET = 43;

    /**
     * The decimal places of {@link #lowLimitPriceEx()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PRICE_EX_DECIMALS = 9;

    /**
     * Where {@link #maxPriceVariationEx()} starts, from the message's start.
     */
    public static final int MAX_PRICE_VARIATION_EX_OFFSET = 51;

    /**
     * The decimal places of {@link #maxPriceVariationEx()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_VARIATION_EX_DECIMALS = 9;

    /**
     * Where {@link #snapshotFullRefreshGroupsBlockLength()} starts, from the message's start.
     */
    public static final int SNAPSHOT_FULL_REFRESH_GROUPS_BLOCK_LENGTH_OFFSET = 59;

    /**
     * Where {@link #snapshotFullRefreshGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int SNAPSHOT_FULL_REFRESH_GROUPS_NUM_IN_GROUP_OFFSET = 61;

    /**
     * Where {@link #snapshotFullRefreshGroup()} starts, from the message's start.
     */
    public static final int SNAPSHOT_FULL_REFRESH_GROUP_OFFSET = 62;

    private final SnapshotFullRefreshGroupList snapshotFullRefreshGroupList = new SnapshotFullRefreshGroupList();

    private int snapshotFullRefreshGroupStart;

    private int snapshotFullRefreshGroupCount;

    private int snapshotFullRefreshGroupStride;

    private int snapshotFullRefreshGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotFullRefresh() {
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

        at = SNAPSHOT_FULL_REFRESH_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = snapshotFullRefreshGroupsNumInGroup();
        stride = snapshotFullRefreshGroupsBlockLength();
        if (stride < SnapshotFullRefreshGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Snapshot Full Refresh states its Snapshot Full Refresh Group entries are " + stride + " bytes, fewer than the " + SnapshotFullRefreshGroupEntry.BYTE_LENGTH + " this library reads");
        }
        snapshotFullRefreshGroupStart = (int) at;
        snapshotFullRefreshGroupCount = (int) count;
        snapshotFullRefreshGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        snapshotFullRefreshGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Sequence number of the last Incremental feed packet processed. This value is used to synchronize the snapshot loop with the real-time feed
     *
     * @return the value
     */
    public long lastMsgSeqNumProcessed() {
        return Codec.getIntLE(buffer, offset + LAST_MSG_SEQ_NUM_PROCESSED_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total number of messages replayed in the loop
     *
     * @return the value
     */
    public long totNumReports() {
        return Codec.getIntLE(buffer, offset + TOT_NUM_REPORTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique instrument ID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Sequence number of the last Market Data entry processed for the instrument
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntLE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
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
     * Timestamp of when the instrument was last added, modified or deleted
     *
     * @return nanoseconds since the Unix epoch
     */
    public long lastUpdateTime() {
        return Codec.getLongLE(buffer, offset + LAST_UPDATE_TIME_OFFSET);
    }

    /**
     * Trade Session Date
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Identifies the current state of the instrument. In Security Definition message this tag is available in the Instrument Replay feed only
     *
     * @return the value, or null when the protocol declares none for {@link #mdSecurityTradingStatusRaw()}
     */
    public MdSecurityTradingStatus mdSecurityTradingStatus() {
        return MdSecurityTradingStatus.get(mdSecurityTradingStatusRaw());
    }

    /**
     * Identifies the current state of the instrument. In Security Definition message this tag is available in the Instrument Replay feed only
     *
     * @return the value as it was sent
     */
    public short mdSecurityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + MD_SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Upper price threshold for the instrument
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PRICE_EX_DECIMALS
     */
    public long highLimitPriceEx() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PRICE_EX_OFFSET);
    }

    /**
     * Lower price threshold for the instrument
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PRICE_EX_DECIMALS
     */
    public long lowLimitPriceEx() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PRICE_EX_OFFSET);
    }

    /**
     * Differential value for price banding
     *
     * @return the raw integer, the value times ten to the power of MAX_PRICE_VARIATION_EX_DECIMALS
     */
    public long maxPriceVariationEx() {
        return Codec.getLongLE(buffer, offset + MAX_PRICE_VARIATION_EX_OFFSET);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int snapshotFullRefreshGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + SNAPSHOT_FULL_REFRESH_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short snapshotFullRefreshGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + SNAPSHOT_FULL_REFRESH_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Number of entries in Market Data message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #snapshotFullRefreshGroupsNumInGroup()} counts
     */
    public SnapshotFullRefreshGroupList snapshotFullRefreshGroup() {
        return snapshotFullRefreshGroupList.wrap(buffer, offset + snapshotFullRefreshGroupStart, snapshotFullRefreshGroupCount, snapshotFullRefreshGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastMsgSeqNumProcessed=").append(lastMsgSeqNumProcessed());
        builder.append(", totNumReports=").append(totNumReports());
        builder.append(", securityId=").append(securityId());
        builder.append(", rptSeq=").append(rptSeq());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", lastUpdateTime=").append(lastUpdateTime());
        builder.append(", tradeDate=").append(tradeDate());
        MdSecurityTradingStatus mdSecurityTradingStatus = mdSecurityTradingStatus();
        if (mdSecurityTradingStatus == null) {
            builder.append(", mdSecurityTradingStatus=").append(mdSecurityTradingStatusRaw());
        }
        else {
            builder.append(", mdSecurityTradingStatus=").append(mdSecurityTradingStatus.name());
        }
        builder.append(", highLimitPriceEx=").append(highLimitPriceEx());
        builder.append(", lowLimitPriceEx=").append(lowLimitPriceEx());
        builder.append(", maxPriceVariationEx=").append(maxPriceVariationEx());
        builder.append(", snapshotFullRefreshGroupsBlockLength=").append(snapshotFullRefreshGroupsBlockLength());
        builder.append(", snapshotFullRefreshGroupsNumInGroup=").append(snapshotFullRefreshGroupsNumInGroup());
        builder.append(", snapshotFullRefreshGroup=[");
        SnapshotFullRefreshGroupList entries = snapshotFullRefreshGroup();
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
