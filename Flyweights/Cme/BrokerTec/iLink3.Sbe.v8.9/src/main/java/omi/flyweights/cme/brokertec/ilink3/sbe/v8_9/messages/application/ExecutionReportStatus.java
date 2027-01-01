package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.messages.application;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ExecutionMode;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.LastRptRequested;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.LiquidityFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ManagedOrder;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ManualOrderIndicator;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.OrdStatus;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.OrdTypeOptional;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.PossRetransFlag;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.ShortSaleType;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.Side;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.TimeInForce;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Message;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.TextView;

/**
 * Represents the ExecutionReportStatus message from the iLink3 protocol.
 *
 * <p>
 * Execution Report - Status message is sent in response to Order Status Request or Order Mass Status Request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportStatus extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Status";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 513;

    /**
     * Where {@link #seqNum()} starts, from the message's start.
     */
    public static final int SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #uuid()} starts, from the message's start.
     */
    public static final int UUID_OFFSET = 4;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 12;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 268;

    /**
     * Where {@link #senderId()} starts, from the message's start.
     */
    public static final int SENDER_ID_OFFSET = 308;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 328;

    /**
     * Where {@link #partyDetailsListReqId()} starts, from the message's start.
     */
    public static final int PARTY_DETAILS_LIST_REQ_ID_OFFSET = 348;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 356;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 364;

    /**
     * The decimal places of {@link #priceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 372;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 9;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 380;

    /**
     * Where {@link #sendingTimeEpoch()} starts, from the message's start.
     */
    public static final int SENDING_TIME_EPOCH_OFFSET = 388;

    /**
     * Where {@link #orderRequestId()} starts, from the message's start.
     */
    public static final int ORDER_REQUEST_ID_OFFSET = 396;

    /**
     * Where {@link #ordStatusReqIdOptional()} starts, from the message's start.
     */
    public static final int ORD_STATUS_REQ_ID_OPTIONAL_OFFSET = 404;

    /**
     * Where {@link #massStatusReqIdOptional()} starts, from the message's start.
     */
    public static final int MASS_STATUS_REQ_ID_OPTIONAL_OFFSET = 412;

    /**
     * Where {@link #crossIdOptional()} starts, from the message's start.
     */
    public static final int CROSS_ID_OPTIONAL_OFFSET = 420;

    /**
     * Where {@link #hostCrossId()} starts, from the message's start.
     */
    public static final int HOST_CROSS_ID_OFFSET = 428;

    /**
     * Where {@link #location()} starts, from the message's start.
     */
    public static final int LOCATION_OFFSET = 436;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 441;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 445;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 449;

    /**
     * Where {@link #leaves()} starts, from the message's start.
     */
    public static final int LEAVES_OFFSET = 453;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 457;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 461;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 465;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 467;

    /**
     * Where {@link #ordTypeOptional()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OPTIONAL_OFFSET = 468;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 469;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 470;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 471;

    /**
     * Where {@link #possRetransFlag()} starts, from the message's start.
     */
    public static final int POSS_RETRANS_FLAG_OFFSET = 472;

    /**
     * Where {@link #lastRptRequested()} starts, from the message's start.
     */
    public static final int LAST_RPT_REQUESTED_OFFSET = 473;

    /**
     * Where {@link #crossTypeOptional()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OPTIONAL_OFFSET = 474;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 475;

    /**
     * Where {@link #executionMode()} starts, from the message's start.
     */
    public static final int EXECUTION_MODE_OFFSET = 476;

    /**
     * Where {@link #liquidityFlag()} starts, from the message's start.
     */
    public static final int LIQUIDITY_FLAG_OFFSET = 477;

    /**
     * Where {@link #managedOrder()} starts, from the message's start.
     */
    public static final int MANAGED_ORDER_OFFSET = 478;

    /**
     * Where {@link #shortSaleType()} starts, from the message's start.
     */
    public static final int SHORT_SALE_TYPE_OFFSET = 479;

    /**
     * Where {@link #discretionPrice()} starts, from the message's start.
     */
    public static final int DISCRETION_PRICE_OFFSET = 480;

    /**
     * The decimal places of {@link #discretionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DISCRETION_PRICE_DECIMALS = 9;

    /**
     * Where {@link #reservationPrice()} starts, from the message's start.
     */
    public static final int RESERVATION_PRICE_OFFSET = 488;

    /**
     * The decimal places of {@link #reservationPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int RESERVATION_PRICE_DECIMALS = 9;

    /**
     * Where {@link #priorityIndicator()} starts, from the message's start.
     */
    public static final int PRIORITY_INDICATOR_OFFSET = 496;

    /**
     * Where {@link #origOrderUser()} starts, from the message's start.
     */
    public static final int ORIG_ORDER_USER_OFFSET = 497;

    /**
     * Where {@link #cancelText()} starts, from the message's start.
     */
    public static final int CANCEL_TEXT_OFFSET = 505;

    private final TextView textView = new TextView(256, (byte) '\u0000', false, true);

    private final TextView execIdView = new TextView(40, (byte) '\u0000', false, true);

    private final TextView senderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView locationView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView origOrderUserView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView cancelTextView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportStatus() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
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
     * Reject reason details. Will be used only for descriptive rejects
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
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
     * Unique identifier for order as assigned by the exchange. Uniqueness is guaranteed within a single trading day across all instruments.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Price per share or contract. Conditionally required if the order type requires a price (not market orders).
     *
     * @return the raw integer, the value times ten to the power of PRICE_OPTIONAL_DECIMALS
     */
    public long priceOptional() {
        return Codec.getLongLE(buffer, offset + PRICE_OPTIONAL_OFFSET);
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
     * Used to uniquely identify a specific Order Status Request message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long ordStatusReqIdOptional() {
        return Codec.getLongLE(buffer, offset + ORD_STATUS_REQ_ID_OPTIONAL_OFFSET);
    }

    /**
     * Unique ID of Order Mass Status Request as assigned by the client system
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long massStatusReqIdOptional() {
        return Codec.getLongLE(buffer, offset + MASS_STATUS_REQ_ID_OPTIONAL_OFFSET);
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
     * Total quantity filled
     *
     * @return the value
     */
    public long cumQty() {
        return Codec.getIntLE(buffer, offset + CUM_QTY_OFFSET) & 0xFFFFFFFFL;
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
     * Minimum quantity of an order to be executed
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntLE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The quantity to be displayed . Required for iceberg orders. On orders specifies the qty to be displayed, on execution reports the currently displayed quantity
     *
     * @return the value
     */
    public long displayQty() {
        return Codec.getIntLE(buffer, offset + DISPLAY_QTY_OFFSET) & 0xFFFFFFFFL;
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
     * Identifies status of order
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * Identifies status of order
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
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
     * Indicates whether this message is the last report message in response to an Order Mass Status Request. Required if responding to a Order Mass Status Request.
     *
     * @return the value, or null when the protocol declares none for {@link #lastRptRequestedRaw()}
     */
    public LastRptRequested lastRptRequested() {
        return LastRptRequested.get(lastRptRequestedRaw());
    }

    /**
     * Indicates whether this message is the last report message in response to an Order Mass Status Request. Required if responding to a Order Mass Status Request.
     *
     * @return the value as it was sent
     */
    public short lastRptRequestedRaw() {
        return (short) (buffer.getByte(offset + LAST_RPT_REQUESTED_OFFSET) & 0xFF);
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
     * The presence of DiscretionPrice on an order indicates that the trader wishes to display one price but will accept trades at another price
     *
     * @return the raw integer, the value times ten to the power of DISCRETION_PRICE_DECIMALS
     */
    public long discretionPrice() {
        return Codec.getLongLE(buffer, offset + DISCRETION_PRICE_OFFSET);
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
     * Represents the original sender comp for whom orders or quotes are to be cancelled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origOrderUser() {
        return origOrderUserView.wrap(buffer, offset + ORIG_ORDER_USER_OFFSET);
    }

    /**
     * Represents the original sender comp for whom orders or quotes are to be cancelled
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long origOrderUserRaw() {
        return Codec.getLongBE(buffer, offset + ORIG_ORDER_USER_OFFSET);
    }

    /**
     * Represents the sender comp which initiated the cancellation of orders or quotes for the original sender comp
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cancelText() {
        return cancelTextView.wrap(buffer, offset + CANCEL_TEXT_OFFSET);
    }

    /**
     * Represents the sender comp which initiated the cancellation of orders or quotes for the original sender comp
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cancelTextRaw() {
        return Codec.getLongBE(buffer, offset + CANCEL_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seqNum=").append(seqNum());
        builder.append(", uuid=").append(Long.toUnsignedString(uuid()));
        builder.append(", text=").append(text());
        builder.append(", execId=").append(execId());
        builder.append(", senderId=").append(senderId());
        builder.append(", clordid=").append(clordid());
        builder.append(", partyDetailsListReqId=").append(Long.toUnsignedString(partyDetailsListReqId()));
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", stopPx=").append(stopPx());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", sendingTimeEpoch=").append(sendingTimeEpoch());
        builder.append(", orderRequestId=").append(Long.toUnsignedString(orderRequestId()));
        builder.append(", ordStatusReqIdOptional=").append(Long.toUnsignedString(ordStatusReqIdOptional()));
        builder.append(", massStatusReqIdOptional=").append(Long.toUnsignedString(massStatusReqIdOptional()));
        builder.append(", crossIdOptional=").append(Long.toUnsignedString(crossIdOptional()));
        builder.append(", hostCrossId=").append(Long.toUnsignedString(hostCrossId()));
        builder.append(", location=").append(location());
        builder.append(", securityId=").append(securityId());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", leaves=").append(leaves());
        builder.append(", minQty=").append(minQty());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", expireDate=").append(expireDate());
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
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
        LastRptRequested lastRptRequested = lastRptRequested();
        if (lastRptRequested == null) {
            builder.append(", lastRptRequested=").append(lastRptRequestedRaw());
        }
        else {
            builder.append(", lastRptRequested=").append(lastRptRequested.name());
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
        builder.append(", discretionPrice=").append(discretionPrice());
        builder.append(", reservationPrice=").append(reservationPrice());
        builder.append(", priorityIndicator=").append(priorityIndicator());
        builder.append(", origOrderUser=").append(origOrderUser());
        builder.append(", cancelText=").append(cancelText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
