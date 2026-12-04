package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.AskPriceValidCountsField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.AskTotalVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BidPriceValidCountsField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BidTotalVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BoardEventGroupCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BoardEventIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BoardIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.EstimatedTradingPriceField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.EstimatedTradingVolumeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.LowerLimitOfDynamicPriceRangeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.ProcessingTimeOfTradingSystemField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.SessionIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.StartTimeOfABoardEventField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.UpperLimitOfDynamicPriceRangeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.groups.FiveLevelsEntry;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.groups.FiveLevelsList;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.PrintOptions;

/**
 * Represents the DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage message from the NightDerivatives protocol.
 *
 * <p>Derivatives Market Operation TS plus Quote (Five levels). Per-issue session-state event followed by full five-level quote state.</p>
 */
public final class DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 354;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Derivatives Market Operation Ts Plus Quote Five Levels Message";

    /**
     * The number of entries that FiveLevels carries on the wire.
     */
    public static final int FIVE_LEVELS_COUNT = 5;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     */
    private final BoardIdField boardId = new BoardIdField();

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     */
    private final SessionIdField sessionId = new SessionIdField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * HHMMSSuuuuuu.
     */
    private final ProcessingTimeOfTradingSystemField processingTimeOfTradingSystem = new ProcessingTimeOfTradingSystemField();

    /**
     * An ID indicates an event that occurs on a Board in a designated time.
     */
    private final BoardEventIdField boardEventId = new BoardEventIdField();

    /**
     * The time when a Board Event occurs.
     */
    private final StartTimeOfABoardEventField startTimeOfABoardEvent = new StartTimeOfABoardEventField();

    /**
     * Board Event Group Code (Bitwise operation) ▦▦ Code ▦▦ 1: A regular Issue (Not an issue on the last trading day) 2: An issue on the Last trading day 4: A regular issue (Not a discrete-time traded issue.
     */
    private final BoardEventGroupCodeField boardEventGroupCode = new BoardEventGroupCodeField();

    /**
     * Upper Limit of Dynamic Price Range.
     */
    private final UpperLimitOfDynamicPriceRangeField upperLimitOfDynamicPriceRange = new UpperLimitOfDynamicPriceRangeField();

    /**
     * Lower Limit of Dynamic Price Range.
     */
    private final LowerLimitOfDynamicPriceRangeField lowerLimitOfDynamicPriceRange = new LowerLimitOfDynamicPriceRangeField();

    /**
     * Ask Total Volume.
     */
    private final AskTotalVolumeField askTotalVolume = new AskTotalVolumeField();

    /**
     * Bid Total Volume.
     */
    private final BidTotalVolumeField bidTotalVolume = new BidTotalVolumeField();

    /**
     * Ask Price_ Valid Counts.
     */
    private final AskPriceValidCountsField askPriceValidCounts = new AskPriceValidCountsField();

    /**
     * Bid Price_ Valid Counts.
     */
    private final BidPriceValidCountsField bidPriceValidCounts = new BidPriceValidCountsField();

    /**
     * An estimated trading price before the single price trade session.
     */
    private final EstimatedTradingPriceField estimatedTradingPrice = new EstimatedTradingPriceField();

    /**
     * An estimated trading volume before the single price trade session.
     */
    private final EstimatedTradingVolumeField estimatedTradingVolume = new EstimatedTradingVolumeField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * One of the book's best 5 levels: price, volume and order count of each side (empty level: volume 0)
     */
    private final FiveLevelsList fiveLevels = new FiveLevelsList(FIVE_LEVELS_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, boardId, sessionId, isinCode, aDesignatedNumberForAnIssue, processingTimeOfTradingSystem, boardEventId, startTimeOfABoardEvent, boardEventGroupCode, upperLimitOfDynamicPriceRange, lowerLimitOfDynamicPriceRange, askTotalVolume, bidTotalVolume, askPriceValidCounts, bidPriceValidCounts, estimatedTradingPrice, estimatedTradingVolume, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     *
     * @return the BoardId field
     */
    public BoardIdField boardId() {
        return boardId;
    }

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     *
     * @return the SessionId field
     */
    public SessionIdField sessionId() {
        return sessionId;
    }

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the ADesignatedNumberForAnIssue field
     */
    public ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue() {
        return aDesignatedNumberForAnIssue;
    }

    /**
     * HHMMSSuuuuuu.
     *
     * @return the ProcessingTimeOfTradingSystem field
     */
    public ProcessingTimeOfTradingSystemField processingTimeOfTradingSystem() {
        return processingTimeOfTradingSystem;
    }

    /**
     * An ID indicates an event that occurs on a Board in a designated time.
     *
     * @return the BoardEventId field
     */
    public BoardEventIdField boardEventId() {
        return boardEventId;
    }

    /**
     * The time when a Board Event occurs.
     *
     * @return the StartTimeOfABoardEvent field
     */
    public StartTimeOfABoardEventField startTimeOfABoardEvent() {
        return startTimeOfABoardEvent;
    }

    /**
     * Board Event Group Code (Bitwise operation) ▦▦ Code ▦▦ 1: A regular Issue (Not an issue on the last trading day) 2: An issue on the Last trading day 4: A regular issue (Not a discrete-time traded issue.
     *
     * @return the BoardEventGroupCode field
     */
    public BoardEventGroupCodeField boardEventGroupCode() {
        return boardEventGroupCode;
    }

    /**
     * Upper Limit of Dynamic Price Range.
     *
     * @return the UpperLimitOfDynamicPriceRange field
     */
    public UpperLimitOfDynamicPriceRangeField upperLimitOfDynamicPriceRange() {
        return upperLimitOfDynamicPriceRange;
    }

    /**
     * Lower Limit of Dynamic Price Range.
     *
     * @return the LowerLimitOfDynamicPriceRange field
     */
    public LowerLimitOfDynamicPriceRangeField lowerLimitOfDynamicPriceRange() {
        return lowerLimitOfDynamicPriceRange;
    }

    /**
     * Ask Total Volume.
     *
     * @return the AskTotalVolume field
     */
    public AskTotalVolumeField askTotalVolume() {
        return askTotalVolume;
    }

    /**
     * Bid Total Volume.
     *
     * @return the BidTotalVolume field
     */
    public BidTotalVolumeField bidTotalVolume() {
        return bidTotalVolume;
    }

    /**
     * Ask Price_ Valid Counts.
     *
     * @return the AskPriceValidCounts field
     */
    public AskPriceValidCountsField askPriceValidCounts() {
        return askPriceValidCounts;
    }

    /**
     * Bid Price_ Valid Counts.
     *
     * @return the BidPriceValidCounts field
     */
    public BidPriceValidCountsField bidPriceValidCounts() {
        return bidPriceValidCounts;
    }

    /**
     * An estimated trading price before the single price trade session.
     *
     * @return the EstimatedTradingPrice field
     */
    public EstimatedTradingPriceField estimatedTradingPrice() {
        return estimatedTradingPrice;
    }

    /**
     * An estimated trading volume before the single price trade session.
     *
     * @return the EstimatedTradingVolume field
     */
    public EstimatedTradingVolumeField estimatedTradingVolume() {
        return estimatedTradingVolume;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
    }

    /**
     * One of the book's best 5 levels: price, volume and order count of each side (empty level: volume 0)
     *
     * <p>This list always holds 5 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the FiveLevels entries
     */
    public FiveLevelsList fiveLevels() {
        return fiveLevels;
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
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!boardId.parse(data, cursor)) {
            return false;
        }
        cursor += BoardIdField.BYTE_LENGTH;
        if (!sessionId.parse(data, cursor)) {
            return false;
        }
        cursor += SessionIdField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
        if (!processingTimeOfTradingSystem.parse(data, cursor)) {
            return false;
        }
        cursor += ProcessingTimeOfTradingSystemField.BYTE_LENGTH;
        if (!boardEventId.parse(data, cursor)) {
            return false;
        }
        cursor += BoardEventIdField.BYTE_LENGTH;
        if (!startTimeOfABoardEvent.parse(data, cursor)) {
            return false;
        }
        cursor += StartTimeOfABoardEventField.BYTE_LENGTH;
        if (!boardEventGroupCode.parse(data, cursor)) {
            return false;
        }
        cursor += BoardEventGroupCodeField.BYTE_LENGTH;
        if (!upperLimitOfDynamicPriceRange.parse(data, cursor)) {
            return false;
        }
        cursor += UpperLimitOfDynamicPriceRangeField.BYTE_LENGTH;
        if (!lowerLimitOfDynamicPriceRange.parse(data, cursor)) {
            return false;
        }
        cursor += LowerLimitOfDynamicPriceRangeField.BYTE_LENGTH;
        if (!fiveLevels.parse(data, cursor, end - 47, FIVE_LEVELS_COUNT)) {
            return false;
        }
        cursor += fiveLevels.byteLength();
        if (!askTotalVolume.parse(data, cursor)) {
            return false;
        }
        cursor += AskTotalVolumeField.BYTE_LENGTH;
        if (!bidTotalVolume.parse(data, cursor)) {
            return false;
        }
        cursor += BidTotalVolumeField.BYTE_LENGTH;
        if (!askPriceValidCounts.parse(data, cursor)) {
            return false;
        }
        cursor += AskPriceValidCountsField.BYTE_LENGTH;
        if (!bidPriceValidCounts.parse(data, cursor)) {
            return false;
        }
        cursor += BidPriceValidCountsField.BYTE_LENGTH;
        if (!estimatedTradingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += EstimatedTradingPriceField.BYTE_LENGTH;
        if (!estimatedTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += EstimatedTradingVolumeField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = boardId.encode(data, cursor);
        cursor = sessionId.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = processingTimeOfTradingSystem.encode(data, cursor);
        cursor = boardEventId.encode(data, cursor);
        cursor = startTimeOfABoardEvent.encode(data, cursor);
        cursor = boardEventGroupCode.encode(data, cursor);
        cursor = upperLimitOfDynamicPriceRange.encode(data, cursor);
        cursor = lowerLimitOfDynamicPriceRange.encode(data, cursor);
        cursor = fiveLevels.encode(data, cursor);
        cursor = askTotalVolume.encode(data, cursor);
        cursor = bidTotalVolume.encode(data, cursor);
        cursor = askPriceValidCounts.encode(data, cursor);
        cursor = bidPriceValidCounts.encode(data, cursor);
        cursor = estimatedTradingPrice.encode(data, cursor);
        cursor = estimatedTradingVolume.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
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
        fiveLevels.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return fiveLevels.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!fiveLevels.isValid()) {
            return false;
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
        if (!messageSequenceNumber.isDecoded()) {
            return Optional.of(messageSequenceNumber);
        }
        if (!boardId.isDecoded()) {
            return Optional.of(boardId);
        }
        if (!sessionId.isDecoded()) {
            return Optional.of(sessionId);
        }
        if (!isinCode.isDecoded()) {
            return Optional.of(isinCode);
        }
        if (!aDesignatedNumberForAnIssue.isDecoded()) {
            return Optional.of(aDesignatedNumberForAnIssue);
        }
        if (!processingTimeOfTradingSystem.isDecoded()) {
            return Optional.of(processingTimeOfTradingSystem);
        }
        if (!boardEventId.isDecoded()) {
            return Optional.of(boardEventId);
        }
        if (!startTimeOfABoardEvent.isDecoded()) {
            return Optional.of(startTimeOfABoardEvent);
        }
        if (!boardEventGroupCode.isDecoded()) {
            return Optional.of(boardEventGroupCode);
        }
        if (!upperLimitOfDynamicPriceRange.isDecoded()) {
            return Optional.of(upperLimitOfDynamicPriceRange);
        }
        if (!lowerLimitOfDynamicPriceRange.isDecoded()) {
            return Optional.of(lowerLimitOfDynamicPriceRange);
        }
        if (!fiveLevels.isDecoded()) {
            return fiveLevels.failedEntry().flatMap(FiveLevelsEntry::failedAt);
        }
        if (!askTotalVolume.isDecoded()) {
            return Optional.of(askTotalVolume);
        }
        if (!bidTotalVolume.isDecoded()) {
            return Optional.of(bidTotalVolume);
        }
        if (!askPriceValidCounts.isDecoded()) {
            return Optional.of(askPriceValidCounts);
        }
        if (!bidPriceValidCounts.isDecoded()) {
            return Optional.of(bidPriceValidCounts);
        }
        if (!estimatedTradingPrice.isDecoded()) {
            return Optional.of(estimatedTradingPrice);
        }
        if (!estimatedTradingVolume.isDecoded()) {
            return Optional.of(estimatedTradingVolume);
        }
        if (!endKeyword.isDecoded()) {
            return Optional.of(endKeyword);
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
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "BoardId" -> Optional.of(boardId);
            case "SessionId" -> Optional.of(sessionId);
            case "IsinCode" -> Optional.of(isinCode);
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "ProcessingTimeOfTradingSystem" -> Optional.of(processingTimeOfTradingSystem);
            case "BoardEventId" -> Optional.of(boardEventId);
            case "StartTimeOfABoardEvent" -> Optional.of(startTimeOfABoardEvent);
            case "BoardEventGroupCode" -> Optional.of(boardEventGroupCode);
            case "UpperLimitOfDynamicPriceRange" -> Optional.of(upperLimitOfDynamicPriceRange);
            case "LowerLimitOfDynamicPriceRange" -> Optional.of(lowerLimitOfDynamicPriceRange);
            case "AskTotalVolume" -> Optional.of(askTotalVolume);
            case "BidTotalVolume" -> Optional.of(bidTotalVolume);
            case "AskPriceValidCounts" -> Optional.of(askPriceValidCounts);
            case "BidPriceValidCounts" -> Optional.of(bidPriceValidCounts);
            case "EstimatedTradingPrice" -> Optional.of(estimatedTradingPrice);
            case "EstimatedTradingVolume" -> Optional.of(estimatedTradingVolume);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(fiveLevels.diffFields(message.fiveLevels));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            fiveLevels.toFormattedString(builder, options);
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
        fiveLevels.toFormattedString(builder, nested);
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
        if (!(other instanceof DerivativesMarketOperationTsPlusQuoteFiveLevelsMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && fiveLevels.equals(message.fiveLevels);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, fiveLevels);
    }
}
