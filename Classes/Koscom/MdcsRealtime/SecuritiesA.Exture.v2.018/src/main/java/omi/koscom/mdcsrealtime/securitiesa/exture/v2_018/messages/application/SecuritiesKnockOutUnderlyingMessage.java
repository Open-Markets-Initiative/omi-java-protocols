package omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.AmpmTypeCodeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.IndexIdField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.TheDateKnockOutOccurredField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.TradingDateOfUnderlyingAssetField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.TransmissionDateField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.UnderlyingIsinCodeField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.UnderlyingTodaysHighField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.fields.UnderlyingTodaysLowField;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.securitiesa.exture.v2_018.types.PrintOptions;

/**
 * Represents the SecuritiesKnockOutUnderlyingMessage message from the SecuritiesA protocol.
 *
 * <p>High/Low Price of Underlying Asset for Knock-out ELW.</p>
 */
public final class SecuritiesKnockOutUnderlyingMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 90;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Knock Out Underlying Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 85, 4 };

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * Transmission Date.
     */
    private final TransmissionDateField transmissionDate = new TransmissionDateField();

    /**
     * Trading Date of Underlying Asset.
     */
    private final TradingDateOfUnderlyingAssetField tradingDateOfUnderlyingAsset = new TradingDateOfUnderlyingAssetField();

    /**
     * The Date Knock-out occurred.
     */
    private final TheDateKnockOutOccurredField theDateKnockOutOccurred = new TheDateKnockOutOccurredField();

    /**
     * A: A.M. P: P.M.
     */
    private final AmpmTypeCodeField ampmTypeCode = new AmpmTypeCodeField();

    /**
     * ISIN Code.
     */
    private final UnderlyingIsinCodeField underlyingIsinCode = new UnderlyingIsinCodeField();

    /**
     * Index ID comprising of 6 digits.
     */
    private final IndexIdField indexId = new IndexIdField();

    /**
     * The highest price at which an issue traded during the course of the trading day. Also, the record high of a year refers to the highest price of a year.
     */
    private final UnderlyingTodaysHighField underlyingTodaysHigh = new UnderlyingTodaysHighField();

    /**
     * The lowest price or index at which an issue traded during the course of a day, week, month or year.
     */
    private final UnderlyingTodaysLowField underlyingTodaysLow = new UnderlyingTodaysLowField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(isinCode, messageSequenceNumber, transmissionDate, tradingDateOfUnderlyingAsset, theDateKnockOutOccurred, ampmTypeCode, underlyingIsinCode, indexId, underlyingTodaysHigh, underlyingTodaysLow, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * Transmission Date.
     *
     * @return the TransmissionDate field
     */
    public TransmissionDateField transmissionDate() {
        return transmissionDate;
    }

    /**
     * Trading Date of Underlying Asset.
     *
     * @return the TradingDateOfUnderlyingAsset field
     */
    public TradingDateOfUnderlyingAssetField tradingDateOfUnderlyingAsset() {
        return tradingDateOfUnderlyingAsset;
    }

    /**
     * The Date Knock-out occurred.
     *
     * @return the TheDateKnockOutOccurred field
     */
    public TheDateKnockOutOccurredField theDateKnockOutOccurred() {
        return theDateKnockOutOccurred;
    }

    /**
     * A: A.M. P: P.M.
     *
     * @return the AmpmTypeCode field
     */
    public AmpmTypeCodeField ampmTypeCode() {
        return ampmTypeCode;
    }

    /**
     * ISIN Code.
     *
     * @return the UnderlyingIsinCode field
     */
    public UnderlyingIsinCodeField underlyingIsinCode() {
        return underlyingIsinCode;
    }

    /**
     * Index ID comprising of 6 digits.
     *
     * @return the IndexId field
     */
    public IndexIdField indexId() {
        return indexId;
    }

    /**
     * The highest price at which an issue traded during the course of the trading day. Also, the record high of a year refers to the highest price of a year.
     *
     * @return the UnderlyingTodaysHigh field
     */
    public UnderlyingTodaysHighField underlyingTodaysHigh() {
        return underlyingTodaysHigh;
    }

    /**
     * The lowest price or index at which an issue traded during the course of a day, week, month or year.
     *
     * @return the UnderlyingTodaysLow field
     */
    public UnderlyingTodaysLowField underlyingTodaysLow() {
        return underlyingTodaysLow;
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
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!transmissionDate.parse(data, cursor)) {
            return false;
        }
        cursor += TransmissionDateField.BYTE_LENGTH;
        if (!tradingDateOfUnderlyingAsset.parse(data, cursor)) {
            return false;
        }
        cursor += TradingDateOfUnderlyingAssetField.BYTE_LENGTH;
        if (!theDateKnockOutOccurred.parse(data, cursor)) {
            return false;
        }
        cursor += TheDateKnockOutOccurredField.BYTE_LENGTH;
        if (!ampmTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += AmpmTypeCodeField.BYTE_LENGTH;
        if (!underlyingIsinCode.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingIsinCodeField.BYTE_LENGTH;
        if (!indexId.parse(data, cursor)) {
            return false;
        }
        cursor += IndexIdField.BYTE_LENGTH;
        if (!underlyingTodaysHigh.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingTodaysHighField.BYTE_LENGTH;
        if (!underlyingTodaysLow.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingTodaysLowField.BYTE_LENGTH;
        cursor += 4; // padding
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = isinCode.encode(data, cursor);
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = transmissionDate.encode(data, cursor);
        cursor = tradingDateOfUnderlyingAsset.encode(data, cursor);
        cursor = theDateKnockOutOccurred.encode(data, cursor);
        cursor = ampmTypeCode.encode(data, cursor);
        cursor = underlyingIsinCode.encode(data, cursor);
        cursor = indexId.encode(data, cursor);
        cursor = underlyingTodaysHigh.encode(data, cursor);
        cursor = underlyingTodaysLow.encode(data, cursor);
        if (buffer != null && buffer.length >= 89) {
            System.arraycopy(buffer, 85, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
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
            case "IsinCode" -> Optional.of(isinCode);
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "TransmissionDate" -> Optional.of(transmissionDate);
            case "TradingDateOfUnderlyingAsset" -> Optional.of(tradingDateOfUnderlyingAsset);
            case "TheDateKnockOutOccurred" -> Optional.of(theDateKnockOutOccurred);
            case "AmpmTypeCode" -> Optional.of(ampmTypeCode);
            case "UnderlyingIsinCode" -> Optional.of(underlyingIsinCode);
            case "IndexId" -> Optional.of(indexId);
            case "UnderlyingTodaysHigh" -> Optional.of(underlyingTodaysHigh);
            case "UnderlyingTodaysLow" -> Optional.of(underlyingTodaysLow);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesKnockOutUnderlyingMessage message)) {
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
        if (!(other instanceof SecuritiesKnockOutUnderlyingMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
