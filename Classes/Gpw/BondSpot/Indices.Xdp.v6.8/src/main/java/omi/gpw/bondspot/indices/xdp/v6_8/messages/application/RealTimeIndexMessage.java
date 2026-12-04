package omi.gpw.bondspot.indices.xdp.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.DifferenceCentralSpreadField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.DisseminationFrequencyMarkerField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.IndIndexOpeningPortfolioField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.IndexLevelCodeField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.IndexLevelField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.IndexStatusIndicatorField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.IndexValueAskField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.IndexValueBidField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.LevelScaleCodeField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.MarkerDifferenceCentralSpreadField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.MarkerPctChgIndexValPrevSessField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.MarkerPctChgIndexValPrevYearField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.MarkerPercentChangeToiField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.MarkerPointChangeField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.MidSpreadIndexField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.NumOfActiveInstrumentsField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.NumOfInstrOfDecreasingQtField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.NumOfInstrOfIncreasingQtField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.NumOfInstrOfUnchangedQtField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.PctChangeIndexValPrevSessionField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.PctChangeIndexValPrevYearField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.PercentChangeToiField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.PointChangeField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SessionHighField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SessionLowField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SourceSeqNumField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SourceTimeField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SourceTimeMicroSecsField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SymbolIndexField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.SystemIdField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.TimeFirstHighField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.TimeFirstLowField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.ToiField;
import omi.gpw.bondspot.indices.xdp.v6_8.fields.ValueTradingField;
import omi.gpw.bondspot.indices.xdp.v6_8.types.Field;
import omi.gpw.bondspot.indices.xdp.v6_8.types.Message;
import omi.gpw.bondspot.indices.xdp.v6_8.types.PrintOptions;

/**
 * Represents the RealTimeIndexMessage message from the Indices protocol.
 *
 * <p>The real time index message handles the real-time characteristics of an index</p>
 */
public final class RealTimeIndexMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 108;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Real Time Index Message";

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
     * The value of the last level for the index according to the definition provided in the IndexLevelCode (To be calculated with the LevelScaleCode)
     */
    private final IndexLevelField indexLevel = new IndexLevelField();

    /**
     * Index highest level of the day (To be calculated with the LevelScaleCode)
     */
    private final SessionHighField sessionHigh = new SessionHighField();

    /**
     * Index lowest level of the day (To be calculated with the LevelScaleCode) (not including the opening index value at the level 'A' and the average weighted index with level 'R')
     */
    private final SessionLowField sessionLow = new SessionLowField();

    /**
     * Indicator of the index opening portfolio W(t) (To be calculated with the LevelScaleCode) The percentage change of the value of the packages of the instruments, for which the quotation was set to the total value of the index portfolio
     */
    private final IndIndexOpeningPortfolioField indIndexOpeningPortfolio = new IndIndexOpeningPortfolioField();

    /**
     * Percentage change of TOI in relation to the value of the closing index from the previous session (To be calculated with the LevelScaleCode) The field is completed only for messages with the level '8', '3' and '9'
     */
    private final PercentChangeToiField percentChangeToi = new PercentChangeToiField();

    /**
     * Percentage change of the index value in relation to the value of the closing index from the previous session (To be calculated with the LevelScaleCode) The field is completed for messages with level '1', 'A', '2', 'C' and '5'during the index status „ZW" and „ZO". Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     */
    private final PctChangeIndexValPrevSessionField pctChangeIndexValPrevSession = new PctChangeIndexValPrevSessionField();

    /**
     * Percentage change of the index value in relation to its value at the end of the previous year (To be calculated with the LevelScaleCode) The field is completed for messages with level '5'during the index status „ZW" and „ZO". Not used for strategy index (in 548 message the field ProductClassification filled in with value "M")
     */
    private final PctChangeIndexValPrevYearField pctChangeIndexValPrevYear = new PctChangeIndexValPrevYearField();

    /**
     * Theoretical opening index calculated during the index status „TO" (the field completed only for message with level '8') or during the index status „PO" (the field completed only for message with level '3' and '9')
     */
    private final ToiField toi = new ToiField();

    /**
     * The point change of the index to the previous value of the index (To be calculated with the LevelScaleCode)
     */
    private final PointChangeField pointChange = new PointChangeField();

    /**
     * Value of trading in the instruments from the given index (To be calculated with the LevelScaleCode)
     */
    private final ValueTradingField valueTrading = new ValueTradingField();

    /**
     * The calculated value of the buy index based on the best buy offers of instruments (To be calculated with the LevelScaleCode) The field is completed for messages with level '3', '1' and '2' till the end continuous trading phase
     */
    private final IndexValueBidField indexValueBid = new IndexValueBidField();

    /**
     * The calculated value of the sell index based on the best sell offers of instruments
     */
    private final IndexValueAskField indexValueAsk = new IndexValueAskField();

    /**
     * Arithmetic mean of the values of the fields: "Index value according to buy offers" and „Index value according to sell offers" (To be calculated with the LevelScaleCode) The field is completed for messages with level '3', '1' and '2' till the end continuous trading phase
     */
    private final MidSpreadIndexField midSpreadIndex = new MidSpreadIndexField();

    /**
     * The point difference of central spread to the current value of index (To be calculated with the LevelScaleCode) The field is completed for messages with level '1' and '2' till the end continuous trading phase
     */
    private final DifferenceCentralSpreadField differenceCentralSpread = new DifferenceCentralSpreadField();

    /**
     * Number of instruments – participants of the index, for which the quotation was set during the session
     */
    private final NumOfActiveInstrumentsField numOfActiveInstruments = new NumOfActiveInstrumentsField();

    /**
     * The number of instruments from the index portfolio, whose quotation at the current session is lower than the reference quotation at the session on the previous day
     */
    private final NumOfInstrOfDecreasingQtField numOfInstrOfDecreasingQt = new NumOfInstrOfDecreasingQtField();

    /**
     * The number of instruments the from index portfolio, whose quotation at the current session is higher than the reference quotation at the session on the previous day
     */
    private final NumOfInstrOfIncreasingQtField numOfInstrOfIncreasingQt = new NumOfInstrOfIncreasingQtField();

    /**
     * The number of instruments from the index portfolio, whose quotation at the current session did not change as compared with the closing quotation at the session on the previous day
     */
    private final NumOfInstrOfUnchangedQtField numOfInstrOfUnchangedQt = new NumOfInstrOfUnchangedQtField();

    /**
     * Number of micro seconds to be combined with SourceTime
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * To be combined with values of the following fields : IndexLevel SessionHigh, SessionLow, IndIndexOpeningPortfolio, PercentChangeTOI, PctChangeIndexValPrevSession, PctChangeIndexValPrevYear, TOI, PointChange, ValueTrading, IndexValueBid, IndexValueAsk, MidSpreadIndex, DifferenceCentralSpread
     */
    private final LevelScaleCodeField levelScaleCode = new LevelScaleCodeField();

    /**
     * The time at which the highest value of a given index was published for the first time
     */
    private final TimeFirstHighField timeFirstHigh = new TimeFirstHighField();

    /**
     * The time at which the lowest value of a given index was published for the first time
     */
    private final TimeFirstLowField timeFirstLow = new TimeFirstLowField();

    /**
     * Two letter marker informing about the index status at the time of publishing the message
     */
    private final IndexStatusIndicatorField indexStatusIndicator = new IndexStatusIndicatorField();

    /**
     * Index Level Code
     */
    private final IndexLevelCodeField indexLevelCode = new IndexLevelCodeField();

    /**
     * Marker for the percentage change of TOI in relation to the value of the closing index from the previous session
     */
    private final MarkerPercentChangeToiField markerPercentChangeToi = new MarkerPercentChangeToiField();

    /**
     * The indicator for the point change of the current value of the index as compared with the previous index value
     */
    private final MarkerPctChgIndexValPrevSessField markerPctChgIndexValPrevSess = new MarkerPctChgIndexValPrevSessField();

    /**
     * Marker for the percentage change of the index value in relation to its value at the end of the previous year
     */
    private final MarkerPctChgIndexValPrevYearField markerPctChgIndexValPrevYear = new MarkerPctChgIndexValPrevYearField();

    /**
     * Marker for the point change of the index to the current value of the index
     */
    private final MarkerPointChangeField markerPointChange = new MarkerPointChangeField();

    /**
     * The marker for the point change between the central spread and the last published index value
     */
    private final MarkerDifferenceCentralSpreadField markerDifferenceCentralSpread = new MarkerDifferenceCentralSpreadField();

    /**
     * One letter marker determining, whether the information on index value will be published in the next message at a particular level
     */
    private final DisseminationFrequencyMarkerField disseminationFrequencyMarker = new DisseminationFrequencyMarkerField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceTime, sourceSeqNum, systemId, indexLevel, sessionHigh, sessionLow, indIndexOpeningPortfolio, percentChangeToi, pctChangeIndexValPrevSession, pctChangeIndexValPrevYear, toi, pointChange, valueTrading, indexValueBid, indexValueAsk, midSpreadIndex, differenceCentralSpread, numOfActiveInstruments, numOfInstrOfDecreasingQt, numOfInstrOfIncreasingQt, numOfInstrOfUnchangedQt, sourceTimeMicroSecs, levelScaleCode, timeFirstHigh, timeFirstLow, indexStatusIndicator, indexLevelCode, markerPercentChangeToi, markerPctChgIndexValPrevSess, markerPctChgIndexValPrevYear, markerPointChange, markerDifferenceCentralSpread, disseminationFrequencyMarker);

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
     * The value of the last level for the index according to the definition provided in the IndexLevelCode (To be calculated with the LevelScaleCode)
     *
     * @return the IndexLevel field
     */
    public IndexLevelField indexLevel() {
        return indexLevel;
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
     * Indicator of the index opening portfolio W(t) (To be calculated with the LevelScaleCode) The percentage change of the value of the packages of the instruments, for which the quotation was set to the total value of the index portfolio
     *
     * @return the IndIndexOpeningPortfolio field
     */
    public IndIndexOpeningPortfolioField indIndexOpeningPortfolio() {
        return indIndexOpeningPortfolio;
    }

    /**
     * Percentage change of TOI in relation to the value of the closing index from the previous session (To be calculated with the LevelScaleCode) The field is completed only for messages with the level '8', '3' and '9'
     *
     * @return the PercentChangeToi field
     */
    public PercentChangeToiField percentChangeToi() {
        return percentChangeToi;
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
     * Theoretical opening index calculated during the index status „TO" (the field completed only for message with level '8') or during the index status „PO" (the field completed only for message with level '3' and '9')
     *
     * @return the Toi field
     */
    public ToiField toi() {
        return toi;
    }

    /**
     * The point change of the index to the previous value of the index (To be calculated with the LevelScaleCode)
     *
     * @return the PointChange field
     */
    public PointChangeField pointChange() {
        return pointChange;
    }

    /**
     * Value of trading in the instruments from the given index (To be calculated with the LevelScaleCode)
     *
     * @return the ValueTrading field
     */
    public ValueTradingField valueTrading() {
        return valueTrading;
    }

    /**
     * The calculated value of the buy index based on the best buy offers of instruments (To be calculated with the LevelScaleCode) The field is completed for messages with level '3', '1' and '2' till the end continuous trading phase
     *
     * @return the IndexValueBid field
     */
    public IndexValueBidField indexValueBid() {
        return indexValueBid;
    }

    /**
     * The calculated value of the sell index based on the best sell offers of instruments
     *
     * @return the IndexValueAsk field
     */
    public IndexValueAskField indexValueAsk() {
        return indexValueAsk;
    }

    /**
     * Arithmetic mean of the values of the fields: "Index value according to buy offers" and „Index value according to sell offers" (To be calculated with the LevelScaleCode) The field is completed for messages with level '3', '1' and '2' till the end continuous trading phase
     *
     * @return the MidSpreadIndex field
     */
    public MidSpreadIndexField midSpreadIndex() {
        return midSpreadIndex;
    }

    /**
     * The point difference of central spread to the current value of index (To be calculated with the LevelScaleCode) The field is completed for messages with level '1' and '2' till the end continuous trading phase
     *
     * @return the DifferenceCentralSpread field
     */
    public DifferenceCentralSpreadField differenceCentralSpread() {
        return differenceCentralSpread;
    }

    /**
     * Number of instruments – participants of the index, for which the quotation was set during the session
     *
     * @return the NumOfActiveInstruments field
     */
    public NumOfActiveInstrumentsField numOfActiveInstruments() {
        return numOfActiveInstruments;
    }

    /**
     * The number of instruments from the index portfolio, whose quotation at the current session is lower than the reference quotation at the session on the previous day
     *
     * @return the NumOfInstrOfDecreasingQt field
     */
    public NumOfInstrOfDecreasingQtField numOfInstrOfDecreasingQt() {
        return numOfInstrOfDecreasingQt;
    }

    /**
     * The number of instruments the from index portfolio, whose quotation at the current session is higher than the reference quotation at the session on the previous day
     *
     * @return the NumOfInstrOfIncreasingQt field
     */
    public NumOfInstrOfIncreasingQtField numOfInstrOfIncreasingQt() {
        return numOfInstrOfIncreasingQt;
    }

    /**
     * The number of instruments from the index portfolio, whose quotation at the current session did not change as compared with the closing quotation at the session on the previous day
     *
     * @return the NumOfInstrOfUnchangedQt field
     */
    public NumOfInstrOfUnchangedQtField numOfInstrOfUnchangedQt() {
        return numOfInstrOfUnchangedQt;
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
     * The time at which the highest value of a given index was published for the first time
     *
     * @return the TimeFirstHigh field
     */
    public TimeFirstHighField timeFirstHigh() {
        return timeFirstHigh;
    }

    /**
     * The time at which the lowest value of a given index was published for the first time
     *
     * @return the TimeFirstLow field
     */
    public TimeFirstLowField timeFirstLow() {
        return timeFirstLow;
    }

    /**
     * Two letter marker informing about the index status at the time of publishing the message
     *
     * @return the IndexStatusIndicator field
     */
    public IndexStatusIndicatorField indexStatusIndicator() {
        return indexStatusIndicator;
    }

    /**
     * Index Level Code
     *
     * @return the IndexLevelCode field
     */
    public IndexLevelCodeField indexLevelCode() {
        return indexLevelCode;
    }

    /**
     * Marker for the percentage change of TOI in relation to the value of the closing index from the previous session
     *
     * @return the MarkerPercentChangeToi field
     */
    public MarkerPercentChangeToiField markerPercentChangeToi() {
        return markerPercentChangeToi;
    }

    /**
     * The indicator for the point change of the current value of the index as compared with the previous index value
     *
     * @return the MarkerPctChgIndexValPrevSess field
     */
    public MarkerPctChgIndexValPrevSessField markerPctChgIndexValPrevSess() {
        return markerPctChgIndexValPrevSess;
    }

    /**
     * Marker for the percentage change of the index value in relation to its value at the end of the previous year
     *
     * @return the MarkerPctChgIndexValPrevYear field
     */
    public MarkerPctChgIndexValPrevYearField markerPctChgIndexValPrevYear() {
        return markerPctChgIndexValPrevYear;
    }

    /**
     * Marker for the point change of the index to the current value of the index
     *
     * @return the MarkerPointChange field
     */
    public MarkerPointChangeField markerPointChange() {
        return markerPointChange;
    }

    /**
     * The marker for the point change between the central spread and the last published index value
     *
     * @return the MarkerDifferenceCentralSpread field
     */
    public MarkerDifferenceCentralSpreadField markerDifferenceCentralSpread() {
        return markerDifferenceCentralSpread;
    }

    /**
     * One letter marker determining, whether the information on index value will be published in the next message at a particular level
     *
     * @return the DisseminationFrequencyMarker field
     */
    public DisseminationFrequencyMarkerField disseminationFrequencyMarker() {
        return disseminationFrequencyMarker;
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
        return new int[0];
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
        if (!indexLevel.parse(data, cursor)) {
            return false;
        }
        cursor += IndexLevelField.BYTE_LENGTH;
        if (!sessionHigh.parse(data, cursor)) {
            return false;
        }
        cursor += SessionHighField.BYTE_LENGTH;
        if (!sessionLow.parse(data, cursor)) {
            return false;
        }
        cursor += SessionLowField.BYTE_LENGTH;
        if (!indIndexOpeningPortfolio.parse(data, cursor)) {
            return false;
        }
        cursor += IndIndexOpeningPortfolioField.BYTE_LENGTH;
        if (!percentChangeToi.parse(data, cursor)) {
            return false;
        }
        cursor += PercentChangeToiField.BYTE_LENGTH;
        if (!pctChangeIndexValPrevSession.parse(data, cursor)) {
            return false;
        }
        cursor += PctChangeIndexValPrevSessionField.BYTE_LENGTH;
        if (!pctChangeIndexValPrevYear.parse(data, cursor)) {
            return false;
        }
        cursor += PctChangeIndexValPrevYearField.BYTE_LENGTH;
        if (!toi.parse(data, cursor)) {
            return false;
        }
        cursor += ToiField.BYTE_LENGTH;
        if (!pointChange.parse(data, cursor)) {
            return false;
        }
        cursor += PointChangeField.BYTE_LENGTH;
        if (!valueTrading.parse(data, cursor)) {
            return false;
        }
        cursor += ValueTradingField.BYTE_LENGTH;
        if (!indexValueBid.parse(data, cursor)) {
            return false;
        }
        cursor += IndexValueBidField.BYTE_LENGTH;
        if (!indexValueAsk.parse(data, cursor)) {
            return false;
        }
        cursor += IndexValueAskField.BYTE_LENGTH;
        if (!midSpreadIndex.parse(data, cursor)) {
            return false;
        }
        cursor += MidSpreadIndexField.BYTE_LENGTH;
        if (!differenceCentralSpread.parse(data, cursor)) {
            return false;
        }
        cursor += DifferenceCentralSpreadField.BYTE_LENGTH;
        if (!numOfActiveInstruments.parse(data, cursor)) {
            return false;
        }
        cursor += NumOfActiveInstrumentsField.BYTE_LENGTH;
        if (!numOfInstrOfDecreasingQt.parse(data, cursor)) {
            return false;
        }
        cursor += NumOfInstrOfDecreasingQtField.BYTE_LENGTH;
        if (!numOfInstrOfIncreasingQt.parse(data, cursor)) {
            return false;
        }
        cursor += NumOfInstrOfIncreasingQtField.BYTE_LENGTH;
        if (!numOfInstrOfUnchangedQt.parse(data, cursor)) {
            return false;
        }
        cursor += NumOfInstrOfUnchangedQtField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!levelScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += LevelScaleCodeField.BYTE_LENGTH;
        if (!timeFirstHigh.parse(data, cursor)) {
            return false;
        }
        cursor += TimeFirstHighField.BYTE_LENGTH;
        if (!timeFirstLow.parse(data, cursor)) {
            return false;
        }
        cursor += TimeFirstLowField.BYTE_LENGTH;
        if (!indexStatusIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += IndexStatusIndicatorField.BYTE_LENGTH;
        if (!indexLevelCode.parse(data, cursor)) {
            return false;
        }
        cursor += IndexLevelCodeField.BYTE_LENGTH;
        if (!markerPercentChangeToi.parse(data, cursor)) {
            return false;
        }
        cursor += MarkerPercentChangeToiField.BYTE_LENGTH;
        if (!markerPctChgIndexValPrevSess.parse(data, cursor)) {
            return false;
        }
        cursor += MarkerPctChgIndexValPrevSessField.BYTE_LENGTH;
        if (!markerPctChgIndexValPrevYear.parse(data, cursor)) {
            return false;
        }
        cursor += MarkerPctChgIndexValPrevYearField.BYTE_LENGTH;
        if (!markerPointChange.parse(data, cursor)) {
            return false;
        }
        cursor += MarkerPointChangeField.BYTE_LENGTH;
        if (!markerDifferenceCentralSpread.parse(data, cursor)) {
            return false;
        }
        cursor += MarkerDifferenceCentralSpreadField.BYTE_LENGTH;
        return disseminationFrequencyMarker.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = indexLevel.encode(data, cursor);
        cursor = sessionHigh.encode(data, cursor);
        cursor = sessionLow.encode(data, cursor);
        cursor = indIndexOpeningPortfolio.encode(data, cursor);
        cursor = percentChangeToi.encode(data, cursor);
        cursor = pctChangeIndexValPrevSession.encode(data, cursor);
        cursor = pctChangeIndexValPrevYear.encode(data, cursor);
        cursor = toi.encode(data, cursor);
        cursor = pointChange.encode(data, cursor);
        cursor = valueTrading.encode(data, cursor);
        cursor = indexValueBid.encode(data, cursor);
        cursor = indexValueAsk.encode(data, cursor);
        cursor = midSpreadIndex.encode(data, cursor);
        cursor = differenceCentralSpread.encode(data, cursor);
        cursor = numOfActiveInstruments.encode(data, cursor);
        cursor = numOfInstrOfDecreasingQt.encode(data, cursor);
        cursor = numOfInstrOfIncreasingQt.encode(data, cursor);
        cursor = numOfInstrOfUnchangedQt.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = levelScaleCode.encode(data, cursor);
        cursor = timeFirstHigh.encode(data, cursor);
        cursor = timeFirstLow.encode(data, cursor);
        cursor = indexStatusIndicator.encode(data, cursor);
        cursor = indexLevelCode.encode(data, cursor);
        cursor = markerPercentChangeToi.encode(data, cursor);
        cursor = markerPctChgIndexValPrevSess.encode(data, cursor);
        cursor = markerPctChgIndexValPrevYear.encode(data, cursor);
        cursor = markerPointChange.encode(data, cursor);
        cursor = markerDifferenceCentralSpread.encode(data, cursor);
        cursor = disseminationFrequencyMarker.encode(data, cursor);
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
            case "IndexLevel" -> Optional.of(indexLevel);
            case "SessionHigh" -> Optional.of(sessionHigh);
            case "SessionLow" -> Optional.of(sessionLow);
            case "IndIndexOpeningPortfolio" -> Optional.of(indIndexOpeningPortfolio);
            case "PercentChangeToi" -> Optional.of(percentChangeToi);
            case "PctChangeIndexValPrevSession" -> Optional.of(pctChangeIndexValPrevSession);
            case "PctChangeIndexValPrevYear" -> Optional.of(pctChangeIndexValPrevYear);
            case "Toi" -> Optional.of(toi);
            case "PointChange" -> Optional.of(pointChange);
            case "ValueTrading" -> Optional.of(valueTrading);
            case "IndexValueBid" -> Optional.of(indexValueBid);
            case "IndexValueAsk" -> Optional.of(indexValueAsk);
            case "MidSpreadIndex" -> Optional.of(midSpreadIndex);
            case "DifferenceCentralSpread" -> Optional.of(differenceCentralSpread);
            case "NumOfActiveInstruments" -> Optional.of(numOfActiveInstruments);
            case "NumOfInstrOfDecreasingQt" -> Optional.of(numOfInstrOfDecreasingQt);
            case "NumOfInstrOfIncreasingQt" -> Optional.of(numOfInstrOfIncreasingQt);
            case "NumOfInstrOfUnchangedQt" -> Optional.of(numOfInstrOfUnchangedQt);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "LevelScaleCode" -> Optional.of(levelScaleCode);
            case "TimeFirstHigh" -> Optional.of(timeFirstHigh);
            case "TimeFirstLow" -> Optional.of(timeFirstLow);
            case "IndexStatusIndicator" -> Optional.of(indexStatusIndicator);
            case "IndexLevelCode" -> Optional.of(indexLevelCode);
            case "MarkerPercentChangeToi" -> Optional.of(markerPercentChangeToi);
            case "MarkerPctChgIndexValPrevSess" -> Optional.of(markerPctChgIndexValPrevSess);
            case "MarkerPctChgIndexValPrevYear" -> Optional.of(markerPctChgIndexValPrevYear);
            case "MarkerPointChange" -> Optional.of(markerPointChange);
            case "MarkerDifferenceCentralSpread" -> Optional.of(markerDifferenceCentralSpread);
            case "DisseminationFrequencyMarker" -> Optional.of(disseminationFrequencyMarker);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RealTimeIndexMessage message)) {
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
        if (!(other instanceof RealTimeIndexMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
