package omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.groups;

import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.enums.MarketIdOfTheClose;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.types.Codec;
import omi.flyweights.nyse.nyseequities.bqt.xdp.v2_1_a.types.Flyweight;

/**
 * One entry of Close Price.
 *
 * <p>
 * Market ID/Closing Price pairs
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ClosePriceEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #marketIdOfTheClose()} starts, from the entry's start.
     */
    public static final int MARKET_ID_OF_THE_CLOSE_OFFSET = 0;

    /**
     * Where {@link #close()} starts, from the entry's start.
     */
    public static final int CLOSE_OFFSET = 2;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ClosePriceEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * The ID of the Originating Market
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdOfTheCloseRaw()}
     */
    public MarketIdOfTheClose marketIdOfTheClose() {
        return MarketIdOfTheClose.get(marketIdOfTheCloseRaw());
    }

    /**
     * The ID of the Originating Market
     *
     * @return the value as it was sent
     */
    public int marketIdOfTheCloseRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OF_THE_CLOSE_OFFSET) & 0xFFFF;
    }

    /**
     * The Closing price of the stock for the day
     *
     * @return the value
     */
    public long close() {
        return Codec.getIntLE(buffer, offset + CLOSE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        MarketIdOfTheClose marketIdOfTheClose = marketIdOfTheClose();
        if (marketIdOfTheClose == null) {
            builder.append("marketIdOfTheClose=").append(marketIdOfTheCloseRaw());
        }
        else {
            builder.append("marketIdOfTheClose=").append(marketIdOfTheClose.name());
        }
        builder.append(", close=").append(close());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
