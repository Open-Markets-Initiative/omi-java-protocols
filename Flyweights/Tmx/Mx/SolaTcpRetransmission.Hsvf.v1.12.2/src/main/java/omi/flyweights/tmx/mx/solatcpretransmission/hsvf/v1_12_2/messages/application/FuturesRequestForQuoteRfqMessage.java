package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.messages.application;

import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.enums.ExchangeId;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.enums.RequestedMarketSide;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.enums.SymbolMonth;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.types.Codec;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.types.Flyweight;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.types.Message;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.types.TextView;

/**
 * Represents the FuturesRequestForQuoteRfqMessage message from the SolaTcpRetransmission protocol.
 *
 * <p>
 * Futures Request for Quote (RFQ) message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FuturesRequestForQuoteRfqMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Futures Request For Quote Rfq Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #messageTimestamp()} starts, from the message's start.
     */
    public static final int MESSAGE_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 12;

    /**
     * Where {@link #rootSymbol()} starts, from the message's start.
     */
    public static final int ROOT_SYMBOL_OFFSET = 13;

    /**
     * Where {@link #symbolMonth()} starts, from the message's start.
     */
    public static final int SYMBOL_MONTH_OFFSET = 19;

    /**
     * Where {@link #symbolYear()} starts, from the message's start.
     */
    public static final int SYMBOL_YEAR_OFFSET = 20;

    /**
     * Where {@link #expiryDay()} starts, from the message's start.
     */
    public static final int EXPIRY_DAY_OFFSET = 22;

    /**
     * Where {@link #requestedSize()} starts, from the message's start.
     */
    public static final int REQUESTED_SIZE_OFFSET = 24;

    /**
     * The codes the last character of {@link #requestedSize()} may be, each raising the digits before it by a power of ten.
     */
    public static final String REQUESTED_SIZE_CODES = "CDEFGHIJ";

    /**
     * The power of ten each of REQUESTED_SIZE_CODES raises the digits before it by.
     */
    private static final long[] REQUESTED_SIZE_SCALES = {100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L};

    /**
     * Where {@link #requestedMarketSide()} starts, from the message's start.
     */
    public static final int REQUESTED_MARKET_SIDE_OFFSET = 32;

    private final TextView rootSymbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FuturesRequestForQuoteRfqMessage() {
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
     * Message Timestamp
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long messageTimestamp() {
        return Codec.getClock(buffer, offset + MESSAGE_TIMESTAMP_OFFSET, 12, "hhiissffffff");
    }

    /**
     * Exchange Id
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeIdRaw()}
     */
    public ExchangeId exchangeId() {
        return ExchangeId.get(exchangeIdRaw());
    }

    /**
     * Exchange Id
     *
     * @return the value as it was sent
     */
    public char exchangeIdRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Root Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootSymbol() {
        return rootSymbolView.wrap(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Root Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Symbol Month
     *
     * @return the value, or null when the protocol declares none for {@link #symbolMonthRaw()}
     */
    public SymbolMonth symbolMonth() {
        return SymbolMonth.get(symbolMonthRaw());
    }

    /**
     * Symbol Month
     *
     * @return the value as it was sent
     */
    public char symbolMonthRaw() {
        return (char) (buffer.getByte(offset + SYMBOL_MONTH_OFFSET) & 0xFF);
    }

    /**
     * Symbol Year
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long symbolYear() {
        return Codec.getDigits(buffer, offset + SYMBOL_YEAR_OFFSET, 2);
    }

    /**
     * Expiry Day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long expiryDay() {
        return Codec.getDigits(buffer, offset + EXPIRY_DAY_OFFSET, 2);
    }

    /**
     * Requested Size
     *
     * @return the number the characters spell, raised by the power of ten a code ending them states, or -1 when they are blank, not digits, or end in no code
     */
    public long requestedSize() {
        return Codec.getIndicated(buffer, offset + REQUESTED_SIZE_OFFSET, 8, REQUESTED_SIZE_CODES, REQUESTED_SIZE_SCALES);
    }

    /**
     * Requested Market Side
     *
     * @return the value, or null when the protocol declares none for {@link #requestedMarketSideRaw()}
     */
    public RequestedMarketSide requestedMarketSide() {
        return RequestedMarketSide.get(requestedMarketSideRaw());
    }

    /**
     * Requested Market Side
     *
     * @return the value as it was sent
     */
    public char requestedMarketSideRaw() {
        return (char) (buffer.getByte(offset + REQUESTED_MARKET_SIDE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageTimestamp=");
        Codec.appendText(builder, buffer, offset + MESSAGE_TIMESTAMP_OFFSET, 12);
        ExchangeId exchangeId = exchangeId();
        if (exchangeId == null) {
            builder.append(", exchangeId=").append(exchangeIdRaw());
        }
        else {
            builder.append(", exchangeId=").append(exchangeId.name());
        }
        builder.append(", rootSymbol=").append(rootSymbol());
        SymbolMonth symbolMonth = symbolMonth();
        if (symbolMonth == null) {
            builder.append(", symbolMonth=").append(symbolMonthRaw());
        }
        else {
            builder.append(", symbolMonth=").append(symbolMonth.name());
        }
        builder.append(", symbolYear=");
        Codec.appendText(builder, buffer, offset + SYMBOL_YEAR_OFFSET, 2);
        builder.append(", expiryDay=");
        Codec.appendText(builder, buffer, offset + EXPIRY_DAY_OFFSET, 2);
        builder.append(", requestedSize=");
        Codec.appendText(builder, buffer, offset + REQUESTED_SIZE_OFFSET, 8);
        RequestedMarketSide requestedMarketSide = requestedMarketSide();
        if (requestedMarketSide == null) {
            builder.append(", requestedMarketSide=").append(requestedMarketSideRaw());
        }
        else {
            builder.append(", requestedMarketSide=").append(requestedMarketSide.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
