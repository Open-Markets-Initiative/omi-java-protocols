package omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.messages.application;

import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.enums.BuySideRpiExchanges;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.enums.SellSideRpiExchanges;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.types.Codec;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.types.Message;
import omi.flyweights.nasdaq.nsmequities.basicplus.itch.v1_0.types.TextView;

/**
 * Represents the RetailPriceImprovementMessage message from the BasicPlus protocol.
 *
 * <p>
 * Indicates a retail interest indication of the Bid, Ask or both the Bid and Ask for Nasdaq-listed securities. Populated for the Nasdaq Texas market only.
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
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 8;

    /**
     * Where {@link #buySideRpiExchanges()} starts, from the message's start.
     */
    public static final int BUY_SIDE_RPI_EXCHANGES_OFFSET = 16;

    /**
     * Where {@link #sellSideRpiExchanges()} starts, from the message's start.
     */
    public static final int SELL_SIDE_RPI_EXCHANGES_OFFSET = 17;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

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
     * Timestamp represented in nanoseconds since Epoch 1/1/1970, 00:00:00 UTC.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the execution system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the execution system.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockRaw() {
        return Codec.getLongBE(buffer, offset + STOCK_OFFSET);
    }

    /**
     * The Exchange(s) of buy-side RPI the information is relative to (Appendix E).
     *
     * @return the value, or null when the protocol declares none for {@link #buySideRpiExchangesRaw()}
     */
    public BuySideRpiExchanges buySideRpiExchanges() {
        return BuySideRpiExchanges.get(buySideRpiExchangesRaw());
    }

    /**
     * The Exchange(s) of buy-side RPI the information is relative to (Appendix E).
     *
     * @return the value as it was sent
     */
    public short buySideRpiExchangesRaw() {
        return (short) (buffer.getByte(offset + BUY_SIDE_RPI_EXCHANGES_OFFSET) & 0xFF);
    }

    /**
     * The Exchange(s) of sell-side RPI the information is relative to (Appendix E).
     *
     * @return the value, or null when the protocol declares none for {@link #sellSideRpiExchangesRaw()}
     */
    public SellSideRpiExchanges sellSideRpiExchanges() {
        return SellSideRpiExchanges.get(sellSideRpiExchangesRaw());
    }

    /**
     * The Exchange(s) of sell-side RPI the information is relative to (Appendix E).
     *
     * @return the value as it was sent
     */
    public short sellSideRpiExchangesRaw() {
        return (short) (buffer.getByte(offset + SELL_SIDE_RPI_EXCHANGES_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", stock=").append(stock());
        BuySideRpiExchanges buySideRpiExchanges = buySideRpiExchanges();
        if (buySideRpiExchanges == null) {
            builder.append(", buySideRpiExchanges=").append(buySideRpiExchangesRaw());
        }
        else {
            builder.append(", buySideRpiExchanges=").append(buySideRpiExchanges.name());
        }
        SellSideRpiExchanges sellSideRpiExchanges = sellSideRpiExchanges();
        if (sellSideRpiExchanges == null) {
            builder.append(", sellSideRpiExchanges=").append(sellSideRpiExchangesRaw());
        }
        else {
            builder.append(", sellSideRpiExchanges=").append(sellSideRpiExchanges.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
