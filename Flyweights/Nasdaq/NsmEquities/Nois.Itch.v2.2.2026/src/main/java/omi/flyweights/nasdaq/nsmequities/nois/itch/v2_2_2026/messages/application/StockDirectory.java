package omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2026.messages.application;

import omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2026.enums.IssueClassification;
import omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2026.enums.MarketCategory;
import omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2026.enums.RoundLotsOnly;
import omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2026.types.Codec;
import omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2026.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2026.types.Message;
import omi.flyweights.nasdaq.nsmequities.nois.itch.v2_2_2026.types.TextView;

/**
 * Represents the StockDirectory message from the Nois protocol.
 *
 * <p>
 * At the start of each trading day, Nasdaq disseminates stock directory messages for all active symbols in the Nasdaq execution system.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StockDirectory extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stock Directory";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #marketCategory()} starts, from the message's start.
     */
    public static final int MARKET_CATEGORY_OFFSET = 8;

    /**
     * Where {@link #rfu()} starts, from the message's start.
     */
    public static final int RFU_OFFSET = 9;

    /**
     * Where {@link #roundLotSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_SIZE_OFFSET = 10;

    /**
     * Where {@link #roundLotsOnly()} starts, from the message's start.
     */
    public static final int ROUND_LOTS_ONLY_OFFSET = 16;

    /**
     * Where {@link #issueClassification()} starts, from the message's start.
     */
    public static final int ISSUE_CLASSIFICATION_OFFSET = 17;

    /**
     * Where {@link #issueSubType()} starts, from the message's start.
     */
    public static final int ISSUE_SUB_TYPE_OFFSET = 18;

    private final TextView symbolView = new TextView(8, (byte) ' ', false, true);

    private final TextView issueSubTypeView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StockDirectory() {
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
     * Denotes the security symbol for the issue in the NASDAQ execution system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Denotes the security symbol for the issue in the NASDAQ execution system.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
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
     * Reserved for future use
     *
     * @return the character
     */
    public char rfu() {
        return (char) (buffer.getByte(offset + RFU_OFFSET) & 0xFF);
    }

    /**
     * Indicates the number of shares that represent a round lot for the issue
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long roundLotSize() {
        return Codec.getDigits(buffer, offset + ROUND_LOT_SIZE_OFFSET, 6);
    }

    /**
     * Indicates if Nasdaq system limits order entry for issue
     *
     * @return the value, or null when the protocol declares none for {@link #roundLotsOnlyRaw()}
     */
    public RoundLotsOnly roundLotsOnly() {
        return RoundLotsOnly.get(roundLotsOnlyRaw());
    }

    /**
     * Indicates if Nasdaq system limits order entry for issue
     *
     * @return the value as it was sent
     */
    public char roundLotsOnlyRaw() {
        return (char) (buffer.getByte(offset + ROUND_LOTS_ONLY_OFFSET) & 0xFF);
    }

    /**
     * Identifies the security class for the issues as assigned by Nasdaq. See Appendix for allowable values
     *
     * @return the value, or null when the protocol declares none for {@link #issueClassificationRaw()}
     */
    public IssueClassification issueClassification() {
        return IssueClassification.get(issueClassificationRaw());
    }

    /**
     * Identifies the security class for the issues as assigned by Nasdaq. See Appendix for allowable values
     *
     * @return the value as it was sent
     */
    public char issueClassificationRaw() {
        return (char) (buffer.getByte(offset + ISSUE_CLASSIFICATION_OFFSET) & 0xFF);
    }

    /**
     * Identifies the security sub-type for the issue as assigned by Nasdaq. See Appendix for allowable values.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueSubType() {
        return issueSubTypeView.wrap(buffer, offset + ISSUE_SUB_TYPE_OFFSET);
    }

    /**
     * Identifies the security sub-type for the issue as assigned by Nasdaq. See Appendix for allowable values.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueSubTypeRaw() {
        return (Codec.getShortBE(buffer, offset + ISSUE_SUB_TYPE_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        MarketCategory marketCategory = marketCategory();
        if (marketCategory == null) {
            builder.append(", marketCategory=").append(marketCategoryRaw());
        }
        else {
            builder.append(", marketCategory=").append(marketCategory.name());
        }
        builder.append(", rfu=").append(rfu());
        builder.append(", roundLotSize=");
        Codec.appendText(builder, buffer, offset + ROUND_LOT_SIZE_OFFSET, 6);
        RoundLotsOnly roundLotsOnly = roundLotsOnly();
        if (roundLotsOnly == null) {
            builder.append(", roundLotsOnly=").append(roundLotsOnlyRaw());
        }
        else {
            builder.append(", roundLotsOnly=").append(roundLotsOnly.name());
        }
        IssueClassification issueClassification = issueClassification();
        if (issueClassification == null) {
            builder.append(", issueClassification=").append(issueClassificationRaw());
        }
        else {
            builder.append(", issueClassification=").append(issueClassification.name());
        }
        builder.append(", issueSubType=").append(issueSubType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
