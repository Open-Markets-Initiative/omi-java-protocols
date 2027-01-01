package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.Sign;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.TextView;

/**
 * Represents the WeightedYieldMessage message from the IndexStatistics protocol.
 *
 * <p>
 * In this tag, weighted yield information for each market (issue classification) will be set. This data appears as part of a statistics message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class WeightedYieldMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Weighted Yield Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Where {@link #timeC6Hhmm()} starts, from the message's start.
     */
    public static final int TIME_C6_HHMM_OFFSET = 2;

    /**
     * Where {@link #issueClassificationCode()} starts, from the message's start.
     */
    public static final int ISSUE_CLASSIFICATION_CODE_OFFSET = 8;

    /**
     * Where {@link #weightedYieldValue()} starts, from the message's start.
     */
    public static final int WEIGHTED_YIELD_VALUE_OFFSET = 12;

    /**
     * The decimal places of {@link #weightedYieldValue()}: its raw integer is the value times ten to this power.
     */
    public static final int WEIGHTED_YIELD_VALUE_DECIMALS = 2;

    /**
     * Where {@link #weightedYieldSign()} starts, from the message's start.
     */
    public static final int WEIGHTED_YIELD_SIGN_OFFSET = 20;

    /**
     * Where {@link #dayOnDayComparisonRate()} starts, from the message's start.
     */
    public static final int DAY_ON_DAY_COMPARISON_RATE_OFFSET = 21;

    /**
     * The decimal places of {@link #dayOnDayComparisonRate()}: its raw integer is the value times ten to this power.
     */
    public static final int DAY_ON_DAY_COMPARISON_RATE_DECIMALS = 2;

    /**
     * Where {@link #yieldDayOnDayComparisonSign()} starts, from the message's start.
     */
    public static final int YIELD_DAY_ON_DAY_COMPARISON_SIGN_OFFSET = 29;

    private final TextView reservedView = new TextView(2, (byte) ' ', true, true);

    private final TextView issueClassificationCodeView = new TextView(4, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public WeightedYieldMessage() {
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
    public long timeC6Hhmm() {
        return Codec.getClock(buffer, offset + TIME_C6_HHMM_OFFSET, 6, "hhii");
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
     * Indicates the weighted yield. Unit: 1/100%
     *
     * @return the raw integer, the value times ten to the power of WEIGHTED_YIELD_VALUE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long weightedYieldValue() {
        return Codec.getTextDecimal(buffer, offset + WEIGHTED_YIELD_VALUE_OFFSET, 8, 2, false);
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value, or null when the protocol declares none for {@link #weightedYieldSignRaw()}
     */
    public Sign weightedYieldSign() {
        return Sign.get(weightedYieldSignRaw());
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value as it was sent
     */
    public char weightedYieldSignRaw() {
        return (char) (buffer.getByte(offset + WEIGHTED_YIELD_SIGN_OFFSET) & 0xFF);
    }

    /**
     * Indicates the change in the final yield from the previous day.
     *
     * @return the raw integer, the value times ten to the power of DAY_ON_DAY_COMPARISON_RATE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long dayOnDayComparisonRate() {
        return Codec.getTextDecimal(buffer, offset + DAY_ON_DAY_COMPARISON_RATE_OFFSET, 8, 2, false);
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value, or null when the protocol declares none for {@link #yieldDayOnDayComparisonSignRaw()}
     */
    public Sign yieldDayOnDayComparisonSign() {
        return Sign.get(yieldDayOnDayComparisonSignRaw());
    }

    /**
     * Indicates the sign of Day-on-day comparison.
     *
     * @return the value as it was sent
     */
    public char yieldDayOnDayComparisonSignRaw() {
        return (char) (buffer.getByte(offset + YIELD_DAY_ON_DAY_COMPARISON_SIGN_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        builder.append(", timeC6Hhmm=");
        Codec.appendText(builder, buffer, offset + TIME_C6_HHMM_OFFSET, 6);
        builder.append(", issueClassificationCode=").append(issueClassificationCode());
        builder.append(", weightedYieldValue=");
        Codec.appendText(builder, buffer, offset + WEIGHTED_YIELD_VALUE_OFFSET, 8);
        Sign weightedYieldSign = weightedYieldSign();
        if (weightedYieldSign == null) {
            builder.append(", weightedYieldSign=").append(weightedYieldSignRaw());
        }
        else {
            builder.append(", weightedYieldSign=").append(weightedYieldSign.name());
        }
        builder.append(", dayOnDayComparisonRate=");
        Codec.appendText(builder, buffer, offset + DAY_ON_DAY_COMPARISON_RATE_OFFSET, 8);
        Sign yieldDayOnDayComparisonSign = yieldDayOnDayComparisonSign();
        if (yieldDayOnDayComparisonSign == null) {
            builder.append(", yieldDayOnDayComparisonSign=").append(yieldDayOnDayComparisonSignRaw());
        }
        else {
            builder.append(", yieldDayOnDayComparisonSign=").append(yieldDayOnDayComparisonSign.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
