package omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_0_2010.messages.application;

import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_0_2010.enums.FinancialStatusIndicator;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_0_2010.enums.MarketCategory;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_0_2010.types.Codec;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_0_2010.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_0_2010.types.Message;
import omi.flyweights.nasdaq.nsmequities.lastsaletradesfilterview.asciiitch.v1_0_2010.types.TextView;

/**
 * Represents the StockDirectoryMessage message from the LastSaleTradesFilterView protocol.
 *
 * <p>
 * At the start of each trading day, NASDAQ disseminates stock directory messages for all active symbols in the NASDAQ system.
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
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #issueSymbol()} starts, from the message's start.
     */
    public static final int ISSUE_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #marketCategory()} starts, from the message's start.
     */
    public static final int MARKET_CATEGORY_OFFSET = 6;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 7;

    private final TextView issueSymbolView = new TextView(6, (byte) ' ', false, true);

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
     * Denotes the NASDAQ-assigned issue symbol of the security for which the trade report is being generated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueSymbol() {
        return issueSymbolView.wrap(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Denotes the NASDAQ-assigned issue symbol of the security for which the trade report is being generated.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Denotes the listing market for the issue.
     *
     * @return the value, or null when the protocol declares none for {@link #marketCategoryRaw()}
     */
    public MarketCategory marketCategory() {
        return MarketCategory.get(marketCategoryRaw());
    }

    /**
     * Denotes the listing market for the issue.
     *
     * @return the value as it was sent
     */
    public char marketCategoryRaw() {
        return (char) (buffer.getByte(offset + MARKET_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * For NASDAQ-listed issues, this field indicates when a firm is not in compliance with NASDAQ continued listing requirements.
     *
     * @return the value, or null when the protocol declares none for {@link #financialStatusIndicatorRaw()}
     */
    public FinancialStatusIndicator financialStatusIndicator() {
        return FinancialStatusIndicator.get(financialStatusIndicatorRaw());
    }

    /**
     * For NASDAQ-listed issues, this field indicates when a firm is not in compliance with NASDAQ continued listing requirements.
     *
     * @return the value as it was sent
     */
    public char financialStatusIndicatorRaw() {
        return (char) (buffer.getByte(offset + FINANCIAL_STATUS_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("issueSymbol=").append(issueSymbol());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
