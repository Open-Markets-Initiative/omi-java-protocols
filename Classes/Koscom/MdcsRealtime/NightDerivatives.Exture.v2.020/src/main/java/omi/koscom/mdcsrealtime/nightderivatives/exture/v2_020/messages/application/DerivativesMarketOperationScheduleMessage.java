package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BoardEventGroupCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BoardEventIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.BoardIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.ExpectedTimeOfExpandingPriceLimitRangeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.IsinCodeOfACommonStockField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.MarketOperationProductIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.PriceLimitRangeExpansionForBaseIssueTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.ProductIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.SessionIdField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.SessionStartEndCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.StartTimeOfABoardEventField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.StepAppliedField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.TradingHaltReasonCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.fields.TradingHaltTypeCodeField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_020.types.PrintOptions;

/**
 * Represents the DerivativesMarketOperationScheduleMessage message from the NightDerivatives protocol.
 *
 * <p>Derivatives Market Operation Schedule. Session-level schedule and configuration changes.</p>
 */
public final class DerivativesMarketOperationScheduleMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 78;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Derivatives Market Operation Schedule Message";

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     */
    private final MarketOperationProductIdField marketOperationProductId = new MarketOperationProductIdField();

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     */
    private final BoardIdField boardId = new BoardIdField();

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
     * A code refers to the start/end of session. Board will end when the last session ends. BS: Board Start BE: Board End SS: Session Start SE: Session End SH: Session Halt SR: Session Resumption.
     */
    private final SessionStartEndCodeField sessionStartEndCode = new SessionStartEndCodeField();

    /**
     * A Session is a subordinate concept of a Board and each session follows different trading methods and rules.
     */
    private final SessionIdField sessionId = new SessionIdField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * ISIN code of a Common Stock.
     */
    private final IsinCodeOfACommonStockField isinCodeOfACommonStock = new IsinCodeOfACommonStockField();

    /**
     * Product ID.
     */
    private final ProductIdField productId = new ProductIdField();

    /**
     * Trading Halt Reason Code 1XX~301: KOSPI 6XX: KOSDAQ + KONEX 7XX: KONEX BXX: Bond RXX: REPO.
     */
    private final TradingHaltReasonCodeField tradingHaltReasonCode = new TradingHaltReasonCodeField();

    /**
     * 1: Treasury Stock 2: Warrant 3: Right 4: Underlying Asset ELW 5: Issue ELW 6: Listed Company 7: Underlying Asset Applied Market 8: Index(not using) 9: Issue ETN D: Issue (New securities).
     */
    private final TradingHaltTypeCodeField tradingHaltTypeCode = new TradingHaltTypeCodeField();

    /**
     * Managing steps to be applied.
     */
    private final StepAppliedField stepApplied = new StepAppliedField();

    /**
     * A code to expand price limit range for Base Issue D: descending U: Up X: N/A.
     */
    private final PriceLimitRangeExpansionForBaseIssueTypeCodeField priceLimitRangeExpansionForBaseIssueTypeCode = new PriceLimitRangeExpansionForBaseIssueTypeCodeField();

    /**
     * Expected Time of Expanding Price Limit Range.
     */
    private final ExpectedTimeOfExpandingPriceLimitRangeField expectedTimeOfExpandingPriceLimitRange = new ExpectedTimeOfExpandingPriceLimitRangeField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(marketOperationProductId, boardId, boardEventId, startTimeOfABoardEvent, boardEventGroupCode, sessionStartEndCode, sessionId, isinCode, isinCodeOfACommonStock, productId, tradingHaltReasonCode, tradingHaltTypeCode, stepApplied, priceLimitRangeExpansionForBaseIssueTypeCode, expectedTimeOfExpandingPriceLimitRange, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The ID refers to a group of products that are traded with the same trading schedule control.
     *
     * @return the MarketOperationProductId field
     */
    public MarketOperationProductIdField marketOperationProductId() {
        return marketOperationProductId;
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
     * A code refers to the start/end of session. Board will end when the last session ends. BS: Board Start BE: Board End SS: Session Start SE: Session End SH: Session Halt SR: Session Resumption.
     *
     * @return the SessionStartEndCode field
     */
    public SessionStartEndCodeField sessionStartEndCode() {
        return sessionStartEndCode;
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
     * ISIN code of a Common Stock.
     *
     * @return the IsinCodeOfACommonStock field
     */
    public IsinCodeOfACommonStockField isinCodeOfACommonStock() {
        return isinCodeOfACommonStock;
    }

    /**
     * Product ID.
     *
     * @return the ProductId field
     */
    public ProductIdField productId() {
        return productId;
    }

    /**
     * Trading Halt Reason Code 1XX~301: KOSPI 6XX: KOSDAQ + KONEX 7XX: KONEX BXX: Bond RXX: REPO.
     *
     * @return the TradingHaltReasonCode field
     */
    public TradingHaltReasonCodeField tradingHaltReasonCode() {
        return tradingHaltReasonCode;
    }

    /**
     * 1: Treasury Stock 2: Warrant 3: Right 4: Underlying Asset ELW 5: Issue ELW 6: Listed Company 7: Underlying Asset Applied Market 8: Index(not using) 9: Issue ETN D: Issue (New securities).
     *
     * @return the TradingHaltTypeCode field
     */
    public TradingHaltTypeCodeField tradingHaltTypeCode() {
        return tradingHaltTypeCode;
    }

    /**
     * Managing steps to be applied.
     *
     * @return the StepApplied field
     */
    public StepAppliedField stepApplied() {
        return stepApplied;
    }

    /**
     * A code to expand price limit range for Base Issue D: descending U: Up X: N/A.
     *
     * @return the PriceLimitRangeExpansionForBaseIssueTypeCode field
     */
    public PriceLimitRangeExpansionForBaseIssueTypeCodeField priceLimitRangeExpansionForBaseIssueTypeCode() {
        return priceLimitRangeExpansionForBaseIssueTypeCode;
    }

    /**
     * Expected Time of Expanding Price Limit Range.
     *
     * @return the ExpectedTimeOfExpandingPriceLimitRange field
     */
    public ExpectedTimeOfExpandingPriceLimitRangeField expectedTimeOfExpandingPriceLimitRange() {
        return expectedTimeOfExpandingPriceLimitRange;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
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
        if (!marketOperationProductId.parse(data, cursor)) {
            return false;
        }
        cursor += MarketOperationProductIdField.BYTE_LENGTH;
        if (!boardId.parse(data, cursor)) {
            return false;
        }
        cursor += BoardIdField.BYTE_LENGTH;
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
        if (!sessionStartEndCode.parse(data, cursor)) {
            return false;
        }
        cursor += SessionStartEndCodeField.BYTE_LENGTH;
        if (!sessionId.parse(data, cursor)) {
            return false;
        }
        cursor += SessionIdField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!isinCodeOfACommonStock.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeOfACommonStockField.BYTE_LENGTH;
        if (!productId.parse(data, cursor)) {
            return false;
        }
        cursor += ProductIdField.BYTE_LENGTH;
        if (!tradingHaltReasonCode.parse(data, cursor)) {
            return false;
        }
        cursor += TradingHaltReasonCodeField.BYTE_LENGTH;
        if (!tradingHaltTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += TradingHaltTypeCodeField.BYTE_LENGTH;
        if (!stepApplied.parse(data, cursor)) {
            return false;
        }
        cursor += StepAppliedField.BYTE_LENGTH;
        if (!priceLimitRangeExpansionForBaseIssueTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += PriceLimitRangeExpansionForBaseIssueTypeCodeField.BYTE_LENGTH;
        if (!expectedTimeOfExpandingPriceLimitRange.parse(data, cursor)) {
            return false;
        }
        cursor += ExpectedTimeOfExpandingPriceLimitRangeField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = marketOperationProductId.encode(data, cursor);
        cursor = boardId.encode(data, cursor);
        cursor = boardEventId.encode(data, cursor);
        cursor = startTimeOfABoardEvent.encode(data, cursor);
        cursor = boardEventGroupCode.encode(data, cursor);
        cursor = sessionStartEndCode.encode(data, cursor);
        cursor = sessionId.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = isinCodeOfACommonStock.encode(data, cursor);
        cursor = productId.encode(data, cursor);
        cursor = tradingHaltReasonCode.encode(data, cursor);
        cursor = tradingHaltTypeCode.encode(data, cursor);
        cursor = stepApplied.encode(data, cursor);
        cursor = priceLimitRangeExpansionForBaseIssueTypeCode.encode(data, cursor);
        cursor = expectedTimeOfExpandingPriceLimitRange.encode(data, cursor);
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
            case "MarketOperationProductId" -> Optional.of(marketOperationProductId);
            case "BoardId" -> Optional.of(boardId);
            case "BoardEventId" -> Optional.of(boardEventId);
            case "StartTimeOfABoardEvent" -> Optional.of(startTimeOfABoardEvent);
            case "BoardEventGroupCode" -> Optional.of(boardEventGroupCode);
            case "SessionStartEndCode" -> Optional.of(sessionStartEndCode);
            case "SessionId" -> Optional.of(sessionId);
            case "IsinCode" -> Optional.of(isinCode);
            case "IsinCodeOfACommonStock" -> Optional.of(isinCodeOfACommonStock);
            case "ProductId" -> Optional.of(productId);
            case "TradingHaltReasonCode" -> Optional.of(tradingHaltReasonCode);
            case "TradingHaltTypeCode" -> Optional.of(tradingHaltTypeCode);
            case "StepApplied" -> Optional.of(stepApplied);
            case "PriceLimitRangeExpansionForBaseIssueTypeCode" -> Optional.of(priceLimitRangeExpansionForBaseIssueTypeCode);
            case "ExpectedTimeOfExpandingPriceLimitRange" -> Optional.of(expectedTimeOfExpandingPriceLimitRange);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof DerivativesMarketOperationScheduleMessage message)) {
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
        if (!(other instanceof DerivativesMarketOperationScheduleMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
