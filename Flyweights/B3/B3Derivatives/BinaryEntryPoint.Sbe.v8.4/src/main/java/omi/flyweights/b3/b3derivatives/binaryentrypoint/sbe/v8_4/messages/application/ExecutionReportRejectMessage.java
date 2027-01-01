package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.CrossedIndicator;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.CxlRejResponseTo;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.OrdRejReason;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.Ordtype;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.Side;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.enums.TimeInForce;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_4.types.TextView;

/**
 * Represents the ExecutionReportRejectMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * ExecutionReport_RejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Reject Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 169;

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
     * Where {@link #cxlRejResponseTo()} starts, from the message's start.
     */
    public static final int CXL_REJ_RESPONSE_TO_OFFSET = 19;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 20;

    /**
     * Where {@link #secondaryOrderIdOptional()} starts, from the message's start.
     */
    public static final int SECONDARY_ORDER_ID_OPTIONAL_OFFSET = 28;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 36;

    /**
     * Where {@link #ordRejReason()} starts, from the message's start.
     */
    public static final int ORD_REJ_REASON_OFFSET = 44;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 48;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 56;

    /**
     * Where {@link #orderIdOptional()} starts, from the message's start.
     */
    public static final int ORDER_ID_OPTIONAL_OFFSET = 64;

    /**
     * Where {@link #origclordid()} starts, from the message's start.
     */
    public static final int ORIGCLORDID_OFFSET = 72;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 80;

    /**
     * Where {@link #ordtype()} starts, from the message's start.
     */
    public static final int ORDTYPE_OFFSET = 84;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 85;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 86;

    /**
     * Where {@link #orderQtyOptional()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OPTIONAL_OFFSET = 88;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 96;

    /**
     * The decimal places of {@link #priceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_OPTIONAL_DECIMALS = 4;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 104;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 112;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 120;

    /**
     * Where {@link #crossIdOptional()} starts, from the message's start.
     */
    public static final int CROSS_ID_OPTIONAL_OFFSET = 128;

    /**
     * Where {@link #crossedIndicator()} starts, from the message's start.
     */
    public static final int CROSSED_INDICATOR_OFFSET = 136;

    /**
     * Where {@link #receivedTime()} starts, from the message's start.
     */
    public static final int RECEIVED_TIME_OFFSET = 138;

    /**
     * Where {@link #ordtagid()} starts, from the message's start.
     */
    public static final int ORDTAGID_OFFSET = 149;

    /**
     * Where {@link #prefix()} starts, from the message's start.
     */
    public static final int PREFIX_OFFSET = 150;

    /**
     * Where {@link #document()} starts, from the message's start.
     */
    public static final int DOCUMENT_OFFSET = 154;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 158;

    /**
     * Where {@link #tradingSubAccount()} starts, from the message's start.
     */
    public static final int TRADING_SUB_ACCOUNT_OFFSET = 162;

    /**
     * Where {@link #deskIdDeskIdLength()} starts, from the message's start.
     */
    public static final int DESK_ID_DESK_ID_LENGTH_OFFSET = 166;

    /**
     * Where {@link #deskIdData()} starts, from the message's start.
     */
    public static final int DESK_ID_DATA_OFFSET = 167;

    private final TextView deskIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView memoDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView textDataView = new TextView(0, (byte) ' ', false, false);

    private int deskIdDataStart;

    private int deskIdDataEnd;

    private int memoDataStart;

    private int memoDataEnd;

    private int textDataStart;

    private int textDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportRejectMessage() {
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
            throw new DecodeException("Execution Report Reject Message states a Desk Id Data of " + count + " bytes");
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
            throw new DecodeException("Execution Report Reject Message states a Memo Data of " + count + " bytes");
        }
        memoDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        memoDataEnd = (int) at;

        at = memoDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = textTextLength();
        if (count < 0) {
            throw new DecodeException("Execution Report Reject Message states a Text Data of " + count + " bytes");
        }
        textDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        textDataEnd = (int) at;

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
     * cxlRejResponseTo
     *
     * @return the value, or null when the protocol declares none for {@link #cxlRejResponseToRaw()}
     */
    public CxlRejResponseTo cxlRejResponseTo() {
        return CxlRejResponseTo.get(cxlRejResponseToRaw());
    }

    /**
     * cxlRejResponseTo
     *
     * @return the value as it was sent
     */
    public short cxlRejResponseToRaw() {
        return (short) (buffer.getByte(offset + CXL_REJ_RESPONSE_TO_OFFSET) & 0xFF);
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
    public long secondaryOrderIdOptional() {
        return Codec.getLongLE(buffer, offset + SECONDARY_ORDER_ID_OPTIONAL_OFFSET);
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
     * ordRejReason
     *
     * @return the value, or null when the protocol declares none for {@link #ordRejReasonRaw()}
     */
    public OrdRejReason ordRejReason() {
        return OrdRejReason.get(ordRejReasonRaw());
    }

    /**
     * ordRejReason
     *
     * @return the value as it was sent
     */
    public long ordRejReasonRaw() {
        return Codec.getIntLE(buffer, offset + ORD_REJ_REASON_OFFSET) & 0xFFFFFFFFL;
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
     * execID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * orderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderIdOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OPTIONAL_OFFSET);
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
     * account
     *
     * @return the value
     */
    public long account() {
        return Codec.getIntLE(buffer, offset + ACCOUNT_OFFSET) & 0xFFFFFFFFL;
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
    public long orderQtyOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OPTIONAL_OFFSET);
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

    /**
     * Length of free format text string generated by exchange.
     *
     * @return the value
     */
    public short textTextLength() {
        return (short) (buffer.getByte(offset + offsetOfTextTextLength()) & 0xFF);
    }

    private int offsetOfTextTextLength() {
        return memoDataEnd;
    }

    /**
     * Free ASCII format text string generated by exchange.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView textData() {
        return textDataView.wrap(buffer, offset + offsetOfTextData(), textDataEnd - textDataStart);
    }

    private int offsetOfTextData() {
        return memoDataEnd + 1;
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
        CxlRejResponseTo cxlRejResponseTo = cxlRejResponseTo();
        if (cxlRejResponseTo == null) {
            builder.append(", cxlRejResponseTo=").append(cxlRejResponseToRaw());
        }
        else {
            builder.append(", cxlRejResponseTo=").append(cxlRejResponseTo.name());
        }
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", secondaryOrderIdOptional=").append(Long.toUnsignedString(secondaryOrderIdOptional()));
        builder.append(", securityId=").append(Long.toUnsignedString(securityId()));
        OrdRejReason ordRejReason = ordRejReason();
        if (ordRejReason == null) {
            builder.append(", ordRejReason=").append(ordRejReasonRaw());
        }
        else {
            builder.append(", ordRejReason=").append(ordRejReason.name());
        }
        builder.append(", transactTime=").append(transactTime());
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", orderIdOptional=").append(Long.toUnsignedString(orderIdOptional()));
        builder.append(", origclordid=").append(Long.toUnsignedString(origclordid()));
        builder.append(", account=").append(account());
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
        builder.append(", orderQtyOptional=").append(Long.toUnsignedString(orderQtyOptional()));
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", stopPx=").append(stopPx());
        builder.append(", minQty=").append(Long.toUnsignedString(minQty()));
        builder.append(", maxFloor=").append(Long.toUnsignedString(maxFloor()));
        builder.append(", crossIdOptional=").append(Long.toUnsignedString(crossIdOptional()));
        CrossedIndicator crossedIndicator = crossedIndicator();
        if (crossedIndicator == null) {
            builder.append(", crossedIndicator=").append(crossedIndicatorRaw());
        }
        else {
            builder.append(", crossedIndicator=").append(crossedIndicator.name());
        }
        builder.append(", receivedTime=").append(receivedTime());
        builder.append(", ordtagid=").append(ordtagid());
        builder.append(", prefix=").append(prefix());
        builder.append(", document=").append(document());
        builder.append(", strategyId=").append(strategyId());
        builder.append(", tradingSubAccount=").append(tradingSubAccount());
        builder.append(", deskIdDeskIdLength=").append(deskIdDeskIdLength());
        builder.append(", deskIdData=").append(deskIdData());
        builder.append(", memoMemoLength=").append(memoMemoLength());
        builder.append(", memoData=").append(memoData());
        builder.append(", textTextLength=").append(textTextLength());
        builder.append(", textData=").append(textData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
