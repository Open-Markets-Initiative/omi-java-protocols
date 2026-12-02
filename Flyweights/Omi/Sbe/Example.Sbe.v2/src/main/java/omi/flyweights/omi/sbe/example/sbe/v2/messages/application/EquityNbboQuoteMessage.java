package omi.flyweights.omi.sbe.example.sbe.v2.messages.application;

import omi.flyweights.omi.sbe.example.sbe.v2.enums.ExchangeId;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Codec;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Flyweight;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Message;
import omi.flyweights.omi.sbe.example.sbe.v2.types.TextView;

/**
 * Represents the EquityNbboQuoteMessage message from the Example protocol.
 *
 * <p>
 * EquityNbboQuoteMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquityNbboQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equity Nbbo Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 60;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 12;

    /**
     * Where {@link #sourceTimestamp()} starts, from the message's start.
     */
    public static final int SOURCE_TIMESTAMP_OFFSET = 28;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 36;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 9;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 44;

    /**
     * Where {@link #askPrice()} starts, from the message's start.
     */
    public static final int ASK_PRICE_OFFSET = 48;

    /**
     * The decimal places of {@link #askPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_DECIMALS = 9;

    /**
     * Where {@link #askSize()} starts, from the message's start.
     */
    public static final int ASK_SIZE_OFFSET = 56;

    private final TextView symbolView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EquityNbboQuoteMessage() {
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
     * symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * sourceTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sourceTimestamp() {
        return Codec.getLongLE(buffer, offset + SOURCE_TIMESTAMP_OFFSET);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(Long.toUnsignedString(instrumentId()));
        ExchangeId exchangeId = exchangeId();
        if (exchangeId == null) {
            builder.append(", exchangeId=").append(exchangeIdRaw());
        }
        else {
            builder.append(", exchangeId=").append(exchangeId.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", sourceTimestamp=").append(sourceTimestamp());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", askPrice=").append(askPrice());
        builder.append(", askSize=").append(askSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
