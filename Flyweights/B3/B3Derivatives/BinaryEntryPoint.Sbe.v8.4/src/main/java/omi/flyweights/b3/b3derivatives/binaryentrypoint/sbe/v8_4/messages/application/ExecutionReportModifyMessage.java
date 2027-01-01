package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.ExecRestatementReason;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.MmProtectionResetOptional;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.MultiLegReportingType;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.OrdStatus;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.Ordtype;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.Side;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.TimeInForce;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.WorkingIndicator;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.TextView;

/**
 * Represents the ExecutionReportModifyMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * ExecutionReport_ModifyMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportModifyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Modify Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 192;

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
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 20;

    /**
     * Where {@link #secondaryOrderId()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OFFSET = 28;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 36;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 44;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 52;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 56;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 64;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 72;

    /**
     * Where {@link #marketSegmentReceivedTime()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_RECEIVED_TIME_OFFSET = 80;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 88;

    /**
     * Where {@link #origclordid()} starts, from the message's start.
     */
    public static final int ORIGCLORDID_OFFSET = 96;

    /**
     * Where {@link #protectionPrice()} starts, from the message's start.
     */
    public static final int PROTECTION_PRICE_OFFSET = 104;

    /**
     * The decimal places of {@link #protectionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PROTECTION_PRICE_DECIMALS = 4;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 112;

    /**
     * Where {@link #workingIndicator()} starts, from the message's start.
     */
    public static final int WORKING_INDICATOR_OFFSET = 114;

    /**
     * Where {@link #multiLegReportingType()} starts, from the message's start.
     */
    public static final int MULTI_LEG_REPORTING_TYPE_OFFSET = 115;

    /**
     * Where {@link #ordtype()} starts, from the message's start.
     */
    public static final int ORDTYPE_OFFSET = 116;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 117;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 118;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 120;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 128;

    /**
     * The decimal places of {@link #priceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_OPTIONAL_DECIMALS = 4;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 136;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 144;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 152;

    /**
     * Where {@link #receivedTime()} starts, from the message's start.
     */
    public static final int RECEIVED_TIME_OFFSET = 160;

    /**
     * Where {@link #ordtagid()} starts, from the message's start.
     */
    public static final int ORDTAGID_OFFSET = 171;

    /**
     * Where {@link #prefix()} starts, from the message's start.
     */
    public static final int PREFIX_OFFSET = 172;

    /**
     * Where {@link #document()} starts, from the message's start.
     */
    public static final int DOCUMENT_OFFSET = 176;

    /**
     * Where {@link #mmProtectionResetOptional()} starts, from the message's start.
     */
    public static final int MM_PROTECTION_RESET_OPTIONAL_OFFSET = 180;

    /**
     * Where {@link #execRestatementReason()} starts, from the message's start.
     */
    public static final int EXEC_RESTATEMENT_REASON_OFFSET = 181;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 182;

    /**
     * Where {@link #tradingSubAccount()} starts, from the message's start.
     */
    public static final int TRADING_SUB_ACCOUNT_OFFSET = 186;

    /**
     * Where {@link #deskIdDeskIdLength()} starts, from the message's start.
     */
    public static final int DESK_ID_DESK_ID_LENGTH_OFFSET = 190;

    /**
     * Where {@link #deskIdData()} starts, from the message's start.
     */
    public static final int DESK_ID_DATA_OFFSET = 191;

    private final TextView deskIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView memoDataView = new TextView(0, (byte) ' ', false, false);

    private int deskIdDataStart;

    private int deskIdDataEnd;

    private int memoDataStart;

    private int memoDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportModifyMessage() {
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
            throw new DecodeException("Execution Report Modify Message states a Desk Id Data of " + count + " bytes");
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
            throw new DecodeException("Execution Report Modify Message states a Memo Data of " + count + " bytes");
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
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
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
     * leavesQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long leavesQty() {
        return Codec.getLongLE(buffer, offset + LEAVES_QTY_OFFSET);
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
     * cumQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long cumQty() {
        return Codec.getLongLE(buffer, offset + CUM_QTY_OFFSET);
    }

    /**
     * marketSegmentReceivedTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long marketSegmentReceivedTime() {
        return Codec.getLongLE(buffer, offset + MARKET_SEGMENT_RECEIVED_TIME_OFFSET);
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
     * origClOrdID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origclordid() {
        return Codec.getLongLE(buffer, offset + ORIGCLORDID_OFFSET);
    }

    /**
     * protectionPrice
     *
     * @return the raw integer, the value times ten to the power of PROTECTION_PRICE_DECIMALS
     */
    public long protectionPrice() {
        return Codec.getLongLE(buffer, offset + PROTECTION_PRICE_OFFSET);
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
     * workingIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #workingIndicatorRaw()}
     */
    public WorkingIndicator workingIndicator() {
        return WorkingIndicator.get(workingIndicatorRaw());
    }

    /**
     * workingIndicator
     *
     * @return the value as it was sent
     */
    public short workingIndicatorRaw() {
        return (short) (buffer.getByte(offset + WORKING_INDICATOR_OFFSET) & 0xFF);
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
     * ordType
     *
     * @return the value, or null when the protocol declares none for {@link #ordtypeRaw()}
     */
    public Ordtype ordtype() {
        return Ordtype.get(ordtypeRaw());
    }

    /**
     * ordType
     *
     * @return the value as it was sent
     */
    public char ordtypeRaw() {
        return (char) (buffer.getByte(offset + ORDTYPE_OFFSET) & 0xFF);
    }

    /**
     * timeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * timeInForce
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * expireDate
     *
     * @return the value
     */
    public int expireDate() {
        return Codec.getShortLE(buffer, offset + EXPIRE_DATE_OFFSET) & 0xFFFF;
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
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_OPTIONAL_DECIMALS
     */
    public long priceOptional() {
        return Codec.getLongLE(buffer, offset + PRICE_OPTIONAL_OFFSET);
    }

    /**
     * stopPx
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     */
    public long stopPx() {
        return Codec.getLongLE(buffer, offset + STOP_PX_OFFSET);
    }

    /**
     * minQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minQty() {
        return Codec.getLongLE(buffer, offset + MIN_QTY_OFFSET);
    }

    /**
     * maxFloor
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long maxFloor() {
        return Codec.getLongLE(buffer, offset + MAX_FLOOR_OFFSET);
    }

    /**
     * receivedTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long receivedTime() {
        return Codec.getLongLE(buffer, offset + RECEIVED_TIME_OFFSET);
    }

    /**
     * ordTagID
     *
     * @return the value
     */
    public short ordtagid() {
        return (short) (buffer.getByte(offset + ORDTAGID_OFFSET) & 0xFF);
    }

    /**
     * prefix
     *
     * @return the value
     */
    public int prefix() {
        return Codec.getShortLE(buffer, offset + PREFIX_OFFSET) & 0xFFFF;
    }

    /**
     * document
     *
     * @return the value
     */
    public long document() {
        return Codec.getIntLE(buffer, offset + DOCUMENT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * mmProtectionReset
     *
     * @return the value, or null when the protocol declares none for {@link #mmProtectionResetOptionalRaw()}
     */
    public MmProtectionResetOptional mmProtectionResetOptional() {
        return MmProtectionResetOptional.get(mmProtectionResetOptionalRaw());
    }

    /**
     * mmProtectionReset
     *
     * @return the value as it was sent
     */
    public short mmProtectionResetOptionalRaw() {
        return (short) (buffer.getByte(offset + MM_PROTECTION_RESET_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * execRestatementReason
     *
     * @return the value, or null when the protocol declares none for {@link #execRestatementReasonRaw()}
     */
    public ExecRestatementReason execRestatementReason() {
        return ExecRestatementReason.get(execRestatementReasonRaw());
    }

    /**
     * execRestatementReason
     *
     * @return the value as it was sent
     */
    public short execRestatementReasonRaw() {
        return (short) (buffer.getByte(offset + EXEC_RESTATEMENT_REASON_OFFSET) & 0xFF);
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
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", secondaryOrderId=").append(Long.toUnsignedString(secondaryOrderId()));
        builder.append(", securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", leavesQty=").append(Long.toUnsignedString(leavesQty()));
        builder.append(", account=").append(account());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", transactTime=").append(transactTime());
        builder.append(", cumQty=").append(Long.toUnsignedString(cumQty()));
        builder.append(", marketSegmentReceivedTime=").append(marketSegmentReceivedTime());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", origclordid=").append(Long.toUnsignedString(origclordid()));
        builder.append(", protectionPrice=").append(protectionPrice());
        builder.append(", tradeDate=").append(tradeDate());
        WorkingIndicator workingIndicator = workingIndicator();
        if (workingIndicator == null) {
            builder.append(", workingIndicator=").append(workingIndicatorRaw());
        }
        else {
            builder.append(", workingIndicator=").append(workingIndicator.name());
        }
        MultiLegReportingType multiLegReportingType = multiLegReportingType();
        if (multiLegReportingType == null) {
            builder.append(", multiLegReportingType=").append(multiLegReportingTypeRaw());
        }
        else {
            builder.append(", multiLegReportingType=").append(multiLegReportingType.name());
        }
        Ordtype ordtype = ordtype();
        if (ordtype == null) {
            builder.append(", ordtype=").append(ordtypeRaw());
        }
        else {
            builder.append(", ordtype=").append(ordtype.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", expireDate=").append(expireDate());
        builder.append(", orderQty=").append(Long.toUnsignedString(orderQty()));
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", stopPx=").append(stopPx());
        builder.append(", minQty=").append(Long.toUnsignedString(minQty()));
        builder.append(", maxFloor=").append(Long.toUnsignedString(maxFloor()));
        builder.append(", receivedTime=").append(receivedTime());
        builder.append(", ordtagid=").append(ordtagid());
        builder.append(", prefix=").append(prefix());
        builder.append(", document=").append(document());
        MmProtectionResetOptional mmProtectionResetOptional = mmProtectionResetOptional();
        if (mmProtectionResetOptional == null) {
            builder.append(", mmProtectionResetOptional=").append(mmProtectionResetOptionalRaw());
        }
        else {
            builder.append(", mmProtectionResetOptional=").append(mmProtectionResetOptional.name());
        }
        ExecRestatementReason execRestatementReason = execRestatementReason();
        if (execRestatementReason == null) {
            builder.append(", execRestatementReason=").append(execRestatementReasonRaw());
        }
        else {
            builder.append(", execRestatementReason=").append(execRestatementReason.name());
        }
        builder.append(", strategyId=").append(strategyId());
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
