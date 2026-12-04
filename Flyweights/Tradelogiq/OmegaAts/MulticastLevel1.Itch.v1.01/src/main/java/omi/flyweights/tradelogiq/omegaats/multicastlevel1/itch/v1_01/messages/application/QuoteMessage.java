package omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.messages.application;

import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.types.Codec;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.types.Flyweight;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.types.Message;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.types.TextView;

/**
 * Represents the QuoteMessage message from the MulticastLevel1 protocol.
 *
 * <p>
 * Tradelogiq's BBO will broadcast real-time updates every time Tradelogiq's top of book changes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #stockSymbol()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 11;

    /**
     * Where {@link #bestBidPrice()} starts, from the message's start.
     */
    public static final int BEST_BID_PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #bestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bestBidSize()} starts, from the message's start.
     */
    public static final int BEST_BID_SIZE_OFFSET = 27;

    /**
     * Where {@link #bestAskPrice()} starts, from the message's start.
     */
    public static final int BEST_ASK_PRICE_OFFSET = 31;

    /**
     * The decimal places of {@link #bestAskPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_ASK_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bestAskSize()} starts, from the message's start.
     */
    public static final int BEST_ASK_SIZE_OFFSET = 39;

    private final TextView stockSymbolView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteMessage() {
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
     * Stock Identifier for which BBO quotation message is being generated
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockSymbol() {
        return stockSymbolView.wrap(buffer, offset + STOCK_SYMBOL_OFFSET);
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Denotes best bid price on Tradelogiq's books either OMEGA or LYNX
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_PRICE_DECIMALS
     */
    public long bestBidPrice() {
        return Codec.getLongBE(buffer, offset + BEST_BID_PRICE_OFFSET);
    }

    /**
     * Denotes the total number of shares available for display on Tradelogiq's order books at the best bid price
     *
     * @return the value
     */
    public long bestBidSize() {
        return Codec.getIntBE(buffer, offset + BEST_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes best ask price on Tradelogiq's order books either OMEGA or LYNX
     *
     * @return the raw integer, the value times ten to the power of BEST_ASK_PRICE_DECIMALS
     */
    public long bestAskPrice() {
        return Codec.getLongBE(buffer, offset + BEST_ASK_PRICE_OFFSET);
    }

    /**
     * Denotes the total number of shares available for display on Tradelogiq's order books at the best ask price
     *
     * @return the value
     */
    public long bestAskSize() {
        return Codec.getIntBE(buffer, offset + BEST_ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockSymbol=").append(stockSymbol());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", bestBidPrice=").append(Long.toUnsignedString(bestBidPrice()));
        builder.append(", bestBidSize=").append(bestBidSize());
        builder.append(", bestAskPrice=").append(Long.toUnsignedString(bestAskPrice()));
        builder.append(", bestAskSize=").append(bestAskSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
