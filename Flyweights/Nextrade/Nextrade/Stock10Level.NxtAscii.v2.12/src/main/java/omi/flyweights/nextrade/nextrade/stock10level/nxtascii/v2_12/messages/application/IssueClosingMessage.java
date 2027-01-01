package omi.flyweights.nextrade.nextrade.stock10level.nxtascii.v2_12.messages.application;

import omi.flyweights.nextrade.nextrade.stock10level.nxtascii.v2_12.types.Codec;
import omi.flyweights.nextrade.nextrade.stock10level.nxtascii.v2_12.types.Flyweight;
import omi.flyweights.nextrade.nextrade.stock10level.nxtascii.v2_12.types.Message;
import omi.flyweights.nextrade.nextrade.stock10level.nxtascii.v2_12.types.TextView;

/**
 * Represents the IssueClosingMessage message from the Stock10Level protocol.
 *
 * <p>
 * The data is provided in case of an issue closing per board.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IssueClosingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Issue Closing Message";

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
     * Where {@link #aDesignatedNumberForAnIssueFromKrx()} starts, from the message's start.
     */
    public static final int A_DESIGNATED_NUMBER_FOR_AN_ISSUE_FROM_KRX_OFFSET = 22;

    /**
     * Where {@link #closingPrice()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_OFFSET = 28;

    /**
     * Where {@link #closingPriceTypeCode()} starts, from the message's start.
     */
    public static final int CLOSING_PRICE_TYPE_CODE_OFFSET = 39;

    /**
     * Where {@link #upperLimitPriceOnTheSinglePriceTradeInTheOffHoursSession()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_PRICE_ON_THE_SINGLE_PRICE_TRADE_IN_THE_OFF_HOURS_SESSION_OFFSET = 40;

    /**
     * Where {@link #lowerLimitPriceOnTheSinglePriceTradeInTheOffHoursSession()} starts, from the message's start.
     */
    public static final int LOWER_LIMIT_PRICE_ON_THE_SINGLE_PRICE_TRADE_IN_THE_OFF_HOURS_SESSION_OFFSET = 51;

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

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IssueClosingMessage() {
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
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView boardId() {
        return boardIdView.wrap(buffer, offset + BOARD_ID_OFFSET);
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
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
     * A designated number for each issue on a daily basis from KRX.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssueFromKrx() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_FROM_KRX_OFFSET, 6);
    }

    /**
     * Closing price on the day's regular session. However, for G3 board, the closing price of KRX is set.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long closingPrice() {
        return Codec.getDigits(buffer, offset + CLOSING_PRICE_OFFSET, 11);
    }

    /**
     * 1: Closing price 3: No Trades Closing price type code of NXT is set on each board.
     *
     * @return the character
     */
    public char closingPriceTypeCode() {
        return (char) (buffer.getByte(offset + CLOSING_PRICE_TYPE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Upper Limit Price on the Single Price Trade in the Off-Hours Session.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long upperLimitPriceOnTheSinglePriceTradeInTheOffHoursSession() {
        return Codec.getDigits(buffer, offset + UPPER_LIMIT_PRICE_ON_THE_SINGLE_PRICE_TRADE_IN_THE_OFF_HOURS_SESSION_OFFSET, 11);
    }

    /**
     * Lower Limit Price on the Single Price in the Off-Hours Session.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lowerLimitPriceOnTheSinglePriceTradeInTheOffHoursSession() {
        return Codec.getDigits(buffer, offset + LOWER_LIMIT_PRICE_ON_THE_SINGLE_PRICE_TRADE_IN_THE_OFF_HOURS_SESSION_OFFSET, 11);
    }

    /**
     * Weighted Average is calculated by adding up an issue's aggregated market value, which is part of a certain index or markets, and dividing it with the total shares listed. - Weighted Stock Price Averag.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long closingPriceWeightedStockPriceAverage() {
        return Codec.getDigits(buffer, offset + CLOSING_PRICE_WEIGHTED_STOCK_PRICE_AVERAGE_OFFSET, 11);
    }

    /**
     * Closing Price_Base Price of Buy-In.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long closingPriceBasePriceOfBuyIn() {
        return Codec.getDigits(buffer, offset + CLOSING_PRICE_BASE_PRICE_OF_BUY_IN_OFFSET, 11);
    }

    /**
     * Closing Price_Upper Limit of Buy-In.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long closingPriceUpperLimitOfBuyIn() {
        return Codec.getDigits(buffer, offset + CLOSING_PRICE_UPPER_LIMIT_OF_BUY_IN_OFFSET, 11);
    }

    /**
     * Closing Price_Lower Limit of Buy-In.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long closingPriceLowerLimitOfBuyIn() {
        return Codec.getDigits(buffer, offset + CLOSING_PRICE_LOWER_LIMIT_OF_BUY_IN_OFFSET, 11);
    }

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
     *
     * @return the character
     */
    public char endKeyword() {
        return (char) (buffer.getByte(offset + END_KEYWORD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageSequenceNumber=");
        Codec.appendText(builder, buffer, offset + MESSAGE_SEQUENCE_NUMBER_OFFSET, 8);
        builder.append(", boardId=").append(boardId());
        builder.append(", isinCode=").append(isinCode());
        builder.append(", aDesignatedNumberForAnIssueFromKrx=");
        Codec.appendText(builder, buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_FROM_KRX_OFFSET, 6);
        builder.append(", closingPrice=");
        Codec.appendText(builder, buffer, offset + CLOSING_PRICE_OFFSET, 11);
        builder.append(", closingPriceTypeCode=").append(closingPriceTypeCode());
        builder.append(", upperLimitPriceOnTheSinglePriceTradeInTheOffHoursSession=");
        Codec.appendText(builder, buffer, offset + UPPER_LIMIT_PRICE_ON_THE_SINGLE_PRICE_TRADE_IN_THE_OFF_HOURS_SESSION_OFFSET, 11);
        builder.append(", lowerLimitPriceOnTheSinglePriceTradeInTheOffHoursSession=");
        Codec.appendText(builder, buffer, offset + LOWER_LIMIT_PRICE_ON_THE_SINGLE_PRICE_TRADE_IN_THE_OFF_HOURS_SESSION_OFFSET, 11);
        builder.append(", closingPriceWeightedStockPriceAverage=");
        Codec.appendText(builder, buffer, offset + CLOSING_PRICE_WEIGHTED_STOCK_PRICE_AVERAGE_OFFSET, 11);
        builder.append(", closingPriceBasePriceOfBuyIn=");
        Codec.appendText(builder, buffer, offset + CLOSING_PRICE_BASE_PRICE_OF_BUY_IN_OFFSET, 11);
        builder.append(", closingPriceUpperLimitOfBuyIn=");
        Codec.appendText(builder, buffer, offset + CLOSING_PRICE_UPPER_LIMIT_OF_BUY_IN_OFFSET, 11);
        builder.append(", closingPriceLowerLimitOfBuyIn=");
        Codec.appendText(builder, buffer, offset + CLOSING_PRICE_LOWER_LIMIT_OF_BUY_IN_OFFSET, 11);
        builder.append(", endKeyword=").append(endKeyword());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
