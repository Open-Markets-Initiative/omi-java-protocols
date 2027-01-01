package omi.flyweights.cme.globex.mdp3.sbe.v1_12.messages.application;

import omi.flyweights.cme.globex.mdp3.sbe.v1_12.enums.MdSecurityTradingStatus;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.SnapshotFullRefreshLongGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.SnapshotFullRefreshLongGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.DecodeException;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Message;

/**
 * Represents the SnapshotFullRefreshLongQty message from the Mdp3 protocol.
 *
 * <p>
 * SnapshotFullRefreshLongQty
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotFullRefreshLongQty extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Full Refresh Long Qty";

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
     * Where {@link #highLimitPrice()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PRICE_OFFSET = 35;

    /**
     * The decimal places of {@link #highLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #lowLimitPrice()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PRICE_OFFSET = 43;

    /**
     * The decimal places of {@link #lowLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #maxPriceVariation()} starts, from the message's start.
     */
    public static final int MAX_PRICE_VARIATION_OFFSET = 51;

    /**
     * The decimal places of {@link #maxPriceVariation()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_VARIATION_DECIMALS = 9;

    /**
     * Where {@link #snapshotFullRefreshLongGroupsBlockLength()} starts, from the message's start.
     */
    public static final int SNAPSHOT_FULL_REFRESH_LONG_GROUPS_BLOCK_LENGTH_OFFSET = 59;

    /**
     * Where {@link #snapshotFullRefreshLongGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int SNAPSHOT_FULL_REFRESH_LONG_GROUPS_NUM_IN_GROUP_OFFSET = 61;

    /**
     * Where {@link #snapshotFullRefreshLongGroup()} starts, from the message's start.
     */
    public static final int SNAPSHOT_FULL_REFRESH_LONG_GROUP_OFFSET = 62;

    private final SnapshotFullRefreshLongGroupList snapshotFullRefreshLongGroupList = new SnapshotFullRefreshLongGroupList();

    private int snapshotFullRefreshLongGroupStart;

    private int snapshotFullRefreshLongGroupCount;

    private int snapshotFullRefreshLongGroupStride;

    private int snapshotFullRefreshLongGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotFullRefreshLongQty() {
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

        at = SNAPSHOT_FULL_REFRESH_LONG_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = snapshotFullRefreshLongGroupsNumInGroup();
        stride = snapshotFullRefreshLongGroupsBlockLength();
        if (stride < SnapshotFullRefreshLongGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Snapshot Full Refresh Long Qty states its Snapshot Full Refresh Long Group entries are " + stride + " bytes, fewer than the " + SnapshotFullRefreshLongGroupEntry.BYTE_LENGTH + " this library reads");
        }
        snapshotFullRefreshLongGroupStart = (int) at;
        snapshotFullRefreshLongGroupCount = (int) count;
        snapshotFullRefreshLongGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        snapshotFullRefreshLongGroupEnd = (int) at;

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
     * Security ID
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
     * UTC Date and time of last Security Definition add, update or delete on a given Market Data channel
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
     * Identifies the current trading state of the instrument
     *
     * @return the value, or null when the protocol declares none for {@link #mdSecurityTradingStatusRaw()}
     */
    public MdSecurityTradingStatus mdSecurityTradingStatus() {
        return MdSecurityTradingStatus.get(mdSecurityTradingStatusRaw());
    }

    /**
     * Identifies the current trading state of the instrument
     *
     * @return the value as it was sent
     */
    public short mdSecurityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + MD_SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Upper price threshold for the instrument
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PRICE_DECIMALS
     */
    public long highLimitPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PRICE_OFFSET);
    }

    /**
     * Lower price threshold for the instrument
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PRICE_DECIMALS
     */
    public long lowLimitPrice() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PRICE_OFFSET);
    }

    /**
     * Differential value for price banding
     *
     * @return the raw integer, the value times ten to the power of MAX_PRICE_VARIATION_DECIMALS
     */
    public long maxPriceVariation() {
        return Codec.getLongLE(buffer, offset + MAX_PRICE_VARIATION_OFFSET);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int snapshotFullRefreshLongGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + SNAPSHOT_FULL_REFRESH_LONG_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short snapshotFullRefreshLongGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + SNAPSHOT_FULL_REFRESH_LONG_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Number of entries in Market Data message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #snapshotFullRefreshLongGroupsNumInGroup()} counts
     */
    public SnapshotFullRefreshLongGroupList snapshotFullRefreshLongGroup() {
        return snapshotFullRefreshLongGroupList.wrap(buffer, offset + snapshotFullRefreshLongGroupStart, snapshotFullRefreshLongGroupCount, snapshotFullRefreshLongGroupStride);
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
        builder.append(", highLimitPrice=").append(highLimitPrice());
        builder.append(", lowLimitPrice=").append(lowLimitPrice());
        builder.append(", maxPriceVariation=").append(maxPriceVariation());
        builder.append(", snapshotFullRefreshLongGroupsBlockLength=").append(snapshotFullRefreshLongGroupsBlockLength());
        builder.append(", snapshotFullRefreshLongGroupsNumInGroup=").append(snapshotFullRefreshLongGroupsNumInGroup());
        builder.append(", snapshotFullRefreshLongGroup=[");
        SnapshotFullRefreshLongGroupList entries = snapshotFullRefreshLongGroup();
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
