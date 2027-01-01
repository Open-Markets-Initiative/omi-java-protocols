package omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.fields.NumberOfRecordsField;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.groups.MarketStatisticsDataEntry;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.groups.MarketStatisticsDataList;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.Field;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.GroupEntry;
import omi.nseindia.nsecm.orderentry.nnfdirect.v6_9.types.PrintOptions;

/**
 * The ReportStatisticsBody record a message holds.
 *
 * <p>Report Statistics Body</p>
 */
public final class ReportStatisticsBody implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 437;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "ReportStatisticsBody";

    /**
     * The number of entries that MarketStatisticsData carries on the wire.
     */
    public static final int MARKET_STATISTICS_DATA_COUNT = 7;

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 0, 1 };

    /**
     * This field contains the number of markets for which Market Statistics is being sent
     */
    private final NumberOfRecordsField numberOfRecords = new NumberOfRecordsField();

    /**
     * MARKET STATISTICS DATA
     */
    private final MarketStatisticsDataList marketStatisticsData = new MarketStatisticsDataList(MARKET_STATISTICS_DATA_COUNT);

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(numberOfRecords);

    private byte[] buffer;

    private boolean decoded;

    /**
     * This field contains the number of markets for which Market Statistics is being sent
     *
     * @return the NumberOfRecords field
     */
    public NumberOfRecordsField numberOfRecords() {
        return numberOfRecords;
    }

    /**
     * MARKET STATISTICS DATA
     *
     * <p>This list always holds 7 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the MarketStatisticsData entries
     */
    public MarketStatisticsDataList marketStatisticsData() {
        return marketStatisticsData;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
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
        cursor += 1; // padding
        if (!numberOfRecords.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfRecordsField.BYTE_LENGTH;
        if (!marketStatisticsData.parse(data, cursor, end, MARKET_STATISTICS_DATA_COUNT)) {
            return false;
        }
        cursor += marketStatisticsData.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        if (buffer != null && buffer.length >= 1) {
            System.arraycopy(buffer, 0, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = numberOfRecords.encode(data, cursor);
        cursor = marketStatisticsData.encode(data, cursor);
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
        marketStatisticsData.clear();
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
        return marketStatisticsData.isRecognized();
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
        if (!marketStatisticsData.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
        if (!marketStatisticsData.isDecoded()) {
            return marketStatisticsData.failedEntry().flatMap(MarketStatisticsDataEntry::failedAt);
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
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof ReportStatisticsBody message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(marketStatisticsData.diffFields(message.marketStatisticsData));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            marketStatisticsData.toFormattedString(builder, options);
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
        marketStatisticsData.toFormattedString(builder, nested);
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
        if (!(other instanceof ReportStatisticsBody message)) {
            return false;
        }
        return fields.equals(message.fields) && marketStatisticsData.equals(message.marketStatisticsData);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, marketStatisticsData);
    }
}
