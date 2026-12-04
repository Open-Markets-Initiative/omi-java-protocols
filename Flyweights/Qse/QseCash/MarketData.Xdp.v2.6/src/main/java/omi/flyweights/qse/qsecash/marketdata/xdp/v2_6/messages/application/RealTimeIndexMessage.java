package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.RebroadcastIndicator;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Codec;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Flyweight;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Message;

/**
 * Represents the RealTimeIndexMessage message from the MarketData protocol.
 *
 * <p>
 * A Real Time Index message carries the current level of an index.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RealTimeIndexMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Real Time Index Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #indexLevel()} starts, from the message's start.
     */
    public static final int INDEX_LEVEL_OFFSET = 8;

    /**
     * Where {@link #forerunnerLevel()} starts, from the message's start.
     */
    public static final int FORERUNNER_LEVEL_OFFSET = 12;

    /**
     * Where {@link #sessionHigh()} starts, from the message's start.
     */
    public static final int SESSION_HIGH_OFFSET = 16;

    /**
     * Where {@link #sessionLow()} starts, from the message's start.
     */
    public static final int SESSION_LOW_OFFSET = 20;

    /**
     * Where {@link #percentageOfCapitalization()} starts, from the message's start.
     */
    public static final int PERCENTAGE_OF_CAPITALIZATION_OFFSET = 24;

    /**
     * Where {@link #variationFromPreviousDaysPrice()} starts, from the message's start.
     */
    public static final int VARIATION_FROM_PREVIOUS_DAYS_PRICE_OFFSET = 28;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 32;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 36;

    /**
     * Where {@link #numOfSecuritiesQuoted()} starts, from the message's start.
     */
    public static final int NUM_OF_SECURITIES_QUOTED_OFFSET = 38;

    /**
     * Where {@link #indexLevelCode()} starts, from the message's start.
     */
    public static final int INDEX_LEVEL_CODE_OFFSET = 40;

    /**
     * Where {@link #typeOfLevel()} starts, from the message's start.
     */
    public static final int TYPE_OF_LEVEL_OFFSET = 41;

    /**
     * Where {@link #levelScaleCode()} starts, from the message's start.
     */
    public static final int LEVEL_SCALE_CODE_OFFSET = 42;

    /**
     * Where {@link #percentageScaleCode()} starts, from the message's start.
     */
    public static final int PERCENTAGE_SCALE_CODE_OFFSET = 43;

    /**
     * Where {@link #variationScaleCode()} starts, from the message's start.
     */
    public static final int VARIATION_SCALE_CODE_OFFSET = 44;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 45;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RealTimeIndexMessage() {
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
     * The value of the last level for the index that is the subject of this message To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long indexLevel() {
        return Codec.getIntBE(buffer, offset + INDEX_LEVEL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The percentage of variation of the last Forerunner level for the index that is the subject of this message, if any (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public int forerunnerLevel() {
        return Codec.getIntBE(buffer, offset + FORERUNNER_LEVEL_OFFSET);
    }

    /**
     * Highest level of the day (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long sessionHigh() {
        return Codec.getIntBE(buffer, offset + SESSION_HIGH_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Lowest level of the day (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long sessionLow() {
        return Codec.getIntBE(buffer, offset + SESSION_LOW_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Percentage of capitalization for the active instruments in the index (To be calculated with the PercentageScaleCode)
     *
     * @return the value
     */
    public long percentageOfCapitalization() {
        return Codec.getIntBE(buffer, offset + PERCENTAGE_OF_CAPITALIZATION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Percentage of variation for day's index / Previous day's reference (To be calculated with the VariationScaleCode)
     *
     * @return the value
     */
    public int variationFromPreviousDaysPrice() {
        return Codec.getIntBE(buffer, offset + VARIATION_FROM_PREVIOUS_DAYS_PRICE_OFFSET);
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
     * Number of instruments in the index that have actually traded (active instruments)
     *
     * @return the value
     */
    public int numOfSecuritiesQuoted() {
        return Codec.getShortBE(buffer, offset + NUM_OF_SECURITIES_QUOTED_OFFSET) & 0xFFFF;
    }

    /**
     * Index Level Code
     *
     * @return the character
     */
    public char indexLevelCode() {
        return (char) (buffer.getByte(offset + INDEX_LEVEL_CODE_OFFSET) & 0xFF);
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
     * To be combined with PercentageOfCapitalization
     *
     * @return the value
     */
    public short percentageScaleCode() {
        return (short) (buffer.getByte(offset + PERCENTAGE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * To be combined with Variation
     *
     * @return the value
     */
    public short variationScaleCode() {
        return (short) (buffer.getByte(offset + VARIATION_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * On occasion the 542 message carrying the closing level of the previous day is rebroadcast at the beginning of the trading day
     *
     * @return the value, or null when the protocol declares none for {@link #rebroadcastIndicatorRaw()}
     */
    public RebroadcastIndicator rebroadcastIndicator() {
        return RebroadcastIndicator.get(rebroadcastIndicatorRaw());
    }

    /**
     * On occasion the 542 message carrying the closing level of the previous day is rebroadcast at the beginning of the trading day
     *
     * @return the value as it was sent
     */
    public char rebroadcastIndicatorRaw() {
        return (char) (buffer.getByte(offset + REBROADCAST_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", indexLevel=").append(indexLevel());
        builder.append(", forerunnerLevel=").append(forerunnerLevel());
        builder.append(", sessionHigh=").append(sessionHigh());
        builder.append(", sessionLow=").append(sessionLow());
        builder.append(", percentageOfCapitalization=").append(percentageOfCapitalization());
        builder.append(", variationFromPreviousDaysPrice=").append(variationFromPreviousDaysPrice());
        builder.append(", systemId=").append(systemId());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", numOfSecuritiesQuoted=").append(numOfSecuritiesQuoted());
        builder.append(", indexLevelCode=").append(indexLevelCode());
        builder.append(", typeOfLevel=").append(typeOfLevel());
        builder.append(", levelScaleCode=").append(levelScaleCode());
        builder.append(", percentageScaleCode=").append(percentageScaleCode());
        builder.append(", variationScaleCode=").append(variationScaleCode());
        RebroadcastIndicator rebroadcastIndicator = rebroadcastIndicator();
        if (rebroadcastIndicator == null) {
            builder.append(", rebroadcastIndicator=").append(rebroadcastIndicatorRaw());
        }
        else {
            builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
