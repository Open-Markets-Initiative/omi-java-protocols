package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.MatchTradePrevention;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.OrdStatus;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.OrdType;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.PositionEffectOptional;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.RepriceBehavior;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.RepriceFrequency;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.Side;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.TimeInForce;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.TradingCapacity;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.groups.PartiesGroupEntry;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.groups.PartiesGroupList;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Codec;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.DecodeException;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Message;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.TextView;

/**
 * Represents the ExecutionReportNewMessage message from the Memo protocol.
 *
 * <p>
 * ExecutionReport_NewMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportNewMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report New Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 100;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 8;

    /**
     * Where {@link #listSeqNo()} starts, from the message's start.
     */
    public static final int LIST_SEQ_NO_OFFSET = 28;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 29;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 37;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 38;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 46;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 47;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 51;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 52;

    /**
     * The decimal places of {@link #priceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_OPTIONAL_DECIMALS = 8;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 60;

    /**
     * Where {@link #positionEffectOptional()} starts, from the message's start.
     */
    public static final int POSITION_EFFECT_OPTIONAL_OFFSET = 61;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 62;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 64;

    /**
     * Where {@link #repriceFrequency()} starts, from the message's start.
     */
    public static final int REPRICE_FREQUENCY_OFFSET = 65;

    /**
     * Where {@link #repriceBehavior()} starts, from the message's start.
     */
    public static final int REPRICE_BEHAVIOR_OFFSET = 66;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 67;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 71;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 75;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 83;

    /**
     * Where {@link #mtpGroupId()} starts, from the message's start.
     */
    public static final int MTP_GROUP_ID_OFFSET = 91;

    /**
     * Where {@link #matchTradePrevention()} starts, from the message's start.
     */
    public static final int MATCH_TRADE_PREVENTION_OFFSET = 93;

    /**
     * Where {@link #cancelGroupId()} starts, from the message's start.
     */
    public static final int CANCEL_GROUP_ID_OFFSET = 94;

    /**
     * Where {@link #riskGroupId()} starts, from the message's start.
     */
    public static final int RISK_GROUP_ID_OFFSET = 96;

    /**
     * Where {@link #partiesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int PARTIES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 98;

    /**
     * Where {@link #partiesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int PARTIES_GROUPS_NUM_IN_GROUP_OFFSET = 99;

    /**
     * Where {@link #partiesGroup()} starts, from the message's start.
     */
    public static final int PARTIES_GROUP_OFFSET = 100;

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView securityIdView = new TextView(8, (byte) '\u0000', false, true);

    private final PartiesGroupList partiesGroupList = new PartiesGroupList();

    private int partiesGroupStart;

    private int partiesGroupCount;

    private int partiesGroupStride;

    private int partiesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportNewMessage() {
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
            throw new DecodeException("Execution Report New Message states its Parties Group entries are " + stride + " bytes, fewer than the " + PartiesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        partiesGroupStart = (int) at;
        partiesGroupCount = (int) count;
        partiesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        partiesGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * OrderID as assigned by the exchange.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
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
     * Unique identifier for a single Quote within the collection. Note the ListSeqNo must be continuous starting with a value of 1 for the quote group.
     *
     * @return the value
     */
    public short listSeqNo() {
        return (short) (buffer.getByte(offset + LIST_SEQ_NO_OFFSET) & 0xFF);
    }

    /**
     * Identifier of execution message as assigned by the exchange. The ExecID can be correlated with the Memoir OrderID value.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongBE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * The status of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * The status of the order.
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * The OptionsSecurityID of the tradable options product for the quote. The Underlier for all quotes in the repeating group must match the Underlier of the first quote in the repeating group.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityId() {
        return securityIdView.wrap(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * The OptionsSecurityID of the tradable options product for the quote. The Underlier for all quotes in the repeating group must match the Underlier of the first quote in the repeating group.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityIdRaw() {
        return Codec.getLongBE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Side of the quote.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the quote.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Quantity ordered. This represents the number of options contracts.
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntBE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Type of the order.
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price per unit of quantity (e.g. per contract).
     *
     * @return the raw integer, the value times ten to the power of PRICE_OPTIONAL_DECIMALS
     */
    public long priceOptional() {
        return Codec.getLongBE(buffer, offset + PRICE_OPTIONAL_OFFSET);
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
     * Opening or closing a position.
     *
     * @return the value, or null when the protocol declares none for {@link #positionEffectOptionalRaw()}
     */
    public PositionEffectOptional positionEffectOptional() {
        return PositionEffectOptional.get(positionEffectOptionalRaw());
    }

    /**
     * Opening or closing a position.
     *
     * @return the value as it was sent
     */
    public char positionEffectOptionalRaw() {
        return (char) (buffer.getByte(offset + POSITION_EFFECT_OPTIONAL_OFFSET) & 0xFF);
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
     * Frequency of a reprice. If this tag is not sent then the order will not be repriced.
     *
     * @return the value, or null when the protocol declares none for {@link #repriceFrequencyRaw()}
     */
    public RepriceFrequency repriceFrequency() {
        return RepriceFrequency.get(repriceFrequencyRaw());
    }

    /**
     * Frequency of a reprice. If this tag is not sent then the order will not be repriced.
     *
     * @return the value as it was sent
     */
    public short repriceFrequencyRaw() {
        return (short) (buffer.getByte(offset + REPRICE_FREQUENCY_OFFSET) & 0xFF);
    }

    /**
     * Reprice behavior when market is locked or crossed.
     *
     * @return the value, or null when the protocol declares none for {@link #repriceBehaviorRaw()}
     */
    public RepriceBehavior repriceBehavior() {
        return RepriceBehavior.get(repriceBehaviorRaw());
    }

    /**
     * Reprice behavior when market is locked or crossed.
     *
     * @return the value as it was sent
     */
    public short repriceBehaviorRaw() {
        return (short) (buffer.getByte(offset + REPRICE_BEHAVIOR_OFFSET) & 0xFF);
    }

    /**
     * Quantity open for further execution.
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntBE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity (e.g. number of contracts) filled.
     *
     * @return the value
     */
    public long cumQty() {
        return Codec.getIntBE(buffer, offset + CUM_QTY_OFFSET) & 0xFFFFFFFFL;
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
     * The time at which the transaction occurred. UTC timestamp since epoch with nanosecond precision.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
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
     * Parties
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #partiesGroupsNumInGroup()} counts
     */
    public PartiesGroupList partiesGroup() {
        return partiesGroupList.wrap(buffer, offset + partiesGroupStart, partiesGroupCount, partiesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clordid=").append(clordid());
        builder.append(", listSeqNo=").append(listSeqNo());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        builder.append(", securityId=").append(securityId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderQty=").append(orderQty());
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        builder.append(", priceOptional=").append(Long.toUnsignedString(priceOptional()));
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        PositionEffectOptional positionEffectOptional = positionEffectOptional();
        if (positionEffectOptional == null) {
            builder.append(", positionEffectOptional=").append(positionEffectOptionalRaw());
        }
        else {
            builder.append(", positionEffectOptional=").append(positionEffectOptional.name());
        }
        builder.append(", execInst=").append(execInst());
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        RepriceFrequency repriceFrequency = repriceFrequency();
        if (repriceFrequency == null) {
            builder.append(", repriceFrequency=").append(repriceFrequencyRaw());
        }
        else {
            builder.append(", repriceFrequency=").append(repriceFrequency.name());
        }
        RepriceBehavior repriceBehavior = repriceBehavior();
        if (repriceBehavior == null) {
            builder.append(", repriceBehavior=").append(repriceBehaviorRaw());
        }
        else {
            builder.append(", repriceBehavior=").append(repriceBehavior.name());
        }
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", transactTime=").append(transactTime());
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
        builder.append(", partiesGroup=[");
        PartiesGroupList entries = partiesGroup();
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
