package omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.ChangeField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.ClosingIndexField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.IndexNameField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.IndicativeCtsvwapValueField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.MarketCapitalizationField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.NetChangeIndicatorField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.PercentChangeField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.Field;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.GroupEntry;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.PrintOptions;

/**
 * One entry of the IndicativeCtsIndices repeating group.
 *
 * <p>INDICATIVE CTS INDICES</p>
 */
public final class IndicativeCtsIndicesEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 71;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "IndicativeCtsIndices";

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 25, 4, 29, 4, 33, 4, 45, 4, 49, 4, 57, 4, 70, 1 };

    /**
     * Name of the index.
     */
    private final IndexNameField indexName = new IndexNameField();

    /**
     * Indicative CTS VWAP index value.
     */
    private final IndicativeCtsvwapValueField indicativeCtsvwapValue = new IndicativeCtsvwapValueField();

    /**
     * Previous day closing index while the market is open.
     */
    private final ClosingIndexField closingIndex = new ClosingIndexField();

    /**
     * Percent change in the current index with respect to yesterday closing index.
     */
    private final PercentChangeField percentChange = new PercentChangeField();

    /**
     * Difference between the indicative CTS VWAP value and the previous day closing value of the index.
     */
    private final ChangeField change = new ChangeField();

    /**
     * Market capitalisation of securities participating during the continuous trading session.
     */
    private final MarketCapitalizationField marketCapitalization = new MarketCapitalizationField();

    /**
     * Direction of the change of the order price from the last traded price.
     */
    private final NetChangeIndicatorField netChangeIndicator = new NetChangeIndicatorField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(indexName, indicativeCtsvwapValue, closingIndex, percentChange, change, marketCapitalization, netChangeIndicator);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Name of the index.
     *
     * @return the IndexName field
     */
    public IndexNameField indexName() {
        return indexName;
    }

    /**
     * Indicative CTS VWAP index value.
     *
     * @return the IndicativeCtsvwapValue field
     */
    public IndicativeCtsvwapValueField indicativeCtsvwapValue() {
        return indicativeCtsvwapValue;
    }

    /**
     * Previous day closing index while the market is open.
     *
     * @return the ClosingIndex field
     */
    public ClosingIndexField closingIndex() {
        return closingIndex;
    }

    /**
     * Percent change in the current index with respect to yesterday closing index.
     *
     * @return the PercentChange field
     */
    public PercentChangeField percentChange() {
        return percentChange;
    }

    /**
     * Difference between the indicative CTS VWAP value and the previous day closing value of the index.
     *
     * @return the Change field
     */
    public ChangeField change() {
        return change;
    }

    /**
     * Market capitalisation of securities participating during the continuous trading session.
     *
     * @return the MarketCapitalization field
     */
    public MarketCapitalizationField marketCapitalization() {
        return marketCapitalization;
    }

    /**
     * Direction of the change of the order price from the last traded price.
     *
     * @return the NetChangeIndicator field
     */
    public NetChangeIndicatorField netChangeIndicator() {
        return netChangeIndicator;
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
        if (!indexName.parse(data, cursor)) {
            return false;
        }
        cursor += IndexNameField.BYTE_LENGTH;
        if (!indicativeCtsvwapValue.parse(data, cursor)) {
            return false;
        }
        cursor += IndicativeCtsvwapValueField.BYTE_LENGTH;
        cursor += 12; // padding
        if (!closingIndex.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingIndexField.BYTE_LENGTH;
        if (!percentChange.parse(data, cursor)) {
            return false;
        }
        cursor += PercentChangeField.BYTE_LENGTH;
        cursor += 8; // padding
        if (!change.parse(data, cursor)) {
            return false;
        }
        cursor += ChangeField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!marketCapitalization.parse(data, cursor)) {
            return false;
        }
        cursor += MarketCapitalizationField.BYTE_LENGTH;
        if (!netChangeIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += NetChangeIndicatorField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = indexName.encode(data, cursor);
        cursor = indicativeCtsvwapValue.encode(data, cursor);
        if (buffer != null && buffer.length >= 37) {
            System.arraycopy(buffer, 25, data, cursor, 12); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 12, (byte) 0); // padding
        }
        cursor += 12;
        cursor = closingIndex.encode(data, cursor);
        cursor = percentChange.encode(data, cursor);
        if (buffer != null && buffer.length >= 53) {
            System.arraycopy(buffer, 45, data, cursor, 8); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 8, (byte) 0); // padding
        }
        cursor += 8;
        cursor = change.encode(data, cursor);
        if (buffer != null && buffer.length >= 61) {
            System.arraycopy(buffer, 57, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = marketCapitalization.encode(data, cursor);
        cursor = netChangeIndicator.encode(data, cursor);
        if (buffer != null && buffer.length >= 71) {
            System.arraycopy(buffer, 70, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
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
            case "IndexName" -> Optional.of(indexName);
            case "IndicativeCtsvwapValue" -> Optional.of(indicativeCtsvwapValue);
            case "ClosingIndex" -> Optional.of(closingIndex);
            case "PercentChange" -> Optional.of(percentChange);
            case "Change" -> Optional.of(change);
            case "MarketCapitalization" -> Optional.of(marketCapitalization);
            case "NetChangeIndicator" -> Optional.of(netChangeIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof IndicativeCtsIndicesEntry message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof IndicativeCtsIndicesEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
