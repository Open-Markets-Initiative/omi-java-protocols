package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.MatchTradePrevention;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.TimeInForce;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.TradingCapacity;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.groups.LongOneSidedQuotesGroupEntry;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.groups.LongOneSidedQuotesGroupList;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.groups.PartiesGroupEntry;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.groups.PartiesGroupList;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Codec;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.DecodeException;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Message;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.TextView;

/**
 * Represents the LongOneSidedBulkQuoteMessage message from the Memo protocol.
 *
 * <p>
 * LongOneSidedBulkQuoteMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LongOneSidedBulkQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Long One Sided Bulk Quote Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 43;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 8;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 28;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 29;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 31;

    /**
     * Where {@link #mtpGroupId()} starts, from the message's start.
     */
    public static final int MTP_GROUP_ID_OFFSET = 32;

    /**
     * Where {@link #matchTradePrevention()} starts, from the message's start.
     */
    public static final int MATCH_TRADE_PREVENTION_OFFSET = 34;

    /**
     * Where {@link #cancelGroupId()} starts, from the message's start.
     */
    public static final int CANCEL_GROUP_ID_OFFSET = 35;

    /**
     * Where {@link #riskGroupId()} starts, from the message's start.
     */
    public static final int RISK_GROUP_ID_OFFSET = 37;

    /**
     * Where {@link #partiesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int PARTIES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 39;

    /**
     * Where {@link #partiesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int PARTIES_GROUPS_NUM_IN_GROUP_OFFSET = 40;

    /**
     * Where {@link #partiesGroup()} starts, from the message's start.
     */
    public static final int PARTIES_GROUP_OFFSET = 41;

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    private final PartiesGroupList partiesGroupList = new PartiesGroupList();

    private final LongOneSidedQuotesGroupList longOneSidedQuotesGroupList = new LongOneSidedQuotesGroupList();

    private int partiesGroupStart;

    private int partiesGroupCount;

    private int partiesGroupStride;

    private int partiesGroupEnd;

    private int longOneSidedQuotesGroupStart;

    private int longOneSidedQuotesGroupCount;

    private int longOneSidedQuotesGroupStride;

    private int longOneSidedQuotesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LongOneSidedBulkQuoteMessage() {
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

        at = PARTIES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = partiesGroupsNumInGroup();
        stride = partiesGroupsBlockLengthShort();
        if (stride < PartiesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long One Sided Bulk Quote Message states its Parties Group entries are " + stride + " bytes, fewer than the " + PartiesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        partiesGroupStart = (int) at;
        partiesGroupCount = (int) count;
        partiesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        partiesGroupEnd = (int) at;

        at = partiesGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = longOneSidedQuotesGroupsNumInGroup();
        stride = longOneSidedQuotesGroupsBlockLengthShort();
        if (stride < LongOneSidedQuotesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long One Sided Bulk Quote Message states its Long One Sided Quotes Group entries are " + stride + " bytes, fewer than the " + LongOneSidedQuotesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        longOneSidedQuotesGroupStart = (int) at;
        longOneSidedQuotesGroupCount = (int) count;
        longOneSidedQuotesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        longOneSidedQuotesGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Unique identifier of the order as assigned by the client.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * Time during which an order is eligible for execution.
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time during which an order is eligible for execution.
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * ExecInstType bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short execInst() {
        return Codec.getShortBE(buffer, offset + EXEC_INST_OFFSET);
    }

    /**
     * ParticipateDoNotInitiate
     *
     * @return bit 0 of {@link #execInst()}
     */
    public boolean execInstParticipateDoNotInitiate() {
        return (execInst() & 1L) != 0L;
    }

    /**
     * IntermarketSweep
     *
     * @return bit 1 of {@link #execInst()}
     */
    public boolean execInstIntermarketSweep() {
        return ((execInst() >>> 1) & 1L) != 0L;
    }

    /**
     * ExternalRoutingNotAllowed
     *
     * @return bit 2 of {@link #execInst()}
     */
    public boolean execInstExternalRoutingNotAllowed() {
        return ((execInst() >>> 2) & 1L) != 0L;
    }

    /**
     * 13 reserved bits
     *
     * @return bits 3 through 15 of {@link #execInst()}
     */
    public int execInstReserved4To() {
        return (int) ((execInst() >>> 3) & 0x1FFFL);
    }

    /**
     * Trading Capacity of allocation
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityRaw()}
     */
    public TradingCapacity tradingCapacity() {
        return TradingCapacity.get(tradingCapacityRaw());
    }

    /**
     * Trading Capacity of allocation
     *
     * @return the value as it was sent
     */
    public short tradingCapacityRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Unique identifier of custom match-trade prevention group.
     *
     * @return the value
     */
    public int mtpGroupId() {
        return Codec.getShortBE(buffer, offset + MTP_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Desired behavior in the event of a wash. The UINT8 Null (0xFF) value disables match trade prevention.
     *
     * @return the value, or null when the protocol declares none for {@link #matchTradePreventionRaw()}
     */
    public MatchTradePrevention matchTradePrevention() {
        return MatchTradePrevention.get(matchTradePreventionRaw());
    }

    /**
     * Desired behavior in the event of a wash. The UINT8 Null (0xFF) value disables match trade prevention.
     *
     * @return the value as it was sent
     */
    public short matchTradePreventionRaw() {
        return (short) (buffer.getByte(offset + MATCH_TRADE_PREVENTION_OFFSET) & 0xFF);
    }

    /**
     * Unique identifier of custom cancel group.
     *
     * @return the value
     */
    public int cancelGroupId() {
        return Codec.getShortBE(buffer, offset + CANCEL_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Unique identifier of a custom risk control set to be applied to this order. The UINT16 Null value (0xFFFF) disables custom risk controls.
     *
     * @return the value
     */
    public int riskGroupId() {
        return Codec.getShortBE(buffer, offset + RISK_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short partiesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + PARTIES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short partiesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + PARTIES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short longOneSidedQuotesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfLongOneSidedQuotesGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfLongOneSidedQuotesGroupsBlockLengthShort() {
        return partiesGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short longOneSidedQuotesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfLongOneSidedQuotesGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfLongOneSidedQuotesGroupsNumInGroup() {
        return partiesGroupEnd + 1;
    }

    /**
     * Parties
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #partiesGroupsNumInGroup()} counts
     */
    public PartiesGroupList partiesGroup() {
        return partiesGroupList.wrap(buffer, offset + partiesGroupStart, partiesGroupCount, partiesGroupStride);
    }

    /**
     * Quotes
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #longOneSidedQuotesGroupsNumInGroup()} counts
     */
    public LongOneSidedQuotesGroupList longOneSidedQuotesGroup() {
        return longOneSidedQuotesGroupList.wrap(buffer, offset + longOneSidedQuotesGroupStart, longOneSidedQuotesGroupCount, longOneSidedQuotesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", clordid=").append(clordid());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", execInst=").append(execInst());
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        builder.append(", mtpGroupId=").append(mtpGroupId());
        MatchTradePrevention matchTradePrevention = matchTradePrevention();
        if (matchTradePrevention == null) {
            builder.append(", matchTradePrevention=").append(matchTradePreventionRaw());
        }
        else {
            builder.append(", matchTradePrevention=").append(matchTradePrevention.name());
        }
        builder.append(", cancelGroupId=").append(cancelGroupId());
        builder.append(", riskGroupId=").append(riskGroupId());
        builder.append(", partiesGroupsBlockLengthShort=").append(partiesGroupsBlockLengthShort());
        builder.append(", partiesGroupsNumInGroup=").append(partiesGroupsNumInGroup());
        builder.append(", longOneSidedQuotesGroupsBlockLengthShort=").append(longOneSidedQuotesGroupsBlockLengthShort());
        builder.append(", longOneSidedQuotesGroupsNumInGroup=").append(longOneSidedQuotesGroupsNumInGroup());
        builder.append(", partiesGroup=[");
        PartiesGroupList entries = partiesGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", longOneSidedQuotesGroup=[");
        LongOneSidedQuotesGroupList entries1 = longOneSidedQuotesGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
