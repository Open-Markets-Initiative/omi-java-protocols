package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.TextView;

/**
 * Represents the NumberOfGainersDeclinersMessage message from the IndexStatistics protocol.
 *
 * <p>
 * In this tag, number of listed issues and number of gainers/decliners information by market (issue classification) will be set. This data appears as part of a statistics message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NumberOfGainersDeclinersMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Number Of Gainers Decliners Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 82;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Where {@link #outputTime()} starts, from the message's start.
     */
    public static final int OUTPUT_TIME_OFFSET = 2;

    /**
     * Where {@link #issueClassificationCode()} starts, from the message's start.
     */
    public static final int ISSUE_CLASSIFICATION_CODE_OFFSET = 8;

    /**
     * Where {@link #numberOfListedCompanies()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LISTED_COMPANIES_OFFSET = 12;

    /**
     * Where {@link #numberOfListedIssues()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LISTED_ISSUES_OFFSET = 17;

    /**
     * Where {@link #numberOfActiveIssuesNumberOfIssues()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ACTIVE_ISSUES_NUMBER_OF_ISSUES_OFFSET = 22;

    /**
     * Where {@link #numberOfActiveIssuesRatio()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ACTIVE_ISSUES_RATIO_OFFSET = 27;

    /**
     * The decimal places of {@link #numberOfActiveIssuesRatio()}: its raw integer is the value times ten to this power.
     */
    public static final int NUMBER_OF_ACTIVE_ISSUES_RATIO_DECIMALS = 2;

    /**
     * Where {@link #numberOfGainersNumberOfIssues()} starts, from the message's start.
     */
    public static final int NUMBER_OF_GAINERS_NUMBER_OF_ISSUES_OFFSET = 32;

    /**
     * Where {@link #numberOfGainersRatio()} starts, from the message's start.
     */
    public static final int NUMBER_OF_GAINERS_RATIO_OFFSET = 37;

    /**
     * The decimal places of {@link #numberOfGainersRatio()}: its raw integer is the value times ten to this power.
     */
    public static final int NUMBER_OF_GAINERS_RATIO_DECIMALS = 2;

    /**
     * Where {@link #numberOfDeclinersNumberOfIssues()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECLINERS_NUMBER_OF_ISSUES_OFFSET = 42;

    /**
     * Where {@link #numberOfDeclinersRatio()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECLINERS_RATIO_OFFSET = 47;

    /**
     * The decimal places of {@link #numberOfDeclinersRatio()}: its raw integer is the value times ten to this power.
     */
    public static final int NUMBER_OF_DECLINERS_RATIO_DECIMALS = 2;

    /**
     * Where {@link #numberOfIssuesWithNoChangeNumberOfIssues()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_WITH_NO_CHANGE_NUMBER_OF_ISSUES_OFFSET = 52;

    /**
     * Where {@link #numberOfIssuesWithNoChangeRatio()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_WITH_NO_CHANGE_RATIO_OFFSET = 57;

    /**
     * The decimal places of {@link #numberOfIssuesWithNoChangeRatio()}: its raw integer is the value times ten to this power.
     */
    public static final int NUMBER_OF_ISSUES_WITH_NO_CHANGE_RATIO_DECIMALS = 2;

    /**
     * Where {@link #numberOfIssuesWithNoComparisonNumberOfIssues()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_WITH_NO_COMPARISON_NUMBER_OF_ISSUES_OFFSET = 62;

    /**
     * Where {@link #numberOfIssuesWithNoComparisonRatio()} starts, from the message's start.
     */
    public static final int NUMBER_OF_ISSUES_WITH_NO_COMPARISON_RATIO_OFFSET = 67;

    /**
     * The decimal places of {@link #numberOfIssuesWithNoComparisonRatio()}: its raw integer is the value times ten to this power.
     */
    public static final int NUMBER_OF_ISSUES_WITH_NO_COMPARISON_RATIO_DECIMALS = 2;

    /**
     * Where {@link #numberOfInactiveIssuesNumberOfIssues()} starts, from the message's start.
     */
    public static final int NUMBER_OF_INACTIVE_ISSUES_NUMBER_OF_ISSUES_OFFSET = 72;

    /**
     * Where {@link #numberOfInactiveIssuesRatio()} starts, from the message's start.
     */
    public static final int NUMBER_OF_INACTIVE_ISSUES_RATIO_OFFSET = 77;

    /**
     * The decimal places of {@link #numberOfInactiveIssuesRatio()}: its raw integer is the value times ten to this power.
     */
    public static final int NUMBER_OF_INACTIVE_ISSUES_RATIO_DECIMALS = 2;

    private final TextView reservedView = new TextView(2, (byte) ' ', true, true);

    private final TextView issueClassificationCodeView = new TextView(4, (byte) ' ', true, true);

    private final TextView numberOfListedCompaniesView = new TextView(5, (byte) ' ', true, true);

    private final TextView numberOfListedIssuesView = new TextView(5, (byte) ' ', true, true);

    private final TextView numberOfActiveIssuesNumberOfIssuesView = new TextView(5, (byte) ' ', true, true);

    private final TextView numberOfGainersNumberOfIssuesView = new TextView(5, (byte) ' ', true, true);

    private final TextView numberOfDeclinersNumberOfIssuesView = new TextView(5, (byte) ' ', true, true);

    private final TextView numberOfIssuesWithNoChangeNumberOfIssuesView = new TextView(5, (byte) ' ', true, true);

    private final TextView numberOfIssuesWithNoComparisonNumberOfIssuesView = new TextView(5, (byte) ' ', true, true);

    private final TextView numberOfInactiveIssuesNumberOfIssuesView = new TextView(5, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NumberOfGainersDeclinersMessage() {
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
     * This item is reserved.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved() {
        return reservedView.wrap(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * This item is reserved.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reservedRaw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the time of computation.
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long outputTime() {
        return Codec.getClock(buffer, offset + OUTPUT_TIME_OFFSET, 6, "hhii");
    }

    /**
     * Indicates the issue classification code.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueClassificationCode() {
        return issueClassificationCodeView.wrap(buffer, offset + ISSUE_CLASSIFICATION_CODE_OFFSET);
    }

    /**
     * Indicates the issue classification code.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueClassificationCodeRaw() {
        return (Codec.getIntBE(buffer, offset + ISSUE_CLASSIFICATION_CODE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates the number of listed companies. Unit: company
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView numberOfListedCompanies() {
        return numberOfListedCompaniesView.wrap(buffer, offset + NUMBER_OF_LISTED_COMPANIES_OFFSET);
    }

    /**
     * Indicates the number of listed companies. Unit: company
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long numberOfListedCompaniesRaw() {
        return Codec.getUnsigned5BE(buffer, offset + NUMBER_OF_LISTED_COMPANIES_OFFSET);
    }

    /**
     * Indicates the number of listed issues. Unit: issue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView numberOfListedIssues() {
        return numberOfListedIssuesView.wrap(buffer, offset + NUMBER_OF_LISTED_ISSUES_OFFSET);
    }

    /**
     * Indicates the number of listed issues. Unit: issue
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long numberOfListedIssuesRaw() {
        return Codec.getUnsigned5BE(buffer, offset + NUMBER_OF_LISTED_ISSUES_OFFSET);
    }

    /**
     * Unit: issue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView numberOfActiveIssuesNumberOfIssues() {
        return numberOfActiveIssuesNumberOfIssuesView.wrap(buffer, offset + NUMBER_OF_ACTIVE_ISSUES_NUMBER_OF_ISSUES_OFFSET);
    }

    /**
     * Unit: issue
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long numberOfActiveIssuesNumberOfIssuesRaw() {
        return Codec.getUnsigned5BE(buffer, offset + NUMBER_OF_ACTIVE_ISSUES_NUMBER_OF_ISSUES_OFFSET);
    }

    /**
     * Unit: 1/100%
     *
     * @return the raw integer, the value times ten to the power of NUMBER_OF_ACTIVE_ISSUES_RATIO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long numberOfActiveIssuesRatio() {
        return Codec.getTextDecimal(buffer, offset + NUMBER_OF_ACTIVE_ISSUES_RATIO_OFFSET, 5, 2, false);
    }

    /**
     * Unit: issue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView numberOfGainersNumberOfIssues() {
        return numberOfGainersNumberOfIssuesView.wrap(buffer, offset + NUMBER_OF_GAINERS_NUMBER_OF_ISSUES_OFFSET);
    }

    /**
     * Unit: issue
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long numberOfGainersNumberOfIssuesRaw() {
        return Codec.getUnsigned5BE(buffer, offset + NUMBER_OF_GAINERS_NUMBER_OF_ISSUES_OFFSET);
    }

    /**
     * Unit: 1/100%
     *
     * @return the raw integer, the value times ten to the power of NUMBER_OF_GAINERS_RATIO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long numberOfGainersRatio() {
        return Codec.getTextDecimal(buffer, offset + NUMBER_OF_GAINERS_RATIO_OFFSET, 5, 2, false);
    }

    /**
     * Unit: issue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView numberOfDeclinersNumberOfIssues() {
        return numberOfDeclinersNumberOfIssuesView.wrap(buffer, offset + NUMBER_OF_DECLINERS_NUMBER_OF_ISSUES_OFFSET);
    }

    /**
     * Unit: issue
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long numberOfDeclinersNumberOfIssuesRaw() {
        return Codec.getUnsigned5BE(buffer, offset + NUMBER_OF_DECLINERS_NUMBER_OF_ISSUES_OFFSET);
    }

    /**
     * Unit: 1/100%
     *
     * @return the raw integer, the value times ten to the power of NUMBER_OF_DECLINERS_RATIO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long numberOfDeclinersRatio() {
        return Codec.getTextDecimal(buffer, offset + NUMBER_OF_DECLINERS_RATIO_OFFSET, 5, 2, false);
    }

    /**
     * Unit: issue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView numberOfIssuesWithNoChangeNumberOfIssues() {
        return numberOfIssuesWithNoChangeNumberOfIssuesView.wrap(buffer, offset + NUMBER_OF_ISSUES_WITH_NO_CHANGE_NUMBER_OF_ISSUES_OFFSET);
    }

    /**
     * Unit: issue
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long numberOfIssuesWithNoChangeNumberOfIssuesRaw() {
        return Codec.getUnsigned5BE(buffer, offset + NUMBER_OF_ISSUES_WITH_NO_CHANGE_NUMBER_OF_ISSUES_OFFSET);
    }

    /**
     * Unit: 1/100%
     *
     * @return the raw integer, the value times ten to the power of NUMBER_OF_ISSUES_WITH_NO_CHANGE_RATIO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long numberOfIssuesWithNoChangeRatio() {
        return Codec.getTextDecimal(buffer, offset + NUMBER_OF_ISSUES_WITH_NO_CHANGE_RATIO_OFFSET, 5, 2, false);
    }

    /**
     * Unit: issue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView numberOfIssuesWithNoComparisonNumberOfIssues() {
        return numberOfIssuesWithNoComparisonNumberOfIssuesView.wrap(buffer, offset + NUMBER_OF_ISSUES_WITH_NO_COMPARISON_NUMBER_OF_ISSUES_OFFSET);
    }

    /**
     * Unit: issue
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long numberOfIssuesWithNoComparisonNumberOfIssuesRaw() {
        return Codec.getUnsigned5BE(buffer, offset + NUMBER_OF_ISSUES_WITH_NO_COMPARISON_NUMBER_OF_ISSUES_OFFSET);
    }

    /**
     * Unit: 1/100%
     *
     * @return the raw integer, the value times ten to the power of NUMBER_OF_ISSUES_WITH_NO_COMPARISON_RATIO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long numberOfIssuesWithNoComparisonRatio() {
        return Codec.getTextDecimal(buffer, offset + NUMBER_OF_ISSUES_WITH_NO_COMPARISON_RATIO_OFFSET, 5, 2, false);
    }

    /**
     * Unit: issue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView numberOfInactiveIssuesNumberOfIssues() {
        return numberOfInactiveIssuesNumberOfIssuesView.wrap(buffer, offset + NUMBER_OF_INACTIVE_ISSUES_NUMBER_OF_ISSUES_OFFSET);
    }

    /**
     * Unit: issue
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long numberOfInactiveIssuesNumberOfIssuesRaw() {
        return Codec.getUnsigned5BE(buffer, offset + NUMBER_OF_INACTIVE_ISSUES_NUMBER_OF_ISSUES_OFFSET);
    }

    /**
     * Unit: 1/100%
     *
     * @return the raw integer, the value times ten to the power of NUMBER_OF_INACTIVE_ISSUES_RATIO_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long numberOfInactiveIssuesRatio() {
        return Codec.getTextDecimal(buffer, offset + NUMBER_OF_INACTIVE_ISSUES_RATIO_OFFSET, 5, 2, false);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        builder.append(", outputTime=");
        Codec.appendText(builder, buffer, offset + OUTPUT_TIME_OFFSET, 6);
        builder.append(", issueClassificationCode=").append(issueClassificationCode());
        builder.append(", numberOfListedCompanies=").append(numberOfListedCompanies());
        builder.append(", numberOfListedIssues=").append(numberOfListedIssues());
        builder.append(", numberOfActiveIssuesNumberOfIssues=").append(numberOfActiveIssuesNumberOfIssues());
        builder.append(", numberOfActiveIssuesRatio=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ACTIVE_ISSUES_RATIO_OFFSET, 5);
        builder.append(", numberOfGainersNumberOfIssues=").append(numberOfGainersNumberOfIssues());
        builder.append(", numberOfGainersRatio=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_GAINERS_RATIO_OFFSET, 5);
        builder.append(", numberOfDeclinersNumberOfIssues=").append(numberOfDeclinersNumberOfIssues());
        builder.append(", numberOfDeclinersRatio=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_DECLINERS_RATIO_OFFSET, 5);
        builder.append(", numberOfIssuesWithNoChangeNumberOfIssues=").append(numberOfIssuesWithNoChangeNumberOfIssues());
        builder.append(", numberOfIssuesWithNoChangeRatio=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ISSUES_WITH_NO_CHANGE_RATIO_OFFSET, 5);
        builder.append(", numberOfIssuesWithNoComparisonNumberOfIssues=").append(numberOfIssuesWithNoComparisonNumberOfIssues());
        builder.append(", numberOfIssuesWithNoComparisonRatio=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_ISSUES_WITH_NO_COMPARISON_RATIO_OFFSET, 5);
        builder.append(", numberOfInactiveIssuesNumberOfIssues=").append(numberOfInactiveIssuesNumberOfIssues());
        builder.append(", numberOfInactiveIssuesRatio=");
        Codec.appendText(builder, buffer, offset + NUMBER_OF_INACTIVE_ISSUES_RATIO_OFFSET, 5);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
