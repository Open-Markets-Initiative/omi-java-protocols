package omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_018.messages.application;

import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_018.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_018.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_018.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_018.types.Message;
import omi.flyweights.koscom.mdcsrealtime.commodities.exture.v2_018.types.TextView;

/**
 * Represents the EmissionsDeterminationOfBasePriceMessage message from the Commodities protocol.
 *
 * <p>
 * Emissions Determination of Base Price. Per-issue base price assignment.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EmissionsDeterminationOfBasePriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Emissions Determination Of Base Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 84;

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
     * Where {@link #basePrice()} starts, from the message's start.
     */
    public static final int BASE_PRICE_OFFSET = 28;

    /**
     * Where {@link #upperLimitOfBasePrice()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_OF_BASE_PRICE_OFFSET = 39;

    /**
     * Where {@link #lowerLimitOfBasePrice()} starts, from the message's start.
     */
    public static final int LOWER_LIMIT_OF_BASE_PRICE_OFFSET = 50;

    /**
     * Where {@link #blockTradingUpperLimitPrice()} starts, from the message's start.
     */
    public static final int BLOCK_TRADING_UPPER_LIMIT_PRICE_OFFSET = 61;

    /**
     * Where {@link #blockTradingLowerLimitPrice()} starts, from the message's start.
     */
    public static final int BLOCK_TRADING_LOWER_LIMIT_PRICE_OFFSET = 72;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 83;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView isinCodeView = new TextView(12, (byte) ' ', false, true);

    private final TextView basePriceView = new TextView(11, (byte) '0', true, false);

    private final TextView upperLimitOfBasePriceView = new TextView(11, (byte) '0', true, false);

    private final TextView lowerLimitOfBasePriceView = new TextView(11, (byte) '0', true, false);

    private final TextView blockTradingUpperLimitPriceView = new TextView(11, (byte) '0', true, false);

    private final TextView blockTradingLowerLimitPriceView = new TextView(11, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EmissionsDeterminationOfBasePriceMessage() {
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
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long aDesignatedNumberForAnIssue() {
        return Codec.getDigits(buffer, offset + A_DESIGNATED_NUMBER_FOR_AN_ISSUE_OFFSET, 6);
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
     * Upper Price of Base Price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView upperLimitOfBasePrice() {
        return upperLimitOfBasePriceView.wrap(buffer, offset + UPPER_LIMIT_OF_BASE_PRICE_OFFSET);
    }

    /**
     * Lower Price of Base Price.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lowerLimitOfBasePrice() {
        return lowerLimitOfBasePriceView.wrap(buffer, offset + LOWER_LIMIT_OF_BASE_PRICE_OFFSET);
    }

    /**
     * Upper Limit Price of Block Trading After hours.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView blockTradingUpperLimitPrice() {
        return blockTradingUpperLimitPriceView.wrap(buffer, offset + BLOCK_TRADING_UPPER_LIMIT_PRICE_OFFSET);
    }

    /**
     * Lower Limit Price of Block Trading After hours.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView blockTradingLowerLimitPrice() {
        return blockTradingLowerLimitPriceView.wrap(buffer, offset + BLOCK_TRADING_LOWER_LIMIT_PRICE_OFFSET);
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
        builder.append(", basePrice=").append(basePrice());
        builder.append(", upperLimitOfBasePrice=").append(upperLimitOfBasePrice());
        builder.append(", lowerLimitOfBasePrice=").append(lowerLimitOfBasePrice());
        builder.append(", blockTradingUpperLimitPrice=").append(blockTradingUpperLimitPrice());
        builder.append(", blockTradingLowerLimitPrice=").append(blockTradingLowerLimitPrice());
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
