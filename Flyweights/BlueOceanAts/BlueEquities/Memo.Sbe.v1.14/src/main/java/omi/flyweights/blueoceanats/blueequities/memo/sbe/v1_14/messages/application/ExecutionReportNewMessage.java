package omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.messages.application;

import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.CustOrderCapacity;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.DisplayMethod;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.OrdStatus;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.OrdType;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.OrderCapacity;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.PegPriceType;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.RepriceBehavior;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.RepriceFrequency;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.ReserveReplenishTiming;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.SelfTradePrevention;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.Side;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.enums.TimeInForce;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.groups.PartiesGroupEntry;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.groups.PartiesGroupList;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.Codec;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.DecodeException;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.Flyweight;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.Message;
import omi.flyweights.blueoceanats.blueequities.memo.sbe.v1_14.types.TextView;

/**
 * Represents the ExecutionReportNewMessage message from the Memo protocol.
 *
 * <p>
 * Response to New Order Single saying the order was accepted, echoing the request fields with the state of the order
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
    public static final int MINIMUM_BYTE_LENGTH = 139;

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
     * Where {@link #pegOffsetValue()} starts, from the message's start.
     */
    public static final int PEG_OFFSET_VALUE_OFFSET = 72;

    /**
     * The decimal places of {@link #pegOffsetValue()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_OFFSET_VALUE_DECIMALS = 6;

    /**
     * Where {@link #pegPriceType()} starts, from the message's start.
     */
    public static final int PEG_PRICE_TYPE_OFFSET = 80;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 81;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 89;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 93;

    /**
     * Where {@link #displayMethod()} starts, from the message's start.
     */
    public static final int DISPLAY_METHOD_OFFSET = 97;

    /**
     * Where {@link #reserveReplenishTiming()} starts, from the message's start.
     */
    public static final int RESERVE_REPLENISH_TIMING_OFFSET = 98;

    /**
     * Where {@link #displayMinIncr()} starts, from the message's start.
     */
    public static final int DISPLAY_MIN_INCR_OFFSET = 99;

    /**
     * Where {@link #locateReqd()} starts, from the message's start.
     */
    public static final int LOCATE_REQD_OFFSET = 103;

    /**
     * Where {@link #repriceFrequency()} starts, from the message's start.
     */
    public static final int REPRICE_FREQUENCY_OFFSET = 104;

    /**
     * Where {@link #repriceBehavior()} starts, from the message's start.
     */
    public static final int REPRICE_BEHAVIOR_OFFSET = 105;

    /**
     * Where {@link #cancelGroupId()} starts, from the message's start.
     */
    public static final int CANCEL_GROUP_ID_OFFSET = 106;

    /**
     * Where {@link #stpGroupId()} starts, from the message's start.
     */
    public static final int STP_GROUP_ID_OFFSET = 108;

    /**
     * Where {@link #selfTradePrevention()} starts, from the message's start.
     */
    public static final int SELF_TRADE_PREVENTION_OFFSET = 110;

    /**
     * Where {@link #riskGroupId()} starts, from the message's start.
     */
    public static final int RISK_GROUP_ID_OFFSET = 111;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 113;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 117;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 121;

    /**
     * Where {@link #linkIdOptional()} starts, from the message's start.
     */
    public static final int LINK_ID_OPTIONAL_OFFSET = 129;

    /**
     * Where {@link #locateBrokerOptional()} starts, from the message's start.
     */
    public static final int LOCATE_BROKER_OPTIONAL_OFFSET = 133;

    /**
     * Where {@link #partiesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int PARTIES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 137;

    /**
     * Where {@link #partiesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int PARTIES_GROUPS_NUM_IN_GROUP_OFFSET = 138;

    /**
     * Where {@link #partiesGroup()} starts, from the message's start.
     */
    public static final int PARTIES_GROUP_OFFSET = 139;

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
     * The time the message was sent, nanoseconds since the unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Order Id as assigned by the exchange
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Unique identifier of the order as assigned by the client, unique within a single trading day
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * Unique identifier of the execution message as assigned by the exchange, unique within a single trading day
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongBE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * The status of the order
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * The status of the order
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Cms symbol tradable instrument
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Cms symbol tradable instrument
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
     * Cms symbol suffix, additional information about the security such as preferred or warrants
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolSfx() {
        return symbolSfxView.wrap(buffer, offset + SYMBOL_SFX_OFFSET);
    }

    /**
     * Cms symbol suffix, additional information about the security such as preferred or warrants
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
     * Side of order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Type of the order
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Type of the order
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Quantity ordered, the number of shares; may not exceed 1MM shares or 30MM notional
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntBE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price per unit of quantity, per share, a signed mantissa scaled by a constant exponent of -6
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Defines the time during which an order is eligible for execution
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Defines the time during which an order is eligible for execution
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Designates the capacity of the firm placing the order
     *
     * @return the value, or null when the protocol declares none for {@link #orderCapacityRaw()}
     */
    public OrderCapacity orderCapacity() {
        return OrderCapacity.get(orderCapacityRaw());
    }

    /**
     * Designates the capacity of the firm placing the order
     *
     * @return the value as it was sent
     */
    public char orderCapacityRaw() {
        return (char) (buffer.getByte(offset + ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Capacity of the customer placing the order; defaults to MemberTradingOnTheirOwnAccount when unspecified
     *
     * @return the value, or null when the protocol declares none for {@link #custOrderCapacityRaw()}
     */
    public CustOrderCapacity custOrderCapacity() {
        return CustOrderCapacity.get(custOrderCapacityRaw());
    }

    /**
     * Capacity of the customer placing the order; defaults to MemberTradingOnTheirOwnAccount when unspecified
     *
     * @return the value as it was sent
     */
    public short custOrderCapacityRaw() {
        return (short) (buffer.getByte(offset + CUST_ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Instructions for order handling on exchange; a bit set where setting a bit enables its instruction and bit 0 is the least significant
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short execInst() {
        return Codec.getShortBE(buffer, offset + EXEC_INST_OFFSET);
    }

    /**
     * Post only, the order does not initiate an execution
     *
     * @return bit 0 of {@link #execInst()}
     */
    public boolean execInstParticipateDoNotInitiate() {
        return (execInst() & 1L) != 0L;
    }

    /**
     * Intermarket sweep order
     *
     * @return bit 1 of {@link #execInst()}
     */
    public boolean execInstIntermarketSweep() {
        return ((execInst() >>> 1) & 1L) != 0L;
    }

    /**
     * Book only, the order is not externally routable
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
     * Signed amount added to the peg for a pegged order
     *
     * @return the raw integer, the value times ten to the power of PEG_OFFSET_VALUE_DECIMALS
     */
    public long pegOffsetValue() {
        return Codec.getLongBE(buffer, offset + PEG_OFFSET_VALUE_OFFSET);
    }

    /**
     * Defines the type of peg used in a peg order
     *
     * @return the value, or null when the protocol declares none for {@link #pegPriceTypeRaw()}
     */
    public PegPriceType pegPriceType() {
        return PegPriceType.get(pegPriceTypeRaw());
    }

    /**
     * Defines the type of peg used in a peg order
     *
     * @return the value as it was sent
     */
    public short pegPriceTypeRaw() {
        return (short) (buffer.getByte(offset + PEG_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Expiration time of a GoodForTime order, at least one millisecond in the future; defaults to the end of the post market session, nanoseconds since the unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireTime() {
        return Codec.getLongBE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    /**
     * Minimum quantity of an order to be executed
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntBE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity of the order to be displayed
     *
     * @return the value
     */
    public long displayQty() {
        return Codec.getIntBE(buffer, offset + DISPLAY_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The method used when refreshing displayed quantity of a reserve order; null for a fully displayed order
     *
     * @return the value, or null when the protocol declares none for {@link #displayMethodRaw()}
     */
    public DisplayMethod displayMethod() {
        return DisplayMethod.get(displayMethodRaw());
    }

    /**
     * The method used when refreshing displayed quantity of a reserve order; null for a fully displayed order
     *
     * @return the value as it was sent
     */
    public char displayMethodRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_METHOD_OFFSET) & 0xFF);
    }

    /**
     * Defines the replenishment timing behavior for a reserve order
     *
     * @return the value, or null when the protocol declares none for {@link #reserveReplenishTimingRaw()}
     */
    public ReserveReplenishTiming reserveReplenishTiming() {
        return ReserveReplenishTiming.get(reserveReplenishTimingRaw());
    }

    /**
     * Defines the replenishment timing behavior for a reserve order
     *
     * @return the value as it was sent
     */
    public short reserveReplenishTimingRaw() {
        return (short) (buffer.getByte(offset + RESERVE_REPLENISH_TIMING_OFFSET) & 0xFF);
    }

    /**
     * The minimum increment used when calculating a random refresh of the display quantity
     *
     * @return the value
     */
    public long displayMinIncr() {
        return Codec.getIntBE(buffer, offset + DISPLAY_MIN_INCR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Required on Short Sell and Short Sell Exempt orders; the only acceptable value N indicates the member has secured the required locate
     *
     * @return the character
     */
    public char locateReqd() {
        return (char) (buffer.getByte(offset + LOCATE_REQD_OFFSET) & 0xFF);
    }

    /**
     * Defines the frequency of a reprice; an order is not repriced when this is absent
     *
     * @return the value, or null when the protocol declares none for {@link #repriceFrequencyRaw()}
     */
    public RepriceFrequency repriceFrequency() {
        return RepriceFrequency.get(repriceFrequencyRaw());
    }

    /**
     * Defines the frequency of a reprice; an order is not repriced when this is absent
     *
     * @return the value as it was sent
     */
    public short repriceFrequencyRaw() {
        return (short) (buffer.getByte(offset + REPRICE_FREQUENCY_OFFSET) & 0xFF);
    }

    /**
     * Defines the reprice behavior when the market is locked or crossed
     *
     * @return the value, or null when the protocol declares none for {@link #repriceBehaviorRaw()}
     */
    public RepriceBehavior repriceBehavior() {
        return RepriceBehavior.get(repriceBehaviorRaw());
    }

    /**
     * Defines the reprice behavior when the market is locked or crossed
     *
     * @return the value as it was sent
     */
    public short repriceBehaviorRaw() {
        return (short) (buffer.getByte(offset + REPRICE_BEHAVIOR_OFFSET) & 0xFF);
    }

    /**
     * Unique identifier of a custom cancel group
     *
     * @return the value
     */
    public int cancelGroupId() {
        return Codec.getShortBE(buffer, offset + CANCEL_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Unique identifier of a custom self trade prevention group
     *
     * @return the value
     */
    public int stpGroupId() {
        return Codec.getShortBE(buffer, offset + STP_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * The desired behavior in the event of a wash; the null value disables self trade prevention
     *
     * @return the value, or null when the protocol declares none for {@link #selfTradePreventionRaw()}
     */
    public SelfTradePrevention selfTradePrevention() {
        return SelfTradePrevention.get(selfTradePreventionRaw());
    }

    /**
     * The desired behavior in the event of a wash; the null value disables self trade prevention
     *
     * @return the value as it was sent
     */
    public short selfTradePreventionRaw() {
        return (short) (buffer.getByte(offset + SELF_TRADE_PREVENTION_OFFSET) & 0xFF);
    }

    /**
     * Unique identifier of a custom risk control set applied to this order; the null value disables custom risk controls
     *
     * @return the value
     */
    public int riskGroupId() {
        return Codec.getShortBE(buffer, offset + RISK_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Quantity open for further execution
     *
     * @return the value
     */
    public long leavesQty() {
        return Codec.getIntBE(buffer, offset + LEAVES_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity filled
     *
     * @return the value
     */
    public long cumQty() {
        return Codec.getIntBE(buffer, offset + CUM_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The time at which the transaction occurred, nanoseconds since the unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * A link identifier clients assign for their own order tracking
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView linkIdOptional() {
        return linkIdOptionalView.wrap(buffer, offset + LINK_ID_OPTIONAL_OFFSET);
    }

    /**
     * A link identifier clients assign for their own order tracking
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
     * For a short sell order, the broker Mpid the member borrows shares from; a port may be configured to require it
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView locateBrokerOptional() {
        return locateBrokerOptionalView.wrap(buffer, offset + LOCATE_BROKER_OPTIONAL_OFFSET);
    }

    /**
     * For a short sell order, the broker Mpid the member borrows shares from; a port may be configured to require it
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
     * The total space reserved for a single repeating group entry
     *
     * @return the value
     */
    public short partiesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + PARTIES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * A counter representing the number of entries in the repeating group
     *
     * @return the value
     */
    public short partiesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + PARTIES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * One party identifier associated with the order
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
