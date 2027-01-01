package omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums.ClosingPriceTradingInThePreOpeningMarket;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums.TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.TextView;

/**
 * Represents the SecuritiesEquitiesChangesOfBatchDataMessage message from the SecuritiesC protocol.
 *
 * <p>
 * Equities Changes of Batch data. Mid-day updates to issue-level batch reference fields.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesEquitiesChangesOfBatchDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Equities Changes Of Batch Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 124;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 0;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 2;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 14;

    /**
     * Where {@link #disclosingDataTypeCode()} starts, from the message's start.
     */
    public static final int DISCLOSING_DATA_TYPE_CODE_OFFSET = 20;

    /**
     * Where {@link #basePrice()} starts, from the message's start.
     */
    public static final int BASE_PRICE_OFFSET = 23;

    /**
     * Where {@link #upperLimitPrice()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_PRICE_OFFSET = 34;

    /**
     * Where {@link #lowerLimitPrice()} starts, from the message's start.
     */
    public static final int LOWER_LIMIT_PRICE_OFFSET = 45;

    /**
     * Where {@link #appraisedPrice()} starts, from the message's start.
     */
    public static final int APPRAISED_PRICE_OFFSET = 56;

    /**
     * Where {@link #highestOrderPrice()} starts, from the message's start.
     */
    public static final int HIGHEST_ORDER_PRICE_OFFSET = 67;

    /**
     * Where {@link #lowestOrderPrice()} starts, from the message's start.
     */
    public static final int LOWEST_ORDER_PRICE_OFFSET = 78;

    /**
     * Where {@link #typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice()} starts, from the message's start.
     */
    public static final int TYPE_CODE_FOR_AN_ISSUE_OF_WHICH_BASE_PRICE_IS_SETTLED_WITH_A_TODAYS_SINGLE_PRICE_OFFSET = 89;

    /**
     * Where {@link #rightsTypeCode()} starts, from the message's start.
     */
    public static final int RIGHTS_TYPE_CODE_OFFSET = 90;

    /**
     * Where {@link #parValueTypeCode()} starts, from the message's start.
     */
    public static final int PAR_VALUE_TYPE_CODE_OFFSET = 92;

    /**
     * Where {@link #lotSizes()} starts, from the message's start.
     */
    public static final int LOT_SIZES_OFFSET = 94;

    /**
     * Where {@link #numberOfListedShares()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LISTED_SHARES_OFFSET = 105;

    /**
     * Where {@link #designation()} starts, from the message's start.
     */
    public static final int DESIGNATION_OFFSET = 121;

    /**
     * Where {@link #closingPriceTradingInThePreOpeningMarket()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_TRADING_IN_THE_PRE_OPENING_MARKET_OFFSET = 122;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 123;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView disclosingDataTypeCodeView = new TextView(3, (byte) ' ', false, true);

    private final TextView basePriceView = new TextView(11, (byte) '0', true, false);

    private final TextView upperLimitPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView lowerLimitPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView appraisedPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView highestOrderPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView lowestOrderPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView rightsTypeCodeView = new TextView(2, (byte) ' ', false, true);

    private final TextView parValueTypeCodeView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesEquitiesChangesOfBatchDataMessage() {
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
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boardId() {
        return boardIdView.wrap(buffer, offset + BOARD_ID_OFFSET);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardIdRaw() {
        return (Codec.getShortBE(buffer, offset + BOARD_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * ISIN Code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView isinCode() {
        return isinCodeView.wrap(buffer, offset + ISIN_CODE_OFFSET);
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
    }

    /**
     * A data type code indicating a Batch data change and imposing/lifting sanctions to/from member firm.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView disclosingDataTypeCode() {
        return disclosingDataTypeCodeView.wrap(buffer, offset + DISCLOSING_DATA_TYPE_CODE_OFFSET);
    }

    /**
     * A data type code indicating a Batch data change and imposing/lifting sanctions to/from member firm.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long disclosingDataTypeCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + DISCLOSING_DATA_TYPE_CODE_OFFSET);
    }

    /**
     * A base price of a day. A base price to calculate a upper/lower price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basePrice() {
        return basePriceView.wrap(buffer, offset + BASE_PRICE_OFFSET);
    }

    /**
     * A price adding up the price limit to the base price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView upperLimitPrice() {
        return upperLimitPriceView.wrap(buffer, offset + UPPER_LIMIT_PRICE_OFFSET);
    }

    /**
     * A price subtracting the price limit from the base price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lowerLimitPrice() {
        return lowerLimitPriceView.wrap(buffer, offset + LOWER_LIMIT_PRICE_OFFSET);
    }

    /**
     * An appraised price is a base price of an Issue of which base price is settled with today's single price, and it determines an upper/lower limit price for its opening price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView appraisedPrice() {
        return appraisedPriceView.wrap(buffer, offset + APPRAISED_PRICE_OFFSET);
    }

    /**
     * An upper limit price of an issue of which base price is settled with today's single price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView highestOrderPrice() {
        return highestOrderPriceView.wrap(buffer, offset + HIGHEST_ORDER_PRICE_OFFSET);
    }

    /**
     * An lower limit price of an issue of which base price is settled with today's single price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lowestOrderPrice() {
        return lowestOrderPriceView.wrap(buffer, offset + LOWEST_ORDER_PRICE_OFFSET);
    }

    /**
     * When a company implements a right/bonus issue or an issue is suspended in the long-term, such issue will use an opening price as a base price instead of closing price. Y/N refers to yes/no to this dec.
     *
     * @return the value, or null when the protocol declares none for {@link #typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceRaw()}
     */
    public TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice() {
        return TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice.get(typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceRaw());
    }

    /**
     * When a company implements a right/bonus issue or an issue is suspended in the long-term, such issue will use an opening price as a base price instead of closing price. Y/N refers to yes/no to this dec.
     *
     * @return the value as it was sent
     */
    public char typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceRaw() {
        return (char) (buffer.getByte(offset + TYPE_CODE_FOR_AN_ISSUE_OF_WHICH_BASE_PRICE_IS_SETTLED_WITH_A_TODAYS_SINGLE_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Rights Type Code (spot) is the same as adjustment code (derivatives) 00: N/A 01: Ex-rights 02: Ex-dividends 03: Ex-distribution 04: Ex-rights and Ex-dividends 05: Interim(quarterly) ex-dividend 06: In.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rightsTypeCode() {
        return rightsTypeCodeView.wrap(buffer, offset + RIGHTS_TYPE_CODE_OFFSET);
    }

    /**
     * Rights Type Code (spot) is the same as adjustment code (derivatives) 00: N/A 01: Ex-rights 02: Ex-dividends 03: Ex-distribution 04: Ex-rights and Ex-dividends 05: Interim(quarterly) ex-dividend 06: In.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rightsTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + RIGHTS_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * 00: N/A 01: Split at par value 02: Consolidation at par value 03: Stock split 04: Reverse stock split 99: Others.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView parValueTypeCode() {
        return parValueTypeCodeView.wrap(buffer, offset + PAR_VALUE_TYPE_CODE_OFFSET);
    }

    /**
     * 00: N/A 01: Split at par value 02: Consolidation at par value 03: Stock split 04: Reverse stock split 99: Others.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long parValueTypeCodeRaw() {
        return (Codec.getShortBE(buffer, offset + PAR_VALUE_TYPE_CODE_OFFSET) & 0xFFFFL);
    }

    /**
     * A lot size is an unit of a quote for a financial issue traded on an exchange. The quotes should be submitted with integer multiples.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lotSizes() {
        return Codec.getDigits(buffer, offset + LOT_SIZES_OFFSET, 11);
    }

    /**
     * Number of listed shares.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfListedShares() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_LISTED_SHARES_OFFSET, 16);
    }

    /**
     * Information whether it is a designated issue for administration, liquidation trade, feverish issue in the short-term and issue with super low liquidity.
     *
     * @return the character
     */
    public char designation() {
        return (char) (buffer.getByte(offset + DESIGNATION_OFFSET) & 0xFF);
    }

    /**
     * Y/N to a Closing Price Trading in the Pre-opening Market.
     *
     * @return the value, or null when the protocol declares none for {@link #closingPriceTradingInThePreOpeningMarketRaw()}
     */
    public ClosingPriceTradingInThePreOpeningMarket closingPriceTradingInThePreOpeningMarket() {
        return ClosingPriceTradingInThePreOpeningMarket.get(closingPriceTradingInThePreOpeningMarketRaw());
    }

    /**
     * Y/N to a Closing Price Trading in the Pre-opening Market.
     *
     * @return the value as it was sent
     */
    public char closingPriceTradingInThePreOpeningMarketRaw() {
        return (char) (buffer.getByte(offset + CLOSING_PRICE_TRADING_IN_THE_PRE_OPENING_MARKET_OFFSET) & 0xFF);
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value, or null when the protocol declares none for {@link #endKeywordRaw()}
     */
    public EndKeyword endKeyword() {
        return EndKeyword.get(endKeywordRaw());
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the value as it was sent
     */
    public short endKeywordRaw() {
        return (short) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("boardId=").append(boardId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", disclosingDataTypeCode=").append(disclosingDataTypeCode());
        builder.append(", basePrice=").append(basePrice());
        builder.append(", upperLimitPrice=").append(upperLimitPrice());
        builder.append(", lowerLimitPrice=").append(lowerLimitPrice());
        builder.append(", appraisedPrice=").append(appraisedPrice());
        builder.append(", highestOrderPrice=").append(highestOrderPrice());
        builder.append(", lowestOrderPrice=").append(lowestOrderPrice());
        TypeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice = typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice();
        if (typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice == null) {
            builder.append(", typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice=").append(typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePriceRaw());
        }
        else {
            builder.append(", typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice=").append(typeCodeForAnIssueOfWhichBasePriceIsSettledWithATodaysSinglePrice.name());
        }
        builder.append(", rightsTypeCode=").append(rightsTypeCode());
        builder.append(", parValueTypeCode=").append(parValueTypeCode());
        builder.append(", lotSizes=");
        Codec.appendText(builder, buffer, offset + LOT_SIZES_OFFSET, 11);
        builder.append(", numberOfListedShares=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_LISTED_SHARES_OFFSET, 16);
        builder.append(", designation=").append(designation());
        ClosingPriceTradingInThePreOpeningMarket closingPriceTradingInThePreOpeningMarket = closingPriceTradingInThePreOpeningMarket();
        if (closingPriceTradingInThePreOpeningMarket == null) {
            builder.append(", closingPriceTradingInThePreOpeningMarket=").append(closingPriceTradingInThePreOpeningMarketRaw());
        }
        else {
            builder.append(", closingPriceTradingInThePreOpeningMarket=").append(closingPriceTradingInThePreOpeningMarket.name());
        }
        EndKeyword endKeyword = endKeyword();
        if (endKeyword == null) {
            builder.append(", endKeyword=").append(endKeywordRaw());
        }
        else {
            builder.append(", endKeyword=").append(endKeyword.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
