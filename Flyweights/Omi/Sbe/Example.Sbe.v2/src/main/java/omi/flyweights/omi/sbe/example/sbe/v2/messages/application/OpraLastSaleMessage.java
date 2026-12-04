package omi.flyweights.omi.sbe.example.sbe.v2.messages.application;

import omi.flyweights.omi.sbe.example.sbe.v2.enums.ExchangeId;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.OptionCallPut;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.TickerType;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Codec;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Flyweight;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Message;
import omi.flyweights.omi.sbe.example.sbe.v2.types.TextView;

/**
 * Represents the OpraLastSaleMessage message from the Example protocol.
 *
 * <p>
 * OpraLastSaleMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpraLastSaleMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Opra Last Sale Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 111;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #tickerType()} starts, from the message's start.
     */
    public static final int TICKER_TYPE_OFFSET = 8;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 9;

    /**
     * Where {@link #tickerSymbol()} starts, from the message's start.
     */
    public static final int TICKER_SYMBOL_OFFSET = 13;

    /**
     * Where {@link #expiryYear()} starts, from the message's start.
     */
    public static final int EXPIRY_YEAR_OFFSET = 33;

    /**
     * Where {@link #expiryMonth()} starts, from the message's start.
     */
    public static final int EXPIRY_MONTH_OFFSET = 35;

    /**
     * Where {@link #expiryDay()} starts, from the message's start.
     */
    public static final int EXPIRY_DAY_OFFSET = 36;

    /**
     * Where {@link #optionStrike()} starts, from the message's start.
     */
    public static final int OPTION_STRIKE_OFFSET = 37;

    /**
     * The decimal places of {@link #optionStrike()}: its raw integer is the value times ten to this power.
     */
    public static final int OPTION_STRIKE_DECIMALS = 9;

    /**
     * Where {@link #optionCallPut()} starts, from the message's start.
     */
    public static final int OPTION_CALL_PUT_OFFSET = 45;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 46;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 54;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 9;

    /**
     * Where {@link #tradeSize()} starts, from the message's start.
     */
    public static final int TRADE_SIZE_OFFSET = 62;

    /**
     * Where {@link #tradeIdentifier()} starts, from the message's start.
     */
    public static final int TRADE_IDENTIFIER_OFFSET = 66;

    /**
     * Where {@link #messageIndicator()} starts, from the message's start.
     */
    public static final int MESSAGE_INDICATOR_OFFSET = 70;

    /**
     * Where {@link #transactionId()} starts, from the message's start.
     */
    public static final int TRANSACTION_ID_OFFSET = 71;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 75;

    /**
     * Where {@link #underlyingBid()} starts, from the message's start.
     */
    public static final int UNDERLYING_BID_OFFSET = 79;

    /**
     * The decimal places of {@link #underlyingBid()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_BID_DECIMALS = 9;

    /**
     * Where {@link #underlyingAsk()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASK_OFFSET = 87;

    /**
     * The decimal places of {@link #underlyingAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_ASK_DECIMALS = 9;

    /**
     * Where {@link #underlyingLastPrice()} starts, from the message's start.
     */
    public static final int UNDERLYING_LAST_PRICE_OFFSET = 95;

    /**
     * The decimal places of {@link #underlyingLastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_LAST_PRICE_DECIMALS = 9;

    /**
     * Where {@link #underlyingLastTimestamp()} starts, from the message's start.
     */
    public static final int UNDERLYING_LAST_TIMESTAMP_OFFSET = 103;

    private final TextView tickerSymbolView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpraLastSaleMessage() {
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
     * instrumentId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * tickerType
     *
     * @return the value, or null when the protocol declares none for {@link #tickerTypeRaw()}
     */
    public TickerType tickerType() {
        return TickerType.get(tickerTypeRaw());
    }

    /**
     * tickerType
     *
     * @return the value as it was sent
     */
    public char tickerTypeRaw() {
        return (char) (buffer.getByte(offset + TICKER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * exchangeId
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeIdRaw()}
     */
    public ExchangeId exchangeId() {
        return ExchangeId.get(exchangeIdRaw());
    }

    /**
     * exchangeId
     *
     * @return the value as it was sent
     */
    public long exchangeIdRaw() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * tickerSymbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tickerSymbol() {
        return tickerSymbolView.wrap(buffer, offset + TICKER_SYMBOL_OFFSET);
    }

    /**
     * expiryYear
     *
     * @return the value
     */
    public int expiryYear() {
        return Codec.getShortLE(buffer, offset + EXPIRY_YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * expiryMonth
     *
     * @return the value
     */
    public short expiryMonth() {
        return (short) (buffer.getByte(offset + EXPIRY_MONTH_OFFSET) & 0xFF);
    }

    /**
     * expiryDay
     *
     * @return the value
     */
    public short expiryDay() {
        return (short) (buffer.getByte(offset + EXPIRY_DAY_OFFSET) & 0xFF);
    }

    /**
     * optionStrike
     *
     * @return the raw integer, the value times ten to the power of OPTION_STRIKE_DECIMALS
     */
    public long optionStrike() {
        return Codec.getLongLE(buffer, offset + OPTION_STRIKE_OFFSET);
    }

    /**
     * optionCallPut
     *
     * @return the value, or null when the protocol declares none for {@link #optionCallPutRaw()}
     */
    public OptionCallPut optionCallPut() {
        return OptionCallPut.get(optionCallPutRaw());
    }

    /**
     * optionCallPut
     *
     * @return the value as it was sent
     */
    public char optionCallPutRaw() {
        return (char) (buffer.getByte(offset + OPTION_CALL_PUT_OFFSET) & 0xFF);
    }

    /**
     * timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * tradePrice
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getLongLE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * tradeSize
     *
     * @return the value
     */
    public long tradeSize() {
        return Codec.getIntLE(buffer, offset + TRADE_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * tradeIdentifier
     *
     * @return the value
     */
    public long tradeIdentifier() {
        return Codec.getIntLE(buffer, offset + TRADE_IDENTIFIER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * messageIndicator
     *
     * @return the value
     */
    public short messageIndicator() {
        return (short) (buffer.getByte(offset + MESSAGE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * transactionId
     *
     * @return the value
     */
    public long transactionId() {
        return Codec.getIntLE(buffer, offset + TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * participantReferenceNumber
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getIntLE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * underlyingBid
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_BID_DECIMALS
     */
    public long underlyingBid() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_BID_OFFSET);
    }

    /**
     * underlyingAsk
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_ASK_DECIMALS
     */
    public long underlyingAsk() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_ASK_OFFSET);
    }

    /**
     * underlyingLastPrice
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_LAST_PRICE_DECIMALS
     */
    public long underlyingLastPrice() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_LAST_PRICE_OFFSET);
    }

    /**
     * underlyingLastTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long underlyingLastTimestamp() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_LAST_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(Long.toUnsignedString(instrumentId()));
        TickerType tickerType = tickerType();
        if (tickerType == null) {
            builder.append(", tickerType=").append(tickerTypeRaw());
        }
        else {
            builder.append(", tickerType=").append(tickerType.name());
        }
        ExchangeId exchangeId = exchangeId();
        if (exchangeId == null) {
            builder.append(", exchangeId=").append(exchangeIdRaw());
        }
        else {
            builder.append(", exchangeId=").append(exchangeId.name());
        }
        builder.append(", tickerSymbol=").append(tickerSymbol());
        builder.append(", expiryYear=").append(expiryYear());
        builder.append(", expiryMonth=").append(expiryMonth());
        builder.append(", expiryDay=").append(expiryDay());
        builder.append(", optionStrike=").append(optionStrike());
        OptionCallPut optionCallPut = optionCallPut();
        if (optionCallPut == null) {
            builder.append(", optionCallPut=").append(optionCallPutRaw());
        }
        else {
            builder.append(", optionCallPut=").append(optionCallPut.name());
        }
        builder.append(", timestamp=").append(timestamp());
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", tradeSize=").append(tradeSize());
        builder.append(", tradeIdentifier=").append(tradeIdentifier());
        builder.append(", messageIndicator=").append(messageIndicator());
        builder.append(", transactionId=").append(transactionId());
        builder.append(", participantReferenceNumber=").append(participantReferenceNumber());
        builder.append(", underlyingBid=").append(underlyingBid());
        builder.append(", underlyingAsk=").append(underlyingAsk());
        builder.append(", underlyingLastPrice=").append(underlyingLastPrice());
        builder.append(", underlyingLastTimestamp=").append(underlyingLastTimestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
