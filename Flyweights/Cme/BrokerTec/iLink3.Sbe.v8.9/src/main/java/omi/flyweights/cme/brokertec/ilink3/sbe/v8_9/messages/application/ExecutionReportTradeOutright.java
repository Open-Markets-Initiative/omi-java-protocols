package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.AggressorIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ExecRestatementReason;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ExecutionMode;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.LiquidityFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ManagedOrder;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.OrdStatusTrd;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.OrdTypeOptional;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.PossRetransFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ShortSaleType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.Side;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.TimeInForce;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.FillsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.FillsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.OutrightOrderEventsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.OutrightOrderEventsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.TextView;

/**
 * Represents the ExecutionReportTradeOutright message from the iLink3 protocol.
 *
 * <p>
 * The Execution Report - Trade Outright message is sent upon fill or partial fill of a client order for outright instruments.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportTradeOutright extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Trade Outright";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 299;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 4;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 12;

    /**
     * Where {@link #senderId()} starts, from the message's start.
     */
    public static final int SENDER_ID_OFFSET = 52;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 72;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 92;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 100;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 9;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 108;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 116;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 9;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 124;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 9;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 132;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 140;

    /**
     * Where {@link #orderRequestId()} starts, from the message's start.
     */
    public static final int ORDER_REQUEST_ID_OFFSET = 148;

    /**
     * Where {@link #secExecId()} starts, from the message's start.
     */
    public static final int SEC_EXEC_ID_OFFSET = 156;

    /**
     * Where {@link #crossIdOptional()} starts, from the message's start.
     */
    public static final int CROSS_ID_OPTIONAL_OFFSET = 164;

    /**
     * Where {@link #hostCrossId()} starts, from the message's start.
     */
    public static final int HOST_CROSS_ID_OFFSET = 172;

    /**
     * Where {@link #location()} starts, from the message's start.
     */
    public static final int LOCATION_OFFSET = 180;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 185;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 189;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 193;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 197;

    /**
     * Where {@link #mdTradeEntryId()} starts, from the message's start.
     */
    public static final int MD_TRADE_ENTRY_ID_OFFSET = 201;

    /**
     * Where {@link #sideTradeId()} starts, from the message's start.
     */
    public static final int SIDE_TRADE_ID_OFFSET = 205;

    /**
     * Where {@link #tradeLinkId()} starts, from the message's start.
     */
    public static final int TRADE_LINK_ID_OFFSET = 209;

    /**
     * Where {@link #leaves()} starts, from the message's start.
     */
    public static final int LEAVES_OFFSET = 213;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 217;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 219;

    /**
     * Where {@link #ordStatusTrd()} starts, from the message's start.
     */
    public static final int ORD_STATUS_TRD_OFFSET = 221;

    /**
     * Where {@link #ordTypeOptional()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OPTIONAL_OFFSET = 222;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 223;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 224;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 225;

    /**
     * Where {@link #possRetransFlag()} starts, from the message's start.
     */
    public static final int POSS_RETRANS_FLAG_OFFSET = 226;

    /**
     * Where {@link #aggressorIndicator()} starts, from the message's start.
     */
    public static final int AGGRESSOR_INDICATOR_OFFSET = 227;

    /**
     * Where {@link #crossTypeOptional()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OPTIONAL_OFFSET = 228;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 229;

    /**
     * Where {@link #executionMode()} starts, from the message's start.
     */
    public static final int EXECUTION_MODE_OFFSET = 230;

    /**
     * Where {@link #liquidityFlag()} starts, from the message's start.
     */
    public static final int LIQUIDITY_FLAG_OFFSET = 231;

    /**
     * Where {@link #managedOrder()} starts, from the message's start.
     */
    public static final int MANAGED_ORDER_OFFSET = 232;

    /**
     * Where {@link #shortSaleType()} starts, from the message's start.
     */
    public static final int SHORT_SALE_TYPE_OFFSET = 233;

    /**
     * Where {@link #ownership()} starts, from the message's start.
     */
    public static final int OWNERSHIP_OFFSET = 234;

    /**
     * Where {@link #discretionPrice()} starts, from the message's start.
     */
    public static final int DISCRETION_PRICE_OFFSET = 235;

    /**
     * The decimal places of {@link #discretionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DISCRETION_PRICE_DECIMALS = 9;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 243;

    /**
     * Where {@link #execRestatementReason()} starts, from the message's start.
     */
    public static final int EXEC_RESTATEMENT_REASON_OFFSET = 245;

    /**
     * Where {@link #settlDate()} starts, from the message's start.
     */
    public static final int SETTL_DATE_OFFSET = 246;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 248;

    /**
     * Where {@link #calculatedCcyLastQtyMantissa()} starts, from the message's start.
     */
    public static final int CALCULATED_CCY_LAST_QTY_MANTISSA_OFFSET = 250;

    /**
     * Where {@link #calculatedCcyLastQtyExponent()} starts, from the message's start.
     */
    public static final int CALCULATED_CCY_LAST_QTY_EXPONENT_OFFSET = 258;

    /**
     * Where {@link #grossTradeAmtMantissa()} starts, from the message's start.
     */
    public static final int GROSS_TRADE_AMT_MANTISSA_OFFSET = 259;

    /**
     * Where {@link #grossTradeAmtExponent()} starts, from the message's start.
     */
    public static final int GROSS_TRADE_AMT_EXPONENT_OFFSET = 267;

    /**
     * Where {@link #benchmarkPrice()} starts, from the message's start.
     */
    public static final int BENCHMARK_PRICE_OFFSET = 268;

    /**
     * The decimal places of {@link #benchmarkPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BENCHMARK_PRICE_DECIMALS = 9;

    /**
     * Where {@link #reservationPrice()} starts, from the message's start.
     */
    public static final int RESERVATION_PRICE_OFFSET = 276;

    /**
     * The decimal places of {@link #reservationPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int RESERVATION_PRICE_DECIMALS = 9;

    /**
     * Where {@link #priorityIndicator()} starts, from the message's start.
     */
    public static final int PRIORITY_INDICATOR_OFFSET = 284;

    /**
     * Where {@link #displayLimitPrice()} starts, from the message's start.
     */
    public static final int DISPLAY_LIMIT_PRICE_OFFSET = 285;

    /**
     * The decimal places of {@link #displayLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #fillsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int FILLS_GROUPS_BLOCK_LENGTH_OFFSET = 293;

    /**
     * Where {@link #fillsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int FILLS_GROUPS_NUM_IN_GROUP_OFFSET = 295;

    /**
     * Where {@link #fillsGroup()} starts, from the message's start.
     */
    public static final int FILLS_GROUP_OFFSET = 296;

    private final TextView execIdView = new TextView(40, (byte) '\u0000', false, true);

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    private final FillsGroupList fillsGroupList = new FillsGroupList();

    private final OutrightOrderEventsGroupList outrightOrderEventsGroupList = new OutrightOrderEventsGroupList();

    private int fillsGroupStart;

    private int fillsGroupCount;

    private int fillsGroupStride;

    private int fillsGroupEnd;

    private int outrightOrderEventsGroupStart;

    private int outrightOrderEventsGroupCount;

    private int outrightOrderEventsGroupStride;

    private int outrightOrderEventsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportTradeOutright() {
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

        at = FILLS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = fillsGroupsNumInGroup();
        stride = fillsGroupsBlockLength();
        if (stride < FillsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Execution Report Trade Outright states its Fills Group entries are " + stride + " bytes, fewer than the " + FillsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        fillsGroupStart = (int) at;
        fillsGroupCount = (int) count;
        fillsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        fillsGroupEnd = (int) at;

        at = fillsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = outrightOrderEventsGroupsNumInGroup();
        stride = outrightOrderEventsGroupsBlockLength();
        if (stride < OutrightOrderEventsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Execution Report Trade Outright states its Outright Order Events Group entries are " + stride + " bytes, fewer than the " + OutrightOrderEventsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        outrightOrderEventsGroupStart = (int) at;
        outrightOrderEventsGroupCount = (int) count;
        outrightOrderEventsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        outrightOrderEventsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Sequence number as assigned to message
     *
     * @return the value
     */
    public long seqNum() {
        return Codec.getIntLE(buffer, offset + SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Session Identifier defined as type long (uInt64); recommended to use timestamp as number of microseconds since epoch (Jan 1, 1970)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long uuid() {
        return Codec.getLongLE(buffer, offset + UUID_OFFSET);
    }

    /**
     * Unique identifier of execution message as assigned by the exchange and is unique per day across all instruments and across all good till orders.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView execId() {
        return execIdView.wrap(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Operator ID. Should be unique per Firm ID. Assigned value used to identify specific message originator. Represents last individual or team in charge of the system which modifies the order before submission to the Globex platform, or if not modified from initiator (party role=118), last individual or team in charge of the system, which submit the order to the Globex platform
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderId() {
        return senderIdView.wrap(buffer, offset + SENDER_ID_OFFSET);
    }

    /**
     * Unique identifier for Order as assigned by the buy-side (institution, broker, intermediary etc.). Uniqueness must be guaranteed within a single trading day. Firms, particularly those which electronically submit multi-day orders, trade globally or throughout market close periods, should ensure uniqueness across days, for example by embedding a date within the ClOrdID field
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * Refers to the ID of the related PartyDetailsDefinitionRequest message which will logically be tied to this message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyDetailsListReqId() {
        return Codec.getLongLE(buffer, offset + PARTY_DETAILS_LIST_REQ_ID_OFFSET);
    }

    /**
     * Price of this (last) fill
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Unique identifier for order as assigned by the exchange. Uniqueness is guaranteed within a single trading day across all instruments.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Price per share or contract
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The stop price of a stop protect or stop limit order. (Conditionally required if OrdType = 3 or 4).
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     */
    public long stopPx() {
        return Codec.getLongLE(buffer, offset + STOP_PX_OFFSET);
    }

    /**
     * Time the transaction represented by this ExecutionReport (35=8) occurred. Expressed as nanoseconds since epoch time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Time when the message is sent. 64-bit integer expressing the number of nano seconds since midnight January 1, 1970.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTimeEpoch() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_EPOCH_OFFSET);
    }

    /**
     * Use OrderRequestID to identify a request to enter, modify or delete an order and echo the value on the ExecutionReport representing the response
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderRequestId() {
        return Codec.getLongLE(buffer, offset + ORDER_REQUEST_ID_OFFSET);
    }

    /**
     * Unique identifier that allows linking id spread summary fill notice with leg fill notice and trade cancel messages
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secExecId() {
        return Codec.getLongLE(buffer, offset + SEC_EXEC_ID_OFFSET);
    }

    /**
     * Identifier for a cross order. Will be present if execution report is in response to a cross order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long crossIdOptional() {
        return Codec.getLongLE(buffer, offset + CROSS_ID_OPTIONAL_OFFSET);
    }

    /**
     * Host assigned entity ID that can be used to reference all components of a cross; sides + strategy + legs. The HostCrossID will also be used to link together components of the cross order. For example, each individual execution report associated with the order will carry HostCrossID in order to tie them back together to the original cross order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long hostCrossId() {
        return Codec.getLongLE(buffer, offset + HOST_CROSS_ID_OFFSET);
    }

    /**
     * Text describing sender's location (i.e. geopraphic location and/or desk)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView location() {
        return locationView.wrap(buffer, offset + LOCATION_OFFSET);
    }

    /**
     * Text describing sender's location (i.e. geopraphic location and/or desk)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long locationRaw() {
        return Codec.getUnsigned5BE(buffer, offset + LOCATION_OFFSET);
    }

    /**
     * Security ID as defined by CME. For the security ID list, see the security definition messages
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Number of shares or contracts ordered
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity of shares bought/sold on this (last) fill
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getIntLE(buffer, offset + LAST_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total quantity filled
     *
     * @return the value
     */
    public long cumQty() {
        return Codec.getIntLE(buffer, offset + CUM_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market Data Trade Entry ID. This identifier is assigned to all trades that take place for an instrument at a particular price level
     *
     * @return the value
     */
    public long mdTradeEntryId() {
        return Codec.getIntLE(buffer, offset + MD_TRADE_ENTRY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID assigned to the trade once it is received or matched by the exchange
     *
     * @return the value
     */
    public long sideTradeId() {
        return Codec.getIntLE(buffer, offset + SIDE_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contains the workup ID; unique per instrument per day
     *
     * @return the value
     */
    public long tradeLinkId() {
        return Codec.getIntLE(buffer, offset + TRADE_LINK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity open for further execution; LeavesQty = OrderQty (38) - CumQty (14); Only present for outrights and spreads and not spread legs
     *
     * @return the value
     */
    public long leaves() {
        return Codec.getIntLE(buffer, offset + LEAVES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates date of trading day (expressed in local time at place of trade).
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Date of order expiration (last day the order can trade), always expressed in terms of the local market date. Applicable only to GTD orders which expire at the end of the trading session specified. This has to be a future or current session date and cannot be in the past.
     *
     * @return the value
     */
    public int expireDate() {
        return Codec.getShortLE(buffer, offset + EXPIRE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Identifies status of order as partially filled or completely filled
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusTrdRaw()}
     */
    public OrdStatusTrd ordStatusTrd() {
        return OrdStatusTrd.get(ordStatusTrdRaw());
    }

    /**
     * Identifies status of order as partially filled or completely filled
     *
     * @return the value as it was sent
     */
    public short ordStatusTrdRaw() {
        return (short) (buffer.getByte(offset + ORD_STATUS_TRD_OFFSET) & 0xFF);
    }

    /**
     * Order type.
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeOptionalRaw()}
     */
    public OrdTypeOptional ordTypeOptional() {
        return OrdTypeOptional.get(ordTypeOptionalRaw());
    }

    /**
     * Order type.
     *
     * @return the value as it was sent
     */
    public char ordTypeOptionalRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OPTIONAL_OFFSET) & 0xFF);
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
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Specifies how long the order remains in effect
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Specifies how long the order remains in effect
     *
     * @return the value as it was sent
     */
    public short timeInForceRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the order was initially received manually (as opposed to electronically)
     *
     * @return the value, or null when the protocol declares none for {@link #manualOrderIndicatorRaw()}
     */
    public ManualOrderIndicator manualOrderIndicator() {
        return ManualOrderIndicator.get(manualOrderIndicatorRaw());
    }

    /**
     * Indicates if the order was initially received manually (as opposed to electronically)
     *
     * @return the value as it was sent
     */
    public short manualOrderIndicatorRaw() {
        return (short) (buffer.getByte(offset + MANUAL_ORDER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Flags message as possible retransmission. This will convey whether a message is an original transmission or duplicate in response to RetransmissionRequest. This will become pertinent when original messages get interleaved with Retransmission responses
     *
     * @return the value, or null when the protocol declares none for {@link #possRetransFlagRaw()}
     */
    public PossRetransFlag possRetransFlag() {
        return PossRetransFlag.get(possRetransFlagRaw());
    }

    /**
     * Flags message as possible retransmission. This will convey whether a message is an original transmission or duplicate in response to RetransmissionRequest. This will become pertinent when original messages get interleaved with Retransmission responses
     *
     * @return the value as it was sent
     */
    public short possRetransFlagRaw() {
        return (short) (buffer.getByte(offset + POSS_RETRANS_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates if order was incoming or resting for the match event
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorIndicatorRaw()}
     */
    public AggressorIndicator aggressorIndicator() {
        return AggressorIndicator.get(aggressorIndicatorRaw());
    }

    /**
     * Indicates if order was incoming or resting for the match event
     *
     * @return the value as it was sent
     */
    public short aggressorIndicatorRaw() {
        return (short) (buffer.getByte(offset + AGGRESSOR_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * ype of cross being submitted to a market. (if in response to a cross order)
     *
     * @return the value
     */
    public short crossTypeOptional() {
        return (short) (buffer.getByte(offset + CROSS_TYPE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * ExecInst bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte execInst() {
        return buffer.getByte(offset + EXEC_INST_OFFSET);
    }

    /**
     * AON
     *
     * @return bit 0 of {@link #execInst()}
     */
    public boolean execInstAon() {
        return (execInst() & 1L) != 0L;
    }

    /**
     * OB
     *
     * @return bit 1 of {@link #execInst()}
     */
    public boolean execInstOb() {
        return ((execInst() >>> 1) & 1L) != 0L;
    }

    /**
     * NH
     *
     * @return bit 2 of {@link #execInst()}
     */
    public boolean execInstNh() {
        return ((execInst() >>> 2) & 1L) != 0L;
    }

    /**
     * 5 reserved bits
     *
     * @return bits 3 through 7 of {@link #execInst()}
     */
    public int execInstReserved4To() {
        return (int) ((execInst() >>> 3) & 0x1FL);
    }

    /**
     * Identifies whether the order should be treated as passive (will not match when entered) or aggressive (could match when entered); default behavior when absent is aggressive
     *
     * @return the value, or null when the protocol declares none for {@link #executionModeRaw()}
     */
    public ExecutionMode executionMode() {
        return ExecutionMode.get(executionModeRaw());
    }

    /**
     * Identifies whether the order should be treated as passive (will not match when entered) or aggressive (could match when entered); default behavior when absent is aggressive
     *
     * @return the value as it was sent
     */
    public char executionModeRaw() {
        return (char) (buffer.getByte(offset + EXECUTION_MODE_OFFSET) & 0xFF);
    }

    /**
     * Field added to capture if an order was submitted for market making obligation or not. Applicable only for EU BrokerTec and EBS MiFID regulated instruments
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityFlagRaw()}
     */
    public LiquidityFlag liquidityFlag() {
        return LiquidityFlag.get(liquidityFlagRaw());
    }

    /**
     * Field added to capture if an order was submitted for market making obligation or not. Applicable only for EU BrokerTec and EBS MiFID regulated instruments
     *
     * @return the value as it was sent
     */
    public short liquidityFlagRaw() {
        return (short) (buffer.getByte(offset + LIQUIDITY_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Boolean: flags a managed order
     *
     * @return the value, or null when the protocol declares none for {@link #managedOrderRaw()}
     */
    public ManagedOrder managedOrder() {
        return ManagedOrder.get(managedOrderRaw());
    }

    /**
     * Boolean: flags a managed order
     *
     * @return the value as it was sent
     */
    public short managedOrderRaw() {
        return (short) (buffer.getByte(offset + MANAGED_ORDER_OFFSET) & 0xFF);
    }

    /**
     * Indicates the type of short sale. Will not be used for Buy orders but Sell orders should have this tag populated for MiFID
     *
     * @return the value, or null when the protocol declares none for {@link #shortSaleTypeRaw()}
     */
    public ShortSaleType shortSaleType() {
        return ShortSaleType.get(shortSaleTypeRaw());
    }

    /**
     * Indicates the type of short sale. Will not be used for Buy orders but Sell orders should have this tag populated for MiFID
     *
     * @return the value as it was sent
     */
    public short shortSaleTypeRaw() {
        return (short) (buffer.getByte(offset + SHORT_SALE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Specifies the owner of the work up private phase
     *
     * @return the value
     */
    public short ownership() {
        return (short) (buffer.getByte(offset + OWNERSHIP_OFFSET) & 0xFF);
    }

    /**
     * The presence of DiscretionPrice on an order indicates that the trader wishes to display one price but will accept trades at another price
     *
     * @return the raw integer, the value times ten to the power of DISCRETION_PRICE_DECIMALS
     */
    public long discretionPrice() {
        return Codec.getLongLE(buffer, offset + DISCRETION_PRICE_OFFSET);
    }

    /**
     * Represents a trade at fixing price
     *
     * @return the value
     */
    public int trdType() {
        return Codec.getShortLE(buffer, offset + TRD_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Will be present when trade at fixing is assigned fixing price
     *
     * @return the value, or null when the protocol declares none for {@link #execRestatementReasonRaw()}
     */
    public ExecRestatementReason execRestatementReason() {
        return ExecRestatementReason.get(execRestatementReasonRaw());
    }

    /**
     * Will be present when trade at fixing is assigned fixing price
     *
     * @return the value as it was sent
     */
    public short execRestatementReasonRaw() {
        return (short) (buffer.getByte(offset + EXEC_RESTATEMENT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Specific date of trade settlement
     *
     * @return the value
     */
    public int settlDate() {
        return Codec.getShortLE(buffer, offset + SETTL_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Date of maturity
     *
     * @return the value
     */
    public int maturityDate() {
        return Codec.getShortLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long calculatedCcyLastQtyMantissa() {
        return Codec.getLongLE(buffer, offset + CALCULATED_CCY_LAST_QTY_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte calculatedCcyLastQtyExponent() {
        return buffer.getByte(offset + CALCULATED_CCY_LAST_QTY_EXPONENT_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long grossTradeAmtMantissa() {
        return Codec.getLongLE(buffer, offset + GROSS_TRADE_AMT_MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte grossTradeAmtExponent() {
        return buffer.getByte(offset + GROSS_TRADE_AMT_EXPONENT_OFFSET);
    }

    /**
     * The price assigned to an eFIX matched trade which is determined by an automated set market mid-price from a third party market data feed. The Fixing Price will be distributed as soon as practicable after the Fixing Time
     *
     * @return the raw integer, the value times ten to the power of BENCHMARK_PRICE_DECIMALS
     */
    public long benchmarkPrice() {
        return Codec.getLongLE(buffer, offset + BENCHMARK_PRICE_OFFSET);
    }

    /**
     * This field specifies the highest (for a buy) or lowest (for a sell) price at which the order may trade. This price must be better than the limit price and should be multiple of reservation price tick
     *
     * @return the raw integer, the value times ten to the power of RESERVATION_PRICE_DECIMALS
     */
    public long reservationPrice() {
        return Codec.getLongLE(buffer, offset + RESERVATION_PRICE_OFFSET);
    }

    /**
     * This field is being added to report whether incoming new order/cancel replace entered the book or subsequently rests on the book with either large or standard order size priority
     *
     * @return the value
     */
    public short priorityIndicator() {
        return (short) (buffer.getByte(offset + PRIORITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * The price at which opposite side orders are listed on the market. Sent only in fill messages for reservation price orders
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_LIMIT_PRICE_DECIMALS
     */
    public long displayLimitPrice() {
        return Codec.getLongLE(buffer, offset + DISPLAY_LIMIT_PRICE_OFFSET);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int fillsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + FILLS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short fillsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + FILLS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int outrightOrderEventsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfOutrightOrderEventsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfOutrightOrderEventsGroupsBlockLength() {
        return fillsGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short outrightOrderEventsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfOutrightOrderEventsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfOutrightOrderEventsGroupsNumInGroup() {
        return fillsGroupEnd + 2;
    }

    /**
     * Specifies the number of fill reasons included in this Execution Report
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #fillsGroupsNumInGroup()} counts
     */
    public FillsGroupList fillsGroup() {
        return fillsGroupList.wrap(buffer, offset + fillsGroupStart, fillsGroupCount, fillsGroupStride);
    }

    /**
     * Number of fills which comprise fill quantity
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #outrightOrderEventsGroupsNumInGroup()} counts
     */
    public OutrightOrderEventsGroupList outrightOrderEventsGroup() {
        return outrightOrderEventsGroupList.wrap(buffer, offset + outrightOrderEventsGroupStart, outrightOrderEventsGroupCount, outrightOrderEventsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seqNum=").append(seqNum());
        builder.append(", uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", execId=").append(execId());
        builder.append(", senderId=").append(senderId());
        builder.append(", clordid=").append(clordid());
        builder.append(", partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", lastPx=").append(lastPx());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", price=").append(price());
        builder.append(", stopPx=").append(stopPx());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", orderRequestId=").append(Long.toUnsignedString(orderRequestId()));
        builder.append(", secExecId=").append(Long.toUnsignedString(secExecId()));
        builder.append(", crossIdOptional=").append(Long.toUnsignedString(crossIdOptional()));
        builder.append(", hostCrossId=").append(Long.toUnsignedString(hostCrossId()));
        builder.append(", location=").append(location());
        builder.append(", securityId=").append(securityId());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", mdTradeEntryId=").append(mdTradeEntryId());
        builder.append(", sideTradeId=").append(sideTradeId());
        builder.append(", tradeLinkId=").append(tradeLinkId());
        builder.append(", leaves=").append(leaves());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", expireDate=").append(expireDate());
        OrdStatusTrd ordStatusTrd = ordStatusTrd();
        if (ordStatusTrd == null) {
            builder.append(", ordStatusTrd=").append(ordStatusTrdRaw());
        }
        else {
            builder.append(", ordStatusTrd=").append(ordStatusTrd.name());
        }
        OrdTypeOptional ordTypeOptional = ordTypeOptional();
        if (ordTypeOptional == null) {
            builder.append(", ordTypeOptional=").append(ordTypeOptionalRaw());
        }
        else {
            builder.append(", ordTypeOptional=").append(ordTypeOptional.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        PossRetransFlag possRetransFlag = possRetransFlag();
        if (possRetransFlag == null) {
            builder.append(", possRetransFlag=").append(possRetransFlagRaw());
        }
        else {
            builder.append(", possRetransFlag=").append(possRetransFlag.name());
        }
        AggressorIndicator aggressorIndicator = aggressorIndicator();
        if (aggressorIndicator == null) {
            builder.append(", aggressorIndicator=").append(aggressorIndicatorRaw());
        }
        else {
            builder.append(", aggressorIndicator=").append(aggressorIndicator.name());
        }
        builder.append(", crossTypeOptional=").append(crossTypeOptional());
        builder.append(", execInst=").append(execInst());
        ExecutionMode executionMode = executionMode();
        if (executionMode == null) {
            builder.append(", executionMode=").append(executionModeRaw());
        }
        else {
            builder.append(", executionMode=").append(executionMode.name());
        }
        LiquidityFlag liquidityFlag = liquidityFlag();
        if (liquidityFlag == null) {
            builder.append(", liquidityFlag=").append(liquidityFlagRaw());
        }
        else {
            builder.append(", liquidityFlag=").append(liquidityFlag.name());
        }
        ManagedOrder managedOrder = managedOrder();
        if (managedOrder == null) {
            builder.append(", managedOrder=").append(managedOrderRaw());
        }
        else {
            builder.append(", managedOrder=").append(managedOrder.name());
        }
        ShortSaleType shortSaleType = shortSaleType();
        if (shortSaleType == null) {
            builder.append(", shortSaleType=").append(shortSaleTypeRaw());
        }
        else {
            builder.append(", shortSaleType=").append(shortSaleType.name());
        }
        builder.append(", ownership=").append(ownership());
        builder.append(", discretionPrice=").append(discretionPrice());
        builder.append(", trdType=").append(trdType());
        ExecRestatementReason execRestatementReason = execRestatementReason();
        if (execRestatementReason == null) {
            builder.append(", execRestatementReason=").append(execRestatementReasonRaw());
        }
        else {
            builder.append(", execRestatementReason=").append(execRestatementReason.name());
        }
        builder.append(", settlDate=").append(settlDate());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", calculatedCcyLastQtyMantissa=").append(calculatedCcyLastQtyMantissa());
        builder.append(", calculatedCcyLastQtyExponent=").append(calculatedCcyLastQtyExponent());
        builder.append(", grossTradeAmtMantissa=").append(grossTradeAmtMantissa());
        builder.append(", grossTradeAmtExponent=").append(grossTradeAmtExponent());
        builder.append(", benchmarkPrice=").append(benchmarkPrice());
        builder.append(", reservationPrice=").append(reservationPrice());
        builder.append(", priorityIndicator=").append(priorityIndicator());
        builder.append(", displayLimitPrice=").append(displayLimitPrice());
        builder.append(", fillsGroupsBlockLength=").append(fillsGroupsBlockLength());
        builder.append(", fillsGroupsNumInGroup=").append(fillsGroupsNumInGroup());
        builder.append(", outrightOrderEventsGroupsBlockLength=").append(outrightOrderEventsGroupsBlockLength());
        builder.append(", outrightOrderEventsGroupsNumInGroup=").append(outrightOrderEventsGroupsNumInGroup());
        builder.append(", fillsGroup=[");
        FillsGroupList entries = fillsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", outrightOrderEventsGroup=[");
        OutrightOrderEventsGroupList entries1 = outrightOrderEventsGroup();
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
