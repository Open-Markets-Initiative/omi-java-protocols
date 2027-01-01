package omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.enums.FinancialStatusIndicator;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.enums.MarketCategory;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.enums.RoundLotsOnly;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.types.Message;
import omi.flyweights.nasdaq.nsmequities.totalview.glimpse.v3_2.types.TextView;

/**
 * Represents the StockDirectoryMessage message from the TotalView protocol.
 *
 * <p>
 * At the start of each GLIMPSE transmission, NASDAQ will disseminate stock directory messages for all symbols in NASDAQ execution system for the current trading day. Please note that the Symbol Directory spin may include halted issues. Firms must process the Trading Action message for current trading state information.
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
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 0;

    /**
     * Where {@link #marketCategory()} starts, from the message's start.
     */
    public static final int MARKET_CATEGORY_OFFSET = 8;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 9;

    /**
     * Where {@link #roundLotSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_SIZE_OFFSET = 10;

    /**
     * Where {@link #roundLotsOnly()} starts, from the message's start.
     */
    public static final int ROUND_LOTS_ONLY_OFFSET = 16;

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
     * The security symbol for which the order is being added.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * The security symbol for which the order is being added.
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
     * Indicates Listing market or listing market tier for the issue.
     *
     * @return the value, or null when the protocol declares none for {@link #marketCategoryRaw()}
     */
    public MarketCategory marketCategory() {
        return MarketCategory.get(marketCategoryRaw());
    }

    /**
     * Indicates Listing market or listing market tier for the issue.
     *
     * @return the value as it was sent
     */
    public char marketCategoryRaw() {
        return (char) (buffer.getByte(offset + MARKET_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * For NASDAQ-listed issues, this field indicates when a firm is not in compliance with NASDAQ continued listing requirements. For NYSE, NYSE Amex, NYSE Arca and BATS issues, this field will also be space-filled. Redistributors should refer to SIAC feeds for code if needed.
     *
     * @return the value, or null when the protocol declares none for {@link #financialStatusIndicatorRaw()}
     */
    public FinancialStatusIndicator financialStatusIndicator() {
        return FinancialStatusIndicator.get(financialStatusIndicatorRaw());
    }

    /**
     * For NASDAQ-listed issues, this field indicates when a firm is not in compliance with NASDAQ continued listing requirements. For NYSE, NYSE Amex, NYSE Arca and BATS issues, this field will also be space-filled. Redistributors should refer to SIAC feeds for code if needed.
     *
     * @return the value as it was sent
     */
    public char financialStatusIndicatorRaw() {
        return (char) (buffer.getByte(offset + FINANCIAL_STATUS_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates the number of shares that represent a round lot for the issue.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long roundLotSize() {
        return Codec.getDigits(buffer, offset + ROUND_LOT_SIZE_OFFSET, 6);
    }

    /**
     * Indicates if NASDAQ system limits order entry for issue.
     *
     * @return the value, or null when the protocol declares none for {@link #roundLotsOnlyRaw()}
     */
    public RoundLotsOnly roundLotsOnly() {
        return RoundLotsOnly.get(roundLotsOnlyRaw());
    }

    /**
     * Indicates if NASDAQ system limits order entry for issue.
     *
     * @return the value as it was sent
     */
    public char roundLotsOnlyRaw() {
        return (char) (buffer.getByte(offset + ROUND_LOTS_ONLY_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stock=").append(stock());
        MarketCategory marketCategory = marketCategory();
        if (marketCategory == null) {
            builder.append(", marketCategory=").append(marketCategoryRaw());
        }
        else {
            builder.append(", marketCategory=").append(marketCategory.name());
        }
        FinancialStatusIndicator financialStatusIndicator = financialStatusIndicator();
        if (financialStatusIndicator == null) {
            builder.append(", financialStatusIndicator=").append(financialStatusIndicatorRaw());
        }
        else {
            builder.append(", financialStatusIndicator=").append(financialStatusIndicator.name());
        }
        builder.append(", roundLotSize=");
        Codec.appendText(builder, buffer, offset + ROUND_LOT_SIZE_OFFSET, 6);
        RoundLotsOnly roundLotsOnly = roundLotsOnly();
        if (roundLotsOnly == null) {
            builder.append(", roundLotsOnly=").append(roundLotsOnlyRaw());
        }
        else {
            builder.append(", roundLotsOnly=").append(roundLotsOnly.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
