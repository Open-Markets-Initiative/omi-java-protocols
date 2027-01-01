package omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.NumberOfRecordsField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.groups.IndicativeCtsIndicesEntry;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.groups.IndicativeCtsIndicesList;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.Field;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.Message;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.PrintOptions;

/**
 * Represents the IndicativeCtsIndicesMessage message from the Broadcast protocol.
 *
 * <p>BCAST_INDICATIVE_CTS_INDICES: carries the indicative CTS VWAP index, computed from the constituents' volume weighted average prices during the last 30 minutes of the Continuous Trading Session</p>
 */
public final class IndicativeCtsIndicesMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 428;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Indicative Cts Indices Message";

    /**
     * The number of entries that IndicativeCtsIndices carries on the wire.
     */
    public static final int INDICATIVE_CTS_INDICES_COUNT = 6;

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 27, 4, 31, 4, 35, 4, 47, 4, 51, 4, 59, 4, 72, 1, 98, 4, 102, 4, 106, 4, 118, 4, 122, 4, 130, 4, 143, 1, 169, 4, 173, 4, 177, 4, 189, 4, 193, 4, 201, 4, 214, 1, 240, 4, 244, 4, 248, 4, 260, 4, 264, 4, 272, 4, 285, 1, 311, 4, 315, 4, 319, 4, 331, 4, 335, 4, 343, 4, 356, 1, 382, 4, 386, 4, 390, 4, 402, 4, 406, 4, 414, 4, 427, 1 };

    /**
     * Number of records of the structure TOKEN AND ELIGIBILITY.
     */
    private final NumberOfRecordsField numberOfRecords = new NumberOfRecordsField();

    /**
     * INDICATIVE CTS INDICES
     */
    private final IndicativeCtsIndicesList indicativeCtsIndices = new IndicativeCtsIndicesList(INDICATIVE_CTS_INDICES_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(numberOfRecords);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Number of records of the structure TOKEN AND ELIGIBILITY.
     *
     * @return the NumberOfRecords field
     */
    public NumberOfRecordsField numberOfRecords() {
        return numberOfRecords;
    }

    /**
     * INDICATIVE CTS INDICES
     *
     * <p>This list always holds 6 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the IndicativeCtsIndices entries
     */
    public IndicativeCtsIndicesList indicativeCtsIndices() {
        return indicativeCtsIndices;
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
        if (!numberOfRecords.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfRecordsField.BYTE_LENGTH;
        if (!indicativeCtsIndices.parse(data, cursor, end, INDICATIVE_CTS_INDICES_COUNT)) {
            return false;
        }
        cursor += indicativeCtsIndices.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = numberOfRecords.encode(data, cursor);
        cursor = indicativeCtsIndices.encode(data, cursor);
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
        indicativeCtsIndices.clear();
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
        return indicativeCtsIndices.isRecognized();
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
        if (!indicativeCtsIndices.isValid()) {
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
        if (!numberOfRecords.isDecoded()) {
            return Optional.of(numberOfRecords);
        }
        if (!indicativeCtsIndices.isDecoded()) {
            return indicativeCtsIndices.failedEntry().flatMap(IndicativeCtsIndicesEntry::failedAt);
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return "NumberOfRecords".equals(name) ? Optional.of(numberOfRecords) : Optional.empty();
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof IndicativeCtsIndicesMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(indicativeCtsIndices.diffFields(message.indicativeCtsIndices));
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
            indicativeCtsIndices.toFormattedString(builder, options);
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
        indicativeCtsIndices.toFormattedString(builder, nested);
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
        if (!(other instanceof IndicativeCtsIndicesMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && indicativeCtsIndices.equals(message.indicativeCtsIndices);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, indicativeCtsIndices);
    }
}
