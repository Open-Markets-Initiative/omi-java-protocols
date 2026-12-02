package omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.messages.application;

import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.enums.ListingMarket;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.Codec;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.Flyweight;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.Message;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.TextView;

/**
 * Represents the SymbolInformationMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * Reference data for each symbol that may be traded
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 10;

    /**
     * Where {@link #listingMarket()} starts, from the message's start.
     */
    public static final int LISTING_MARKET_OFFSET = 21;

    /**
     * Where {@link #boardLotSize()} starts, from the message's start.
     */
    public static final int BOARD_LOT_SIZE_OFFSET = 22;

    private final TextView symbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolInformationMessage() {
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
     * Nanoseconds Since Epoch (UTC)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Symbol Index
     *
     * @return the value
     */
    public int symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Stock Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Code identifying the primary listing market
     *
     * @return the value, or null when the protocol declares none for {@link #listingMarketRaw()}
     */
    public ListingMarket listingMarket() {
        return ListingMarket.get(listingMarketRaw());
    }

    /**
     * Code identifying the primary listing market
     *
     * @return the value as it was sent
     */
    public char listingMarketRaw() {
        return (char) (buffer.getByte(offset + LISTING_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Board Lot Size in Shares
     *
     * @return the value
     */
    public long boardLotSize() {
        return Codec.getIntLE(buffer, offset + BOARD_LOT_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", symbol=").append(symbol());
        ListingMarket listingMarket = listingMarket();
        if (listingMarket == null) {
            builder.append(", listingMarket=").append(listingMarketRaw());
        }
        else {
            builder.append(", listingMarket=").append(listingMarket.name());
        }
        builder.append(", boardLotSize=").append(boardLotSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
