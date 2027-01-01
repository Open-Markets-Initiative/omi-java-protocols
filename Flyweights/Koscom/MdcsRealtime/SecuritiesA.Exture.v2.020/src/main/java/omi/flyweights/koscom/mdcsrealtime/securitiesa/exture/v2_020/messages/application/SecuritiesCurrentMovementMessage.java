package omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_020.messages.application;

import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_020.enums.EndKeyword;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.Codec;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.Flyweight;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.Message;
import omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_020.types.TextView;

/**
 * Represents the SecuritiesCurrentMovementMessage message from the SecuritiesA protocol.
 *
 * <p>
 * Current Movement (IFMSSTD0007) — Securities A KOSPI variant. Aggregate counts of issues by movement/trading state.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecuritiesCurrentMovementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Securities Current Movement Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 53;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 0;

    /**
     * Where {@link #totalNumberOfIssues()} starts, from the message's start.
     */
    public static final int TOTAL_NUMBER_OF_ISSUES_OFFSET = 2;

    /**
     * Where {@link #numberOfIssuesForMovementCalculation()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_FOR_MOVEMENT_CALCULATION_OFFSET = 7;

    /**
     * Where {@link #numberOfIssuesOfUpperLimit()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_UPPER_LIMIT_OFFSET = 12;

    /**
     * Where {@link #numberOfIssuesOfGoingUp()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_GOING_UP_OFFSET = 17;

    /**
     * Where {@link #numberOfIssuesOfSteadiness()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_STEADINESS_OFFSET = 22;

    /**
     * Where {@link #numberOfIssuesOfLowerLimit()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_LOWER_LIMIT_OFFSET = 27;

    /**
     * Where {@link #numberOfIssuesOfGoingDown()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_GOING_DOWN_OFFSET = 32;

    /**
     * Where {@link #numberOfIssuesHavingQuotes()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_HAVING_QUOTES_OFFSET = 37;

    /**
     * Where {@link #numberOfIssuesOfWhichQuotesAreIncreasing()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_WHICH_QUOTES_ARE_INCREASING_OFFSET = 42;

    /**
     * Where {@link #numberOfIssuesOfWhichQuotesAreDecreasing()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_OF_WHICH_QUOTES_ARE_DECREASING_OFFSET = 47;

    /**
     * Where {@link #endKeyword()} starts, from the message's start.
     */
    public static final int END_KEYWORD_OFFSET = 52;

    private final TextView boardIdView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecuritiesCurrentMovementMessage() {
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
     * A number of issues subjec to calculation of movement
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long totalNumberOfIssues() {
        return Codec.getDigits(buffer, offset + TOTAL_NUMBER_OF_ISSUES_OFFSET, 5);
    }

    /**
     * Number of Issues for Movement Calculation
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesForMovementCalculation() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_FOR_MOVEMENT_CALCULATION_OFFSET, 5);
    }

    /**
     * Number of Issues of Upper Limit
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesOfUpperLimit() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_OF_UPPER_LIMIT_OFFSET, 5);
    }

    /**
     * Number of Issues of Going Up
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesOfGoingUp() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_OF_GOING_UP_OFFSET, 5);
    }

    /**
     * Number of Issues of steadiness
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesOfSteadiness() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_OF_STEADINESS_OFFSET, 5);
    }

    /**
     * Number of Issues of Lower Limit
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesOfLowerLimit() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_OF_LOWER_LIMIT_OFFSET, 5);
    }

    /**
     * Number of Issues of Going Down
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesOfGoingDown() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_OF_GOING_DOWN_OFFSET, 5);
    }

    /**
     * Number of Issues having Quotes
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesHavingQuotes() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_HAVING_QUOTES_OFFSET, 5);
    }

    /**
     * Number of Issues of which Quotes are Increasing
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesOfWhichQuotesAreIncreasing() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_OF_WHICH_QUOTES_ARE_INCREASING_OFFSET, 5);
    }

    /**
     * Number of Issues of which Quotes are Decreasing
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long numberOfIssuesOfWhichQuotesAreDecreasing() {
        return Codec.getDigits(buffer, offset + NUMBER_OF_ISSUES_OF_WHICH_QUOTES_ARE_DECREASING_OFFSET, 5);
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
        builder.append(", totalNumberOfIssues=");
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
