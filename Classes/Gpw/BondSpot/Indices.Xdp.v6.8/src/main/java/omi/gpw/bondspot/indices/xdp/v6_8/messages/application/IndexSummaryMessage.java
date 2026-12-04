package omi.gpw.bondspot.indices.xdp.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.CapitalisationPortfolioField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.CapitalisationScaleCodeField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.ClosingIndexValueField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.IndOpeningPortfolioField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.IndexAdjustmentCoefficientField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.IndexAdjustmentScaleCodeField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.LevelScaleCodeField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.MarkerClosingPrevSessionField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.MarkerClosingPrevYearField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.MarkerHighField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.MarkerLowField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.OpeningIndexValueField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.PctChangeIndexValPrevSessionField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.PctChangeIndexValPrevYearField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.PctChgHighIndexValPrevSessionField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.PctChgLowIndexValPrevSessionField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SessionHighField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SessionLowField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SourceSeqNumField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SourceTimeField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SourceTimeMicroSecsField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SymbolIndexField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SystemIdField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.TimeClosingField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.TimeFullOpeningField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.TimeHighField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.TimeLowField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.TimeOpeningField;
import omi.gpw.bondspot.indices.xdp.v6_8.types.Field;
import omi.gpw.bondspot.indices.xdp.v6_8.types.Message;
import omi.gpw.bondspot.indices.xdp.v6_8.types.PrintOptions;

/**
 * Represents the IndexSummaryMessage message from the Indices protocol.
 *
 * <p>The index summary message provides a summary of the data calculated in a stock index for a given day</p>
 */
public final class IndexSummaryMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 100;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Index Summary Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 99, 1 };

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Closing index value (To be calculated with the LevelScaleCode)
     */
    private final ClosingIndexValueField closingIndexValue = new ClosingIndexValueField();

    /**
     * Indicator of the opening of the index portfolio W(t) for closing index
     */
    private final IndOpeningPortfolioField indOpeningPortfolio = new IndOpeningPortfolioField();

    /**
     * Opening index value (To be calculated with the LevelScaleCode)
     */
    private final OpeningIndexValueField openingIndexValue = new OpeningIndexValueField();

    /**
     * Index highest level of the day (To be calculated with the LevelScaleCode)
     */
    private final SessionHighField sessionHigh = new SessionHighField();

    /**
     * Index lowest level of the day (To be calculated with the LevelScaleCode) (not including the opening index value at the level 'A' and the average weighted index with level 'R')
     */
    private final SessionLowField sessionLow = new SessionLowField();

    /**
     * Percentage change of the highest index value to the value of the closing index from the previous session (To be calculated with the LevelScaleCode) Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     */
    private final PctChgHighIndexValPrevSessionField pctChgHighIndexValPrevSession = new PctChgHighIndexValPrevSessionField();

    /**
     * Percentage change of the lowest index value to the value of the closing index from the previous session (To be calculated with the LevelScaleCode) Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     */
    private final PctChgLowIndexValPrevSessionField pctChgLowIndexValPrevSession = new PctChgLowIndexValPrevSessionField();

    /**
     * Percentage change of the index value in relation to the value of the closing index from the previous session (To be calculated with the LevelScaleCode) The field is completed for messages with level '1', 'A', '2', 'C' and '5'during the index status „ZW" and „ZO". Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     */
    private final PctChangeIndexValPrevSessionField pctChangeIndexValPrevSession = new PctChangeIndexValPrevSessionField();

    /**
     * Percentage change of the index value in relation to its value at the end of the previous year (To be calculated with the LevelScaleCode) The field is completed for messages with level '5'during the index status „ZW" and „ZO". Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     */
    private final PctChangeIndexValPrevYearField pctChangeIndexValPrevYear = new PctChangeIndexValPrevYearField();

    /**
     * Capitalisation of the portfolio for the closing index expressed in the currency of the index, on basis of which the closing index is calculated
     */
    private final CapitalisationPortfolioField capitalisationPortfolio = new CapitalisationPortfolioField();

    /**
     * Index adjustment coefficient K(t) for the closing index (To be combined with IndexAdjustmentScaleCode)
     */
    private final IndexAdjustmentCoefficientField indexAdjustmentCoefficient = new IndexAdjustmentCoefficientField();

    /**
     * Number of micro seconds to be combined with SourceTime
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * To be combined with values of the following fields : IndexLevel SessionHigh, SessionLow, IndIndexOpeningPortfolio, PercentChangeTOI, PctChangeIndexValPrevSession, PctChangeIndexValPrevYear, TOI, PointChange, ValueTrading, IndexValueBid, IndexValueAsk, MidSpreadIndex, DifferenceCentralSpread
     */
    private final LevelScaleCodeField levelScaleCode = new LevelScaleCodeField();

    /**
     * To be combined with CapitalisationPortfolio Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     */
    private final CapitalisationScaleCodeField capitalisationScaleCode = new CapitalisationScaleCodeField();

    /**
     * To be combined with IndexAdjustmentCoefficient
     */
    private final IndexAdjustmentScaleCodeField indexAdjustmentScaleCode = new IndexAdjustmentScaleCodeField();

    /**
     * Time of the publication of the closing value of the index at a given session.. Format HHMMSS. Time use CET
     */
    private final TimeClosingField timeClosing = new TimeClosingField();

    /**
     * Time of the publication of the opening value of the index
     */
    private final TimeOpeningField timeOpening = new TimeOpeningField();

    /**
     * Time of the publication of the full opening value of the index portfolio for W(t) = 100%. The time of sending the message 546 with level 'B' Format HHMMSS or zero in case the indicator W(t) has not reached 100%. Time use CET
     */
    private final TimeFullOpeningField timeFullOpening = new TimeFullOpeningField();

    /**
     * Time of the publication of the highest value of the index
     */
    private final TimeHighField timeHigh = new TimeHighField();

    /**
     * Time of the publication of the lowest value of the index
     */
    private final TimeLowField timeLow = new TimeLowField();

    /**
     * Marker of the percentage change of the highest value of the index to the closing index value from the previous session
     */
    private final MarkerHighField markerHigh = new MarkerHighField();

    /**
     * Marker of the percentage change of the lowest value of the index to the closing index value from the previous session
     */
    private final MarkerLowField markerLow = new MarkerLowField();

    /**
     * Marker of the percentage change of the index at a particular session to the closing index value from the previous session
     */
    private final MarkerClosingPrevSessionField markerClosingPrevSession = new MarkerClosingPrevSessionField();

    /**
     * Marker of the percentage change of the closing value of the index to its value at the end of the previous year
     */
    private final MarkerClosingPrevYearField markerClosingPrevYear = new MarkerClosingPrevYearField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceTime, sourceSeqNum, systemId, closingIndexValue, indOpeningPortfolio, openingIndexValue, sessionHigh, sessionLow, pctChgHighIndexValPrevSession, pctChgLowIndexValPrevSession, pctChangeIndexValPrevSession, pctChangeIndexValPrevYear, capitalisationPortfolio, indexAdjustmentCoefficient, sourceTimeMicroSecs, levelScaleCode, capitalisationScaleCode, indexAdjustmentScaleCode, timeClosing, timeOpening, timeFullOpening, timeHigh, timeLow, markerHigh, markerLow, markerClosingPrevSession, markerClosingPrevYear);

    private byte[] buffer;

    private boolean decoded;

    /**
     * UTP-MD proprietary identification of the instrument
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the SourceTime field
     */
    public SourceTimeField sourceTime() {
        return sourceTime;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the SourceSeqNum field
     */
    public SourceSeqNumField sourceSeqNum() {
        return sourceSeqNum;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the SystemId field
     */
    public SystemIdField systemId() {
        return systemId;
    }

    /**
     * Closing index value (To be calculated with the LevelScaleCode)
     *
     * @return the ClosingIndexValue field
     */
    public ClosingIndexValueField closingIndexValue() {
        return closingIndexValue;
    }

    /**
     * Indicator of the opening of the index portfolio W(t) for closing index
     *
     * @return the IndOpeningPortfolio field
     */
    public IndOpeningPortfolioField indOpeningPortfolio() {
        return indOpeningPortfolio;
    }

    /**
     * Opening index value (To be calculated with the LevelScaleCode)
     *
     * @return the OpeningIndexValue field
     */
    public OpeningIndexValueField openingIndexValue() {
        return openingIndexValue;
    }

    /**
     * Index highest level of the day (To be calculated with the LevelScaleCode)
     *
     * @return the SessionHigh field
     */
    public SessionHighField sessionHigh() {
        return sessionHigh;
    }

    /**
     * Index lowest level of the day (To be calculated with the LevelScaleCode) (not including the opening index value at the level 'A' and the average weighted index with level 'R')
     *
     * @return the SessionLow field
     */
    public SessionLowField sessionLow() {
        return sessionLow;
    }

    /**
     * Percentage change of the highest index value to the value of the closing index from the previous session (To be calculated with the LevelScaleCode) Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     *
     * @return the PctChgHighIndexValPrevSession field
     */
    public PctChgHighIndexValPrevSessionField pctChgHighIndexValPrevSession() {
        return pctChgHighIndexValPrevSession;
    }

    /**
     * Percentage change of the lowest index value to the value of the closing index from the previous session (To be calculated with the LevelScaleCode) Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     *
     * @return the PctChgLowIndexValPrevSession field
     */
    public PctChgLowIndexValPrevSessionField pctChgLowIndexValPrevSession() {
        return pctChgLowIndexValPrevSession;
    }

    /**
     * Percentage change of the index value in relation to the value of the closing index from the previous session (To be calculated with the LevelScaleCode) The field is completed for messages with level '1', 'A', '2', 'C' and '5'during the index status „ZW" and „ZO". Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     *
     * @return the PctChangeIndexValPrevSession field
     */
    public PctChangeIndexValPrevSessionField pctChangeIndexValPrevSession() {
        return pctChangeIndexValPrevSession;
    }

    /**
     * Percentage change of the index value in relation to its value at the end of the previous year (To be calculated with the LevelScaleCode) The field is completed for messages with level '5'during the index status „ZW" and „ZO". Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     *
     * @return the PctChangeIndexValPrevYear field
     */
    public PctChangeIndexValPrevYearField pctChangeIndexValPrevYear() {
        return pctChangeIndexValPrevYear;
    }

    /**
     * Capitalisation of the portfolio for the closing index expressed in the currency of the index, on basis of which the closing index is calculated
     *
     * @return the CapitalisationPortfolio field
     */
    public CapitalisationPortfolioField capitalisationPortfolio() {
        return capitalisationPortfolio;
    }

    /**
     * Index adjustment coefficient K(t) for the closing index (To be combined with IndexAdjustmentScaleCode)
     *
     * @return the IndexAdjustmentCoefficient field
     */
    public IndexAdjustmentCoefficientField indexAdjustmentCoefficient() {
        return indexAdjustmentCoefficient;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * To be combined with values of the following fields : IndexLevel SessionHigh, SessionLow, IndIndexOpeningPortfolio, PercentChangeTOI, PctChangeIndexValPrevSession, PctChangeIndexValPrevYear, TOI, PointChange, ValueTrading, IndexValueBid, IndexValueAsk, MidSpreadIndex, DifferenceCentralSpread
     *
     * @return the LevelScaleCode field
     */
    public LevelScaleCodeField levelScaleCode() {
        return levelScaleCode;
    }

    /**
     * To be combined with CapitalisationPortfolio Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     *
     * @return the CapitalisationScaleCode field
     */
    public CapitalisationScaleCodeField capitalisationScaleCode() {
        return capitalisationScaleCode;
    }

    /**
     * To be combined with IndexAdjustmentCoefficient
     *
     * @return the IndexAdjustmentScaleCode field
     */
    public IndexAdjustmentScaleCodeField indexAdjustmentScaleCode() {
        return indexAdjustmentScaleCode;
    }

    /**
     * Time of the publication of the closing value of the index at a given session.. Format HHMMSS. Time use CET
     *
     * @return the TimeClosing field
     */
    public TimeClosingField timeClosing() {
        return timeClosing;
    }

    /**
     * Time of the publication of the opening value of the index
     *
     * @return the TimeOpening field
     */
    public TimeOpeningField timeOpening() {
        return timeOpening;
    }

    /**
     * Time of the publication of the full opening value of the index portfolio for W(t) = 100%. The time of sending the message 546 with level 'B' Format HHMMSS or zero in case the indicator W(t) has not reached 100%. Time use CET
     *
     * @return the TimeFullOpening field
     */
    public TimeFullOpeningField timeFullOpening() {
        return timeFullOpening;
    }

    /**
     * Time of the publication of the highest value of the index
     *
     * @return the TimeHigh field
     */
    public TimeHighField timeHigh() {
        return timeHigh;
    }

    /**
     * Time of the publication of the lowest value of the index
     *
     * @return the TimeLow field
     */
    public TimeLowField timeLow() {
        return timeLow;
    }

    /**
     * Marker of the percentage change of the highest value of the index to the closing index value from the previous session
     *
     * @return the MarkerHigh field
     */
    public MarkerHighField markerHigh() {
        return markerHigh;
    }

    /**
     * Marker of the percentage change of the lowest value of the index to the closing index value from the previous session
     *
     * @return the MarkerLow field
     */
    public MarkerLowField markerLow() {
        return markerLow;
    }

    /**
     * Marker of the percentage change of the index at a particular session to the closing index value from the previous session
     *
     * @return the MarkerClosingPrevSession field
     */
    public MarkerClosingPrevSessionField markerClosingPrevSession() {
        return markerClosingPrevSession;
    }

    /**
     * Marker of the percentage change of the closing value of the index to its value at the end of the previous year
     *
     * @return the MarkerClosingPrevYear field
     */
    public MarkerClosingPrevYearField markerClosingPrevYear() {
        return markerClosingPrevYear;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!sourceSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += SourceSeqNumField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!closingIndexValue.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingIndexValueField.BYTE_LENGTH;
        if (!indOpeningPortfolio.parse(data, cursor)) {
            return false;
        }
        cursor += IndOpeningPortfolioField.BYTE_LENGTH;
        if (!openingIndexValue.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningIndexValueField.BYTE_LENGTH;
        if (!sessionHigh.parse(data, cursor)) {
            return false;
        }
        cursor += SessionHighField.BYTE_LENGTH;
        if (!sessionLow.parse(data, cursor)) {
            return false;
        }
        cursor += SessionLowField.BYTE_LENGTH;
        if (!pctChgHighIndexValPrevSession.parse(data, cursor)) {
            return false;
        }
        cursor += PctChgHighIndexValPrevSessionField.BYTE_LENGTH;
        if (!pctChgLowIndexValPrevSession.parse(data, cursor)) {
            return false;
        }
        cursor += PctChgLowIndexValPrevSessionField.BYTE_LENGTH;
        if (!pctChangeIndexValPrevSession.parse(data, cursor)) {
            return false;
        }
        cursor += PctChangeIndexValPrevSessionField.BYTE_LENGTH;
        if (!pctChangeIndexValPrevYear.parse(data, cursor)) {
            return false;
        }
        cursor += PctChangeIndexValPrevYearField.BYTE_LENGTH;
        if (!capitalisationPortfolio.parse(data, cursor)) {
            return false;
        }
        cursor += CapitalisationPortfolioField.BYTE_LENGTH;
        if (!indexAdjustmentCoefficient.parse(data, cursor)) {
            return false;
        }
        cursor += IndexAdjustmentCoefficientField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!levelScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += LevelScaleCodeField.BYTE_LENGTH;
        if (!capitalisationScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += CapitalisationScaleCodeField.BYTE_LENGTH;
        if (!indexAdjustmentScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += IndexAdjustmentScaleCodeField.BYTE_LENGTH;
        if (!timeClosing.parse(data, cursor)) {
            return false;
        }
        cursor += TimeClosingField.BYTE_LENGTH;
        if (!timeOpening.parse(data, cursor)) {
            return false;
        }
        cursor += TimeOpeningField.BYTE_LENGTH;
        if (!timeFullOpening.parse(data, cursor)) {
            return false;
        }
        cursor += TimeFullOpeningField.BYTE_LENGTH;
        if (!timeHigh.parse(data, cursor)) {
            return false;
        }
        cursor += TimeHighField.BYTE_LENGTH;
        if (!timeLow.parse(data, cursor)) {
            return false;
        }
        cursor += TimeLowField.BYTE_LENGTH;
        if (!markerHigh.parse(data, cursor)) {
            return false;
        }
        cursor += MarkerHighField.BYTE_LENGTH;
        if (!markerLow.parse(data, cursor)) {
            return false;
        }
        cursor += MarkerLowField.BYTE_LENGTH;
        if (!markerClosingPrevSession.parse(data, cursor)) {
            return false;
        }
        cursor += MarkerClosingPrevSessionField.BYTE_LENGTH;
        if (!markerClosingPrevYear.parse(data, cursor)) {
            return false;
        }
        cursor += MarkerClosingPrevYearField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = closingIndexValue.encode(data, cursor);
        cursor = indOpeningPortfolio.encode(data, cursor);
        cursor = openingIndexValue.encode(data, cursor);
        cursor = sessionHigh.encode(data, cursor);
        cursor = sessionLow.encode(data, cursor);
        cursor = pctChgHighIndexValPrevSession.encode(data, cursor);
        cursor = pctChgLowIndexValPrevSession.encode(data, cursor);
        cursor = pctChangeIndexValPrevSession.encode(data, cursor);
        cursor = pctChangeIndexValPrevYear.encode(data, cursor);
        cursor = capitalisationPortfolio.encode(data, cursor);
        cursor = indexAdjustmentCoefficient.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = levelScaleCode.encode(data, cursor);
        cursor = capitalisationScaleCode.encode(data, cursor);
        cursor = indexAdjustmentScaleCode.encode(data, cursor);
        cursor = timeClosing.encode(data, cursor);
        cursor = timeOpening.encode(data, cursor);
        cursor = timeFullOpening.encode(data, cursor);
        cursor = timeHigh.encode(data, cursor);
        cursor = timeLow.encode(data, cursor);
        cursor = markerHigh.encode(data, cursor);
        cursor = markerLow.encode(data, cursor);
        cursor = markerClosingPrevSession.encode(data, cursor);
        cursor = markerClosingPrevYear.encode(data, cursor);
        if (buffer != null && buffer.length >= 100) {
            System.arraycopy(buffer, 99, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "SourceTime" -> Optional.of(sourceTime);
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "SystemId" -> Optional.of(systemId);
            case "ClosingIndexValue" -> Optional.of(closingIndexValue);
            case "IndOpeningPortfolio" -> Optional.of(indOpeningPortfolio);
            case "OpeningIndexValue" -> Optional.of(openingIndexValue);
            case "SessionHigh" -> Optional.of(sessionHigh);
            case "SessionLow" -> Optional.of(sessionLow);
            case "PctChgHighIndexValPrevSession" -> Optional.of(pctChgHighIndexValPrevSession);
            case "PctChgLowIndexValPrevSession" -> Optional.of(pctChgLowIndexValPrevSession);
            case "PctChangeIndexValPrevSession" -> Optional.of(pctChangeIndexValPrevSession);
            case "PctChangeIndexValPrevYear" -> Optional.of(pctChangeIndexValPrevYear);
            case "CapitalisationPortfolio" -> Optional.of(capitalisationPortfolio);
            case "IndexAdjustmentCoefficient" -> Optional.of(indexAdjustmentCoefficient);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "LevelScaleCode" -> Optional.of(levelScaleCode);
            case "CapitalisationScaleCode" -> Optional.of(capitalisationScaleCode);
            case "IndexAdjustmentScaleCode" -> Optional.of(indexAdjustmentScaleCode);
            case "TimeClosing" -> Optional.of(timeClosing);
            case "TimeOpening" -> Optional.of(timeOpening);
            case "TimeFullOpening" -> Optional.of(timeFullOpening);
            case "TimeHigh" -> Optional.of(timeHigh);
            case "TimeLow" -> Optional.of(timeLow);
            case "MarkerHigh" -> Optional.of(markerHigh);
            case "MarkerLow" -> Optional.of(markerLow);
            case "MarkerClosingPrevSession" -> Optional.of(markerClosingPrevSession);
            case "MarkerClosingPrevYear" -> Optional.of(markerClosingPrevYear);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof IndexSummaryMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndexSummaryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
