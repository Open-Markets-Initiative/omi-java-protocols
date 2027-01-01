package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.AggressorIndicator;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.CrossPrioritization;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.CrossType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.CrossedIndicator;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.ExecType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.MultiLegReportingType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.OrdStatus;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.OrderCategory;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.SecurityTradingStatus;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.Side;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.TradingSessionId;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.TradingSessionSubId;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.TextView;

/**
 * Represents the ExecutionReportTradeMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * ExecutionReport_TradeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Trade Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 176;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 8;

    /**
     * Where {@link #eventIndicator()} starts, from the message's start.
     */
    public static final int EVENT_INDICATOR_OFFSET = 16;

    /**
     * Where {@link #marketSegmentIdOptional()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OPTIONAL_OFFSET = 17;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 18;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 19;

    /**
     * Where {@link #clOrdIdOptional()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 28;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 36;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 44;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 48;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 56;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 4;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 64;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 72;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 80;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 88;

    /**
     * Where {@link #aggressorIndicator()} starts, from the message's start.
     */
    public static final int AGGRESSOR_INDICATOR_OFFSET = 96;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 97;

    /**
     * Where {@link #orderCategory()} starts, from the message's start.
     */
    public static final int ORDER_CATEGORY_OFFSET = 98;

    /**
     * Where {@link #multiLegReportingType()} starts, from the message's start.
     */
    public static final int MULTI_LEG_REPORTING_TYPE_OFFSET = 99;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 100;

    /**
     * Where {@link #contraBroker()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_OFFSET = 104;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 108;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 116;

    /**
     * Where {@link #totNoRelatedSym()} starts, from the message's start.
     */
    public static final int TOT_NO_RELATED_SYM_OFFSET = 118;

    /**
     * Where {@link #secondaryExecId()} starts, from the message's start.
     */
    public static final int SECONDARY_EXEC_ID_OFFSET = 120;

    /**
     * Where {@link #execRefId()} starts, from the message's start.
     */
    public static final int EXEC_REF_ID_OFFSET = 128;

    /**
     * Where {@link #crossIdOptional()} starts, from the message's start.
     */
    public static final int CROSS_ID_OPTIONAL_OFFSET = 136;

    /**
     * Where {@link #crossedIndicator()} starts, from the message's start.
     */
    public static final int CROSSED_INDICATOR_OFFSET = 144;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 146;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 154;

    /**
     * Where {@link #tradingSessionSubId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_SUB_ID_OFFSET = 155;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 156;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 157;

    /**
     * Where {@link #crossPrioritization()} starts, from the message's start.
     */
    public static final int CROSS_PRIORITIZATION_OFFSET = 158;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 160;

    /**
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 164;

    /**
     * Where {@link #noRelatedTrades()} starts, from the message's start.
     */
    public static final int NO_RELATED_TRADES_OFFSET = 168;

    /**
     * Where {@link #tradingSubAccount()} starts, from the message's start.
     */
    public static final int TRADING_SUB_ACCOUNT_OFFSET = 170;

    /**
     * Where {@link #deskIdDeskIdLength()} starts, from the message's start.
     */
    public static final int DESK_ID_DESK_ID_LENGTH_OFFSET = 174;

    /**
     * Where {@link #deskIdData()} starts, from the message's start.
     */
    public static final int DESK_ID_DATA_OFFSET = 175;

    private final TextView deskIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView memoDataView = new TextView(0, (byte) ' ', false, false);

    private int deskIdDataStart;

    private int deskIdDataEnd;

    private int memoDataStart;

    private int memoDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportTradeMessage() {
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

        at = DESK_ID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = deskIdDeskIdLength();
        if (count < 0) {
            throw new DecodeException("Execution Report Trade Message states a Desk Id Data of " + count + " bytes");
        }
        deskIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        deskIdDataEnd = (int) at;

        at = deskIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = memoMemoLength();
        if (count < 0) {
            throw new DecodeException("Execution Report Trade Message states a Memo Data of " + count + " bytes");
        }
        memoDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        memoDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * sessionID
     *
     * @return the value
     */
    public long sessionId() {
        return Codec.getIntLE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * EventIndicator bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte eventIndicator() {
        return buffer.getByte(offset + EVENT_INDICATOR_OFFSET);
    }

    /**
     * PossResend
     *
     * @return bit 0 of {@link #eventIndicator()}
     */
    public boolean eventIndicatorPossResend() {
        return (eventIndicator() & 1L) != 0L;
    }

    /**
     * LowPriority
     *
     * @return bit 1 of {@link #eventIndicator()}
     */
    public boolean eventIndicatorLowPriority() {
        return ((eventIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 2 through 7 of {@link #eventIndicator()}
     */
    public int eventIndicatorReserved3To() {
        return (int) ((eventIndicator() >>> 2) & 0x3FL);
    }

    /**
     * marketSegmentID
     *
     * @return the value
     */
    public short marketSegmentIdOptional() {
        return (short) (buffer.getByte(offset + MARKET_SEGMENT_ID_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * ordStatus
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * ordStatus
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * clOrdID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdIdOptional() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OPTIONAL_OFFSET);
    }

    /**
     * secondaryOrderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryOrderId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_ORDER_ID_OFFSET);
    }

    /**
     * securityID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * account
     *
     * @return the value
     */
    public long account() {
        return Codec.getIntLE(buffer, offset + ACCOUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * lastQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastQty() {
        return Codec.getLongLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * lastPx
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * execID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * leavesQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long leavesQty() {
        return Codec.getLongLE(buffer, offset + LEAVES_QTY_OFFSET);
    }

    /**
     * cumQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long cumQty() {
        return Codec.getLongLE(buffer, offset + CUM_QTY_OFFSET);
    }

    /**
     * aggressorIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorIndicatorRaw()}
     */
    public AggressorIndicator aggressorIndicator() {
        return AggressorIndicator.get(aggressorIndicatorRaw());
    }

    /**
     * aggressorIndicator
     *
     * @return the value as it was sent
     */
    public short aggressorIndicatorRaw() {
        return (short) (buffer.getByte(offset + AGGRESSOR_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * execType
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * execType
     *
     * @return the value as it was sent
     */
    public char execTypeRaw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * orderCategory
     *
     * @return the value, or null when the protocol declares none for {@link #orderCategoryRaw()}
     */
    public OrderCategory orderCategory() {
        return OrderCategory.get(orderCategoryRaw());
    }

    /**
     * orderCategory
     *
     * @return the value as it was sent
     */
    public char orderCategoryRaw() {
        return (char) (buffer.getByte(offset + ORDER_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * multiLegReportingType
     *
     * @return the value, or null when the protocol declares none for {@link #multiLegReportingTypeRaw()}
     */
    public MultiLegReportingType multiLegReportingType() {
        return MultiLegReportingType.get(multiLegReportingTypeRaw());
    }

    /**
     * multiLegReportingType
     *
     * @return the value as it was sent
     */
    public char multiLegReportingTypeRaw() {
        return (char) (buffer.getByte(offset + MULTI_LEG_REPORTING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * tradeID
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * contraBroker
     *
     * @return the value
     */
    public long contraBroker() {
        return Codec.getIntLE(buffer, offset + CONTRA_BROKER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * orderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * tradeDate
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * totNoRelatedSym
     *
     * @return the value
     */
    public short totNoRelatedSym() {
        return (short) (buffer.getByte(offset + TOT_NO_RELATED_SYM_OFFSET) & 0xFF);
    }

    /**
     * secondaryExecID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long secondaryExecId() {
        return Codec.getLongLE(buffer, offset + SECONDARY_EXEC_ID_OFFSET);
    }

    /**
     * execRefID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execRefId() {
        return Codec.getLongLE(buffer, offset + EXEC_REF_ID_OFFSET);
    }

    /**
     * crossID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long crossIdOptional() {
        return Codec.getLongLE(buffer, offset + CROSS_ID_OPTIONAL_OFFSET);
    }

    /**
     * crossedIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #crossedIndicatorRaw()}
     */
    public CrossedIndicator crossedIndicator() {
        return CrossedIndicator.get(crossedIndicatorRaw());
    }

    /**
     * crossedIndicator
     *
     * @return the value as it was sent
     */
    public int crossedIndicatorRaw() {
        return Codec.getShortLE(buffer, offset + CROSSED_INDICATOR_OFFSET) & 0xFFFF;
    }

    /**
     * orderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * tradingSessionID
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * tradingSessionID
     *
     * @return the value as it was sent
     */
    public short tradingSessionIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * tradingSessionSubID
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionSubIdRaw()}
     */
    public TradingSessionSubId tradingSessionSubId() {
        return TradingSessionSubId.get(tradingSessionSubIdRaw());
    }

    /**
     * tradingSessionSubID
     *
     * @return the value as it was sent
     */
    public short tradingSessionSubIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_SUB_ID_OFFSET) & 0xFF);
    }

    /**
     * securityTradingStatus
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * securityTradingStatus
     *
     * @return the value as it was sent
     */
    public short securityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * crossType
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * crossType
     *
     * @return the value as it was sent
     */
    public short crossTypeRaw() {
        return (short) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * crossPrioritization
     *
     * @return the value, or null when the protocol declares none for {@link #crossPrioritizationRaw()}
     */
    public CrossPrioritization crossPrioritization() {
        return CrossPrioritization.get(crossPrioritizationRaw());
    }

    /**
     * crossPrioritization
     *
     * @return the value as it was sent
     */
    public short crossPrioritizationRaw() {
        return (short) (buffer.getByte(offset + CROSS_PRIORITIZATION_OFFSET) & 0xFF);
    }

    /**
     * strategyID
     *
     * @return the value
     */
    public int strategyId() {
        return Codec.getIntLE(buffer, offset + STRATEGY_ID_OFFSET);
    }

    /**
     * eventID
     *
     * @return the value
     */
    public long eventId() {
        return Codec.getIntLE(buffer, offset + EVENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * noRelatedTrades
     *
     * @return the value
     */
    public int noRelatedTrades() {
        return Codec.getShortLE(buffer, offset + NO_RELATED_TRADES_OFFSET) & 0xFFFF;
    }

    /**
     * tradingSubAccount
     *
     * @return the value
     */
    public long tradingSubAccount() {
        return Codec.getIntLE(buffer, offset + TRADING_SUB_ACCOUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Length of trading desk identification.
     *
     * @return the value
     */
    public short deskIdDeskIdLength() {
        return (short) (buffer.getByte(offset + DESK_ID_DESK_ID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Trading desk identification in ASCII format.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView deskIdData() {
        return deskIdDataView.wrap(buffer, offset + DESK_ID_DATA_OFFSET, deskIdDataEnd - deskIdDataStart);
    }

    /**
     * Length of free format text field defined by client.
     *
     * @return the value
     */
    public short memoMemoLength() {
        return (short) (buffer.getByte(offset + offsetOfMemoMemoLength()) & 0xFF);
    }

    private int offsetOfMemoMemoLength() {
        return deskIdDataEnd;
    }

    /**
     * Free ASCII format text field defined by client.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView memoData() {
        return memoDataView.wrap(buffer, offset + offsetOfMemoData(), memoDataEnd - memoDataStart);
    }

    private int offsetOfMemoData() {
        return deskIdDataEnd + 1;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", eventIndicator=").append(eventIndicator());
        builder.append(", marketSegmentIdOptional=").append(marketSegmentIdOptional());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        builder.append(", clOrdIdOptional=").append(Long.toUnsignedString(clOrdIdOptional()));
        builder.append(", secondaryOrderId=").append(Long.toUnsignedString(secondaryOrderId()));
        builder.append(", securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", account=").append(account());
        builder.append(", lastQty=").append(Long.toUnsignedString(lastQty()));
        builder.append(", lastPx=").append(lastPx());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", transactTime=").append(transactTime());
        builder.append(", leavesQty=").append(Long.toUnsignedString(leavesQty()));
        builder.append(", cumQty=").append(Long.toUnsignedString(cumQty()));
        AggressorIndicator aggressorIndicator = aggressorIndicator();
        if (aggressorIndicator == null) {
            builder.append(", aggressorIndicator=").append(aggressorIndicatorRaw());
        }
        else {
            builder.append(", aggressorIndicator=").append(aggressorIndicator.name());
        }
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        OrderCategory orderCategory = orderCategory();
        if (orderCategory == null) {
            builder.append(", orderCategory=").append(orderCategoryRaw());
        }
        else {
            builder.append(", orderCategory=").append(orderCategory.name());
        }
        MultiLegReportingType multiLegReportingType = multiLegReportingType();
        if (multiLegReportingType == null) {
            builder.append(", multiLegReportingType=").append(multiLegReportingTypeRaw());
        }
        else {
            builder.append(", multiLegReportingType=").append(multiLegReportingType.name());
        }
        builder.append(", tradeId=").append(tradeId());
        builder.append(", contraBroker=").append(contraBroker());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", totNoRelatedSym=").append(totNoRelatedSym());
        builder.append(", secondaryExecId=").append(Long.toUnsignedString(secondaryExecId()));
        builder.append(", execRefId=").append(Long.toUnsignedString(execRefId()));
        builder.append(", crossIdOptional=").append(Long.toUnsignedString(crossIdOptional()));
        CrossedIndicator crossedIndicator = crossedIndicator();
        if (crossedIndicator == null) {
            builder.append(", crossedIndicator=").append(crossedIndicatorRaw());
        }
        else {
            builder.append(", crossedIndicator=").append(crossedIndicator.name());
        }
        builder.append(", orderQty=").append(Long.toUnsignedString(orderQty()));
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append(", tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append(", tradingSessionId=").append(tradingSessionId.name());
        }
        TradingSessionSubId tradingSessionSubId = tradingSessionSubId();
        if (tradingSessionSubId == null) {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubIdRaw());
        }
        else {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubId.name());
        }
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        CrossPrioritization crossPrioritization = crossPrioritization();
        if (crossPrioritization == null) {
            builder.append(", crossPrioritization=").append(crossPrioritizationRaw());
        }
        else {
            builder.append(", crossPrioritization=").append(crossPrioritization.name());
        }
        builder.append(", strategyId=").append(strategyId());
        builder.append(", eventId=").append(eventId());
        builder.append(", noRelatedTrades=").append(noRelatedTrades());
        builder.append(", tradingSubAccount=").append(tradingSubAccount());
        builder.append(", deskIdDeskIdLength=").append(deskIdDeskIdLength());
        builder.append(", deskIdData=").append(deskIdData());
        builder.append(", memoMemoLength=").append(memoMemoLength());
        builder.append(", memoData=").append(memoData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
