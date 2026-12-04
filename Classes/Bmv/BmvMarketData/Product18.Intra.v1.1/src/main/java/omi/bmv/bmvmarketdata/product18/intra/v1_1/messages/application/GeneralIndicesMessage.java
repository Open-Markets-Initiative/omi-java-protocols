package omi.bmv.bmvmarketdata.product18.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.ComponentField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.IndicesField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.IndicesHourField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.IndicesStatusField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.PercentageField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.SectorField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.TrendField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.VariationField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.fields.VolumeLongField;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product18.intra.v1_1.types.PrintOptions;

/**
 * Represents the GeneralIndicesMessage message from the Product18 protocol.
 *
 * <p>Information about the MSE Indices.</p>
 */
public final class GeneralIndicesMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * This message's declared name.
     */
    public static final String NAME = "General Indices Message";

    /**
     * See Indices Components Catalog on the Connections and Appendix document
     */
    private final ComponentField component = new ComponentField();

    /**
     * See Industry Classification on the Connections and Appendix document
     */
    private final SectorField sector = new SectorField();

    /**
     * Time Indices was calculated
     */
    private final IndicesHourField indicesHour = new IndicesHourField();

    /**
     * Traded volume
     */
    private final VolumeLongField volumeLong = new VolumeLongField();

    /**
     * Indices value
     */
    private final IndicesField indices = new IndicesField();

    /**
     * Variation points
     */
    private final VariationField variation = new VariationField();

    /**
     * Percentage points
     */
    private final PercentageField percentage = new PercentageField();

    /**
     * See Trend Catalog on the Connections and Appendix document
     */
    private final TrendField trend = new TrendField();

    /**
     * See Indices Status Catalog on the Connections and Appendix document
     */
    private final IndicesStatusField indicesStatus = new IndicesStatusField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(component, sector, indicesHour, volumeLong, indices, variation, percentage, trend, indicesStatus);

    private byte[] buffer;

    private boolean decoded;

    /**
     * See Indices Components Catalog on the Connections and Appendix document
     *
     * @return the Component field
     */
    public ComponentField component() {
        return component;
    }

    /**
     * See Industry Classification on the Connections and Appendix document
     *
     * @return the Sector field
     */
    public SectorField sector() {
        return sector;
    }

    /**
     * Time Indices was calculated
     *
     * @return the IndicesHour field
     */
    public IndicesHourField indicesHour() {
        return indicesHour;
    }

    /**
     * Traded volume
     *
     * @return the VolumeLong field
     */
    public VolumeLongField volumeLong() {
        return volumeLong;
    }

    /**
     * Indices value
     *
     * @return the Indices field
     */
    public IndicesField indices() {
        return indices;
    }

    /**
     * Variation points
     *
     * @return the Variation field
     */
    public VariationField variation() {
        return variation;
    }

    /**
     * Percentage points
     *
     * @return the Percentage field
     */
    public PercentageField percentage() {
        return percentage;
    }

    /**
     * See Trend Catalog on the Connections and Appendix document
     *
     * @return the Trend field
     */
    public TrendField trend() {
        return trend;
    }

    /**
     * See Indices Status Catalog on the Connections and Appendix document
     *
     * @return the IndicesStatus field
     */
    public IndicesStatusField indicesStatus() {
        return indicesStatus;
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
        if (!component.parse(data, cursor)) {
            return false;
        }
        cursor += ComponentField.BYTE_LENGTH;
        if (!sector.parse(data, cursor)) {
            return false;
        }
        cursor += SectorField.BYTE_LENGTH;
        if (!indicesHour.parse(data, cursor)) {
            return false;
        }
        cursor += IndicesHourField.BYTE_LENGTH;
        if (!volumeLong.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeLongField.BYTE_LENGTH;
        if (!indices.parse(data, cursor)) {
            return false;
        }
        cursor += IndicesField.BYTE_LENGTH;
        if (!variation.parse(data, cursor)) {
            return false;
        }
        cursor += VariationField.BYTE_LENGTH;
        if (!percentage.parse(data, cursor)) {
            return false;
        }
        cursor += PercentageField.BYTE_LENGTH;
        if (!trend.parse(data, cursor)) {
            return false;
        }
        cursor += TrendField.BYTE_LENGTH;
        return indicesStatus.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = component.encode(data, cursor);
        cursor = sector.encode(data, cursor);
        cursor = indicesHour.encode(data, cursor);
        cursor = volumeLong.encode(data, cursor);
        cursor = indices.encode(data, cursor);
        cursor = variation.encode(data, cursor);
        cursor = percentage.encode(data, cursor);
        cursor = trend.encode(data, cursor);
        cursor = indicesStatus.encode(data, cursor);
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
            case "Component" -> Optional.of(component);
            case "Sector" -> Optional.of(sector);
            case "IndicesHour" -> Optional.of(indicesHour);
            case "VolumeLong" -> Optional.of(volumeLong);
            case "Indices" -> Optional.of(indices);
            case "Variation" -> Optional.of(variation);
            case "Percentage" -> Optional.of(percentage);
            case "Trend" -> Optional.of(trend);
            case "IndicesStatus" -> Optional.of(indicesStatus);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof GeneralIndicesMessage message)) {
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
        if (!(other instanceof GeneralIndicesMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
