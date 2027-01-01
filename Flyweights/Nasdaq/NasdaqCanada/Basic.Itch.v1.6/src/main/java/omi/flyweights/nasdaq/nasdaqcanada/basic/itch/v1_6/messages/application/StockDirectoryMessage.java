package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.messages.application;

import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums.Currency;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums.ListingMarket;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Codec;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Flyweight;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.Message;
import omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.types.TextView;

/**
 * Represents the StockDirectoryMessage message from the Basic protocol.
 *
 * <p>
 * Disseminated at the start of each trading day for all active symbols in the Nasdaq Execution system.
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
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 0;

    /**
     * Where {@link #stockSymbol()} starts, from the message's start.
     */
    public static final int STOCK_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #stockDisplayName()} starts, from the message's start.
     */
    public static final int STOCK_DISPLAY_NAME_OFFSET = 18;

    /**
     * Where {@link #listingMarket()} starts, from the message's start.
     */
    public static final int LISTING_MARKET_OFFSET = 58;

    /**
     * Where {@link #boardLotSize()} starts, from the message's start.
     */
    public static final int BOARD_LOT_SIZE_OFFSET = 59;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 63;

    private final TextView stockSymbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView stockDisplayNameView = new TextView(40, (byte) ' ', false, true);

    private final TextView boardLotSizeView = new TextView(4, (byte) ' ', false, true);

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
     * Denotes the time stamp of the Nasdaq Canada trading book that generated the quote message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timeStamp() {
        return Codec.getLongBE(buffer, offset + TIME_STAMP_OFFSET);
    }

    /**
     * Denotes the Nasdaq Canada stock identifier for which the QBBO quotation message is being generated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockSymbol() {
        return stockSymbolView.wrap(buffer, offset + STOCK_SYMBOL_OFFSET);
    }

    /**
     * 1*40 Printable ASCII; no default
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stockDisplayName() {
        return stockDisplayNameView.wrap(buffer, offset + STOCK_DISPLAY_NAME_OFFSET);
    }

    /**
     * Indicates the primary listing market for the stock.
     *
     * @return the value, or null when the protocol declares none for {@link #listingMarketRaw()}
     */
    public ListingMarket listingMarket() {
        return ListingMarket.get(listingMarketRaw());
    }

    /**
     * Indicates the primary listing market for the stock.
     *
     * @return the value as it was sent
     */
    public char listingMarketRaw() {
        return (char) (buffer.getByte(offset + LISTING_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Denotes the Board Lot Size of the Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boardLotSize() {
        return boardLotSizeView.wrap(buffer, offset + BOARD_LOT_SIZE_OFFSET);
    }

    /**
     * Denotes the Board Lot Size of the Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardLotSizeRaw() {
        return (Codec.getIntBE(buffer, offset + BOARD_LOT_SIZE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Denotes the Currency of the Symbol
     *
     * @return the value, or null when the protocol declares none for {@link #currencyRaw()}
     */
    public Currency currency() {
        return Currency.get(currencyRaw());
    }

    /**
     * Denotes the Currency of the Symbol
     *
     * @return the value as it was sent
     */
    public char currencyRaw() {
        return (char) (buffer.getByte(offset + CURRENCY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeStamp=").append(Long.toUnsignedString(timeStamp()));
        builder.append(", stockSymbol=").append(stockSymbol());
        builder.append(", stockDisplayName=").append(stockDisplayName());
        ListingMarket listingMarket = listingMarket();
        if (listingMarket == null) {
            builder.append(", listingMarket=").append(listingMarketRaw());
        }
        else {
            builder.append(", listingMarket=").append(listingMarket.name());
        }
        builder.append(", boardLotSize=").append(boardLotSize());
        Currency currency = currency();
        if (currency == null) {
            builder.append(", currency=").append(currencyRaw());
        }
        else {
            builder.append(", currency=").append(currency.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
