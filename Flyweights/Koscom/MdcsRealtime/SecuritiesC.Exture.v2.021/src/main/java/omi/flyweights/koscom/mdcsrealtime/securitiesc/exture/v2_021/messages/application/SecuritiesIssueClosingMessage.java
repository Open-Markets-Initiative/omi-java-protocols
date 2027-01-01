package omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums.ClosingPriceTypeCode;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesc.exture.v2_021.types.TextView;

/**
 * Represents the SecuritiesIssueClosingMessage message from the SecuritiesC protocol.
 *
 * <p>
 * Securities Issue Closing. Per-issue closing event for KOSPI/KOSDAQ/KONEX.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesIssueClosingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Issue Closing Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 107;

    /**
     * Where {@link #messageSequenceNumber()} starts, from the message's start.
     */
    public static final int MESSAGE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 8;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 10;

    /**
     * Where {@link #aDesignatedNumberForAnIssue()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET = 22;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 28;

    /**
     * Where {@link #closingPriceTypeCode()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_TYPE_CODE_OFFSET = 39;

    /**
     * Where {@link #closingPriceWeightedStockPriceAverage()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_WEIGHTED_STOCK_PRICE_AVERAGE_OFFSET = 62;

    /**
     * Where {@link #closingPriceBasePriceOfBuyIn()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_BASE_PRICE_OF_BUY_IN_OFFSET = 73;

    /**
     * Where {@link #closingPriceUpperLimitOfBuyIn()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_UPPER_LIMIT_OF_BUY_IN_OFFSET = 84;

    /**
     * Where {@link #closingPriceLowerLimitOfBuyIn()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_LOWER_LIMIT_OF_BUY_IN_OFFSET = 95;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 106;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView closingPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView closingPriceWeightedStockPriceAverageView = new TextView(11, (byte) '0', true, false);

    private final TextView closingPriceBasePriceOfBuyInView = new TextView(11, (byte) '0', true, false);

    private final TextView closingPriceUpperLimitOfBuyInView = new TextView(11, (byte) '0', true, false);

    private final TextView closingPriceLowerLimitOfBuyInView = new TextView(11, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesIssueClosingMessage() {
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
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long messageSequenceNumber() {
        return Codec.getDigits(buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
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
     * Closing price on the day's regular session.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView closingPrice() {
        return closingPriceView.wrap(buffer, offset + CLOSING_PRICE_OFFSET);
    }

    /**
     * 1: Closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     *
     * @return the value, or null when the protocol declares none for {@link #closingPriceTypeCodeRaw()}
     */
    public ClosingPriceTypeCode closingPriceTypeCode() {
        return ClosingPriceTypeCode.get(closingPriceTypeCodeRaw());
    }

    /**
     * 1: Closing price 2: Quotation 3: No Trades 4: Quotation of an Issue of which base price is settled with a today's single price.
     *
     * @return the value as it was sent
     */
    public char closingPriceTypeCodeRaw() {
        return (char) (buffer.getByte(offset + CLOSING_PRICE_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * - Weighted Average is calculated by adding up an issue's aggregated market value, which is part of a certain index or markets, and dividing it with the total shares listed. - Weighted Stock Price Aver.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView closingPriceWeightedStockPriceAverage() {
        return closingPriceWeightedStockPriceAverageView.wrap(buffer, offset + CLOSING_PRICE_WEIGHTED_STOCK_PRICE_AVERAGE_OFFSET);
    }

    /**
     * Closing Price_Base Price of Buy-In.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView closingPriceBasePriceOfBuyIn() {
        return closingPriceBasePriceOfBuyInView.wrap(buffer, offset + CLOSING_PRICE_BASE_PRICE_OF_BUY_IN_OFFSET);
    }

    /**
     * Closing Price_Upper Limit of Buy-In.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView closingPriceUpperLimitOfBuyIn() {
        return closingPriceUpperLimitOfBuyInView.wrap(buffer, offset + CLOSING_PRICE_UPPER_LIMIT_OF_BUY_IN_OFFSET);
    }

    /**
     * Closing Price_Lower Limit of Buy-In.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView closingPriceLowerLimitOfBuyIn() {
        return closingPriceLowerLimitOfBuyInView.wrap(buffer, offset + CLOSING_PRICE_LOWER_LIMIT_OF_BUY_IN_OFFSET);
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
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", boardId=").append(boardId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssue=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
        builder.append(", closingPrice=").append(closingPrice());
        ClosingPriceTypeCode closingPriceTypeCode = closingPriceTypeCode();
        if (closingPriceTypeCode == null) {
            builder.append(", closingPriceTypeCode=").append(closingPriceTypeCodeRaw());
        }
        else {
            builder.append(", closingPriceTypeCode=").append(closingPriceTypeCode.name());
        }
        builder.append(", closingPriceWeightedStockPriceAverage=").append(closingPriceWeightedStockPriceAverage());
        builder.append(", closingPriceBasePriceOfBuyIn=").append(closingPriceBasePriceOfBuyIn());
        builder.append(", closingPriceUpperLimitOfBuyIn=").append(closingPriceUpperLimitOfBuyIn());
        builder.append(", closingPriceLowerLimitOfBuyIn=").append(closingPriceLowerLimitOfBuyIn());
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
