package omi.flyweights.omi.sbe.example.sbe.v1.messages.application;

import omi.flyweights.omi.sbe.example.sbe.v1.enums.OptionCallPut;
import omi.flyweights.omi.sbe.example.sbe.v1.types.Codec;
import omi.flyweights.omi.sbe.example.sbe.v1.types.Flyweight;
import omi.flyweights.omi.sbe.example.sbe.v1.types.Message;
import omi.flyweights.omi.sbe.example.sbe.v1.types.TextView;

/**
 * Represents the OpraNbboQuoteMessage message from the Example protocol.
 *
 * <p>
 * OpraNbboQuoteMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpraNbboQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Opra Nbbo Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #tickerSymbol()} starts, from the message's start.
     */
    public static final int TICKER_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #expiryYear()} starts, from the message's start.
     */
    public static final int EXPIRY_YEAR_OFFSET = 6;

    /**
     * Where {@link #expiryMonth()} starts, from the message's start.
     */
    public static final int EXPIRY_MONTH_OFFSET = 8;

    /**
     * Where {@link #expiryDay()} starts, from the message's start.
     */
    public static final int EXPIRY_DAY_OFFSET = 9;

    /**
     * Where {@link #optionStrike()} starts, from the message's start.
     */
    public static final int OPTION_STRIKE_OFFSET = 10;

    /**
     * The decimal places of {@link #optionStrike()}: its raw integer is the value times ten to this power.
     */
    public static final int OPTION_STRIKE_DECIMALS = 8;

    /**
     * Where {@link #optionCallPut()} starts, from the message's start.
     */
    public static final int OPTION_CALL_PUT_OFFSET = 18;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 8;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 8;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 35;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 39;

    private final TextView tickerSymbolView = new TextView(6, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpraNbboQuoteMessage() {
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
     * bidPrice
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_OFFSET);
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
     * bidSize
     *
     * @return the value
     */
    public long bidSize() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * askSize
     *
     * @return the value
     */
    public long askSize() {
        return Codec.getIntLE(buffer, offset + ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tickerSymbol=").append(tickerSymbol());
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
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", askSize=").append(askSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
