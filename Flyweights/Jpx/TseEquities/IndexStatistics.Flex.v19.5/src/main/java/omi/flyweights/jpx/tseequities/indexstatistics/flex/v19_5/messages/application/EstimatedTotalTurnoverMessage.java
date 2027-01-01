package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.messages.application;

import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums.TradingVolumeTurnoverUnitFlag;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Codec;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Flyweight;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.Message;
import omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.types.TextView;

/**
 * Represents the EstimatedTotalTurnoverMessage message from the IndexStatistics protocol.
 *
 * <p>
 * In this tag, estimated total turnover information for each market (issue classification) will be set. This data appears as part of a statistics message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EstimatedTotalTurnoverMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Estimated Total Turnover Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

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
     * Where {@link #otherClassificationFlag()} starts, from the message's start.
     */
    public static final int OTHER_CLASSIFICATION_FLAG_OFFSET = 12;

    /**
     * Where {@link #tradingVolumeTurnoverUnitFlag()} starts, from the message's start.
     */
    public static final int TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET = 14;

    /**
     * Where {@link #estimatedTotalTurnoverValue()} starts, from the message's start.
     */
    public static final int ESTIMATED_TOTAL_TURNOVER_VALUE_OFFSET = 15;

    /**
     * Where {@link #estimatedTotalTurnoverReserved()} starts, from the message's start.
     */
    public static final int ESTIMATED_TOTAL_TURNOVER_RESERVED_OFFSET = 29;

    private final TextView reservedView = new TextView(2, (byte) ' ', true, true);

    private final TextView issueClassificationCodeView = new TextView(4, (byte) ' ', true, true);

    private final TextView otherClassificationFlagView = new TextView(2, (byte) ' ', true, true);

    private final TextView estimatedTotalTurnoverValueView = new TextView(14, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EstimatedTotalTurnoverMessage() {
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
     * Identifies the classifications that are not included in the issue classification codes.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView otherClassificationFlag() {
        return otherClassificationFlagView.wrap(buffer, offset + OTHER_CLASSIFICATION_FLAG_OFFSET);
    }

    /**
     * Identifies the classifications that are not included in the issue classification codes.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long otherClassificationFlagRaw() {
        return (Codec.getShortBE(buffer, offset + OTHER_CLASSIFICATION_FLAG_OFFSET) & 0xFFFFL);
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingVolumeTurnoverUnitFlagRaw()}
     */
    public TradingVolumeTurnoverUnitFlag tradingVolumeTurnoverUnitFlag() {
        return TradingVolumeTurnoverUnitFlag.get(tradingVolumeTurnoverUnitFlagRaw());
    }

    /**
     * Indicates the unit of the turnover.
     *
     * @return the value as it was sent
     */
    public char tradingVolumeTurnoverUnitFlagRaw() {
        return (char) (buffer.getByte(offset + TRADING_VOLUME_TURNOVER_UNIT_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates the estimated total turnover.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView estimatedTotalTurnoverValue() {
        return estimatedTotalTurnoverValueView.wrap(buffer, offset + ESTIMATED_TOTAL_TURNOVER_VALUE_OFFSET);
    }

    /**
     * This item is reserved for future use.
     *
     * @return the character
     */
    public char estimatedTotalTurnoverReserved() {
        return (char) (buffer.getByte(offset + ESTIMATED_TOTAL_TURNOVER_RESERVED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        builder.append(", outputTime=");
        Codec.appendText(builder, buffer, offset + OUTPUT_TIME_OFFSET, 6);
        builder.append(", issueClassificationCode=").append(issueClassificationCode());
        builder.append(", otherClassificationFlag=").append(otherClassificationFlag());
        TradingVolumeTurnoverUnitFlag tradingVolumeTurnoverUnitFlag = tradingVolumeTurnoverUnitFlag();
        if (tradingVolumeTurnoverUnitFlag == null) {
            builder.append(", tradingVolumeTurnoverUnitFlag=").append(tradingVolumeTurnoverUnitFlagRaw());
        }
        else {
            builder.append(", tradingVolumeTurnoverUnitFlag=").append(tradingVolumeTurnoverUnitFlag.name());
        }
        builder.append(", estimatedTotalTurnoverValue=").append(estimatedTotalTurnoverValue());
        builder.append(", estimatedTotalTurnoverReserved=").append(estimatedTotalTurnoverReserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
