package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ExecRestatementReason;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ExecType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ExecutionMode;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.LiquidityFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ManagedOrder;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.OrdStatusTrdCxl;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.PossRetransFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ShortSaleType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.Side;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.FillsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.FillsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.OutrightTradeEventsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.OutrightTradeEventsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.TextView;

/**
 * Represents the ExecutionReportTradeAddendumOutright message from the iLink3 protocol.
 *
 * <p>
 * The Execution Report - Trade Addendum Outright message notifies client systems of trade cancellation or correction for outrights.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportTradeAddendumOutright extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Trade Addendum Outright";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 272;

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
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 116;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 124;

    /**
     * Where {@link #secExecId()} starts, from the message's start.
     */
    public static final int SEC_EXEC_ID_OFFSET = 132;

    /**
     * Where {@link #origSecondaryExecutionId()} starts, from the message's start.
     */
    public static final int ORIG_SECONDARY_EXECUTION_ID_OFFSET = 140;

    /**
     * Where {@link #location()} starts, from the message's start.
     */
    public static final int LOCATION_OFFSET = 148;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 153;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 157;

    /**
     * Where {@link #sideTradeId()} starts, from the message's start.
     */
    public static final int SIDE_TRADE_ID_OFFSET = 161;

    /**
     * Where {@link #origSideTradeId()} starts, from the message's start.
     */
    public static final int ORIG_SIDE_TRADE_ID_OFFSET = 165;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 169;

    /**
     * Where {@link #ordStatusTrdCxl()} starts, from the message's start.
     */
    public static final int ORD_STATUS_TRD_CXL_OFFSET = 171;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 172;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 173;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 174;

    /**
     * Where {@link #possRetransFlag()} starts, from the message's start.
     */
    public static final int POSS_RETRANS_FLAG_OFFSET = 175;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 176;

    /**
     * Where {@link #executionMode()} starts, from the message's start.
     */
    public static final int EXECUTION_MODE_OFFSET = 177;

    /**
     * Where {@link #liquidityFlag()} starts, from the message's start.
     */
    public static final int LIQUIDITY_FLAG_OFFSET = 178;

    /**
     * Where {@link #managedOrder()} starts, from the message's start.
     */
    public static final int MANAGED_ORDER_OFFSET = 179;

    /**
     * Where {@link #shortSaleType()} starts, from the message's start.
     */
    public static final int SHORT_SALE_TYPE_OFFSET = 180;

    /**
     * Where {@link #discretionPrice()} starts, from the message's start.
     */
    public static final int DISCRETION_PRICE_OFFSET = 181;

    /**
     * The decimal places of {@link #discretionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DISCRETION_PRICE_DECIMALS = 9;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 189;

    /**
     * Where {@link #execRestatementReason()} starts, from the message's start.
     */
    public static final int EXEC_RESTATEMENT_REASON_OFFSET = 191;

    /**
     * Where {@link #settlDate()} starts, from the message's start.
     */
    public static final int SETTL_DATE_OFFSET = 192;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 194;

    /**
     * Where {@link #calculatedCcyLastQtyMantissa()} starts, from the message's start.
     */
    public static final int CALCULATED_CCY_LAST_QTY_MANTISSA_OFFSET = 196;

    /**
     * Where {@link #calculatedCcyLastQtyExponent()} starts, from the message's start.
     */
    public static final int CALCULATED_CCY_LAST_QTY_EXPONENT_OFFSET = 204;

    /**
     * Where {@link #grossTradeAmtMantissa()} starts, from the message's start.
     */
    public static final int GROSS_TRADE_AMT_MANTISSA_OFFSET = 205;

    /**
     * Where {@link #grossTradeAmtExponent()} starts, from the message's start.
     */
    public static final int GROSS_TRADE_AMT_EXPONENT_OFFSET = 213;

    /**
     * Where {@link #benchmarkPrice()} starts, from the message's start.
     */
    public static final int BENCHMARK_PRICE_OFFSET = 214;

    /**
     * The decimal places of {@link #benchmarkPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BENCHMARK_PRICE_DECIMALS = 9;

    /**
     * Where {@link #mdTradeEntryId()} starts, from the message's start.
     */
    public static final int MD_TRADE_ENTRY_ID_OFFSET = 222;

    /**
     * Where {@link #execRefId()} starts, from the message's start.
     */
    public static final int EXEC_REF_ID_OFFSET = 226;

    /**
     * Where {@link #fillsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int FILLS_GROUPS_BLOCK_LENGTH_OFFSET = 266;

    /**
     * Where {@link #fillsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int FILLS_GROUPS_NUM_IN_GROUP_OFFSET = 268;

    /**
     * Where {@link #fillsGroup()} starts, from the message's start.
     */
    public static final int FILLS_GROUP_OFFSET = 269;

    private final TextView execIdView = new TextView(40, (byte) '\u0000', false, true);

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView execRefIdView = new TextView(40, (byte) '\u0000', false, true);

    private final FillsGroupList fillsGroupList = new FillsGroupList();

    private final OutrightTradeEventsGroupList outrightTradeEventsGroupList = new OutrightTradeEventsGroupList();

    private int fillsGroupStart;

    private int fillsGroupCount;

    private int fillsGroupStride;

    private int fillsGroupEnd;

    private int outrightTradeEventsGroupStart;

    private int outrightTradeEventsGroupCount;

    private int outrightTradeEventsGroupStride;

    private int outrightTradeEventsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportTradeAddendumOutright() {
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
            throw new DecodeException("Execution Report Trade Addendum Outright states its Fills Group entries are " + stride + " bytes, fewer than the " + FillsGroupEntry.BYTE_LENGTH + " this library reads");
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
        count = outrightTradeEventsGroupsNumInGroup();
        stride = outrightTradeEventsGroupsBlockLength();
        if (stride < OutrightTradeEventsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Execution Report Trade Addendum Outright states its Outright Trade Events Group entries are " + stride + " bytes, fewer than the " + OutrightTradeEventsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        outrightTradeEventsGroupStart = (int) at;
        outrightTradeEventsGroupCount = (int) count;
        outrightTradeEventsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        outrightTradeEventsGroupEnd = (int) at;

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
     * Unique identifier that allows linking id spread summary fill notice with leg fill notice and trade cancel messages
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secExecId() {
        return Codec.getLongLE(buffer, offset + SEC_EXEC_ID_OFFSET);
    }

    /**
     * Unique identifier of the fill which is being corrected
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origSecondaryExecutionId() {
        return Codec.getLongLE(buffer, offset + ORIG_SECONDARY_EXECUTION_ID_OFFSET);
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
     * Quantity of shares bought/sold on this (last) fill
     *
     * @return the value
     */
    public long lastQty() {
        return Codec.getIntLE(buffer, offset + LAST_QTY_OFFSET) & 0xFFFFFFFFL;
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
     * Refers back to the unique ID assigned to the corrected trade
     *
     * @return the value
     */
    public long origSideTradeId() {
        return Codec.getIntLE(buffer, offset + ORIG_SIDE_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Identifies status of order as trade cancellation or correction
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusTrdCxlRaw()}
     */
    public OrdStatusTrdCxl ordStatusTrdCxl() {
        return OrdStatusTrdCxl.get(ordStatusTrdCxlRaw());
    }

    /**
     * Identifies status of order as trade cancellation or correction
     *
     * @return the value as it was sent
     */
    public char ordStatusTrdCxlRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_TRD_CXL_OFFSET) & 0xFF);
    }

    /**
     * Describes the specific ExecutionRpt as trade cancellation or correction
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * Describes the specific ExecutionRpt as trade cancellation or correction
     *
     * @return the value as it was sent
     */
    public char execTypeRaw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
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
     * Market Data Trade Entry ID. This identifier is assigned to all trades that take place for an instrument at a particular price level
     *
     * @return the value
     */
    public long mdTradeEntryId() {
        return Codec.getIntLE(buffer, offset + MD_TRADE_ENTRY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * References original Tag 17 ExecID value of the modified or canceled fill.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView execRefId() {
        return execRefIdView.wrap(buffer, offset + EXEC_REF_ID_OFFSET);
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
    public int outrightTradeEventsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfOutrightTradeEventsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfOutrightTradeEventsGroupsBlockLength() {
        return fillsGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short outrightTradeEventsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfOutrightTradeEventsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfOutrightTradeEventsGroupsNumInGroup() {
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
     * @return the entries, as many as {@link #outrightTradeEventsGroupsNumInGroup()} counts
     */
    public OutrightTradeEventsGroupList outrightTradeEventsGroup() {
        return outrightTradeEventsGroupList.wrap(buffer, offset + outrightTradeEventsGroupStart, outrightTradeEventsGroupCount, outrightTradeEventsGroupStride);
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
        builder.append(", transactTime=").append(transactTime());
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", secExecId=").append(Long.toUnsignedString(secExecId()));
        builder.append(", origSecondaryExecutionId=").append(Long.toUnsignedString(origSecondaryExecutionId()));
        builder.append(", location=").append(location());
        builder.append(", securityId=").append(securityId());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", sideTradeId=").append(sideTradeId());
        builder.append(", origSideTradeId=").append(origSideTradeId());
        builder.append(", tradeDate=").append(tradeDate());
        OrdStatusTrdCxl ordStatusTrdCxl = ordStatusTrdCxl();
        if (ordStatusTrdCxl == null) {
            builder.append(", ordStatusTrdCxl=").append(ordStatusTrdCxlRaw());
        }
        else {
            builder.append(", ordStatusTrdCxl=").append(ordStatusTrdCxl.name());
        }
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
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
        builder.append(", mdTradeEntryId=").append(mdTradeEntryId());
        builder.append(", execRefId=").append(execRefId());
        builder.append(", fillsGroupsBlockLength=").append(fillsGroupsBlockLength());
        builder.append(", fillsGroupsNumInGroup=").append(fillsGroupsNumInGroup());
        builder.append(", outrightTradeEventsGroupsBlockLength=").append(outrightTradeEventsGroupsBlockLength());
        builder.append(", outrightTradeEventsGroupsNumInGroup=").append(outrightTradeEventsGroupsNumInGroup());
        builder.append(", fillsGroup=[");
        FillsGroupList entries = fillsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", outrightTradeEventsGroup=[");
        OutrightTradeEventsGroupList entries1 = outrightTradeEventsGroup();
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
