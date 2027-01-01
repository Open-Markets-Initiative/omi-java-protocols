package omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.messages.application;

import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.Codec;
import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.Flyweight;
import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.Message;
import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.TextView;

/**
 * Represents the TradingActivityBySessionPerAnIssueMessage message from the StockCommon protocol.
 *
 * <p>
 * Trading Activity by session for each issue and market.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingActivityBySessionPerAnIssueMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Activity By Session Per An Issue Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 120;

    /**
     * Where {@link #isinCode()} starts, from the message's start.
     */
    public static final int ISIN_CODE_OFFSET = 0;

    /**
     * Where {@link #totalNumberOfTradableIssuesOnCompetitiveTrading()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_TRADABLE_ISSUES_ON_COMPETITIVE_TRADING_OFFSET = 12;

    /**
     * Where {@link #preMarketAccumulatedTradingVolume()} starts, from the message's start.
     */
    public static final int PRE_MARKET_ACCUMULATED_TRADING_VOLUME_OFFSET = 17;

    /**
     * Where {@link #preMarketAccumulatedTradingValue()} starts, from the message's start.
     */
    public static final int PRE_MARKET_ACCUMULATED_TRADING_VALUE_OFFSET = 29;

    /**
     * The decimal places of {@link #preMarketAccumulatedTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int PRE_MARKET_ACCUMULATED_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #mainMarketAccumulatedTradingVolume()} starts, from the message's start.
     */
    public static final int MAIN_MARKET_ACCUMULATED_TRADING_VOLUME_OFFSET = 51;

    /**
     * Where {@link #mainMarketAccumulatedTradingValue()} starts, from the message's start.
     */
    public static final int MAIN_MARKET_ACCUMULATED_TRADING_VALUE_OFFSET = 63;

    /**
     * The decimal places of {@link #mainMarketAccumulatedTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int MAIN_MARKET_ACCUMULATED_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #afterMarketAccumulatedTradingVolume()} starts, from the message's start.
     */
    public static final int AFTER_MARKET_ACCUMULATED_TRADING_VOLUME_OFFSET = 85;

    /**
     * Where {@link #afterMarketAccumulatedTradingValue()} starts, from the message's start.
     */
    public static final int AFTER_MARKET_ACCUMULATED_TRADING_VALUE_OFFSET = 97;

    /**
     * The decimal places of {@link #afterMarketAccumulatedTradingValue()}: the text writes its own point, and its raw integer is the value times ten to this power.
     */
    public static final int AFTER_MARKET_ACCUMULATED_TRADING_VALUE_DECIMALS = 3;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 119;

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingActivityBySessionPerAnIssueMessage() {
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
     * Total number of tradable issues on Competitive Trading.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalNumberOfTradableIssuesOnCompetitiveTrading() {
        return Codec.getDigits(buffer, offset + TOTAL_NUMBER_OF_TRADABLE_ISSUES_ON_COMPETITIVE_TRADING_OFFSET, 5);
    }

    /**
     * Pre-market accumulated trading volume in the Regular market.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long preMarketAccumulatedTradingVolume() {
        return Codec.getDigits(buffer, offset + PRE_MARKET_ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * Pre-market accumulated trading value in the Regular market.
     *
     * @return the raw integer, the value times ten to the power of PRE_MARKET_ACCUMULATED_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long preMarketAccumulatedTradingValue() {
        return Codec.getTextDecimal(buffer, offset + PRE_MARKET_ACCUMULATED_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * Main-market accumulated trading volume in the Regular market.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long mainMarketAccumulatedTradingVolume() {
        return Codec.getDigits(buffer, offset + MAIN_MARKET_ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * Main-market accumulated trading value in the Regular market.
     *
     * @return the raw integer, the value times ten to the power of MAIN_MARKET_ACCUMULATED_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long mainMarketAccumulatedTradingValue() {
        return Codec.getTextDecimal(buffer, offset + MAIN_MARKET_ACCUMULATED_TRADING_VALUE_OFFSET, 22, 3, true);
    }

    /**
     * After-market accumulated trading volume in the Regular market.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long afterMarketAccumulatedTradingVolume() {
        return Codec.getDigits(buffer, offset + AFTER_MARKET_ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
    }

    /**
     * After-market accumulated trading value in the Regular market.
     *
     * @return the raw integer, the value times ten to the power of AFTER_MARKET_ACCUMULATED_TRADING_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one with more places than that a long holds
     */
    public long afterMarketAccumulatedTradingValue() {
        return Codec.getTextDecimal(buffer, offset + AFTER_MARKET_ACCUMULATED_TRADING_VALUE_OFFSET, 22, 3, true);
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
        builder.append("isinCode=").append(isinCode());
        builder.append(", totalNumberOfTradableIssuesOnCompetitiveTrading=");
        Codec.appendText(builder, buffer, offset + TOTAL_NUMBER_OF_TRADABLE_ISSUES_ON_COMPETITIVE_TRADING_OFFSET, 5);
        builder.append(", preMarketAccumulatedTradingVolume=");
        Codec.appendText(builder, buffer, offset + PRE_MARKET_ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
        builder.append(", preMarketAccumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + PRE_MARKET_ACCUMULATED_TRADING_VALUE_OFFSET, 22);
        builder.append(", mainMarketAccumulatedTradingVolume=");
        Codec.appendText(builder, buffer, offset + MAIN_MARKET_ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
        builder.append(", mainMarketAccumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + MAIN_MARKET_ACCUMULATED_TRADING_VALUE_OFFSET, 22);
        builder.append(", afterMarketAccumulatedTradingVolume=");
        Codec.appendText(builder, buffer, offset + AFTER_MARKET_ACCUMULATED_TRADING_VOLUME_OFFSET, 12);
        builder.append(", afterMarketAccumulatedTradingValue=");
        Codec.appendText(builder, buffer, offset + AFTER_MARKET_ACCUMULATED_TRADING_VALUE_OFFSET, 22);
        builder.append(", endKeyword=").append(endKeyword());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
