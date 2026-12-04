package omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.fields.ABasePriceToTriggerDynamicViField;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.fields.ABasePriceToTriggerStaticViField;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.fields.ADesignatedNumberForAnIssueFromKrxField;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.fields.BoardIdField;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.fields.DisparateRatioToTriggerDynamicViField;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.fields.DisparateRatioToTriggerStaticViField;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.fields.EndKeywordField;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.fields.IsinCodeField;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.fields.MessageSequenceNumberField;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.fields.ProcessingTimeOfTradingSystemField;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.fields.TheTimeEndingViField;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.fields.ViStatusCodeField;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.fields.ViTriggeringPriceField;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.fields.ViTypeCodeField;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.types.Field;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.types.Message;
import omi.nextrade.nextrade.stock10level.nxtbinary.v2_12.types.PrintOptions;

/**
 * Represents the TriggeringRemovingViMessage message from the Stock10Level protocol.
 *
 * <p>Triggering/removing VI (Volatility Interruption).</p>
 */
public final class TriggeringRemovingViMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 89;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Triggering Removing Vi Message";

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * The Board ID refers to each Board in which an issue is traded under different trading schedules and rules. Individual issue can be traded on more than two Boards under each Board's schedule and with d.
     */
    private final BoardIdField boardId = new BoardIdField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis from KRX.
     */
    private final ADesignatedNumberForAnIssueFromKrxField aDesignatedNumberForAnIssueFromKrx = new ADesignatedNumberForAnIssueFromKrxField();

    /**
     * HHMMSSuuuuuu.
     */
    private final ProcessingTimeOfTradingSystemField processingTimeOfTradingSystem = new ProcessingTimeOfTradingSystemField();

    /**
     * The time ending VI.
     */
    private final TheTimeEndingViField theTimeEndingVi = new TheTimeEndingViField();

    /**
     * A code to show triggering or removal of VI 1: VI triggered 2: VI removed.
     */
    private final ViStatusCodeField viStatusCode = new ViStatusCodeField();

    /**
     * A code to distinguish static VI or dynamic VI 1: Static VI 2: Dynamic VI 3: Static/Dynamic VI 4. Extended VI.
     */
    private final ViTypeCodeField viTypeCode = new ViTypeCodeField();

    /**
     * A Base Price to trigger Static VI - if there is no previous single-price (call auction) execution price, base price is set.
     */
    private final ABasePriceToTriggerStaticViField aBasePriceToTriggerStaticVi = new ABasePriceToTriggerStaticViField();

    /**
     * A Base Price to trigger dynamic VI.
     */
    private final ABasePriceToTriggerDynamicViField aBasePriceToTriggerDynamicVi = new ABasePriceToTriggerDynamicViField();

    /**
     * A price to trigger VI.
     */
    private final ViTriggeringPriceField viTriggeringPrice = new ViTriggeringPriceField();

    /**
     * A disparate ratio of a base price to an expected price to trigger static VI.
     */
    private final DisparateRatioToTriggerStaticViField disparateRatioToTriggerStaticVi = new DisparateRatioToTriggerStaticViField();

    /**
     * A disparate ratio of a previously traded price to an expected price to trigger dynamic VI.
     */
    private final DisparateRatioToTriggerDynamicViField disparateRatioToTriggerDynamicVi = new DisparateRatioToTriggerDynamicViField();

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, boardId, isinCode, aDesignatedNumberForAnIssueFromKrx, processingTimeOfTradingSystem, theTimeEndingVi, viStatusCode, viTypeCode, aBasePriceToTriggerStaticVi, aBasePriceToTriggerDynamicVi, viTriggeringPrice, disparateRatioToTriggerStaticVi, disparateRatioToTriggerDynamicVi, endKeyword);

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
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * A designated number for each issue on a daily basis from KRX.
     *
     * @return the ADesignatedNumberForAnIssueFromKrx field
     */
    public ADesignatedNumberForAnIssueFromKrxField aDesignatedNumberForAnIssueFromKrx() {
        return aDesignatedNumberForAnIssueFromKrx;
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
     * The time ending VI.
     *
     * @return the TheTimeEndingVi field
     */
    public TheTimeEndingViField theTimeEndingVi() {
        return theTimeEndingVi;
    }

    /**
     * A code to show triggering or removal of VI 1: VI triggered 2: VI removed.
     *
     * @return the ViStatusCode field
     */
    public ViStatusCodeField viStatusCode() {
        return viStatusCode;
    }

    /**
     * A code to distinguish static VI or dynamic VI 1: Static VI 2: Dynamic VI 3: Static/Dynamic VI 4. Extended VI.
     *
     * @return the ViTypeCode field
     */
    public ViTypeCodeField viTypeCode() {
        return viTypeCode;
    }

    /**
     * A Base Price to trigger Static VI - if there is no previous single-price (call auction) execution price, base price is set.
     *
     * @return the ABasePriceToTriggerStaticVi field
     */
    public ABasePriceToTriggerStaticViField aBasePriceToTriggerStaticVi() {
        return aBasePriceToTriggerStaticVi;
    }

    /**
     * A Base Price to trigger dynamic VI.
     *
     * @return the ABasePriceToTriggerDynamicVi field
     */
    public ABasePriceToTriggerDynamicViField aBasePriceToTriggerDynamicVi() {
        return aBasePriceToTriggerDynamicVi;
    }

    /**
     * A price to trigger VI.
     *
     * @return the ViTriggeringPrice field
     */
    public ViTriggeringPriceField viTriggeringPrice() {
        return viTriggeringPrice;
    }

    /**
     * A disparate ratio of a base price to an expected price to trigger static VI.
     *
     * @return the DisparateRatioToTriggerStaticVi field
     */
    public DisparateRatioToTriggerStaticViField disparateRatioToTriggerStaticVi() {
        return disparateRatioToTriggerStaticVi;
    }

    /**
     * A disparate ratio of a previously traded price to an expected price to trigger dynamic VI.
     *
     * @return the DisparateRatioToTriggerDynamicVi field
     */
    public DisparateRatioToTriggerDynamicViField disparateRatioToTriggerDynamicVi() {
        return disparateRatioToTriggerDynamicVi;
    }

    /**
     * A keyword indicating the end of a message. (%HFF) * Data type is Int for Binary.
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
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!boardId.parse(data, cursor)) {
            return false;
        }
        cursor += BoardIdField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!aDesignatedNumberForAnIssueFromKrx.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueFromKrxField.BYTE_LENGTH;
        if (!processingTimeOfTradingSystem.parse(data, cursor)) {
            return false;
        }
        cursor += ProcessingTimeOfTradingSystemField.BYTE_LENGTH;
        if (!theTimeEndingVi.parse(data, cursor)) {
            return false;
        }
        cursor += TheTimeEndingViField.BYTE_LENGTH;
        if (!viStatusCode.parse(data, cursor)) {
            return false;
        }
        cursor += ViStatusCodeField.BYTE_LENGTH;
        if (!viTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += ViTypeCodeField.BYTE_LENGTH;
        if (!aBasePriceToTriggerStaticVi.parse(data, cursor)) {
            return false;
        }
        cursor += ABasePriceToTriggerStaticViField.BYTE_LENGTH;
        if (!aBasePriceToTriggerDynamicVi.parse(data, cursor)) {
            return false;
        }
        cursor += ABasePriceToTriggerDynamicViField.BYTE_LENGTH;
        if (!viTriggeringPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ViTriggeringPriceField.BYTE_LENGTH;
        if (!disparateRatioToTriggerStaticVi.parse(data, cursor)) {
            return false;
        }
        cursor += DisparateRatioToTriggerStaticViField.BYTE_LENGTH;
        if (!disparateRatioToTriggerDynamicVi.parse(data, cursor)) {
            return false;
        }
        cursor += DisparateRatioToTriggerDynamicViField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = boardId.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssueFromKrx.encode(data, cursor);
        cursor = processingTimeOfTradingSystem.encode(data, cursor);
        cursor = theTimeEndingVi.encode(data, cursor);
        cursor = viStatusCode.encode(data, cursor);
        cursor = viTypeCode.encode(data, cursor);
        cursor = aBasePriceToTriggerStaticVi.encode(data, cursor);
        cursor = aBasePriceToTriggerDynamicVi.encode(data, cursor);
        cursor = viTriggeringPrice.encode(data, cursor);
        cursor = disparateRatioToTriggerStaticVi.encode(data, cursor);
        cursor = disparateRatioToTriggerDynamicVi.encode(data, cursor);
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
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "BoardId" -> Optional.of(boardId);
            case "IsinCode" -> Optional.of(isinCode);
            case "ADesignatedNumberForAnIssueFromKrx" -> Optional.of(aDesignatedNumberForAnIssueFromKrx);
            case "ProcessingTimeOfTradingSystem" -> Optional.of(processingTimeOfTradingSystem);
            case "TheTimeEndingVi" -> Optional.of(theTimeEndingVi);
            case "ViStatusCode" -> Optional.of(viStatusCode);
            case "ViTypeCode" -> Optional.of(viTypeCode);
            case "ABasePriceToTriggerStaticVi" -> Optional.of(aBasePriceToTriggerStaticVi);
            case "ABasePriceToTriggerDynamicVi" -> Optional.of(aBasePriceToTriggerDynamicVi);
            case "ViTriggeringPrice" -> Optional.of(viTriggeringPrice);
            case "DisparateRatioToTriggerStaticVi" -> Optional.of(disparateRatioToTriggerStaticVi);
            case "DisparateRatioToTriggerDynamicVi" -> Optional.of(disparateRatioToTriggerDynamicVi);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TriggeringRemovingViMessage message)) {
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
        if (!(other instanceof TriggeringRemovingViMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
