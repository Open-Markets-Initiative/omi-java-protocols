package omi.flyweights.omi.sbe.example.sbe.v2.messages.application;

import omi.flyweights.omi.sbe.example.sbe.v2.enums.ExchangeId;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.OptionCallPut;
import omi.flyweights.omi.sbe.example.sbe.v2.enums.TickerType;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Codec;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Flyweight;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Message;
import omi.flyweights.omi.sbe.example.sbe.v2.types.TextView;

/**
 * Represents the BookTopMessage message from the Example protocol.
 *
 * <p>
 * BookTopMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BookTopMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Book Top Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 170;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #bookId()} starts, from the message's start.
     */
    public static final int BOOK_ID_OFFSET = 8;

    /**
     * Where {@link #tickerType()} starts, from the message's start.
     */
    public static final int TICKER_TYPE_OFFSET = 16;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 17;

    /**
     * Where {@link #tickerSymbol()} starts, from the message's start.
     */
    public static final int TICKER_SYMBOL_OFFSET = 21;

    /**
     * Where {@link #expiryYear()} starts, from the message's start.
     */
    public static final int EXPIRY_YEAR_OFFSET = 41;

    /**
     * Where {@link #expiryMonth()} starts, from the message's start.
     */
    public static final int EXPIRY_MONTH_OFFSET = 43;

    /**
     * Where {@link #expiryDay()} starts, from the message's start.
     */
    public static final int EXPIRY_DAY_OFFSET = 44;

    /**
     * Where {@link #optionStrike()} starts, from the message's start.
     */
    public static final int OPTION_STRIKE_OFFSET = 45;

    /**
     * The decimal places of {@link #optionStrike()}: its raw integer is the value times ten to this power.
     */
    public static final int OPTION_STRIKE_DECIMALS = 9;

    /**
     * Where {@link #optionCallPut()} starts, from the message's start.
     */
    public static final int OPTION_CALL_PUT_OFFSET = 53;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 54;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 62;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 9;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 70;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 74;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 9;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 82;

    /**
     * Where {@link #bidImpliedSize()} starts, from the message's start.
     */
    public static final int BID_IMPLIED_SIZE_OFFSET = 86;

    /**
     * Where {@link #askImpliedSize()} starts, from the message's start.
     */
    public static final int ASK_IMPLIED_SIZE_OFFSET = 90;

    /**
     * Where {@link #bidOutrightPrice()} starts, from the message's start.
     */
    public static final int BID_OUTRIGHT_PRICE_OFFSET = 94;

    /**
     * The decimal places of {@link #bidOutrightPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_OUTRIGHT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #bidOutrightSize()} starts, from the message's start.
     */
    public static final int BID_OUTRIGHT_SIZE_OFFSET = 102;

    /**
     * Where {@link #askOutrightPrice()} starts, from the message's start.
     */
    public static final int ASK_OUTRIGHT_PRICE_OFFSET = 106;

    /**
     * The decimal places of {@link #askOutrightPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_OUTRIGHT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #askOutrightSize()} starts, from the message's start.
     */
    public static final int ASK_OUTRIGHT_SIZE_OFFSET = 114;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 118;

    /**
     * Where {@link #underlyingBid()} starts, from the message's start.
     */
    public static final int UNDERLYING_BID_OFFSET = 138;

    /**
     * The decimal places of {@link #underlyingBid()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_BID_DECIMALS = 9;

    /**
     * Where {@link #underlyingAsk()} starts, from the message's start.
     */
    public static final int UNDERLYING_ASK_OFFSET = 146;

    /**
     * The decimal places of {@link #underlyingAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_ASK_DECIMALS = 9;

    /**
     * Where {@link #underlyingLastPrice()} starts, from the message's start.
     */
    public static final int UNDERLYING_LAST_PRICE_OFFSET = 154;

    /**
     * The decimal places of {@link #underlyingLastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_LAST_PRICE_DECIMALS = 9;

    /**
     * Where {@link #underlyingLastTimestamp()} starts, from the message's start.
     */
    public static final int UNDERLYING_LAST_TIMESTAMP_OFFSET = 162;

    private final TextView tickerSymbolView = new TextView(20, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BookTopMessage() {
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
     * bookId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bookId() {
        return Codec.getLongLE(buffer, offset + BOOK_ID_OFFSET);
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
     * bidPrice
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * bidSize
     *
     * @return the value
     */
    public long bidSize() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * askPrice
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_DECIMALS
     */
    public long askPrice() {
        return Codec.getLongLE(buffer, offset + ASK_PRICE_OFFSET);
    }

    /**
     * askSize
     *
     * @return the value
     */
    public long askSize() {
        return Codec.getIntLE(buffer, offset + ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * bidImpliedSize
     *
     * @return the value
     */
    public long bidImpliedSize() {
        return Codec.getIntLE(buffer, offset + BID_IMPLIED_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * askImpliedSize
     *
     * @return the value
     */
    public long askImpliedSize() {
        return Codec.getIntLE(buffer, offset + ASK_IMPLIED_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * bidOutrightPrice
     *
     * @return the raw integer, the value times ten to the power of BID_OUTRIGHT_PRICE_DECIMALS
     */
    public long bidOutrightPrice() {
        return Codec.getLongLE(buffer, offset + BID_OUTRIGHT_PRICE_OFFSET);
    }

    /**
     * bidOutrightSize
     *
     * @return the value
     */
    public long bidOutrightSize() {
        return Codec.getIntLE(buffer, offset + BID_OUTRIGHT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * askOutrightPrice
     *
     * @return the raw integer, the value times ten to the power of ASK_OUTRIGHT_PRICE_DECIMALS
     */
    public long askOutrightPrice() {
        return Codec.getLongLE(buffer, offset + ASK_OUTRIGHT_PRICE_OFFSET);
    }

    /**
     * askOutrightSize
     *
     * @return the value
     */
    public long askOutrightSize() {
        return Codec.getIntLE(buffer, offset + ASK_OUTRIGHT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * underlyingSymbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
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
        builder.append(", bookId=").append(Long.toUnsignedString(bookId()));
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
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", askSize=").append(askSize());
        builder.append(", bidImpliedSize=").append(bidImpliedSize());
        builder.append(", askImpliedSize=").append(askImpliedSize());
        builder.append(", bidOutrightPrice=").append(bidOutrightPrice());
        builder.append(", bidOutrightSize=").append(bidOutrightSize());
        builder.append(", askOutrightPrice=").append(askOutrightPrice());
        builder.append(", askOutrightSize=").append(askOutrightSize());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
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
