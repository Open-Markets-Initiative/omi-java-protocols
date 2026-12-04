package omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.fields.AskMidPriceTotalVolumeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.fields.BidMidPriceTotalVolumeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.fields.BoardIdField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.fields.EstimatedTradingPriceField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.fields.EstimatedTradingVolumeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.fields.MidpointField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.fields.ProcessingTimeOfTradingSystemField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.fields.SessionIdField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.fields.TotalAskVolumeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.fields.TotalBidVolumeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.groups.TenLevelsWithLpEntry;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.groups.TenLevelsWithLpList;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.Field;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.Message;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_009.types.PrintOptions;

/**
 * Represents the SecuritiesQuoteMmLpIncludedMessage message from the SecuritiesA protocol.
 *
 * <p>Securities Quote (MM/LP Quotes Included). Multi-level bid/ask quotes including market maker and liquidity provider quotes.</p>
 */
public final class SecuritiesQuoteMmLpIncludedMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 825;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Quote Mm Lp Included Message";

    /**
     * The number of entries that TenLevelsWithLp carries on the wire.
     */
    public static final int TEN_LEVELS_WITH_LP_COUNT = 10;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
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
     * HHMMSSuuuuuu
     */
    private final ProcessingTimeOfTradingSystemField processingTimeOfTradingSystem = new ProcessingTimeOfTradingSystemField();

    /**
     * Total ask volume.
     */
    private final TotalAskVolumeField totalAskVolume = new TotalAskVolumeField();

    /**
     * Total bid volume.
     */
    private final TotalBidVolumeField totalBidVolume = new TotalBidVolumeField();

    /**
     * An estimated trading price before the single price trade session.
     */
    private final EstimatedTradingPriceField estimatedTradingPrice = new EstimatedTradingPriceField();

    /**
     * An estimated trading volume before the single price trade session.
     */
    private final EstimatedTradingVolumeField estimatedTradingVolume = new EstimatedTradingVolumeField();

    /**
     * The mid-point between the quoted Bid Price and Ask Price.
     */
    private final MidpointField midpoint = new MidpointField();

    /**
     * Ask Mid Price Total Volume.
     */
    private final AskMidPriceTotalVolumeField askMidPriceTotalVolume = new AskMidPriceTotalVolumeField();

    /**
     * Bid Mid Price Total Volume.
     */
    private final BidMidPriceTotalVolumeField bidMidPriceTotalVolume = new BidMidPriceTotalVolumeField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * One of the book's best 10 levels: price and volume of each side (and the LP part of each volume); an empty level has volume 0
     */
    private final TenLevelsWithLpList tenLevelsWithLp = new TenLevelsWithLpList(TEN_LEVELS_WITH_LP_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, boardId, sessionId, isinCode, aDesignatedNumberForAnIssue, processingTimeOfTradingSystem, totalAskVolume, totalBidVolume, estimatedTradingPrice, estimatedTradingVolume, midpoint, askMidPriceTotalVolume, bidMidPriceTotalVolume, endKeyword);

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
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d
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
     * HHMMSSuuuuuu
     *
     * @return the ProcessingTimeOfTradingSystem field
     */
    public ProcessingTimeOfTradingSystemField processingTimeOfTradingSystem() {
        return processingTimeOfTradingSystem;
    }

    /**
     * Total ask volume.
     *
     * @return the TotalAskVolume field
     */
    public TotalAskVolumeField totalAskVolume() {
        return totalAskVolume;
    }

    /**
     * Total bid volume.
     *
     * @return the TotalBidVolume field
     */
    public TotalBidVolumeField totalBidVolume() {
        return totalBidVolume;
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
     * The mid-point between the quoted Bid Price and Ask Price.
     *
     * @return the Midpoint field
     */
    public MidpointField midpoint() {
        return midpoint;
    }

    /**
     * Ask Mid Price Total Volume.
     *
     * @return the AskMidPriceTotalVolume field
     */
    public AskMidPriceTotalVolumeField askMidPriceTotalVolume() {
        return askMidPriceTotalVolume;
    }

    /**
     * Bid Mid Price Total Volume.
     *
     * @return the BidMidPriceTotalVolume field
     */
    public BidMidPriceTotalVolumeField bidMidPriceTotalVolume() {
        return bidMidPriceTotalVolume;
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
     * One of the book's best 10 levels: price and volume of each side (and the LP part of each volume); an empty level has volume 0
     *
     * <p>This list always holds 10 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the TenLevelsWithLp entries
     */
    public TenLevelsWithLpList tenLevelsWithLp() {
        return tenLevelsWithLp;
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
        if (!tenLevelsWithLp.parse(data, cursor, end - 83, TEN_LEVELS_WITH_LP_COUNT)) {
            return false;
        }
        cursor += tenLevelsWithLp.byteLength();
        if (!totalAskVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TotalAskVolumeField.BYTE_LENGTH;
        if (!totalBidVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBidVolumeField.BYTE_LENGTH;
        if (!estimatedTradingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += EstimatedTradingPriceField.BYTE_LENGTH;
        if (!estimatedTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += EstimatedTradingVolumeField.BYTE_LENGTH;
        if (!midpoint.parse(data, cursor)) {
            return false;
        }
        cursor += MidpointField.BYTE_LENGTH;
        if (!askMidPriceTotalVolume.parse(data, cursor)) {
            return false;
        }
        cursor += AskMidPriceTotalVolumeField.BYTE_LENGTH;
        if (!bidMidPriceTotalVolume.parse(data, cursor)) {
            return false;
        }
        cursor += BidMidPriceTotalVolumeField.BYTE_LENGTH;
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
        cursor = tenLevelsWithLp.encode(data, cursor);
        cursor = totalAskVolume.encode(data, cursor);
        cursor = totalBidVolume.encode(data, cursor);
        cursor = estimatedTradingPrice.encode(data, cursor);
        cursor = estimatedTradingVolume.encode(data, cursor);
        cursor = midpoint.encode(data, cursor);
        cursor = askMidPriceTotalVolume.encode(data, cursor);
        cursor = bidMidPriceTotalVolume.encode(data, cursor);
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
        tenLevelsWithLp.clear();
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
        return tenLevelsWithLp.isRecognized();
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
        if (!tenLevelsWithLp.isValid()) {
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
        if (!tenLevelsWithLp.isDecoded()) {
            return tenLevelsWithLp.failedEntry().flatMap(TenLevelsWithLpEntry::failedAt);
        }
        if (!totalAskVolume.isDecoded()) {
            return Optional.of(totalAskVolume);
        }
        if (!totalBidVolume.isDecoded()) {
            return Optional.of(totalBidVolume);
        }
        if (!estimatedTradingPrice.isDecoded()) {
            return Optional.of(estimatedTradingPrice);
        }
        if (!estimatedTradingVolume.isDecoded()) {
            return Optional.of(estimatedTradingVolume);
        }
        if (!midpoint.isDecoded()) {
            return Optional.of(midpoint);
        }
        if (!askMidPriceTotalVolume.isDecoded()) {
            return Optional.of(askMidPriceTotalVolume);
        }
        if (!bidMidPriceTotalVolume.isDecoded()) {
            return Optional.of(bidMidPriceTotalVolume);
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
            case "TotalAskVolume" -> Optional.of(totalAskVolume);
            case "TotalBidVolume" -> Optional.of(totalBidVolume);
            case "EstimatedTradingPrice" -> Optional.of(estimatedTradingPrice);
            case "EstimatedTradingVolume" -> Optional.of(estimatedTradingVolume);
            case "Midpoint" -> Optional.of(midpoint);
            case "AskMidPriceTotalVolume" -> Optional.of(askMidPriceTotalVolume);
            case "BidMidPriceTotalVolume" -> Optional.of(bidMidPriceTotalVolume);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesQuoteMmLpIncludedMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(tenLevelsWithLp.diffFields(message.tenLevelsWithLp));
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
            tenLevelsWithLp.toFormattedString(builder, options);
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
        tenLevelsWithLp.toFormattedString(builder, nested);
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
        if (!(other instanceof SecuritiesQuoteMmLpIncludedMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && tenLevelsWithLp.equals(message.tenLevelsWithLp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, tenLevelsWithLp);
    }
}
