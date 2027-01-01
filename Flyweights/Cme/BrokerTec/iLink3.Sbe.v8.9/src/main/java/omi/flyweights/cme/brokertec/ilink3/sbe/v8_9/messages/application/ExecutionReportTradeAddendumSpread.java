package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ExecType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ExecutionMode;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.LiquidityFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ManagedOrder;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.OrdStatusTrdCxl;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.OrdTypeOptional;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.PossRetransFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ShortSaleType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.Side;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.FillsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.FillsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.SpreadTradeEventsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.SpreadTradeEventsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.TradeAddendumLegsGroupEntry;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups.TradeAddendumLegsGroupList;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.DecodeException;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.TextView;

/**
 * Represents the ExecutionReportTradeAddendumSpread message from the iLink3 protocol.
 *
 * <p>
 * The Execution Report - Trade Addendum Spread message notifies client system of trade cancellation or correction for spreads.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportTradeAddendumSpread extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Trade Addendum Spread";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 236;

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
     * Where {@link #mdTradeEntryId()} starts, from the message's start.
     */
    public static final int MD_TRADE_ENTRY_ID_OFFSET = 157;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 161;

    /**
     * Where {@link #sideTradeId()} starts, from the message's start.
     */
    public static final int SIDE_TRADE_ID_OFFSET = 165;

    /**
     * Where {@link #origSideTradeId()} starts, from the message's start.
     */
    public static final int ORIG_SIDE_TRADE_ID_OFFSET = 169;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 173;

    /**
     * Where {@link #ordStatusTrdCxl()} starts, from the message's start.
     */
    public static final int ORD_STATUS_TRD_CXL_OFFSET = 175;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 176;

    /**
     * Where {@link #ordTypeOptional()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OPTIONAL_OFFSET = 177;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 178;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 179;

    /**
     * Where {@link #possRetransFlag()} starts, from the message's start.
     */
    public static final int POSS_RETRANS_FLAG_OFFSET = 180;

    /**
     * Where {@link #totalNumSecurities()} starts, from the message's start.
     */
    public static final int TOTAL_NUM_SECURITIES_OFFSET = 181;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 182;

    /**
     * Where {@link #executionMode()} starts, from the message's start.
     */
    public static final int EXECUTION_MODE_OFFSET = 183;

    /**
     * Where {@link #liquidityFlag()} starts, from the message's start.
     */
    public static final int LIQUIDITY_FLAG_OFFSET = 184;

    /**
     * Where {@link #managedOrder()} starts, from the message's start.
     */
    public static final int MANAGED_ORDER_OFFSET = 185;

    /**
     * Where {@link #shortSaleType()} starts, from the message's start.
     */
    public static final int SHORT_SALE_TYPE_OFFSET = 186;

    /**
     * Where {@link #execRefId()} starts, from the message's start.
     */
    public static final int EXEC_REF_ID_OFFSET = 187;

    /**
     * Where {@link #fillsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int FILLS_GROUPS_BLOCK_LENGTH_OFFSET = 227;

    /**
     * Where {@link #fillsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int FILLS_GROUPS_NUM_IN_GROUP_OFFSET = 229;

    /**
     * Where {@link #fillsGroup()} starts, from the message's start.
     */
    public static final int FILLS_GROUP_OFFSET = 230;

    private final TextView execIdView = new TextView(40, (byte) '\u0000', false, true);

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView execRefIdView = new TextView(40, (byte) '\u0000', false, true);

    private final FillsGroupList fillsGroupList = new FillsGroupList();

    private final TradeAddendumLegsGroupList tradeAddendumLegsGroupList = new TradeAddendumLegsGroupList();

    private final SpreadTradeEventsGroupList spreadTradeEventsGroupList = new SpreadTradeEventsGroupList();

    private int fillsGroupStart;

    private int fillsGroupCount;

    private int fillsGroupStride;

    private int fillsGroupEnd;

    private int tradeAddendumLegsGroupStart;

    private int tradeAddendumLegsGroupCount;

    private int tradeAddendumLegsGroupStride;

    private int tradeAddendumLegsGroupEnd;

    private int spreadTradeEventsGroupStart;

    private int spreadTradeEventsGroupCount;

    private int spreadTradeEventsGroupStride;

    private int spreadTradeEventsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportTradeAddendumSpread() {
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
            throw new DecodeException("Execution Report Trade Addendum Spread states its Fills Group entries are " + stride + " bytes, fewer than the " + FillsGroupEntry.BYTE_LENGTH + " this library reads");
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
        count = tradeAddendumLegsGroupsNumInGroup();
        stride = tradeAddendumLegsGroupsBlockLength();
        if (stride < TradeAddendumLegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Execution Report Trade Addendum Spread states its Trade Addendum Legs Group entries are " + stride + " bytes, fewer than the " + TradeAddendumLegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        tradeAddendumLegsGroupStart = (int) at;
        tradeAddendumLegsGroupCount = (int) count;
        tradeAddendumLegsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        tradeAddendumLegsGroupEnd = (int) at;

        at = tradeAddendumLegsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = spreadTradeEventsGroupsNumInGroup();
        stride = spreadTradeEventsGroupsBlockLength();
        if (stride < SpreadTradeEventsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Execution Report Trade Addendum Spread states its Spread Trade Events Group entries are " + stride + " bytes, fewer than the " + SpreadTradeEventsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        spreadTradeEventsGroupStart = (int) at;
        spreadTradeEventsGroupCount = (int) count;
        spreadTradeEventsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        spreadTradeEventsGroupEnd = (int) at;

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
     * Market Data Trade Entry ID. This identifier is assigned to all trades that take place for an instrument at a particular price level
     *
     * @return the value
     */
    public long mdTradeEntryId() {
        return Codec.getIntLE(buffer, offset + MD_TRADE_ENTRY_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Indicates total number of leg fills for the spread; Will represent total number of ExecutionReportTradeSpreadLeg messages sent for the spread and will be set to 0 when spread leg fills are consolidated with spread fill
     *
     * @return the value
     */
    public short totalNumSecurities() {
        return (short) (buffer.getByte(offset + TOTAL_NUM_SECURITIES_OFFSET) & 0xFF);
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
    public int tradeAddendumLegsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfTradeAddendumLegsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfTradeAddendumLegsGroupsBlockLength() {
        return fillsGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short tradeAddendumLegsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfTradeAddendumLegsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfTradeAddendumLegsGroupsNumInGroup() {
        return fillsGroupEnd + 2;
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int spreadTradeEventsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfSpreadTradeEventsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfSpreadTradeEventsGroupsBlockLength() {
        return tradeAddendumLegsGroupEnd;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short spreadTradeEventsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfSpreadTradeEventsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfSpreadTradeEventsGroupsNumInGroup() {
        return tradeAddendumLegsGroupEnd + 2;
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
     * Number of legs (repeating groups).
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #tradeAddendumLegsGroupsNumInGroup()} counts
     */
    public TradeAddendumLegsGroupList tradeAddendumLegsGroup() {
        return tradeAddendumLegsGroupList.wrap(buffer, offset + tradeAddendumLegsGroupStart, tradeAddendumLegsGroupCount, tradeAddendumLegsGroupStride);
    }

    /**
     * Number of fills which comprise fill quantity
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #spreadTradeEventsGroupsNumInGroup()} counts
     */
    public SpreadTradeEventsGroupList spreadTradeEventsGroup() {
        return spreadTradeEventsGroupList.wrap(buffer, offset + spreadTradeEventsGroupStart, spreadTradeEventsGroupCount, spreadTradeEventsGroupStride);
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
        builder.append(", mdTradeEntryId=").append(mdTradeEntryId());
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
        builder.append(", totalNumSecurities=").append(totalNumSecurities());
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
        builder.append(", execRefId=").append(execRefId());
        builder.append(", fillsGroupsBlockLength=").append(fillsGroupsBlockLength());
        builder.append(", fillsGroupsNumInGroup=").append(fillsGroupsNumInGroup());
        builder.append(", tradeAddendumLegsGroupsBlockLength=").append(tradeAddendumLegsGroupsBlockLength());
        builder.append(", tradeAddendumLegsGroupsNumInGroup=").append(tradeAddendumLegsGroupsNumInGroup());
        builder.append(", spreadTradeEventsGroupsBlockLength=").append(spreadTradeEventsGroupsBlockLength());
        builder.append(", spreadTradeEventsGroupsNumInGroup=").append(spreadTradeEventsGroupsNumInGroup());
        builder.append(", fillsGroup=[");
        FillsGroupList entries = fillsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", tradeAddendumLegsGroup=[");
        TradeAddendumLegsGroupList entries1 = tradeAddendumLegsGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", spreadTradeEventsGroup=[");
        SpreadTradeEventsGroupList entries2 = spreadTradeEventsGroup();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
