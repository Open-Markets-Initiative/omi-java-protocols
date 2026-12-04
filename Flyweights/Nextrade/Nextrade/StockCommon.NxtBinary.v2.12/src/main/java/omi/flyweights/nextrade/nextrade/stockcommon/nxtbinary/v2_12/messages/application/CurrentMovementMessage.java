package omi.flyweights.nextrade.nextrade.stockcommon.nxtbinary.v2_12.messages.application;

import omi.flyweights.nextrade.nextrade.stockcommon.nxtbinary.v2_12.types.Codec;
import omi.flyweights.nextrade.nextrade.stockcommon.nxtbinary.v2_12.types.Flyweight;
import omi.flyweights.nextrade.nextrade.stockcommon.nxtbinary.v2_12.types.Message;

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
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #totalNumberOfIssues()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_ISSUES_OFFSET = 0;

    /**
     * Where {@link #numberOfIssuesForMovementCalculation()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_FOR_MOVEMENT_CALCULATION_OFFSET = 4;

    /**
     * Where {@link #numberOfIssuesOfUpperLimit()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_UPPER_LIMIT_OFFSET = 8;

    /**
     * Where {@link #numberOfIssuesOfGoingUp()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_GOING_UP_OFFSET = 12;

    /**
     * Where {@link #numberOfIssuesOfSteadiness()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_STEADINESS_OFFSET = 16;

    /**
     * Where {@link #numberOfIssuesOfLowerLimit()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_LOWER_LIMIT_OFFSET = 20;

    /**
     * Where {@link #numberOfIssuesOfGoingDown()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_GOING_DOWN_OFFSET = 24;

    /**
     * Where {@link #numberOfIssuesHavingQuotes()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_HAVING_QUOTES_OFFSET = 28;

    /**
     * Where {@link #numberOfIssuesOfWhichQuotesAreIncreasing()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_WHICH_QUOTES_ARE_INCREASING_OFFSET = 32;

    /**
     * Where {@link #numberOfIssuesOfWhichQuotesAreDecreasing()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_WHICH_QUOTES_ARE_DECREASING_OFFSET = 36;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 40;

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
     * @return the value
     */
    public int totalNumberOfIssues() {
        return Codec.getIntLE(buffer, offset + TOTAL_NUMBER_OF_ISSUES_OFFSET);
    }

    /**
     * Number of Issues for Movement Calculation.
     *
     * @return the value
     */
    public int numberOfIssuesForMovementCalculation() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ISSUES_FOR_MOVEMENT_CALCULATION_OFFSET);
    }

    /**
     * Number of Issues of Upper Limit.
     *
     * @return the value
     */
    public int numberOfIssuesOfUpperLimit() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ISSUES_OF_UPPER_LIMIT_OFFSET);
    }

    /**
     * Number of Issues of Going Up.
     *
     * @return the value
     */
    public int numberOfIssuesOfGoingUp() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ISSUES_OF_GOING_UP_OFFSET);
    }

    /**
     * Number of Issues of steadiness.
     *
     * @return the value
     */
    public int numberOfIssuesOfSteadiness() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ISSUES_OF_STEADINESS_OFFSET);
    }

    /**
     * Number of Issues of Lower Limit.
     *
     * @return the value
     */
    public int numberOfIssuesOfLowerLimit() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ISSUES_OF_LOWER_LIMIT_OFFSET);
    }

    /**
     * Number of Issues of Going Down.
     *
     * @return the value
     */
    public int numberOfIssuesOfGoingDown() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ISSUES_OF_GOING_DOWN_OFFSET);
    }

    /**
     * Number of Issues having Quotes.
     *
     * @return the value
     */
    public int numberOfIssuesHavingQuotes() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ISSUES_HAVING_QUOTES_OFFSET);
    }

    /**
     * Number of Issues of which Quotes are Increasing.
     *
     * @return the value
     */
    public int numberOfIssuesOfWhichQuotesAreIncreasing() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ISSUES_OF_WHICH_QUOTES_ARE_INCREASING_OFFSET);
    }

    /**
     * Number of Issues of which Quotes are Decreasing.
     *
     * @return the value
     */
    public int numberOfIssuesOfWhichQuotesAreDecreasing() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_ISSUES_OF_WHICH_QUOTES_ARE_DECREASING_OFFSET);
    }

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
     *
     * @return the value
     */
    public int endKeyword() {
        return Codec.getIntLE(buffer, offset + END_KEYWORD_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("totalNumberOfIssues=").append(totalNumberOfIssues());
        builder.append(", numberOfIssuesForMovementCalculation=").append(numberOfIssuesForMovementCalculation());
        builder.append(", numberOfIssuesOfUpperLimit=").append(numberOfIssuesOfUpperLimit());
        builder.append(", numberOfIssuesOfGoingUp=").append(numberOfIssuesOfGoingUp());
        builder.append(", numberOfIssuesOfSteadiness=").append(numberOfIssuesOfSteadiness());
        builder.append(", numberOfIssuesOfLowerLimit=").append(numberOfIssuesOfLowerLimit());
        builder.append(", numberOfIssuesOfGoingDown=").append(numberOfIssuesOfGoingDown());
        builder.append(", numberOfIssuesHavingQuotes=").append(numberOfIssuesHavingQuotes());
        builder.append(", numberOfIssuesOfWhichQuotesAreIncreasing=").append(numberOfIssuesOfWhichQuotesAreIncreasing());
        builder.append(", numberOfIssuesOfWhichQuotesAreDecreasing=").append(numberOfIssuesOfWhichQuotesAreDecreasing());
        builder.append(", endKeyword=").append(endKeyword());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
