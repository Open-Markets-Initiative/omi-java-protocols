package omi.flyweights._24x._24xequities.memo.sbe.v2_0.messages.application;

import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.CustOrderCapacity;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.DisplayMethod;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.OrdStatus;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.OrdType;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.OrderCapacity;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.PegPriceType;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.RepriceBehavior;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.RepriceFrequency;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.ReserveReplenishTiming;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.SelfTradePrevention;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.Side;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.enums.TimeInForce;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.groups.PartiesGroupEntry;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.groups.PartiesGroupList;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.types.Codec;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.types.DecodeException;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.types.Flyweight;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.types.Message;
import omi.flyweights._24x._24xequities.memo.sbe.v2_0.types.TextView;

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
    public static final int MINIMUM_BYTE_LENGTH = 141;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 16;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 32;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 40;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 41;

    /**
     * Where {@link #symbolSfx()} starts, from the message's start.
     */
    public static final int SYMBOL_SFX_OFFSET = 47;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 53;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 54;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 55;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 59;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 67;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 68;

    /**
     * Where {@link #custOrderCapacity()} starts, from the message's start.
     */
    public static final int CUST_ORDER_CAPACITY_OFFSET = 69;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 70;

    /**
     * Where {@link #extendedExecInst()} starts, from the message's start.
     */
    public static final int EXTENDED_EXEC_INST_OFFSET = 72;

    /**
     * Where {@link #pegOffsetValue()} starts, from the message's start.
     */
    public static final int PEG_OFFSET_VALUE_OFFSET = 74;

    /**
     * The decimal places of {@link #pegOffsetValue()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_OFFSET_VALUE_DECIMALS = 6;

    /**
     * Where {@link #pegPriceType()} starts, from the message's start.
     */
    public static final int PEG_PRICE_TYPE_OFFSET = 82;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 83;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 91;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 95;

    /**
     * Where {@link #displayMethod()} starts, from the message's start.
     */
    public static final int DISPLAY_METHOD_OFFSET = 99;

    /**
     * Where {@link #reserveReplenishTiming()} starts, from the message's start.
     */
    public static final int RESERVE_REPLENISH_TIMING_OFFSET = 100;

    /**
     * Where {@link #displayMinIncr()} starts, from the message's start.
     */
    public static final int DISPLAY_MIN_INCR_OFFSET = 101;

    /**
     * Where {@link #locateReqd()} starts, from the message's start.
     */
    public static final int LOCATE_REQD_OFFSET = 105;

    /**
     * Where {@link #repriceFrequency()} starts, from the message's start.
     */
    public static final int REPRICE_FREQUENCY_OFFSET = 106;

    /**
     * Where {@link #repriceBehavior()} starts, from the message's start.
     */
    public static final int REPRICE_BEHAVIOR_OFFSET = 107;

    /**
     * Where {@link #cancelGroupId()} starts, from the message's start.
     */
    public static final int CANCEL_GROUP_ID_OFFSET = 108;

    /**
     * Where {@link #stpGroupId()} starts, from the message's start.
     */
    public static final int STP_GROUP_ID_OFFSET = 110;

    /**
     * Where {@link #selfTradePrevention()} starts, from the message's start.
     */
    public static final int SELF_TRADE_PREVENTION_OFFSET = 112;

    /**
     * Where {@link #riskGroupId()} starts, from the message's start.
     */
    public static final int RISK_GROUP_ID_OFFSET = 113;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 115;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 119;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 123;

    /**
     * Where {@link #linkIdOptional()} starts, from the message's start.
     */
    public static final int LINK_ID_OPTIONAL_OFFSET = 131;

    /**
     * Where {@link #locateBrokerOptional()} starts, from the message's start.
     */
    public static final int LOCATE_BROKER_OPTIONAL_OFFSET = 135;

    /**
     * Where {@link #partiesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int PARTIES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 139;

    /**
     * Where {@link #partiesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int PARTIES_GROUPS_NUM_IN_GROUP_OFFSET = 140;

    /**
     * Where {@link #partiesGroup()} starts, from the message's start.
     */
    public static final int PARTIES_GROUP_OFFSET = 141;

    private final TextView clordidView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView symbolSfxView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView linkIdOptionalView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView locateBrokerOptionalView = new TextView(4, (byte) '\u0000', false, true);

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
     * SendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * OrderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * ClOrdID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * ExecID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongBE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * OrdStatus
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * OrdStatus
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * SymbolSfx
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolSfx() {
        return symbolSfxView.wrap(buffer, offset + SYMBOL_SFX_OFFSET);
    }

    /**
     * SymbolSfx
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolSfxRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_SFX_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * OrdType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * OrdType
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * OrderQty
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntBE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * TimeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * TimeInForce
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * OrderCapacity
     *
     * @return the value, or null when the protocol declares none for {@link #orderCapacityRaw()}
     */
    public OrderCapacity orderCapacity() {
        return OrderCapacity.get(orderCapacityRaw());
    }

    /**
     * OrderCapacity
     *
     * @return the value as it was sent
     */
    public char orderCapacityRaw() {
        return (char) (buffer.getByte(offset + ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * CustOrderCapacity
     *
     * @return the value, or null when the protocol declares none for {@link #custOrderCapacityRaw()}
     */
    public CustOrderCapacity custOrderCapacity() {
        return CustOrderCapacity.get(custOrderCapacityRaw());
    }

    /**
     * CustOrderCapacity
     *
     * @return the value as it was sent
     */
    public short custOrderCapacityRaw() {
        return (short) (buffer.getByte(offset + CUST_ORDER_CAPACITY_OFFSET) & 0xFF);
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
     * ExtendedExecInstType bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short extendedExecInst() {
        return Codec.getShortBE(buffer, offset + EXTENDED_EXEC_INST_OFFSET);
    }

    /**
     * LateAuction
     *
     * @return bit 0 of {@link #extendedExecInst()}
     */
    public boolean extendedExecInstLateAuction() {
        return (extendedExecInst() & 1L) != 0L;
    }

    /**
     * NonAttestedRetail
     *
     * @return bit 1 of {@link #extendedExecInst()}
     */
    public boolean extendedExecInstNonAttestedRetail() {
        return ((extendedExecInst() >>> 1) & 1L) != 0L;
    }

    /**
     * 14 reserved bits
     *
     * @return bits 2 through 15 of {@link #extendedExecInst()}
     */
    public int extendedExecInstReserved3To() {
        return (int) ((extendedExecInst() >>> 2) & 0x3FFFL);
    }

    /**
     * PegOffsetValue
     *
     * @return the raw integer, the value times ten to the power of PEG_OFFSET_VALUE_DECIMALS
     */
    public long pegOffsetValue() {
        return Codec.getLongBE(buffer, offset + PEG_OFFSET_VALUE_OFFSET);
    }

    /**
     * PegPriceType
     *
     * @return the value, or null when the protocol declares none for {@link #pegPriceTypeRaw()}
     */
    public PegPriceType pegPriceType() {
        return PegPriceType.get(pegPriceTypeRaw());
    }

    /**
     * PegPriceType
     *
     * @return the value as it was sent
     */
    public short pegPriceTypeRaw() {
        return (short) (buffer.getByte(offset + PEG_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * ExpireTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireTime() {
        return Codec.getLongBE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    /**
     * MinQty
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntBE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * DisplayQty
     *
     * @return the value
     */
    public long displayQty() {
        return Codec.getIntBE(buffer, offset + DISPLAY_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * DisplayMethod
     *
     * @return the value, or null when the protocol declares none for {@link #displayMethodRaw()}
     */
    public DisplayMethod displayMethod() {
        return DisplayMethod.get(displayMethodRaw());
    }

    /**
     * DisplayMethod
     *
     * @return the value as it was sent
     */
    public char displayMethodRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_METHOD_OFFSET) & 0xFF);
    }

    /**
     * ReserveReplenishTiming
     *
     * @return the value, or null when the protocol declares none for {@link #reserveReplenishTimingRaw()}
     */
    public ReserveReplenishTiming reserveReplenishTiming() {
        return ReserveReplenishTiming.get(reserveReplenishTimingRaw());
    }

    /**
     * ReserveReplenishTiming
     *
     * @return the value as it was sent
     */
    public short reserveReplenishTimingRaw() {
        return (short) (buffer.getByte(offset + RESERVE_REPLENISH_TIMING_OFFSET) & 0xFF);
    }

    /**
     * DisplayMinIncr
     *
     * @return the value
     */
    public long displayMinIncr() {
        return Codec.getIntBE(buffer, offset + DISPLAY_MIN_INCR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * LocateReqd
     *
     * @return the character
     */
    public char locateReqd() {
        return (char) (buffer.getByte(offset + LOCATE_REQD_OFFSET) & 0xFF);
    }

    /**
     * RepriceFrequency
     *
     * @return the value, or null when the protocol declares none for {@link #repriceFrequencyRaw()}
     */
    public RepriceFrequency repriceFrequency() {
        return RepriceFrequency.get(repriceFrequencyRaw());
    }

    /**
     * RepriceFrequency
     *
     * @return the value as it was sent
     */
    public short repriceFrequencyRaw() {
        return (short) (buffer.getByte(offset + REPRICE_FREQUENCY_OFFSET) & 0xFF);
    }

    /**
     * RepriceBehavior
     *
     * @return the value, or null when the protocol declares none for {@link #repriceBehaviorRaw()}
     */
    public RepriceBehavior repriceBehavior() {
        return RepriceBehavior.get(repriceBehaviorRaw());
    }

    /**
     * RepriceBehavior
     *
     * @return the value as it was sent
     */
    public short repriceBehaviorRaw() {
        return (short) (buffer.getByte(offset + REPRICE_BEHAVIOR_OFFSET) & 0xFF);
    }

    /**
     * CancelGroupID
     *
     * @return the value
     */
    public int cancelGroupId() {
        return Codec.getShortBE(buffer, offset + CANCEL_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * StpGroupID
     *
     * @return the value
     */
    public int stpGroupId() {
        return Codec.getShortBE(buffer, offset + STP_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * SelfTradePrevention
     *
     * @return the value, or null when the protocol declares none for {@link #selfTradePreventionRaw()}
     */
    public SelfTradePrevention selfTradePrevention() {
        return SelfTradePrevention.get(selfTradePreventionRaw());
    }

    /**
     * SelfTradePrevention
     *
     * @return the value as it was sent
     */
    public short selfTradePreventionRaw() {
        return (short) (buffer.getByte(offset + SELF_TRADE_PREVENTION_OFFSET) & 0xFF);
    }

    /**
     * RiskGroupID
     *
     * @return the value
     */
    public int riskGroupId() {
        return Codec.getShortBE(buffer, offset + RISK_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * LeavesQty
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntBE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * CumQty
     *
     * @return the value
     */
    public long cumQty() {
        return Codec.getIntBE(buffer, offset + CUM_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * TransactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * LnkID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView linkIdOptional() {
        return linkIdOptionalView.wrap(buffer, offset + LINK_ID_OPTIONAL_OFFSET);
    }

    /**
     * LnkID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long linkIdOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + LINK_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * LocateBroker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView locateBrokerOptional() {
        return locateBrokerOptionalView.wrap(buffer, offset + LOCATE_BROKER_OPTIONAL_OFFSET);
    }

    /**
     * LocateBroker
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long locateBrokerOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + LOCATE_BROKER_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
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
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clordid=").append(clordid());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", symbolSfx=").append(symbolSfx());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        builder.append(", orderQty=").append(orderQty());
        builder.append(", price=").append(price());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        OrderCapacity orderCapacity = orderCapacity();
        if (orderCapacity == null) {
            builder.append(", orderCapacity=").append(orderCapacityRaw());
        }
        else {
            builder.append(", orderCapacity=").append(orderCapacity.name());
        }
        CustOrderCapacity custOrderCapacity = custOrderCapacity();
        if (custOrderCapacity == null) {
            builder.append(", custOrderCapacity=").append(custOrderCapacityRaw());
        }
        else {
            builder.append(", custOrderCapacity=").append(custOrderCapacity.name());
        }
        builder.append(", execInst=").append(execInst());
        builder.append(", extendedExecInst=").append(extendedExecInst());
        builder.append(", pegOffsetValue=").append(pegOffsetValue());
        PegPriceType pegPriceType = pegPriceType();
        if (pegPriceType == null) {
            builder.append(", pegPriceType=").append(pegPriceTypeRaw());
        }
        else {
            builder.append(", pegPriceType=").append(pegPriceType.name());
        }
        builder.append(", expireTime=").append(expireTime());
        builder.append(", minQty=").append(minQty());
        builder.append(", displayQty=").append(displayQty());
        DisplayMethod displayMethod = displayMethod();
        if (displayMethod == null) {
            builder.append(", displayMethod=").append(displayMethodRaw());
        }
        else {
            builder.append(", displayMethod=").append(displayMethod.name());
        }
        ReserveReplenishTiming reserveReplenishTiming = reserveReplenishTiming();
        if (reserveReplenishTiming == null) {
            builder.append(", reserveReplenishTiming=").append(reserveReplenishTimingRaw());
        }
        else {
            builder.append(", reserveReplenishTiming=").append(reserveReplenishTiming.name());
        }
        builder.append(", displayMinIncr=").append(displayMinIncr());
        builder.append(", locateReqd=").append(locateReqd());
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
        builder.append(", cancelGroupId=").append(cancelGroupId());
        builder.append(", stpGroupId=").append(stpGroupId());
        SelfTradePrevention selfTradePrevention = selfTradePrevention();
        if (selfTradePrevention == null) {
            builder.append(", selfTradePrevention=").append(selfTradePreventionRaw());
        }
        else {
            builder.append(", selfTradePrevention=").append(selfTradePrevention.name());
        }
        builder.append(", riskGroupId=").append(riskGroupId());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", linkIdOptional=").append(linkIdOptional());
        builder.append(", locateBrokerOptional=").append(locateBrokerOptional());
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
