package omi.flyweights.cme.globex.mdp3.sbe.v1_12.messages.application;

import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.SnapshotFullRefreshLongGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.groups.SnapshotFullRefreshLongGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.DecodeException;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_12.types.Message;

/**
 * Represents the SnapshotFullRefreshTcpLongQty message from the Mdp3 protocol.
 *
 * <p>
 * SnapshotFullRefreshTCPLongQty
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotFullRefreshTcpLongQty extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Full Refresh Tcp Long Qty";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 40;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 9;

    /**
     * Where {@link #highLimitPrice()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #highLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #lowLimitPrice()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #lowLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #maxPriceVariation()} starts, from the message's start.
     */
    public static final int MAX_PRICE_VARIATION_OFFSET = 29;

    /**
     * The decimal places of {@link #maxPriceVariation()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_VARIATION_DECIMALS = 9;

    /**
     * Where {@link #snapshotFullRefreshLongGroupsBlockLength()} starts, from the message's start.
     */
    public static final int SNAPSHOT_FULL_REFRESH_LONG_GROUPS_BLOCK_LENGTH_OFFSET = 37;

    /**
     * Where {@link #snapshotFullRefreshLongGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int SNAPSHOT_FULL_REFRESH_LONG_GROUPS_NUM_IN_GROUP_OFFSET = 39;

    /**
     * Where {@link #snapshotFullRefreshLongGroup()} starts, from the message's start.
     */
    public static final int SNAPSHOT_FULL_REFRESH_LONG_GROUP_OFFSET = 40;

    private final SnapshotFullRefreshLongGroupList snapshotFullRefreshLongGroupList = new SnapshotFullRefreshLongGroupList();

    private int snapshotFullRefreshLongGroupStart;

    private int snapshotFullRefreshLongGroupCount;

    private int snapshotFullRefreshLongGroupStride;

    private int snapshotFullRefreshLongGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotFullRefreshTcpLongQty() {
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
            throw new DecodeException("Snapshot Full Refresh Tcp Long Qty states its Snapshot Full Refresh Long Group entries are " + stride + " bytes, fewer than the " + SnapshotFullRefreshLongGroupEntry.BYTE_LENGTH + " this library reads");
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
     * Start of event processing time in number of nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * MatchEventIndicator bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte matchEventIndicator() {
        return buffer.getByte(offset + MATCH_EVENT_INDICATOR_OFFSET);
    }

    /**
     * LastTradeMsg
     *
     * @return bit 0 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastTradeMsg() {
        return (matchEventIndicator() & 1L) != 0L;
    }

    /**
     * LastVolumeMsg
     *
     * @return bit 1 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastVolumeMsg() {
        return ((matchEventIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * LastQuoteMsg
     *
     * @return bit 2 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastQuoteMsg() {
        return ((matchEventIndicator() >>> 2) & 1L) != 0L;
    }

    /**
     * LastStatsMsg
     *
     * @return bit 3 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastStatsMsg() {
        return ((matchEventIndicator() >>> 3) & 1L) != 0L;
    }

    /**
     * LastImpliedMsg
     *
     * @return bit 4 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastImpliedMsg() {
        return ((matchEventIndicator() >>> 4) & 1L) != 0L;
    }

    /**
     * RecoveryMsg
     *
     * @return bit 5 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorRecoveryMsg() {
        return ((matchEventIndicator() >>> 5) & 1L) != 0L;
    }

    /**
     * 1 reserved bit
     *
     * @return bit 6 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorReserved() {
        return ((matchEventIndicator() >>> 6) & 1L) != 0L;
    }

    /**
     * EndOfEvent
     *
     * @return bit 7 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorEndOfEvent() {
        return ((matchEventIndicator() >>> 7) & 1L) != 0L;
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
        builder.append("transactTime=").append(transactTime());
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        builder.append(", securityId=").append(securityId());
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
