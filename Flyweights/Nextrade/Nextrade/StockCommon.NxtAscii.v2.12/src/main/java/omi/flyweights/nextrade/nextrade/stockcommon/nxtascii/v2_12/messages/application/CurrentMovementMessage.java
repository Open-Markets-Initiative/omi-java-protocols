package omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.messages.application;

import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.Codec;
import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.Flyweight;
import omi.flyweights.nextrade.nextrade.stockcommon.nxtascii.v2_12.types.Message;

/**
 * Represents the CurrentMovementMessage message from the StockCommon protocol.
 *
 * <p>
 * Current Movement.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CurrentMovementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Current Movement Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #totalNumberOfIssues()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_ISSUES_OFFSET = 0;

    /**
     * Where {@link #numberOfIssuesForMovementCalculation()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_FOR_MOVEMENT_CALCULATION_OFFSET = 5;

    /**
     * Where {@link #numberOfIssuesOfUpperLimit()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_UPPER_LIMIT_OFFSET = 10;

    /**
     * Where {@link #numberOfIssuesOfGoingUp()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_GOING_UP_OFFSET = 15;

    /**
     * Where {@link #numberOfIssuesOfSteadiness()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_STEADINESS_OFFSET = 20;

    /**
     * Where {@link #numberOfIssuesOfLowerLimit()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_LOWER_LIMIT_OFFSET = 25;

    /**
     * Where {@link #numberOfIssuesOfGoingDown()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_GOING_DOWN_OFFSET = 30;

    /**
     * Where {@link #numberOfIssuesHavingQuotes()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_HAVING_QUOTES_OFFSET = 35;

    /**
     * Where {@link #numberOfIssuesOfWhichQuotesAreIncreasing()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_WHICH_QUOTES_ARE_INCREASING_OFFSET = 40;

    /**
     * Where {@link #numberOfIssuesOfWhichQuotesAreDecreasing()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_WHICH_QUOTES_ARE_DECREASING_OFFSET = 45;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 50;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CurrentMovementMessage() {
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
     * Total Number of Issues.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalNumberOfIssues() {
        return Codec.getDigits(buffer, offset + TOTAL_NUMBER_OF_ISSUES_OFFSET, 5);
    }

    /**
     * Number of Issues for Movement Calculation.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesForMovementCalculation() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_FOR_MOVEMENT_CALCULATION_OFFSET, 5);
    }

    /**
     * Number of Issues of Upper Limit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesOfUpperLimit() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_OF_UPPER_LIMIT_OFFSET, 5);
    }

    /**
     * Number of Issues of Going Up.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesOfGoingUp() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_OF_GOING_UP_OFFSET, 5);
    }

    /**
     * Number of Issues of steadiness.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesOfSteadiness() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_OF_STEADINESS_OFFSET, 5);
    }

    /**
     * Number of Issues of Lower Limit.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesOfLowerLimit() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_OF_LOWER_LIMIT_OFFSET, 5);
    }

    /**
     * Number of Issues of Going Down.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesOfGoingDown() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_OF_GOING_DOWN_OFFSET, 5);
    }

    /**
     * Number of Issues having Quotes.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesHavingQuotes() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_HAVING_QUOTES_OFFSET, 5);
    }

    /**
     * Number of Issues of which Quotes are Increasing.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesOfWhichQuotesAreIncreasing() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_OF_WHICH_QUOTES_ARE_INCREASING_OFFSET, 5);
    }

    /**
     * Number of Issues of which Quotes are Decreasing.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesOfWhichQuotesAreDecreasing() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_OF_WHICH_QUOTES_ARE_DECREASING_OFFSET, 5);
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
        builder.append("totalNumberOfIssues=");
        Codec.appendText(builder, buffer, offset + TOTAL_NUMBER_OF_ISSUES_OFFSET, 5);
        builder.append(", numberOfIssuesForMovementCalculation=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ISSUES_FOR_MOVEMENT_CALCULATION_OFFSET, 5);
        builder.append(", numberOfIssuesOfUpperLimit=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ISSUES_OF_UPPER_LIMIT_OFFSET, 5);
        builder.append(", numberOfIssuesOfGoingUp=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ISSUES_OF_GOING_UP_OFFSET, 5);
        builder.append(", numberOfIssuesOfSteadiness=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ISSUES_OF_STEADINESS_OFFSET, 5);
        builder.append(", numberOfIssuesOfLowerLimit=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ISSUES_OF_LOWER_LIMIT_OFFSET, 5);
        builder.append(", numberOfIssuesOfGoingDown=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ISSUES_OF_GOING_DOWN_OFFSET, 5);
        builder.append(", numberOfIssuesHavingQuotes=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ISSUES_HAVING_QUOTES_OFFSET, 5);
        builder.append(", numberOfIssuesOfWhichQuotesAreIncreasing=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ISSUES_OF_WHICH_QUOTES_ARE_INCREASING_OFFSET, 5);
        builder.append(", numberOfIssuesOfWhichQuotesAreDecreasing=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ISSUES_OF_WHICH_QUOTES_ARE_DECREASING_OFFSET, 5);
        builder.append(", endKeyword=").append(endKeyword());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
