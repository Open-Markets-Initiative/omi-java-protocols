package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.messages.application;

import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.ExecuteUnderlyingTrade;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.QuoteRejectReason;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.QuoteStatus;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.QuoteStatusResponseTo;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.SettlTypeOptional;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.enums.SideOptional;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.Message;
import omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v7_1.types.TextView;

/**
 * Represents the QuoteStatusReportMessage message from the BinaryEntryPoint protocol.
 *
 * <p>
 * QuoteStatusReportMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteStatusReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Status Report Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 115;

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
     * Where {@link #possResend()} starts, from the message's start.
     */
    public static final int POSS_RESEND_OFFSET = 16;

    /**
     * Where {@link #marketSegmentIdOptional()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OPTIONAL_OFFSET = 17;

    /**
     * Where {@link #paddingChar()} starts, from the message's start.
     */
    public static final int PADDING_CHAR_OFFSET = 18;

    /**
     * Where {@link #quoteRejectReason()} starts, from the message's start.
     */
    public static final int QUOTE_REJECT_REASON_OFFSET = 20;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 24;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 32;

    /**
     * Where {@link #tradeIdOptional()} starts, from the message's start.
     */
    public static final int TRADE_ID_OPTIONAL_OFFSET = 40;

    /**
     * Where {@link #contraBroker()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_OFFSET = 44;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 48;

    /**
     * Where {@link #quoteStatus()} starts, from the message's start.
     */
    public static final int QUOTE_STATUS_OFFSET = 56;

    /**
     * Where {@link #quoteStatusResponseTo()} starts, from the message's start.
     */
    public static final int QUOTE_STATUS_RESPONSE_TO_OFFSET = 57;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 58;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 62;

    /**
     * Where {@link #settlTypeOptional()} starts, from the message's start.
     */
    public static final int SETTL_TYPE_OPTIONAL_OFFSET = 63;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 64;

    /**
     * The decimal places of {@link #priceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_OPTIONAL_DECIMALS = 4;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 72;

    /**
     * Where {@link #senderLocation()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_OFFSET = 80;

    /**
     * Where {@link #enteringTrader()} starts, from the message's start.
     */
    public static final int ENTERING_TRADER_OFFSET = 90;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 95;

    /**
     * Where {@link #fixedRateOptional()} starts, from the message's start.
     */
    public static final int FIXED_RATE_OPTIONAL_OFFSET = 100;

    /**
     * The decimal places of {@link #fixedRateOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int FIXED_RATE_OPTIONAL_DECIMALS = 4;

    /**
     * Where {@link #executeUnderlyingTrade()} starts, from the message's start.
     */
    public static final int EXECUTE_UNDERLYING_TRADE_OFFSET = 108;

    /**
     * Where {@link #daysToSettlementOptional()} starts, from the message's start.
     */
    public static final int DAYS_TO_SETTLEMENT_OPTIONAL_OFFSET = 109;

    /**
     * Where {@link #quoteReqIdQuoteReqIdLength()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_QUOTE_REQ_ID_LENGTH_OFFSET = 111;

    /**
     * Where {@link #quoteReqIdData()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_DATA_OFFSET = 112;

    private final TextView paddingCharView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView senderLocationView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView enteringTraderView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView executingTraderView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView quoteReqIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView deskIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView memoDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView textDataView = new TextView(0, (byte) ' ', false, false);

    private int quoteReqIdDataStart;

    private int quoteReqIdDataEnd;

    private int deskIdDataStart;

    private int deskIdDataEnd;

    private int memoDataStart;

    private int memoDataEnd;

    private int textDataStart;

    private int textDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteStatusReportMessage() {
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

        at = QUOTE_REQ_ID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = quoteReqIdQuoteReqIdLength();
        if (count < 0) {
            throw new DecodeException("Quote Status Report Message states a Quote Req Id Data of " + count + " bytes");
        }
        quoteReqIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quoteReqIdDataEnd = (int) at;

        at = quoteReqIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = deskIdDeskIdLength();
        if (count < 0) {
            throw new DecodeException("Quote Status Report Message states a Desk Id Data of " + count + " bytes");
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
            throw new DecodeException("Quote Status Report Message states a Memo Data of " + count + " bytes");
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
            throw new DecodeException("Quote Status Report Message states a Text Data of " + count + " bytes");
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
     * possResend
     *
     * @return the value
     */
    public short possResend() {
        return (short) (buffer.getByte(offset + POSS_RESEND_OFFSET) & 0xFF);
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
     * padding
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView paddingChar() {
        return paddingCharView.wrap(buffer, offset + PADDING_CHAR_OFFSET);
    }

    /**
     * padding
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long paddingCharRaw() {
        return (Codec.getShortBE(buffer, offset + PADDING_CHAR_OFFSET) & 0xFFFFL);
    }

    /**
     * quoteRejectReason
     *
     * @return the value, or null when the protocol declares none for {@link #quoteRejectReasonRaw()}
     */
    public QuoteRejectReason quoteRejectReason() {
        return QuoteRejectReason.get(quoteRejectReasonRaw());
    }

    /**
     * quoteRejectReason
     *
     * @return the value as it was sent
     */
    public long quoteRejectReasonRaw() {
        return Codec.getIntLE(buffer, offset + QUOTE_REJECT_REASON_OFFSET) & 0xFFFFFFFFL;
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
     * quoteID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * tradeID
     *
     * @return the value
     */
    public long tradeIdOptional() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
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
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * quoteStatus
     *
     * @return the value, or null when the protocol declares none for {@link #quoteStatusRaw()}
     */
    public QuoteStatus quoteStatus() {
        return QuoteStatus.get(quoteStatusRaw());
    }

    /**
     * quoteStatus
     *
     * @return the value as it was sent
     */
    public short quoteStatusRaw() {
        return (short) (buffer.getByte(offset + QUOTE_STATUS_OFFSET) & 0xFF);
    }

    /**
     * quoteStatusResponseTo
     *
     * @return the value, or null when the protocol declares none for {@link #quoteStatusResponseToRaw()}
     */
    public QuoteStatusResponseTo quoteStatusResponseTo() {
        return QuoteStatusResponseTo.get(quoteStatusResponseToRaw());
    }

    /**
     * quoteStatusResponseTo
     *
     * @return the value as it was sent
     */
    public char quoteStatusResponseToRaw() {
        return (char) (buffer.getByte(offset + QUOTE_STATUS_RESPONSE_TO_OFFSET) & 0xFF);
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
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideOptionalRaw()}
     */
    public SideOptional sideOptional() {
        return SideOptional.get(sideOptionalRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public char sideOptionalRaw() {
        return (char) (buffer.getByte(offset + SIDE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * settlType
     *
     * @return the value, or null when the protocol declares none for {@link #settlTypeOptionalRaw()}
     */
    public SettlTypeOptional settlTypeOptional() {
        return SettlTypeOptional.get(settlTypeOptionalRaw());
    }

    /**
     * settlType
     *
     * @return the value as it was sent
     */
    public char settlTypeOptionalRaw() {
        return (char) (buffer.getByte(offset + SETTL_TYPE_OPTIONAL_OFFSET) & 0xFF);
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
     * orderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * senderLocation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView senderLocation() {
        return senderLocationView.wrap(buffer, offset + SENDER_LOCATION_OFFSET);
    }

    /**
     * enteringTrader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView enteringTrader() {
        return enteringTraderView.wrap(buffer, offset + ENTERING_TRADER_OFFSET);
    }

    /**
     * enteringTrader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long enteringTraderRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ENTERING_TRADER_OFFSET);
    }

    /**
     * executingTrader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executingTrader() {
        return executingTraderView.wrap(buffer, offset + EXECUTING_TRADER_OFFSET);
    }

    /**
     * executingTrader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long executingTraderRaw() {
        return Codec.getUnsigned5BE(buffer, offset + EXECUTING_TRADER_OFFSET);
    }

    /**
     * fixedRate
     *
     * @return the raw integer, the value times ten to the power of FIXED_RATE_OPTIONAL_DECIMALS
     */
    public long fixedRateOptional() {
        return Codec.getLongLE(buffer, offset + FIXED_RATE_OPTIONAL_OFFSET);
    }

    /**
     * executeUnderlyingTrade
     *
     * @return the value, or null when the protocol declares none for {@link #executeUnderlyingTradeRaw()}
     */
    public ExecuteUnderlyingTrade executeUnderlyingTrade() {
        return ExecuteUnderlyingTrade.get(executeUnderlyingTradeRaw());
    }

    /**
     * executeUnderlyingTrade
     *
     * @return the value as it was sent
     */
    public char executeUnderlyingTradeRaw() {
        return (char) (buffer.getByte(offset + EXECUTE_UNDERLYING_TRADE_OFFSET) & 0xFF);
    }

    /**
     * daysToSettlement
     *
     * @return the value
     */
    public int daysToSettlementOptional() {
        return Codec.getShortLE(buffer, offset + DAYS_TO_SETTLEMENT_OPTIONAL_OFFSET) & 0xFFFF;
    }

    /**
     * Quote Req Id Length
     *
     * @return the value
     */
    public short quoteReqIdQuoteReqIdLength() {
        return (short) (buffer.getByte(offset + QUOTE_REQ_ID_QUOTE_REQ_ID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Quote Req Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView quoteReqIdData() {
        return quoteReqIdDataView.wrap(buffer, offset + QUOTE_REQ_ID_DATA_OFFSET, quoteReqIdDataEnd - quoteReqIdDataStart);
    }

    /**
     * Length of trading desk identification.
     *
     * @return the value
     */
    public short deskIdDeskIdLength() {
        return (short) (buffer.getByte(offset + offsetOfDeskIdDeskIdLength()) & 0xFF);
    }

    private int offsetOfDeskIdDeskIdLength() {
        return quoteReqIdDataEnd;
    }

    /**
     * Trading desk identification in ASCII format.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView deskIdData() {
        return deskIdDataView.wrap(buffer, offset + offsetOfDeskIdData(), deskIdDataEnd - deskIdDataStart);
    }

    private int offsetOfDeskIdData() {
        return quoteReqIdDataEnd + 1;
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
        builder.append(", possResend=").append(possResend());
        builder.append(", marketSegmentIdOptional=").append(marketSegmentIdOptional());
        builder.append(", paddingChar=").append(paddingChar());
        QuoteRejectReason quoteRejectReason = quoteRejectReason();
        if (quoteRejectReason == null) {
            builder.append(", quoteRejectReason=").append(quoteRejectReasonRaw());
        }
        else {
            builder.append(", quoteRejectReason=").append(quoteRejectReason.name());
        }
        builder.append(", securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", quoteId=").append(Long.toUnsignedString(quoteId()));
        builder.append(", tradeIdOptional=").append(tradeIdOptional());
        builder.append(", contraBroker=").append(contraBroker());
        builder.append(", transactTime=").append(transactTime());
        QuoteStatus quoteStatus = quoteStatus();
        if (quoteStatus == null) {
            builder.append(", quoteStatus=").append(quoteStatusRaw());
        }
        else {
            builder.append(", quoteStatus=").append(quoteStatus.name());
        }
        QuoteStatusResponseTo quoteStatusResponseTo = quoteStatusResponseTo();
        if (quoteStatusResponseTo == null) {
            builder.append(", quoteStatusResponseTo=").append(quoteStatusResponseToRaw());
        }
        else {
            builder.append(", quoteStatusResponseTo=").append(quoteStatusResponseTo.name());
        }
        builder.append(", account=").append(account());
        SideOptional sideOptional = sideOptional();
        if (sideOptional == null) {
            builder.append(", sideOptional=").append(sideOptionalRaw());
        }
        else {
            builder.append(", sideOptional=").append(sideOptional.name());
        }
        SettlTypeOptional settlTypeOptional = settlTypeOptional();
        if (settlTypeOptional == null) {
            builder.append(", settlTypeOptional=").append(settlTypeOptionalRaw());
        }
        else {
            builder.append(", settlTypeOptional=").append(settlTypeOptional.name());
        }
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", orderQty=").append(Long.toUnsignedString(orderQty()));
        builder.append(", senderLocation=").append(senderLocation());
        builder.append(", enteringTrader=").append(enteringTrader());
        builder.append(", executingTrader=").append(executingTrader());
        builder.append(", fixedRateOptional=").append(fixedRateOptional());
        ExecuteUnderlyingTrade executeUnderlyingTrade = executeUnderlyingTrade();
        if (executeUnderlyingTrade == null) {
            builder.append(", executeUnderlyingTrade=").append(executeUnderlyingTradeRaw());
        }
        else {
            builder.append(", executeUnderlyingTrade=").append(executeUnderlyingTrade.name());
        }
        builder.append(", daysToSettlementOptional=").append(daysToSettlementOptional());
        builder.append(", quoteReqIdQuoteReqIdLength=").append(quoteReqIdQuoteReqIdLength());
        builder.append(", quoteReqIdData=").append(quoteReqIdData());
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
