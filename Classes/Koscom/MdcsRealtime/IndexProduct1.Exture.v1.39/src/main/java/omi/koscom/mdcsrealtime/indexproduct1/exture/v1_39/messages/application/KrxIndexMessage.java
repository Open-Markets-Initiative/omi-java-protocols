package omi.koscom.mdcsrealtime.indexproduct1.exture.v1_39.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.indexproduct1.exture.v1_39.fields.AccumulatedTradingValueField;
import omi.koscom.mdcsrealtime.indexproduct1.exture.v1_39.fields.AccumulatedTradingVolumeField;
import omi.koscom.mdcsrealtime.indexproduct1.exture.v1_39.fields.CalculationTimeField;
import omi.koscom.mdcsrealtime.indexproduct1.exture.v1_39.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.indexproduct1.exture.v1_39.fields.IndexChangeAgainstThePreviousDayField;
import omi.koscom.mdcsrealtime.indexproduct1.exture.v1_39.fields.IndexChangeSignAgainstThePreviousDayField;
import omi.koscom.mdcsrealtime.indexproduct1.exture.v1_39.fields.IndexField;
import omi.koscom.mdcsrealtime.indexproduct1.exture.v1_39.fields.IndexIdField;
import omi.koscom.mdcsrealtime.indexproduct1.exture.v1_39.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.indexproduct1.exture.v1_39.types.Field;
import omi.koscom.mdcsrealtime.indexproduct1.exture.v1_39.types.Message;
import omi.koscom.mdcsrealtime.indexproduct1.exture.v1_39.types.PrintOptions;

/**
 * Represents the KrxIndexMessage message from the IndexProduct1 protocol.
 *
 * <p>Krx Index real-time message. Reports current index value, change against previous day, accumulated trading volume, and accumulated trading value for one index. The Index ID field identifies which index group (KRX Index Group 1/2/3, Sector A/B, Gold Spot, or Equity Derivatives) this record belongs to.</p>
 */
public final class KrxIndexMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 72;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Krx Index Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 67, 4 };

    /**
     * Index identifier. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
     */
    private final IndexIdField indexId = new IndexIdField();

    /**
     * ISIN code for the index. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * Index calculation time. During market hours: HHMMSS (time:min:sec). End of the regular session: JUNJJJ. End of the off-hours session: EXTJJJ.
     */
    private final CalculationTimeField calculationTime = new CalculationTimeField();

    /**
     * Current index value (9 ASCII digits with 2 implied decimal places).
     */
    private final IndexField index = new IndexField();

    /**
     * Sign of the index change against the previous day. '+' ascended, ' ' unchanged, '-' declined.
     */
    private final IndexChangeSignAgainstThePreviousDayField indexChangeSignAgainstThePreviousDay = new IndexChangeSignAgainstThePreviousDayField();

    /**
     * Magnitude of the index change against the previous day (9 ASCII digits with 2 implied decimal places).
     */
    private final IndexChangeAgainstThePreviousDayField indexChangeAgainstThePreviousDay = new IndexChangeAgainstThePreviousDayField();

    /**
     * Accumulated trading volume of the index constituents (12 ASCII digits). Unit: 1,000 shares.
     */
    private final AccumulatedTradingVolumeField accumulatedTradingVolume = new AccumulatedTradingVolumeField();

    /**
     * Accumulated trading value of the index constituents (12 ASCII digits). Unit: Million KRW.
     */
    private final AccumulatedTradingValueField accumulatedTradingValue = new AccumulatedTradingValueField();

    /**
     * End of text sentinel (0xFF) marking the end of the message.
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(indexId, isinCode, calculationTime, index, indexChangeSignAgainstThePreviousDay, indexChangeAgainstThePreviousDay, accumulatedTradingVolume, accumulatedTradingValue, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Index identifier. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
     *
     * @return the IndexId field
     */
    public IndexIdField indexId() {
        return indexId;
    }

    /**
     * ISIN code for the index. Refer to Code Table sheet "Index List by Contracts (Real-Time)".
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * Index calculation time. During market hours: HHMMSS (time:min:sec). End of the regular session: JUNJJJ. End of the off-hours session: EXTJJJ.
     *
     * @return the CalculationTime field
     */
    public CalculationTimeField calculationTime() {
        return calculationTime;
    }

    /**
     * Current index value (9 ASCII digits with 2 implied decimal places).
     *
     * @return the Index field
     */
    public IndexField index() {
        return index;
    }

    /**
     * Sign of the index change against the previous day. '+' ascended, ' ' unchanged, '-' declined.
     *
     * @return the IndexChangeSignAgainstThePreviousDay field
     */
    public IndexChangeSignAgainstThePreviousDayField indexChangeSignAgainstThePreviousDay() {
        return indexChangeSignAgainstThePreviousDay;
    }

    /**
     * Magnitude of the index change against the previous day (9 ASCII digits with 2 implied decimal places).
     *
     * @return the IndexChangeAgainstThePreviousDay field
     */
    public IndexChangeAgainstThePreviousDayField indexChangeAgainstThePreviousDay() {
        return indexChangeAgainstThePreviousDay;
    }

    /**
     * Accumulated trading volume of the index constituents (12 ASCII digits). Unit: 1,000 shares.
     *
     * @return the AccumulatedTradingVolume field
     */
    public AccumulatedTradingVolumeField accumulatedTradingVolume() {
        return accumulatedTradingVolume;
    }

    /**
     * Accumulated trading value of the index constituents (12 ASCII digits). Unit: Million KRW.
     *
     * @return the AccumulatedTradingValue field
     */
    public AccumulatedTradingValueField accumulatedTradingValue() {
        return accumulatedTradingValue;
    }

    /**
     * End of text sentinel (0xFF) marking the end of the message.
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
        if (!indexId.parse(data, cursor)) {
            return false;
        }
        cursor += IndexIdField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!calculationTime.parse(data, cursor)) {
            return false;
        }
        cursor += CalculationTimeField.BYTE_LENGTH;
        if (!index.parse(data, cursor)) {
            return false;
        }
        cursor += IndexField.BYTE_LENGTH;
        if (!indexChangeSignAgainstThePreviousDay.parse(data, cursor)) {
            return false;
        }
        cursor += IndexChangeSignAgainstThePreviousDayField.BYTE_LENGTH;
        if (!indexChangeAgainstThePreviousDay.parse(data, cursor)) {
            return false;
        }
        cursor += IndexChangeAgainstThePreviousDayField.BYTE_LENGTH;
        if (!accumulatedTradingVolume.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingVolumeField.BYTE_LENGTH;
        if (!accumulatedTradingValue.parse(data, cursor)) {
            return false;
        }
        cursor += AccumulatedTradingValueField.BYTE_LENGTH;
        cursor += 4; // padding
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = indexId.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = calculationTime.encode(data, cursor);
        cursor = index.encode(data, cursor);
        cursor = indexChangeSignAgainstThePreviousDay.encode(data, cursor);
        cursor = indexChangeAgainstThePreviousDay.encode(data, cursor);
        cursor = accumulatedTradingVolume.encode(data, cursor);
        cursor = accumulatedTradingValue.encode(data, cursor);
        if (buffer != null && buffer.length >= 71) {
            System.arraycopy(buffer, 67, data, cursor, 4); // padding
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
            case "IndexId" -> Optional.of(indexId);
            case "IsinCode" -> Optional.of(isinCode);
            case "CalculationTime" -> Optional.of(calculationTime);
            case "Index" -> Optional.of(index);
            case "IndexChangeSignAgainstThePreviousDay" -> Optional.of(indexChangeSignAgainstThePreviousDay);
            case "IndexChangeAgainstThePreviousDay" -> Optional.of(indexChangeAgainstThePreviousDay);
            case "AccumulatedTradingVolume" -> Optional.of(accumulatedTradingVolume);
            case "AccumulatedTradingValue" -> Optional.of(accumulatedTradingValue);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof KrxIndexMessage message)) {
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
        if (!(other instanceof KrxIndexMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
