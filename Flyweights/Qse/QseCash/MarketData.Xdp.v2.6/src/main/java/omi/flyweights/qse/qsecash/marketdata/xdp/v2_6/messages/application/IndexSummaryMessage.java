package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Codec;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Flyweight;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Message;

/**
 * Represents the IndexSummaryMessage message from the MarketData protocol.
 *
 * <p>
 * An Index Summary message gives the summary of an index for the trading day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndexSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Index Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 88;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #preliminaryOpeningLevel()} starts, from the message's start.
     */
    public static final int PRELIMINARY_OPENING_LEVEL_OFFSET = 8;

    /**
     * Where {@link #preliminaryOpeningTime()} starts, from the message's start.
     */
    public static final int PRELIMINARY_OPENING_TIME_OFFSET = 12;

    /**
     * Where {@link #firstLevel()} starts, from the message's start.
     */
    public static final int FIRST_LEVEL_OFFSET = 16;

    /**
     * Where {@link #firstTime()} starts, from the message's start.
     */
    public static final int FIRST_TIME_OFFSET = 20;

    /**
     * Where {@link #openingReferenceLevel()} starts, from the message's start.
     */
    public static final int OPENING_REFERENCE_LEVEL_OFFSET = 24;

    /**
     * Where {@link #openingReferenceTime()} starts, from the message's start.
     */
    public static final int OPENING_REFERENCE_TIME_OFFSET = 28;

    /**
     * Where {@link #closingReferenceLevel()} starts, from the message's start.
     */
    public static final int CLOSING_REFERENCE_LEVEL_OFFSET = 32;

    /**
     * Where {@link #closingReferenceTime()} starts, from the message's start.
     */
    public static final int CLOSING_REFERENCE_TIME_OFFSET = 36;

    /**
     * Where {@link #percentVariationPrevClos()} starts, from the message's start.
     */
    public static final int PERCENT_VARIATION_PREV_CLOS_OFFSET = 40;

    /**
     * Where {@link #highLevel()} starts, from the message's start.
     */
    public static final int HIGH_LEVEL_OFFSET = 44;

    /**
     * Where {@link #highTime()} starts, from the message's start.
     */
    public static final int HIGH_TIME_OFFSET = 48;

    /**
     * Where {@link #lowLevel()} starts, from the message's start.
     */
    public static final int LOW_LEVEL_OFFSET = 52;

    /**
     * Where {@link #lowTime()} starts, from the message's start.
     */
    public static final int LOW_TIME_OFFSET = 56;

    /**
     * Where {@link #clearingLevel()} starts, from the message's start.
     */
    public static final int CLEARING_LEVEL_OFFSET = 60;

    /**
     * Where {@link #clearingTime()} starts, from the message's start.
     */
    public static final int CLEARING_TIME_OFFSET = 64;

    /**
     * Where {@link #liquidationLevel()} starts, from the message's start.
     */
    public static final int LIQUIDATION_LEVEL_OFFSET = 68;

    /**
     * Where {@link #liquidationTime()} starts, from the message's start.
     */
    public static final int LIQUIDATION_TIME_OFFSET = 72;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 76;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 80;

    /**
     * Where {@link #typeOfLevel()} starts, from the message's start.
     */
    public static final int TYPE_OF_LEVEL_OFFSET = 82;

    /**
     * Where {@link #levelScaleCode()} starts, from the message's start.
     */
    public static final int LEVEL_SCALE_CODE_OFFSET = 83;

    /**
     * Where {@link #variationScaleCode()} starts, from the message's start.
     */
    public static final int VARIATION_SCALE_CODE_OFFSET = 84;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndexSummaryMessage() {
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
     * UTP-MD proprietary identification of the instrument
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Preliminary Opening index level(To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long preliminaryOpeningLevel() {
        return Codec.getIntBE(buffer, offset + PRELIMINARY_OPENING_LEVEL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of provisional opening index level
     *
     * @return the value
     */
    public long preliminaryOpeningTime() {
        return Codec.getIntBE(buffer, offset + PRELIMINARY_OPENING_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * First index level broadcast (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long firstLevel() {
        return Codec.getIntBE(buffer, offset + FIRST_LEVEL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of provisional first index level
     *
     * @return the value
     */
    public long firstTime() {
        return Codec.getIntBE(buffer, offset + FIRST_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reference opening index level (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long openingReferenceLevel() {
        return Codec.getIntBE(buffer, offset + OPENING_REFERENCE_LEVEL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of provisional opening reference index level
     *
     * @return the value
     */
    public long openingReferenceTime() {
        return Codec.getIntBE(buffer, offset + OPENING_REFERENCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reference closing index level (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long closingReferenceLevel() {
        return Codec.getIntBE(buffer, offset + CLOSING_REFERENCE_LEVEL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of provisional closing reference index level
     *
     * @return the value
     */
    public long closingReferenceTime() {
        return Codec.getIntBE(buffer, offset + CLOSING_REFERENCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Percentage of variation for last index level vs. previous day's closing (To be calculated with the VariationScaleCode).
     *
     * @return the value
     */
    public int percentVariationPrevClos() {
        return Codec.getIntBE(buffer, offset + PERCENT_VARIATION_PREV_CLOS_OFFSET);
    }

    /**
     * Highest index level (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long highLevel() {
        return Codec.getIntBE(buffer, offset + HIGH_LEVEL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of provisional highest index level
     *
     * @return the value
     */
    public long highTime() {
        return Codec.getIntBE(buffer, offset + HIGH_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Lowest index level (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long lowLevel() {
        return Codec.getIntBE(buffer, offset + LOW_LEVEL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of provisional lowest index level
     *
     * @return the value
     */
    public long lowTime() {
        return Codec.getIntBE(buffer, offset + LOW_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reference daily settlement index level (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long clearingLevel() {
        return Codec.getIntBE(buffer, offset + CLEARING_LEVEL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of provisional daily settlement index level
     *
     * @return the value
     */
    public long clearingTime() {
        return Codec.getIntBE(buffer, offset + CLEARING_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reference at-expiration settlement index level (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long liquidationLevel() {
        return Codec.getIntBE(buffer, offset + LIQUIDATION_LEVEL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time of provisional expiation settlement index level
     *
     * @return the value
     */
    public long liquidationTime() {
        return Codec.getIntBE(buffer, offset + LIQUIDATION_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value
     */
    public long systemId() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * ‘1’ - Price level ‘2’ - Gross profitability level ‘3’ - Net profitability level
     *
     * @return the character
     */
    public char typeOfLevel() {
        return (char) (buffer.getByte(offset + TYPE_OF_LEVEL_OFFSET) & 0xFF);
    }

    /**
     * To be combined with IndexLevel, ForerunnerLevel, SessionHigh, SessionLow
     *
     * @return the value
     */
    public short levelScaleCode() {
        return (short) (buffer.getByte(offset + LEVEL_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * To be combined with Variation
     *
     * @return the value
     */
    public short variationScaleCode() {
        return (short) (buffer.getByte(offset + VARIATION_SCALE_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", preliminaryOpeningLevel=").append(preliminaryOpeningLevel());
        builder.append(", preliminaryOpeningTime=").append(preliminaryOpeningTime());
        builder.append(", firstLevel=").append(firstLevel());
        builder.append(", firstTime=").append(firstTime());
        builder.append(", openingReferenceLevel=").append(openingReferenceLevel());
        builder.append(", openingReferenceTime=").append(openingReferenceTime());
        builder.append(", closingReferenceLevel=").append(closingReferenceLevel());
        builder.append(", closingReferenceTime=").append(closingReferenceTime());
        builder.append(", percentVariationPrevClos=").append(percentVariationPrevClos());
        builder.append(", highLevel=").append(highLevel());
        builder.append(", highTime=").append(highTime());
        builder.append(", lowLevel=").append(lowLevel());
        builder.append(", lowTime=").append(lowTime());
        builder.append(", clearingLevel=").append(clearingLevel());
        builder.append(", clearingTime=").append(clearingTime());
        builder.append(", liquidationLevel=").append(liquidationLevel());
        builder.append(", liquidationTime=").append(liquidationTime());
        builder.append(", systemId=").append(systemId());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", typeOfLevel=").append(typeOfLevel());
        builder.append(", levelScaleCode=").append(levelScaleCode());
        builder.append(", variationScaleCode=").append(variationScaleCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
