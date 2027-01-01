package omi.flyweights.bruceats.bruceequities.depthofbook.itch.v3_3.messages.application;

import omi.flyweights.bruceats.bruceequities.depthofbook.itch.v3_3.enums.Authenticity;
import omi.flyweights.bruceats.bruceequities.depthofbook.itch.v3_3.enums.MarketCategory;
import omi.flyweights.bruceats.bruceequities.depthofbook.itch.v3_3.types.Codec;
import omi.flyweights.bruceats.bruceequities.depthofbook.itch.v3_3.types.Flyweight;
import omi.flyweights.bruceats.bruceequities.depthofbook.itch.v3_3.types.Message;
import omi.flyweights.bruceats.bruceequities.depthofbook.itch.v3_3.types.TextView;

/**
 * Represents the StockDirectoryMessage message from the DepthOfBook protocol.
 *
 * <p>
 * At the start of each trading session, Bruce ATS disseminates stock directory messages for all active symbols in its trading system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StockDirectoryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stock Directory Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #stockLocate()} starts, from the message's start.
     */
    public static final int STOCK_LOCATE_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 10;

    /**
     * Where {@link #marketCategory()} starts, from the message's start.
     */
    public static final int MARKET_CATEGORY_OFFSET = 18;

    /**
     * Where {@link #roundLotSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_SIZE_OFFSET = 19;

    /**
     * Where {@link #authenticity()} starts, from the message's start.
     */
    public static final int AUTHENTICITY_OFFSET = 23;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StockDirectoryMessage() {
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
     * Always 0
     *
     * @return the value
     */
    public int stockLocate() {
        return Codec.getShortBE(buffer, offset + STOCK_LOCATE_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the Nasdaq execution system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the Nasdaq execution system.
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
     * Indicates Listing market or listing market tier for the issue
     *
     * @return the value, or null when the protocol declares none for {@link #marketCategoryRaw()}
     */
    public MarketCategory marketCategory() {
        return MarketCategory.get(marketCategoryRaw());
    }

    /**
     * Indicates Listing market or listing market tier for the issue
     *
     * @return the value as it was sent
     */
    public char marketCategoryRaw() {
        return (char) (buffer.getByte(offset + MARKET_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Denotes the number of shares that represent a round lot for the issue
     *
     * @return the value
     */
    public long roundLotSize() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Flags whether an issue is treated by Bruce ATS as a live/production symbol or a test symbol
     *
     * @return the value, or null when the protocol declares none for {@link #authenticityRaw()}
     */
    public Authenticity authenticity() {
        return Authenticity.get(authenticityRaw());
    }

    /**
     * Flags whether an issue is treated by Bruce ATS as a live/production symbol or a test symbol
     *
     * @return the value as it was sent
     */
    public char authenticityRaw() {
        return (char) (buffer.getByte(offset + AUTHENTICITY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockLocate=").append(stockLocate());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", stock=").append(stock());
        MarketCategory marketCategory = marketCategory();
        if (marketCategory == null) {
            builder.append(", marketCategory=").append(marketCategoryRaw());
        }
        else {
            builder.append(", marketCategory=").append(marketCategory.name());
        }
        builder.append(", roundLotSize=").append(roundLotSize());
        Authenticity authenticity = authenticity();
        if (authenticity == null) {
            builder.append(", authenticity=").append(authenticityRaw());
        }
        else {
            builder.append(", authenticity=").append(authenticity.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
