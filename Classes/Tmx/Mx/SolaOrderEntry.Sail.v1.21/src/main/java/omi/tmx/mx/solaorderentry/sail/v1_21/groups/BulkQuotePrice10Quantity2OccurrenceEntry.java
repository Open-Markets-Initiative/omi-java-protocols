package omi.tmx.mx.solaorderentry.sail.v1_21.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.GroupField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.InstrumentField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.PriceField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.QuantityField2;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.QuantitySignOrField;
import omi.tmx.mx.solaorderentry.sail.v1_21.fields.VerbSideField;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.Field;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.GroupEntry;
import omi.tmx.mx.solaorderentry.sail.v1_21.types.PrintOptions;

/**
 * One entry of the BulkQuotePrice10Quantity2Occurrence repeating group.
 *
 * <p>1 to 280 occurrences</p>
 */
public final class BulkQuotePrice10Quantity2OccurrenceEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "BulkQuotePrice10Quantity2Occurrence";

    /**
     * Group identification within the system. A group is composed of instruments.
     */
    private final GroupField group = new GroupField();

    /**
     * Instrument identification within a group
     */
    private final InstrumentField instrument = new InstrumentField();

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     */
    private final VerbSideField verbSide = new VerbSideField();

    /**
     * For an order or quote update, it identifies how to handle the quantity: ‘+’ adds the incoming quantity to the booked quantity ‘-’ subtracts the incoming quantity from the booked quantity ‘=’ replaces the booked quantity with the incoming quantity
     */
    private final QuantitySignOrField quantitySignOr = new QuantitySignOrField();

    /**
     * Number of contracts or shares
     */
    private final QuantityField2 quantity = new QuantityField2();

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     */
    private final PriceField price = new PriceField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(group, instrument, verbSide, quantitySignOr, quantity, price);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Group identification within the system. A group is composed of instruments.
     *
     * @return the Group field
     */
    public GroupField group() {
        return group;
    }

    /**
     * Instrument identification within a group
     *
     * @return the Instrument field
     */
    public InstrumentField instrument() {
        return instrument;
    }

    /**
     * Identifies an order/quote side: B = Buy S = Sell
     *
     * @return the VerbSide field
     */
    public VerbSideField verbSide() {
        return verbSide;
    }

    /**
     * For an order or quote update, it identifies how to handle the quantity: ‘+’ adds the incoming quantity to the booked quantity ‘-’ subtracts the incoming quantity from the booked quantity ‘=’ replaces the booked quantity with the incoming quantity
     *
     * @return the QuantitySignOr field
     */
    public QuantitySignOrField quantitySignOr() {
        return quantitySignOr;
    }

    /**
     * Number of contracts or shares
     *
     * @return the Quantity field
     */
    public QuantityField2 quantity() {
        return quantity;
    }

    /**
     * Price format with format indicator and price mantissa: Format indicator (1) • Alpha: the price is negative (‘A’ means negative value with no decimal, ‘B’ means negative value with 1 decimal, ‘C’ means negative value with 2 decimals, etc.) • Numeric: the price is positive (‘0’ means positive value with no decimal, ‘1’ means positive value with one decimal, ‘2’ means positive value with 2 decimals, etc.) • Set to spaces: the price is not significant Price mantissa (9) • Represents the price value including the number of decimals defined in the format indicator Examples: • Format indicator = 2; Price mantissa = 3509438; Price = 35094.38 • Format indicator = A; Price mantissa = 3567838; Price = -3567838 • Format indicator = ; Price mantissa = 3567838; Price = not significant
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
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
        return new int[0];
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
        if (!group.parse(data, cursor)) {
            return false;
        }
        cursor += GroupField.BYTE_LENGTH;
        if (!instrument.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentField.BYTE_LENGTH;
        if (!verbSide.parse(data, cursor)) {
            return false;
        }
        cursor += VerbSideField.BYTE_LENGTH;
        if (!quantitySignOr.parse(data, cursor)) {
            return false;
        }
        cursor += QuantitySignOrField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField2.BYTE_LENGTH;
        return price.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = group.encode(data, cursor);
        cursor = instrument.encode(data, cursor);
        cursor = verbSide.encode(data, cursor);
        cursor = quantitySignOr.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = price.encode(data, cursor);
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
            case "Group" -> Optional.of(group);
            case "Instrument" -> Optional.of(instrument);
            case "VerbSide" -> Optional.of(verbSide);
            case "QuantitySignOr" -> Optional.of(quantitySignOr);
            case "Quantity" -> Optional.of(quantity);
            case "Price" -> Optional.of(price);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof BulkQuotePrice10Quantity2OccurrenceEntry message)) {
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
        if (!(other instanceof BulkQuotePrice10Quantity2OccurrenceEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
