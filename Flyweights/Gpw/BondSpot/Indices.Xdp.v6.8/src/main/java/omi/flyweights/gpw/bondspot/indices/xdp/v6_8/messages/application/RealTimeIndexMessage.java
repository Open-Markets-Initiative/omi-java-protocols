package omi.flyweights.gpw.bondspot.indices.xdp.v6_8.messages.application;

import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums.DisseminationFrequencyMarker;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums.IndexLevelCode;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums.MarkerDifferenceCentralSpread;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums.MarkerPercentChangeToi;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums.MarkerPointChange;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.types.Message;
import omi.flyweights.gpw.bondspot.indices.xdp.v6_8.types.TextView;

/**
 * Represents the RealTimeIndexMessage message from the Indices protocol.
 *
 * <p>
 * The real time index message handles the real-time characteristics of an index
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
    public static final int BYTE_LENGTH = 108;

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
     * Where {@link #indexLevel()} starts, from the message's start.
     */
    public static final int INDEX_LEVEL_OFFSET = 16;

    /**
     * Where {@link #sessionHigh()} starts, from the message's start.
     */
    public static final int SESSION_HIGH_OFFSET = 20;

    /**
     * Where {@link #sessionLow()} starts, from the message's start.
     */
    public static final int SESSION_LOW_OFFSET = 24;

    /**
     * Where {@link #indIndexOpeningPortfolio()} starts, from the message's start.
     */
    public static final int IND_INDEX_OPENING_PORTFOLIO_OFFSET = 28;

    /**
     * Where {@link #percentChangeToi()} starts, from the message's start.
     */
    public static final int PERCENT_CHANGE_TOI_OFFSET = 32;

    /**
     * Where {@link #pctChangeIndexValPrevSession()} starts, from the message's start.
     */
    public static final int PCT_CHANGE_INDEX_VAL_PREV_SESSION_OFFSET = 36;

    /**
     * Where {@link #pctChangeIndexValPrevYear()} starts, from the message's start.
     */
    public static final int PCT_CHANGE_INDEX_VAL_PREV_YEAR_OFFSET = 40;

    /**
     * Where {@link #toi()} starts, from the message's start.
     */
    public static final int TOI_OFFSET = 44;

    /**
     * Where {@link #pointChange()} starts, from the message's start.
     */
    public static final int POINT_CHANGE_OFFSET = 48;

    /**
     * Where {@link #valueTrading()} starts, from the message's start.
     */
    public static final int VALUE_TRADING_OFFSET = 52;

    /**
     * Where {@link #indexValueBid()} starts, from the message's start.
     */
    public static final int INDEX_VALUE_BID_OFFSET = 60;

    /**
     * Where {@link #indexValueAsk()} starts, from the message's start.
     */
    public static final int INDEX_VALUE_ASK_OFFSET = 64;

    /**
     * Where {@link #midSpreadIndex()} starts, from the message's start.
     */
    public static final int MID_SPREAD_INDEX_OFFSET = 68;

    /**
     * Where {@link #differenceCentralSpread()} starts, from the message's start.
     */
    public static final int DIFFERENCE_CENTRAL_SPREAD_OFFSET = 72;

    /**
     * Where {@link #numOfActiveInstruments()} starts, from the message's start.
     */
    public static final int NUM_OF_ACTIVE_INSTRUMENTS_OFFSET = 76;

    /**
     * Where {@link #numOfInstrOfDecreasingQt()} starts, from the message's start.
     */
    public static final int NUM_OF_INSTR_OF_DECREASING_QT_OFFSET = 78;

    /**
     * Where {@link #numOfInstrOfIncreasingQt()} starts, from the message's start.
     */
    public static final int NUM_OF_INSTR_OF_INCREASING_QT_OFFSET = 80;

    /**
     * Where {@link #numOfInstrOfUnchangedQt()} starts, from the message's start.
     */
    public static final int NUM_OF_INSTR_OF_UNCHANGED_QT_OFFSET = 82;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 84;

    /**
     * Where {@link #levelScaleCode()} starts, from the message's start.
     */
    public static final int LEVEL_SCALE_CODE_OFFSET = 86;

    /**
     * Where {@link #timeFirstHigh()} starts, from the message's start.
     */
    public static final int TIME_FIRST_HIGH_OFFSET = 87;

    /**
     * Where {@link #timeFirstLow()} starts, from the message's start.
     */
    public static final int TIME_FIRST_LOW_OFFSET = 93;

    /**
     * Where {@link #indexStatusIndicator()} starts, from the message's start.
     */
    public static final int INDEX_STATUS_INDICATOR_OFFSET = 99;

    /**
     * Where {@link #indexLevelCode()} starts, from the message's start.
     */
    public static final int INDEX_LEVEL_CODE_OFFSET = 101;

    /**
     * Where {@link #markerPercentChangeToi()} starts, from the message's start.
     */
    public static final int MARKER_PERCENT_CHANGE_TOI_OFFSET = 102;

    /**
     * Where {@link #markerPctChgIndexValPrevSess()} starts, from the message's start.
     */
    public static final int MARKER_PCT_CHG_INDEX_VAL_PREV_SESS_OFFSET = 103;

    /**
     * Where {@link #markerPctChgIndexValPrevYear()} starts, from the message's start.
     */
    public static final int MARKER_PCT_CHG_INDEX_VAL_PREV_YEAR_OFFSET = 104;

    /**
     * Where {@link #markerPointChange()} starts, from the message's start.
     */
    public static final int MARKER_POINT_CHANGE_OFFSET = 105;

    /**
     * Where {@link #markerDifferenceCentralSpread()} starts, from the message's start.
     */
    public static final int MARKER_DIFFERENCE_CENTRAL_SPREAD_OFFSET = 106;

    /**
     * Where {@link #disseminationFrequencyMarker()} starts, from the message's start.
     */
    public static final int DISSEMINATION_FREQUENCY_MARKER_OFFSET = 107;

    private final TextView indexStatusIndicatorView = new TextView(2, (byte) ' ', false, true);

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
     * The value of the last level for the index according to the definition provided in the IndexLevelCode (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long indexLevel() {
        return Codec.getIntBE(buffer, offset + INDEX_LEVEL_OFFSET) & 0xFFFFFFFFL;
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
     * Indicator of the index opening portfolio W(t) (To be calculated with the LevelScaleCode) The percentage change of the value of the packages of the instruments, for which the quotation was set to the total value of the index portfolio
     *
     * @return the value
     */
    public long indIndexOpeningPortfolio() {
        return Codec.getIntBE(buffer, offset + IND_INDEX_OPENING_PORTFOLIO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Percentage change of TOI in relation to the value of the closing index from the previous session (To be calculated with the LevelScaleCode) The field is completed only for messages with the level '8', '3' and '9'
     *
     * @return the value
     */
    public long percentChangeToi() {
        return Codec.getIntBE(buffer, offset + PERCENT_CHANGE_TOI_OFFSET) & 0xFFFFFFFFL;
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
     * Theoretical opening index calculated during the index status „TO" (the field completed only for message with level '8') or during the index status „PO" (the field completed only for message with level '3' and '9')
     *
     * @return the value
     */
    public long toi() {
        return Codec.getIntBE(buffer, offset + TOI_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The point change of the index to the previous value of the index (To be calculated with the LevelScaleCode)
     *
     * @return the value
     */
    public long pointChange() {
        return Codec.getIntBE(buffer, offset + POINT_CHANGE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Value of trading in the instruments from the given index (To be calculated with the LevelScaleCode)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long valueTrading() {
        return Codec.getLongBE(buffer, offset + VALUE_TRADING_OFFSET);
    }

    /**
     * The calculated value of the buy index based on the best buy offers of instruments (To be calculated with the LevelScaleCode) The field is completed for messages with level '3', '1' and '2' till the end continuous trading phase
     *
     * @return the value
     */
    public long indexValueBid() {
        return Codec.getIntBE(buffer, offset + INDEX_VALUE_BID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The calculated value of the sell index based on the best sell offers of instruments
     *
     * @return the value
     */
    public long indexValueAsk() {
        return Codec.getIntBE(buffer, offset + INDEX_VALUE_ASK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Arithmetic mean of the values of the fields: "Index value according to buy offers" and „Index value according to sell offers" (To be calculated with the LevelScaleCode) The field is completed for messages with level '3', '1' and '2' till the end continuous trading phase
     *
     * @return the value
     */
    public long midSpreadIndex() {
        return Codec.getIntBE(buffer, offset + MID_SPREAD_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The point difference of central spread to the current value of index (To be calculated with the LevelScaleCode) The field is completed for messages with level '1' and '2' till the end continuous trading phase
     *
     * @return the value
     */
    public long differenceCentralSpread() {
        return Codec.getIntBE(buffer, offset + DIFFERENCE_CENTRAL_SPREAD_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of instruments – participants of the index, for which the quotation was set during the session
     *
     * @return the value
     */
    public int numOfActiveInstruments() {
        return Codec.getShortBE(buffer, offset + NUM_OF_ACTIVE_INSTRUMENTS_OFFSET) & 0xFFFF;
    }

    /**
     * The number of instruments from the index portfolio, whose quotation at the current session is lower than the reference quotation at the session on the previous day
     *
     * @return the value
     */
    public int numOfInstrOfDecreasingQt() {
        return Codec.getShortBE(buffer, offset + NUM_OF_INSTR_OF_DECREASING_QT_OFFSET) & 0xFFFF;
    }

    /**
     * The number of instruments the from index portfolio, whose quotation at the current session is higher than the reference quotation at the session on the previous day
     *
     * @return the value
     */
    public int numOfInstrOfIncreasingQt() {
        return Codec.getShortBE(buffer, offset + NUM_OF_INSTR_OF_INCREASING_QT_OFFSET) & 0xFFFF;
    }

    /**
     * The number of instruments from the index portfolio, whose quotation at the current session did not change as compared with the closing quotation at the session on the previous day
     *
     * @return the value
     */
    public int numOfInstrOfUnchangedQt() {
        return Codec.getShortBE(buffer, offset + NUM_OF_INSTR_OF_UNCHANGED_QT_OFFSET) & 0xFFFF;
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
     * The time at which the highest value of a given index was published for the first time
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long timeFirstHigh() {
        return Codec.getClock(buffer, offset + TIME_FIRST_HIGH_OFFSET, 6, "hhiiss");
    }

    /**
     * The time at which the lowest value of a given index was published for the first time
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long timeFirstLow() {
        return Codec.getClock(buffer, offset + TIME_FIRST_LOW_OFFSET, 6, "hhiiss");
    }

    /**
     * Two letter marker informing about the index status at the time of publishing the message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView indexStatusIndicator() {
        return indexStatusIndicatorView.wrap(buffer, offset + INDEX_STATUS_INDICATOR_OFFSET);
    }

    /**
     * Two letter marker informing about the index status at the time of publishing the message
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long indexStatusIndicatorRaw() {
        return (Codec.getShortBE(buffer, offset + INDEX_STATUS_INDICATOR_OFFSET) & 0xFFFFL);
    }

    /**
     * Index Level Code
     *
     * @return the value, or null when the protocol declares none for {@link #indexLevelCodeRaw()}
     */
    public IndexLevelCode indexLevelCode() {
        return IndexLevelCode.get(indexLevelCodeRaw());
    }

    /**
     * Index Level Code
     *
     * @return the value as it was sent
     */
    public char indexLevelCodeRaw() {
        return (char) (buffer.getByte(offset + INDEX_LEVEL_CODE_OFFSET) & 0xFF);
    }

    /**
     * Marker for the percentage change of TOI in relation to the value of the closing index from the previous session
     *
     * @return the value, or null when the protocol declares none for {@link #markerPercentChangeToiRaw()}
     */
    public MarkerPercentChangeToi markerPercentChangeToi() {
        return MarkerPercentChangeToi.get(markerPercentChangeToiRaw());
    }

    /**
     * Marker for the percentage change of TOI in relation to the value of the closing index from the previous session
     *
     * @return the value as it was sent
     */
    public char markerPercentChangeToiRaw() {
        return (char) (buffer.getByte(offset + MARKER_PERCENT_CHANGE_TOI_OFFSET) & 0xFF);
    }

    /**
     * The indicator for the point change of the current value of the index as compared with the previous index value
     *
     * @return the character
     */
    public char markerPctChgIndexValPrevSess() {
        return (char) (buffer.getByte(offset + MARKER_PCT_CHG_INDEX_VAL_PREV_SESS_OFFSET) & 0xFF);
    }

    /**
     * Marker for the percentage change of the index value in relation to its value at the end of the previous year
     *
     * @return the character
     */
    public char markerPctChgIndexValPrevYear() {
        return (char) (buffer.getByte(offset + MARKER_PCT_CHG_INDEX_VAL_PREV_YEAR_OFFSET) & 0xFF);
    }

    /**
     * Marker for the point change of the index to the current value of the index
     *
     * @return the value, or null when the protocol declares none for {@link #markerPointChangeRaw()}
     */
    public MarkerPointChange markerPointChange() {
        return MarkerPointChange.get(markerPointChangeRaw());
    }

    /**
     * Marker for the point change of the index to the current value of the index
     *
     * @return the value as it was sent
     */
    public char markerPointChangeRaw() {
        return (char) (buffer.getByte(offset + MARKER_POINT_CHANGE_OFFSET) & 0xFF);
    }

    /**
     * The marker for the point change between the central spread and the last published index value
     *
     * @return the value, or null when the protocol declares none for {@link #markerDifferenceCentralSpreadRaw()}
     */
    public MarkerDifferenceCentralSpread markerDifferenceCentralSpread() {
        return MarkerDifferenceCentralSpread.get(markerDifferenceCentralSpreadRaw());
    }

    /**
     * The marker for the point change between the central spread and the last published index value
     *
     * @return the value as it was sent
     */
    public char markerDifferenceCentralSpreadRaw() {
        return (char) (buffer.getByte(offset + MARKER_DIFFERENCE_CENTRAL_SPREAD_OFFSET) & 0xFF);
    }

    /**
     * One letter marker determining, whether the information on index value will be published in the next message at a particular level
     *
     * @return the value, or null when the protocol declares none for {@link #disseminationFrequencyMarkerRaw()}
     */
    public DisseminationFrequencyMarker disseminationFrequencyMarker() {
        return DisseminationFrequencyMarker.get(disseminationFrequencyMarkerRaw());
    }

    /**
     * One letter marker determining, whether the information on index value will be published in the next message at a particular level
     *
     * @return the value as it was sent
     */
    public char disseminationFrequencyMarkerRaw() {
        return (char) (buffer.getByte(offset + DISSEMINATION_FREQUENCY_MARKER_OFFSET) & 0xFF);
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
        builder.append(", indexLevel=").append(indexLevel());
        builder.append(", sessionHigh=").append(sessionHigh());
        builder.append(", sessionLow=").append(sessionLow());
        builder.append(", indIndexOpeningPortfolio=").append(indIndexOpeningPortfolio());
        builder.append(", percentChangeToi=").append(percentChangeToi());
        builder.append(", pctChangeIndexValPrevSession=").append(pctChangeIndexValPrevSession());
        builder.append(", pctChangeIndexValPrevYear=").append(pctChangeIndexValPrevYear());
        builder.append(", toi=").append(toi());
        builder.append(", pointChange=").append(pointChange());
        builder.append(", valueTrading=").append(Long.toUnsignedString(valueTrading()));
        builder.append(", indexValueBid=").append(indexValueBid());
        builder.append(", indexValueAsk=").append(indexValueAsk());
        builder.append(", midSpreadIndex=").append(midSpreadIndex());
        builder.append(", differenceCentralSpread=").append(differenceCentralSpread());
        builder.append(", numOfActiveInstruments=").append(numOfActiveInstruments());
        builder.append(", numOfInstrOfDecreasingQt=").append(numOfInstrOfDecreasingQt());
        builder.append(", numOfInstrOfIncreasingQt=").append(numOfInstrOfIncreasingQt());
        builder.append(", numOfInstrOfUnchangedQt=").append(numOfInstrOfUnchangedQt());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", levelScaleCode=").append(levelScaleCode());
        builder.append(", timeFirstHigh=");
        Codec.appendText(builder, buffer, offset + TIME_FIRST_HIGH_OFFSET, 6);
        builder.append(", timeFirstLow=");
        Codec.appendText(builder, buffer, offset + TIME_FIRST_LOW_OFFSET, 6);
        builder.append(", indexStatusIndicator=").append(indexStatusIndicator());
        IndexLevelCode indexLevelCode = indexLevelCode();
        if (indexLevelCode == null) {
            builder.append(", indexLevelCode=").append(indexLevelCodeRaw());
        }
        else {
            builder.append(", indexLevelCode=").append(indexLevelCode.name());
        }
        MarkerPercentChangeToi markerPercentChangeToi = markerPercentChangeToi();
        if (markerPercentChangeToi == null) {
            builder.append(", markerPercentChangeToi=").append(markerPercentChangeToiRaw());
        }
        else {
            builder.append(", markerPercentChangeToi=").append(markerPercentChangeToi.name());
        }
        builder.append(", markerPctChgIndexValPrevSess=").append(markerPctChgIndexValPrevSess());
        builder.append(", markerPctChgIndexValPrevYear=").append(markerPctChgIndexValPrevYear());
        MarkerPointChange markerPointChange = markerPointChange();
        if (markerPointChange == null) {
            builder.append(", markerPointChange=").append(markerPointChangeRaw());
        }
        else {
            builder.append(", markerPointChange=").append(markerPointChange.name());
        }
        MarkerDifferenceCentralSpread markerDifferenceCentralSpread = markerDifferenceCentralSpread();
        if (markerDifferenceCentralSpread == null) {
            builder.append(", markerDifferenceCentralSpread=").append(markerDifferenceCentralSpreadRaw());
        }
        else {
            builder.append(", markerDifferenceCentralSpread=").append(markerDifferenceCentralSpread.name());
        }
        DisseminationFrequencyMarker disseminationFrequencyMarker = disseminationFrequencyMarker();
        if (disseminationFrequencyMarker == null) {
            builder.append(", disseminationFrequencyMarker=").append(disseminationFrequencyMarkerRaw());
        }
        else {
            builder.append(", disseminationFrequencyMarker=").append(disseminationFrequencyMarker.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
