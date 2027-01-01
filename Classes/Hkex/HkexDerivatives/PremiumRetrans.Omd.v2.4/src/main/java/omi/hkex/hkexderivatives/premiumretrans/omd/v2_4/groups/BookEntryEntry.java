package omi.hkex.hkexderivatives.premiumretrans.omd.v2_4.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.premiumretrans.omd.v2_4.fields.AggregateImpQuantityField;
import omi.hkex.hkexderivatives.premiumretrans.omd.v2_4.fields.AggregateQuantityField;
import omi.hkex.hkexderivatives.premiumretrans.omd.v2_4.fields.BookEntrySideField;
import omi.hkex.hkexderivatives.premiumretrans.omd.v2_4.fields.NumberOfOrdersField;
import omi.hkex.hkexderivatives.premiumretrans.omd.v2_4.fields.PriceField;
import omi.hkex.hkexderivatives.premiumretrans.omd.v2_4.fields.PriceLevelField;
import omi.hkex.hkexderivatives.premiumretrans.omd.v2_4.fields.UpdateActionField;
import omi.hkex.hkexderivatives.premiumretrans.omd.v2_4.types.Field;
import omi.hkex.hkexderivatives.premiumretrans.omd.v2_4.types.GroupEntry;
import omi.hkex.hkexderivatives.premiumretrans.omd.v2_4.types.PrintOptions;

/**
 * One entry of the BookEntry repeating group.
 *
 * <p>The aggregate order book is sent whenever there is a orderbook change</p>
 */
public final class BookEntryEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "BookEntry";

    /**
     * This entry's declared padding runs, as {@code offset, length} pairs relative to the start of the entry.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 19, 1 };

    /**
     * Aggregated quantity of normal order at this Price Level
     */
    private final AggregateQuantityField aggregateQuantity = new AggregateQuantityField();

    /**
     * Aggregated implied quantity at this Price Level
     */
    private final AggregateImpQuantityField aggregateImpQuantity = new AggregateImpQuantityField();

    /**
     * Traded Price. Decimal places determined from Class Definition field DecimalInPrice. Null means N/A.
     */
    private final PriceField price = new PriceField();

    /**
     * Number of normal orders; 0 when only implied quantity is presented, but no normal order, at this Price Level
     */
    private final NumberOfOrdersField numberOfOrders = new NumberOfOrdersField();

    /**
     * Side of the order
     */
    private final BookEntrySideField bookEntrySide = new BookEntrySideField();

    /**
     * Indicates the price level (within top 10) of the information carried in the message
     */
    private final PriceLevelField priceLevel = new PriceLevelField();

    /**
     * Type of market data update action
     */
    private final UpdateActionField updateAction = new UpdateActionField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(aggregateQuantity, aggregateImpQuantity, price, numberOfOrders, bookEntrySide, priceLevel, updateAction);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Aggregated quantity of normal order at this Price Level
     *
     * @return the AggregateQuantity field
     */
    public AggregateQuantityField aggregateQuantity() {
        return aggregateQuantity;
    }

    /**
     * Aggregated implied quantity at this Price Level
     *
     * @return the AggregateImpQuantity field
     */
    public AggregateImpQuantityField aggregateImpQuantity() {
        return aggregateImpQuantity;
    }

    /**
     * Traded Price. Decimal places determined from Class Definition field DecimalInPrice. Null means N/A.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Number of normal orders; 0 when only implied quantity is presented, but no normal order, at this Price Level
     *
     * @return the NumberOfOrders field
     */
    public NumberOfOrdersField numberOfOrders() {
        return numberOfOrders;
    }

    /**
     * Side of the order
     *
     * @return the BookEntrySide field
     */
    public BookEntrySideField bookEntrySide() {
        return bookEntrySide;
    }

    /**
     * Indicates the price level (within top 10) of the information carried in the message
     *
     * @return the PriceLevel field
     */
    public PriceLevelField priceLevel() {
        return priceLevel;
    }

    /**
     * Type of market data update action
     *
     * @return the UpdateAction field
     */
    public UpdateActionField updateAction() {
        return updateAction;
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
        if (!aggregateQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AggregateQuantityField.BYTE_LENGTH;
        if (!aggregateImpQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AggregateImpQuantityField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!numberOfOrders.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfOrdersField.BYTE_LENGTH;
        if (!bookEntrySide.parse(data, cursor)) {
            return false;
        }
        cursor += BookEntrySideField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!priceLevel.parse(data, cursor)) {
            return false;
        }
        cursor += PriceLevelField.BYTE_LENGTH;
        return updateAction.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = aggregateQuantity.encode(data, cursor);
        cursor = aggregateImpQuantity.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = numberOfOrders.encode(data, cursor);
        cursor = bookEntrySide.encode(data, cursor);
        if (buffer != null && buffer.length >= 20) {
            System.arraycopy(buffer, 19, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = priceLevel.encode(data, cursor);
        cursor = updateAction.encode(data, cursor);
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
            case "AggregateQuantity" -> Optional.of(aggregateQuantity);
            case "AggregateImpQuantity" -> Optional.of(aggregateImpQuantity);
            case "Price" -> Optional.of(price);
            case "NumberOfOrders" -> Optional.of(numberOfOrders);
            case "BookEntrySide" -> Optional.of(bookEntrySide);
            case "PriceLevel" -> Optional.of(priceLevel);
            case "UpdateAction" -> Optional.of(updateAction);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof BookEntryEntry message)) {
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
        if (!(other instanceof BookEntryEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
