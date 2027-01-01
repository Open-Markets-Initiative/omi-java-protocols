package omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.IndustryNameField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.MessageTypeField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.fields.NumberOfIndustryRecordsField;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.groups.IndexDataEntry;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.groups.IndexDataList;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Field;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Message;
import omi.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.PrintOptions;

/**
 * Represents the SectorIndexReportMessage message from the OrderEntry protocol.
 *
 * <p>Bhavcopy sector index report</p>
 */
public final class SectorIndexReportMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 208;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Sector Index Report Message";

    /**
     * The number of entries that IndexData carries on the wire.
     */
    public static final int INDEX_DATA_COUNT = 10;

    /**
     * Selects the record carried and the trading session
     */
    private final MessageTypeField messageType = new MessageTypeField();

    /**
     * Name of the industry
     */
    private final IndustryNameField industryName = new IndustryNameField();

    /**
     * Number of industry records
     */
    private final NumberOfIndustryRecordsField numberOfIndustryRecords = new NumberOfIndustryRecordsField();

    /**
     * INDEX_DATA
     */
    private final IndexDataList indexData = new IndexDataList(INDEX_DATA_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageType, industryName, numberOfIndustryRecords);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Selects the record carried and the trading session
     *
     * @return the MessageType field
     */
    public MessageTypeField messageType() {
        return messageType;
    }

    /**
     * Name of the industry
     *
     * @return the IndustryName field
     */
    public IndustryNameField industryName() {
        return industryName;
    }

    /**
     * Number of industry records
     *
     * @return the NumberOfIndustryRecords field
     */
    public NumberOfIndustryRecordsField numberOfIndustryRecords() {
        return numberOfIndustryRecords;
    }

    /**
     * INDEX_DATA
     *
     * <p>This list always holds 10 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the IndexData entries
     */
    public IndexDataList indexData() {
        return indexData;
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
        if (!messageType.parse(data, cursor)) {
            return false;
        }
        cursor += MessageTypeField.BYTE_LENGTH;
        if (!industryName.parse(data, cursor)) {
            return false;
        }
        cursor += IndustryNameField.BYTE_LENGTH;
        if (!numberOfIndustryRecords.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfIndustryRecordsField.BYTE_LENGTH;
        if (!indexData.parse(data, cursor, end, INDEX_DATA_COUNT)) {
            return false;
        }
        cursor += indexData.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageType.encode(data, cursor);
        cursor = industryName.encode(data, cursor);
        cursor = numberOfIndustryRecords.encode(data, cursor);
        cursor = indexData.encode(data, cursor);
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
        indexData.clear();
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
        return indexData.isRecognized();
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
        if (!indexData.isValid()) {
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
        if (!messageType.isDecoded()) {
            return Optional.of(messageType);
        }
        if (!industryName.isDecoded()) {
            return Optional.of(industryName);
        }
        if (!numberOfIndustryRecords.isDecoded()) {
            return Optional.of(numberOfIndustryRecords);
        }
        if (!indexData.isDecoded()) {
            return indexData.failedEntry().flatMap(IndexDataEntry::failedAt);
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
            case "MessageType" -> Optional.of(messageType);
            case "IndustryName" -> Optional.of(industryName);
            case "NumberOfIndustryRecords" -> Optional.of(numberOfIndustryRecords);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SectorIndexReportMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(indexData.diffFields(message.indexData));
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
            indexData.toFormattedString(builder, options);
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
        indexData.toFormattedString(builder, nested);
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
        if (!(other instanceof SectorIndexReportMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && indexData.equals(message.indexData);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, indexData);
    }
}
