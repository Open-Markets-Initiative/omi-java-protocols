package omi.bmv.bmvmarketdata.product36.intra.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bmv.bmvmarketdata.product36.intra.v1_1.fields.ClosingPriceField;
import omi.bmv.bmvmarketdata.product36.intra.v1_1.fields.ComponentField;
import omi.bmv.bmvmarketdata.product36.intra.v1_1.fields.DateField;
import omi.bmv.bmvmarketdata.product36.intra.v1_1.fields.IndicesStocksField;
import omi.bmv.bmvmarketdata.product36.intra.v1_1.fields.InfluenceField;
import omi.bmv.bmvmarketdata.product36.intra.v1_1.fields.IssuerField;
import omi.bmv.bmvmarketdata.product36.intra.v1_1.fields.LastPriceField;
import omi.bmv.bmvmarketdata.product36.intra.v1_1.fields.SectorField;
import omi.bmv.bmvmarketdata.product36.intra.v1_1.fields.SeriesField;
import omi.bmv.bmvmarketdata.product36.intra.v1_1.fields.TypeField;
import omi.bmv.bmvmarketdata.product36.intra.v1_1.types.Field;
import omi.bmv.bmvmarketdata.product36.intra.v1_1.types.Message;
import omi.bmv.bmvmarketdata.product36.intra.v1_1.types.PrintOptions;

/**
 * Represents the IndicesComponentsMessage message from the Product36 protocol.
 *
 * <p>Indices components obtained during the day.</p>
 */
public final class IndicesComponentsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 57;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Indices Components Message";

    /**
     * Date
     */
    private final DateField date = new DateField();

    /**
     * See Indices Components Catalog on the Connections and Appendix document
     */
    private final ComponentField component = new ComponentField();

    /**
     * See Industry Classification on the Connections and Appendix document
     */
    private final SectorField sector = new SectorField();

    /**
     * See Equity’s Indices Components Catalog on the Connections and Appendix document
     */
    private final TypeField typeField = new TypeField();

    /**
     * Issuer code
     */
    private final IssuerField issuer = new IssuerField();

    /**
     * Series code
     */
    private final SeriesField series = new SeriesField();

    /**
     * Number of stocks of the issuer that making up the component
     */
    private final IndicesStocksField indicesStocks = new IndicesStocksField();

    /**
     * Last price
     */
    private final LastPriceField lastPrice = new LastPriceField();

    /**
     * Closing price
     */
    private final ClosingPriceField closingPrice = new ClosingPriceField();

    /**
     * Issuer weight inside the Indices
     */
    private final InfluenceField influence = new InfluenceField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(date, component, sector, typeField, issuer, series, indicesStocks, lastPrice, closingPrice, influence);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Date
     *
     * @return the Date field
     */
    public DateField date() {
        return date;
    }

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
     * See Equity’s Indices Components Catalog on the Connections and Appendix document
     *
     * @return the Type field
     */
    public TypeField typeField() {
        return typeField;
    }

    /**
     * Issuer code
     *
     * @return the Issuer field
     */
    public IssuerField issuer() {
        return issuer;
    }

    /**
     * Series code
     *
     * @return the Series field
     */
    public SeriesField series() {
        return series;
    }

    /**
     * Number of stocks of the issuer that making up the component
     *
     * @return the IndicesStocks field
     */
    public IndicesStocksField indicesStocks() {
        return indicesStocks;
    }

    /**
     * Last price
     *
     * @return the LastPrice field
     */
    public LastPriceField lastPrice() {
        return lastPrice;
    }

    /**
     * Closing price
     *
     * @return the ClosingPrice field
     */
    public ClosingPriceField closingPrice() {
        return closingPrice;
    }

    /**
     * Issuer weight inside the Indices
     *
     * @return the Influence field
     */
    public InfluenceField influence() {
        return influence;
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
        if (!date.parse(data, cursor)) {
            return false;
        }
        cursor += DateField.BYTE_LENGTH;
        if (!component.parse(data, cursor)) {
            return false;
        }
        cursor += ComponentField.BYTE_LENGTH;
        if (!sector.parse(data, cursor)) {
            return false;
        }
        cursor += SectorField.BYTE_LENGTH;
        if (!typeField.parse(data, cursor)) {
            return false;
        }
        cursor += TypeField.BYTE_LENGTH;
        if (!issuer.parse(data, cursor)) {
            return false;
        }
        cursor += IssuerField.BYTE_LENGTH;
        if (!series.parse(data, cursor)) {
            return false;
        }
        cursor += SeriesField.BYTE_LENGTH;
        if (!indicesStocks.parse(data, cursor)) {
            return false;
        }
        cursor += IndicesStocksField.BYTE_LENGTH;
        if (!lastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastPriceField.BYTE_LENGTH;
        if (!closingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceField.BYTE_LENGTH;
        return influence.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = date.encode(data, cursor);
        cursor = component.encode(data, cursor);
        cursor = sector.encode(data, cursor);
        cursor = typeField.encode(data, cursor);
        cursor = issuer.encode(data, cursor);
        cursor = series.encode(data, cursor);
        cursor = indicesStocks.encode(data, cursor);
        cursor = lastPrice.encode(data, cursor);
        cursor = closingPrice.encode(data, cursor);
        cursor = influence.encode(data, cursor);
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
            case "Date" -> Optional.of(date);
            case "Component" -> Optional.of(component);
            case "Sector" -> Optional.of(sector);
            case "Type" -> Optional.of(typeField);
            case "Issuer" -> Optional.of(issuer);
            case "Series" -> Optional.of(series);
            case "IndicesStocks" -> Optional.of(indicesStocks);
            case "LastPrice" -> Optional.of(lastPrice);
            case "ClosingPrice" -> Optional.of(closingPrice);
            case "Influence" -> Optional.of(influence);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof IndicesComponentsMessage message)) {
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
        if (!(other instanceof IndicesComponentsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
