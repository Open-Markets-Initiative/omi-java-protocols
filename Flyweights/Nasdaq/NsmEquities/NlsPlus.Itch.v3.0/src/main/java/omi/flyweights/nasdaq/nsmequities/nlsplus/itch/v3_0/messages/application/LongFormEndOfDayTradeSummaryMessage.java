package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.messages.application;

import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums.MarketCategory;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.Codec;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.Message;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.types.TextView;

/**
 * Represents the LongFormEndOfDayTradeSummaryMessage message from the NlsPlus protocol.
 *
 * <p>
 * End of Day Trade Summary carrying eight byte prices.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LongFormEndOfDayTradeSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Long Form End Of Day Trade Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 49;

    /**
     * Where {@link #issueSymbol()} starts, from the message's start.
     */
    public static final int ISSUE_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #marketCategory()} starts, from the message's start.
     */
    public static final int MARKET_CATEGORY_OFFSET = 8;

    /**
     * Where {@link #consolidatedHighPriceLong()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_LONG_OFFSET = 9;

    /**
     * The decimal places of {@link #consolidatedHighPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_HIGH_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #consolidatedLowPriceLong()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_LOW_PRICE_LONG_OFFSET = 17;

    /**
     * The decimal places of {@link #consolidatedLowPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_LOW_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #consolidatedClosingPriceLong()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_CLOSING_PRICE_LONG_OFFSET = 25;

    /**
     * The decimal places of {@link #consolidatedClosingPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_CLOSING_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #consolidatedVolume()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_VOLUME_OFFSET = 33;

    /**
     * Where {@link #consolidatedOpenPriceLong()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_OPEN_PRICE_LONG_OFFSET = 41;

    /**
     * The decimal places of {@link #consolidatedOpenPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_OPEN_PRICE_LONG_DECIMALS = 4;

    private final TextView issueSymbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LongFormEndOfDayTradeSummaryMessage() {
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
     * Denotes the Nasdaq-assigned issue symbol of the security for which the trade report is being generated
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueSymbol() {
        return issueSymbolView.wrap(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Denotes the Nasdaq-assigned issue symbol of the security for which the trade report is being generated
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueSymbolRaw() {
        return Codec.getLongBE(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Indicates the listing market or listing market tier for the issue
     *
     * @return the value, or null when the protocol declares none for {@link #marketCategoryRaw()}
     */
    public MarketCategory marketCategory() {
        return MarketCategory.get(marketCategoryRaw());
    }

    /**
     * Indicates the listing market or listing market tier for the issue
     *
     * @return the value as it was sent
     */
    public char marketCategoryRaw() {
        return (char) (buffer.getByte(offset + MARKET_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * The consolidated high price for the issue for the trading day
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_HIGH_PRICE_LONG_DECIMALS
     */
    public long consolidatedHighPriceLong() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_HIGH_PRICE_LONG_OFFSET);
    }

    /**
     * The consolidated low price for the issue for the trading day
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_LOW_PRICE_LONG_DECIMALS
     */
    public long consolidatedLowPriceLong() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_LOW_PRICE_LONG_OFFSET);
    }

    /**
     * The consolidated closing price for the issue for the trading day
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_CLOSING_PRICE_LONG_DECIMALS
     */
    public long consolidatedClosingPriceLong() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_CLOSING_PRICE_LONG_OFFSET);
    }

    /**
     * Reflects the volume for the Issue Symbol as reported on the consolidated market data feed at the time the trade message was generated
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long consolidatedVolume() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_VOLUME_OFFSET);
    }

    /**
     * The consolidated opening price for the issue for the trading day
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_OPEN_PRICE_LONG_DECIMALS
     */
    public long consolidatedOpenPriceLong() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_OPEN_PRICE_LONG_OFFSET);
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
        builder.append(", consolidatedHighPriceLong=").append(Long.toUnsignedString(consolidatedHighPriceLong()));
        builder.append(", consolidatedLowPriceLong=").append(Long.toUnsignedString(consolidatedLowPriceLong()));
        builder.append(", consolidatedClosingPriceLong=").append(Long.toUnsignedString(consolidatedClosingPriceLong()));
        builder.append(", consolidatedVolume=").append(Long.toUnsignedString(consolidatedVolume()));
        builder.append(", consolidatedOpenPriceLong=").append(Long.toUnsignedString(consolidatedOpenPriceLong()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
