package omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application;

import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.enums.RetailPriceImprovement;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.Codec;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.Flyweight;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.Message;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.TextView;

/**
 * Represents the RetailPriceImprovementMessage message from the TcpDepthOfBook protocol.
 *
 * <p>
 * The Retail Price Improvement message is only available on the BYX and EDGX Exchanges. This message is a Retail Liquidity Indicator (RLI) that includes symbol and side, but not price and size.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetailPriceImprovementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retail Price Improvement Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #stockSymbolLong()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_LONG_OFFSET = 0;

    /**
     * Where {@link #retailPriceImprovement()} starts, from the message's start.
     */
    public static final int RETAIL_PRICE_IMPROVEMENT_OFFSET = 8;

    private final TextView stockSymbolLongView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetailPriceImprovementMessage() {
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
     * Stock symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockSymbolLong() {
        return stockSymbolLongView.wrap(buffer, offset + STOCK_SYMBOL_LONG_OFFSET);
    }

    /**
     * Stock symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockSymbolLongRaw() {
        return Codec.getLongBE(buffer, offset + STOCK_SYMBOL_LONG_OFFSET);
    }

    /**
     * Retail Price Improvement
     *
     * @return the value, or null when the protocol declares none for {@link #retailPriceImprovementRaw()}
     */
    public RetailPriceImprovement retailPriceImprovement() {
        return RetailPriceImprovement.get(retailPriceImprovementRaw());
    }

    /**
     * Retail Price Improvement
     *
     * @return the value as it was sent
     */
    public char retailPriceImprovementRaw() {
        return (char) (buffer.getByte(offset + RETAIL_PRICE_IMPROVEMENT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockSymbolLong=").append(stockSymbolLong());
        RetailPriceImprovement retailPriceImprovement = retailPriceImprovement();
        if (retailPriceImprovement == null) {
            builder.append(", retailPriceImprovement=").append(retailPriceImprovementRaw());
        }
        else {
            builder.append(", retailPriceImprovement=").append(retailPriceImprovement.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
