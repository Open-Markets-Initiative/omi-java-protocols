package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.messages.application;

import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums.MarkerClosingPrevSession;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums.MarkerClosingPrevYear;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums.MarkerHigh;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums.MarkerLow;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.types.Message;

/**
 * Represents the IndexSummaryMessage message from the Indices protocol.
 *
 * <p>
 * The index summary message provides a summary of the data calculated in a stock index for a given day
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
    public static final int BYTE_LENGTH = 100;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 12;

    /**
     * Where {@link #closingIndexValue()} starts, from the message's start.
     */
    public static final int CLOSING_INDEX_VALUE_OFFSET = 16;

    /**
     * Where {@link #indOpeningPortfolio()} starts, from the message's start.
     */
    public static final int IND_OPENING_PORTFOLIO_OFFSET = 20;

    /**
     * Where {@link #openingIndexValue()} starts, from the message's start.
     */
    public static final int OPENING_INDEX_VALUE_OFFSET = 24;

    /**
     * Where {@link #sessionHigh()} starts, from the message's start.
     */
    public static final int SESSION_HIGH_OFFSET = 28;

    /**
     * Where {@link #sessionLow()} starts, from the message's start.
     */
    public static final int SESSION_LOW_OFFSET = 32;

    /**
     * Where {@link #pctChgHighIndexValPrevSession()} starts, from the message's start.
     */
    public static final int PCT_CHG_HIGH_INDEX_VAL_PREV_SESSION_OFFSET = 36;

    /**
     * Where {@link #pctChgLowIndexValPrevSession()} starts, from the message's start.
     */
    public static final int PCT_CHG_LOW_INDEX_VAL_PREV_SESSION_OFFSET = 40;

    /**
     * Where {@link #pctChangeIndexValPrevSession()} starts, from the message's start.
     */
    public static final int PCT_CHANGE_INDEX_VAL_PREV_SESSION_OFFSET = 44;

    /**
     * Where {@link #pctChangeIndexValPrevYear()} starts, from the message's start.
     */
    public static final int PCT_CHANGE_INDEX_VAL_PREV_YEAR_OFFSET = 48;

    /**
     * Where {@link #capitalisationPortfolio()} starts, from the message's start.
     */
    public static final int CAPITALISATION_PORTFOLIO_OFFSET = 52;

    /**
     * Where {@link #indexAdjustmentCoefficient()} starts, from the message's start.
     */
    public static final int INDEX_ADJUSTMENT_COEFFICIENT_OFFSET = 56;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 60;

    /**
     * Where {@link #levelScaleCode()} starts, from the message's start.
     */
    public static final int LEVEL_SCALE_CODE_OFFSET = 62;

    /**
     * Where {@link #capitalisationScaleCode()} starts, from the message's start.
     */
    public static final int CAPITALISATION_SCALE_CODE_OFFSET = 63;

    /**
     * Where {@link #indexAdjustmentScaleCode()} starts, from the message's start.
     */
    public static final int INDEX_ADJUSTMENT_SCALE_CODE_OFFSET = 64;

    /**
     * Where {@link #timeClosing()} starts, from the message's start.
     */
    public static final int TIME_CLOSING_OFFSET = 65;

    /**
     * Where {@link #timeOpening()} starts, from the message's start.
     */
    public static final int TIME_OPENING_OFFSET = 71;

    /**
     * Where {@link #timeFullOpening()} starts, from the message's start.
     */
    public static final int TIME_FULL_OPENING_OFFSET = 77;

    /**
     * Where {@link #timeHigh()} starts, from the message's start.
     */
    public static final int TIME_HIGH_OFFSET = 83;

    /**
     * Where {@link #timeLow()} starts, from the message's start.
     */
    public static final int TIME_LOW_OFFSET = 89;

    /**
     * Where {@link #markerHigh()} starts, from the message's start.
     */
    public static final int MARKER_HIGH_OFFSET = 95;

    /**
     * Where {@link #markerLow()} starts, from the message's start.
     */
    public static final int MARKER_LOW_OFFSET = 96;

    /**
     * Where {@link #markerClosingPrevSession()} starts, from the message's start.
     */
    public static final int MARKER_CLOSING_PREV_SESSION_OFFSET = 97;

    /**
     * Where {@link #markerClosingPrevYear()} starts, from the message's start.
     */
    public static final int MARKER_CLOSING_PREV_YEAR_OFFSET = 98;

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
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value, or null when the protocol declares none for {@link #systemIdRaw()}
     */
    public SystemId systemId() {
        return SystemId.get(systemIdRaw());
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value as it was sent
     */
    public long systemIdRaw() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Closing index value (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long closingIndexValue() {
        return Codec.getIntBE(buffer, offset + CLOSING_INDEX_VALUE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicator of the opening of the index portfolio W(t) for closing index
     *
     * @return the value
     */
    public long indOpeningPortfolio() {
        return Codec.getIntBE(buffer, offset + IND_OPENING_PORTFOLIO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Opening index value (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long openingIndexValue() {
        return Codec.getIntBE(buffer, offset + OPENING_INDEX_VALUE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Index highest level of the day (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long sessionHigh() {
        return Codec.getIntBE(buffer, offset + SESSION_HIGH_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Index lowest level of the day (To be calculated with the LevelScaleCode) (not including the opening index value at the level 'A' and the average weighted index with level 'R')
     *
     * @return the value
     */
    public long sessionLow() {
        return Codec.getIntBE(buffer, offset + SESSION_LOW_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Percentage change of the highest index value to the value of the closing index from the previous session (To be calculated with the LevelScaleCode) Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     *
     * @return the value
     */
    public long pctChgHighIndexValPrevSession() {
        return Codec.getIntBE(buffer, offset + PCT_CHG_HIGH_INDEX_VAL_PREV_SESSION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Percentage change of the lowest index value to the value of the closing index from the previous session (To be calculated with the LevelScaleCode) Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     *
     * @return the value
     */
    public long pctChgLowIndexValPrevSession() {
        return Codec.getIntBE(buffer, offset + PCT_CHG_LOW_INDEX_VAL_PREV_SESSION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Percentage change of the index value in relation to the value of the closing index from the previous session (To be calculated with the LevelScaleCode) The field is completed for messages with level '1', 'A', '2', 'C' and '5'during the index status „ZW" and „ZO". Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     *
     * @return the value
     */
    public long pctChangeIndexValPrevSession() {
        return Codec.getIntBE(buffer, offset + PCT_CHANGE_INDEX_VAL_PREV_SESSION_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Percentage change of the index value in relation to its value at the end of the previous year (To be calculated with the LevelScaleCode) The field is completed for messages with level '5'during the index status „ZW" and „ZO". Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     *
     * @return the value
     */
    public long pctChangeIndexValPrevYear() {
        return Codec.getIntBE(buffer, offset + PCT_CHANGE_INDEX_VAL_PREV_YEAR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Capitalisation of the portfolio for the closing index expressed in the currency of the index, on basis of which the closing index is calculated
     *
     * @return the value
     */
    public long capitalisationPortfolio() {
        return Codec.getIntBE(buffer, offset + CAPITALISATION_PORTFOLIO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Index adjustment coefficient K(t) for the closing index (To be combined with IndexAdjustmentScaleCode)
     *
     * @return the value
     */
    public long indexAdjustmentCoefficient() {
        return Codec.getIntBE(buffer, offset + INDEX_ADJUSTMENT_COEFFICIENT_OFFSET) & 0xFFFFFFFFL;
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
     * To be combined with values of the following fields : IndexLevel SessionHigh, SessionLow, IndIndexOpeningPortfolio, PercentChangeTOI, PctChangeIndexValPrevSession, PctChangeIndexValPrevYear, TOI, PointChange, ValueTrading, IndexValueBid, IndexValueAsk, MidSpreadIndex, DifferenceCentralSpread
     *
     * @return the value
     */
    public short levelScaleCode() {
        return (short) (buffer.getByte(offset + LEVEL_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * To be combined with CapitalisationPortfolio Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     *
     * @return the value
     */
    public short capitalisationScaleCode() {
        return (short) (buffer.getByte(offset + CAPITALISATION_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * To be combined with IndexAdjustmentCoefficient
     *
     * @return the value
     */
    public short indexAdjustmentScaleCode() {
        return (short) (buffer.getByte(offset + INDEX_ADJUSTMENT_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Time of the publication of the closing value of the index at a given session.. Format HHMMSS. Time use CET
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long timeClosing() {
        return Codec.getClock(buffer, offset + TIME_CLOSING_OFFSET, 6, "hhiiss");
    }

    /**
     * Time of the publication of the opening value of the index
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long timeOpening() {
        return Codec.getClock(buffer, offset + TIME_OPENING_OFFSET, 6, "hhiiss");
    }

    /**
     * Time of the publication of the full opening value of the index portfolio for W(t) = 100%. The time of sending the message 546 with level 'B' Format HHMMSS or zero in case the indicator W(t) has not reached 100%. Time use CET
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long timeFullOpening() {
        return Codec.getClock(buffer, offset + TIME_FULL_OPENING_OFFSET, 6, "hhiiss");
    }

    /**
     * Time of the publication of the highest value of the index
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long timeHigh() {
        return Codec.getClock(buffer, offset + TIME_HIGH_OFFSET, 6, "hhiiss");
    }

    /**
     * Time of the publication of the lowest value of the index
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long timeLow() {
        return Codec.getClock(buffer, offset + TIME_LOW_OFFSET, 6, "hhiiss");
    }

    /**
     * Marker of the percentage change of the highest value of the index to the closing index value from the previous session
     *
     * @return the value, or null when the protocol declares none for {@link #markerHighRaw()}
     */
    public MarkerHigh markerHigh() {
        return MarkerHigh.get(markerHighRaw());
    }

    /**
     * Marker of the percentage change of the highest value of the index to the closing index value from the previous session
     *
     * @return the value as it was sent
     */
    public char markerHighRaw() {
        return (char) (buffer.getByte(offset + MARKER_HIGH_OFFSET) & 0xFF);
    }

    /**
     * Marker of the percentage change of the lowest value of the index to the closing index value from the previous session
     *
     * @return the value, or null when the protocol declares none for {@link #markerLowRaw()}
     */
    public MarkerLow markerLow() {
        return MarkerLow.get(markerLowRaw());
    }

    /**
     * Marker of the percentage change of the lowest value of the index to the closing index value from the previous session
     *
     * @return the value as it was sent
     */
    public char markerLowRaw() {
        return (char) (buffer.getByte(offset + MARKER_LOW_OFFSET) & 0xFF);
    }

    /**
     * Marker of the percentage change of the index at a particular session to the closing index value from the previous session
     *
     * @return the value, or null when the protocol declares none for {@link #markerClosingPrevSessionRaw()}
     */
    public MarkerClosingPrevSession markerClosingPrevSession() {
        return MarkerClosingPrevSession.get(markerClosingPrevSessionRaw());
    }

    /**
     * Marker of the percentage change of the index at a particular session to the closing index value from the previous session
     *
     * @return the value as it was sent
     */
    public char markerClosingPrevSessionRaw() {
        return (char) (buffer.getByte(offset + MARKER_CLOSING_PREV_SESSION_OFFSET) & 0xFF);
    }

    /**
     * Marker of the percentage change of the closing value of the index to its value at the end of the previous year
     *
     * @return the value, or null when the protocol declares none for {@link #markerClosingPrevYearRaw()}
     */
    public MarkerClosingPrevYear markerClosingPrevYear() {
        return MarkerClosingPrevYear.get(markerClosingPrevYearRaw());
    }

    /**
     * Marker of the percentage change of the closing value of the index to its value at the end of the previous year
     *
     * @return the value as it was sent
     */
    public char markerClosingPrevYearRaw() {
        return (char) (buffer.getByte(offset + MARKER_CLOSING_PREV_YEAR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        SystemId systemId = systemId();
        if (systemId == null) {
            builder.append(", systemId=").append(systemIdRaw());
        }
        else {
            builder.append(", systemId=").append(systemId.name());
        }
        builder.append(", closingIndexValue=").append(closingIndexValue());
        builder.append(", indOpeningPortfolio=").append(indOpeningPortfolio());
        builder.append(", openingIndexValue=").append(openingIndexValue());
        builder.append(", sessionHigh=").append(sessionHigh());
        builder.append(", sessionLow=").append(sessionLow());
        builder.append(", pctChgHighIndexValPrevSession=").append(pctChgHighIndexValPrevSession());
        builder.append(", pctChgLowIndexValPrevSession=").append(pctChgLowIndexValPrevSession());
        builder.append(", pctChangeIndexValPrevSession=").append(pctChangeIndexValPrevSession());
        builder.append(", pctChangeIndexValPrevYear=").append(pctChangeIndexValPrevYear());
        builder.append(", capitalisationPortfolio=").append(capitalisationPortfolio());
        builder.append(", indexAdjustmentCoefficient=").append(indexAdjustmentCoefficient());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", levelScaleCode=").append(levelScaleCode());
        builder.append(", capitalisationScaleCode=").append(capitalisationScaleCode());
        builder.append(", indexAdjustmentScaleCode=").append(indexAdjustmentScaleCode());
        builder.append(", timeClosing=");
        Codec.appendText(builder, buffer, offset + TIME_CLOSING_OFFSET, 6);
        builder.append(", timeOpening=");
        Codec.appendText(builder, buffer, offset + TIME_OPENING_OFFSET, 6);
        builder.append(", timeFullOpening=");
        Codec.appendText(builder, buffer, offset + TIME_FULL_OPENING_OFFSET, 6);
        builder.append(", timeHigh=");
        Codec.appendText(builder, buffer, offset + TIME_HIGH_OFFSET, 6);
        builder.append(", timeLow=");
        Codec.appendText(builder, buffer, offset + TIME_LOW_OFFSET, 6);
        MarkerHigh markerHigh = markerHigh();
        if (markerHigh == null) {
            builder.append(", markerHigh=").append(markerHighRaw());
        }
        else {
            builder.append(", markerHigh=").append(markerHigh.name());
        }
        MarkerLow markerLow = markerLow();
        if (markerLow == null) {
            builder.append(", markerLow=").append(markerLowRaw());
        }
        else {
            builder.append(", markerLow=").append(markerLow.name());
        }
        MarkerClosingPrevSession markerClosingPrevSession = markerClosingPrevSession();
        if (markerClosingPrevSession == null) {
            builder.append(", markerClosingPrevSession=").append(markerClosingPrevSessionRaw());
        }
        else {
            builder.append(", markerClosingPrevSession=").append(markerClosingPrevSession.name());
        }
        MarkerClosingPrevYear markerClosingPrevYear = markerClosingPrevYear();
        if (markerClosingPrevYear == null) {
            builder.append(", markerClosingPrevYear=").append(markerClosingPrevYearRaw());
        }
        else {
            builder.append(", markerClosingPrevYear=").append(markerClosingPrevYear.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
