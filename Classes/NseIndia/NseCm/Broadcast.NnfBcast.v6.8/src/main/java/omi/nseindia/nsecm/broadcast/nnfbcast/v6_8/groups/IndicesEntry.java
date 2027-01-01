package omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.ClosingIndexField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.HighIndexValueField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.IndexNameField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.IndexValueField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.LowIndexValueField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.MarketCapitalisationField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.NetChangeIndicatorField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.NoOfDownmovesField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.NoOfUpmovesField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.OpeningIndexField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.PercentChangeField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.YearlyHighField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.fields.YearlyLowField;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.Field;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.GroupEntry;
import omi.nseindia.nsecm.broadcast.nnfbcast.v6_8.types.PrintOptions;

/**
 * One entry of the Indices repeating group.
 *
 * <p>INDICES</p>
 */
public final class IndicesEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 71;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "Indices";

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 70, 1 };

    /**
     * Name of the index.
     */
    private final IndexNameField indexName = new IndexNameField();

    /**
     * Online market index value at that instance of broadcast.
     */
    private final IndexValueField indexValue = new IndexValueField();

    /**
     * Day highest index value at the time of broadcast.
     */
    private final HighIndexValueField highIndexValue = new HighIndexValueField();

    /**
     * Day lowest index value at the time of broadcast.
     */
    private final LowIndexValueField lowIndexValue = new LowIndexValueField();

    /**
     * Opening index value at the time of market open.
     */
    private final OpeningIndexField openingIndex = new OpeningIndexField();

    /**
     * Previous day closing index while the market is open.
     */
    private final ClosingIndexField closingIndex = new ClosingIndexField();

    /**
     * Percent change in the current index with respect to yesterday closing index.
     */
    private final PercentChangeField percentChange = new PercentChangeField();

    /**
     * Highest index in the year.
     */
    private final YearlyHighField yearlyHigh = new YearlyHighField();

    /**
     * Lowest index in the year.
     */
    private final YearlyLowField yearlyLow = new YearlyLowField();

    /**
     * Number of times the index has moved up with respect to the previous index.
     */
    private final NoOfUpmovesField noOfUpmoves = new NoOfUpmovesField();

    /**
     * Number of times the index has moved down with respect to the previous index.
     */
    private final NoOfDownmovesField noOfDownmoves = new NoOfDownmovesField();

    /**
     * Market capitalisation of securities participating in the index.
     */
    private final MarketCapitalisationField marketCapitalisation = new MarketCapitalisationField();

    /**
     * Direction of the change of the order price from the last traded price.
     */
    private final NetChangeIndicatorField netChangeIndicator = new NetChangeIndicatorField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(indexName, indexValue, highIndexValue, lowIndexValue, openingIndex, closingIndex, percentChange, yearlyHigh, yearlyLow, noOfUpmoves, noOfDownmoves, marketCapitalisation, netChangeIndicator);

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
     * Online market index value at that instance of broadcast.
     *
     * @return the IndexValue field
     */
    public IndexValueField indexValue() {
        return indexValue;
    }

    /**
     * Day highest index value at the time of broadcast.
     *
     * @return the HighIndexValue field
     */
    public HighIndexValueField highIndexValue() {
        return highIndexValue;
    }

    /**
     * Day lowest index value at the time of broadcast.
     *
     * @return the LowIndexValue field
     */
    public LowIndexValueField lowIndexValue() {
        return lowIndexValue;
    }

    /**
     * Opening index value at the time of market open.
     *
     * @return the OpeningIndex field
     */
    public OpeningIndexField openingIndex() {
        return openingIndex;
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
     * Highest index in the year.
     *
     * @return the YearlyHigh field
     */
    public YearlyHighField yearlyHigh() {
        return yearlyHigh;
    }

    /**
     * Lowest index in the year.
     *
     * @return the YearlyLow field
     */
    public YearlyLowField yearlyLow() {
        return yearlyLow;
    }

    /**
     * Number of times the index has moved up with respect to the previous index.
     *
     * @return the NoOfUpmoves field
     */
    public NoOfUpmovesField noOfUpmoves() {
        return noOfUpmoves;
    }

    /**
     * Number of times the index has moved down with respect to the previous index.
     *
     * @return the NoOfDownmoves field
     */
    public NoOfDownmovesField noOfDownmoves() {
        return noOfDownmoves;
    }

    /**
     * Market capitalisation of securities participating in the index.
     *
     * @return the MarketCapitalisation field
     */
    public MarketCapitalisationField marketCapitalisation() {
        return marketCapitalisation;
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
        if (!indexValue.parse(data, cursor)) {
            return false;
        }
        cursor += IndexValueField.BYTE_LENGTH;
        if (!highIndexValue.parse(data, cursor)) {
            return false;
        }
        cursor += HighIndexValueField.BYTE_LENGTH;
        if (!lowIndexValue.parse(data, cursor)) {
            return false;
        }
        cursor += LowIndexValueField.BYTE_LENGTH;
        if (!openingIndex.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningIndexField.BYTE_LENGTH;
        if (!closingIndex.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingIndexField.BYTE_LENGTH;
        if (!percentChange.parse(data, cursor)) {
            return false;
        }
        cursor += PercentChangeField.BYTE_LENGTH;
        if (!yearlyHigh.parse(data, cursor)) {
            return false;
        }
        cursor += YearlyHighField.BYTE_LENGTH;
        if (!yearlyLow.parse(data, cursor)) {
            return false;
        }
        cursor += YearlyLowField.BYTE_LENGTH;
        if (!noOfUpmoves.parse(data, cursor)) {
            return false;
        }
        cursor += NoOfUpmovesField.BYTE_LENGTH;
        if (!noOfDownmoves.parse(data, cursor)) {
            return false;
        }
        cursor += NoOfDownmovesField.BYTE_LENGTH;
        if (!marketCapitalisation.parse(data, cursor)) {
            return false;
        }
        cursor += MarketCapitalisationField.BYTE_LENGTH;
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
        cursor = indexValue.encode(data, cursor);
        cursor = highIndexValue.encode(data, cursor);
        cursor = lowIndexValue.encode(data, cursor);
        cursor = openingIndex.encode(data, cursor);
        cursor = closingIndex.encode(data, cursor);
        cursor = percentChange.encode(data, cursor);
        cursor = yearlyHigh.encode(data, cursor);
        cursor = yearlyLow.encode(data, cursor);
        cursor = noOfUpmoves.encode(data, cursor);
        cursor = noOfDownmoves.encode(data, cursor);
        cursor = marketCapitalisation.encode(data, cursor);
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
            case "IndexValue" -> Optional.of(indexValue);
            case "HighIndexValue" -> Optional.of(highIndexValue);
            case "LowIndexValue" -> Optional.of(lowIndexValue);
            case "OpeningIndex" -> Optional.of(openingIndex);
            case "ClosingIndex" -> Optional.of(closingIndex);
            case "PercentChange" -> Optional.of(percentChange);
            case "YearlyHigh" -> Optional.of(yearlyHigh);
            case "YearlyLow" -> Optional.of(yearlyLow);
            case "NoOfUpmoves" -> Optional.of(noOfUpmoves);
            case "NoOfDownmoves" -> Optional.of(noOfDownmoves);
            case "MarketCapitalisation" -> Optional.of(marketCapitalisation);
            case "NetChangeIndicator" -> Optional.of(netChangeIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof IndicesEntry message)) {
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
        if (!(other instanceof IndicesEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
