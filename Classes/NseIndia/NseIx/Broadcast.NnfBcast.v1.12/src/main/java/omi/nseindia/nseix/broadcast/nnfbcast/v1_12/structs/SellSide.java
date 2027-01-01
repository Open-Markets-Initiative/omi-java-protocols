package omi.nseindia.nseix.broadcast.nnfbcast.v1_12.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.CumulativeQuantityOfOrdersField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.ImpactCostField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.OrderPriceField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.TotalValueField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.WapField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Field;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.GroupEntry;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.PrintOptions;

/**
 * The SellSide record a message holds.
 *
 * <p>SELL_SIDE</p>
 */
public final class SellSide implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "SellSide";

    /**
     * Cumulative quantity, or cumulative value, of orders
     */
    private final CumulativeQuantityOfOrdersField cumulativeQuantityOfOrders = new CumulativeQuantityOfOrdersField();

    /**
     * Weighted average price for the cumulative quantity
     */
    private final WapField wap = new WapField();

    /**
     * Total value for the cumulative quantity, in cents
     */
    private final TotalValueField totalValue = new TotalValueField();

    /**
     * Percentage markup over the ideal price
     */
    private final ImpactCostField impactCost = new ImpactCostField();

    /**
     * Price of the orders
     */
    private final OrderPriceField orderPrice = new OrderPriceField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(cumulativeQuantityOfOrders, wap, totalValue, impactCost, orderPrice);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Cumulative quantity, or cumulative value, of orders
     *
     * @return the CumulativeQuantityOfOrders field
     */
    public CumulativeQuantityOfOrdersField cumulativeQuantityOfOrders() {
        return cumulativeQuantityOfOrders;
    }

    /**
     * Weighted average price for the cumulative quantity
     *
     * @return the Wap field
     */
    public WapField wap() {
        return wap;
    }

    /**
     * Total value for the cumulative quantity, in cents
     *
     * @return the TotalValue field
     */
    public TotalValueField totalValue() {
        return totalValue;
    }

    /**
     * Percentage markup over the ideal price
     *
     * @return the ImpactCost field
     */
    public ImpactCostField impactCost() {
        return impactCost;
    }

    /**
     * Price of the orders
     *
     * @return the OrderPrice field
     */
    public OrderPriceField orderPrice() {
        return orderPrice;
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
        if (!cumulativeQuantityOfOrders.parse(data, cursor)) {
            return false;
        }
        cursor += CumulativeQuantityOfOrdersField.BYTE_LENGTH;
        if (!wap.parse(data, cursor)) {
            return false;
        }
        cursor += WapField.BYTE_LENGTH;
        if (!totalValue.parse(data, cursor)) {
            return false;
        }
        cursor += TotalValueField.BYTE_LENGTH;
        if (!impactCost.parse(data, cursor)) {
            return false;
        }
        cursor += ImpactCostField.BYTE_LENGTH;
        return orderPrice.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = cumulativeQuantityOfOrders.encode(data, cursor);
        cursor = wap.encode(data, cursor);
        cursor = totalValue.encode(data, cursor);
        cursor = impactCost.encode(data, cursor);
        cursor = orderPrice.encode(data, cursor);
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
            case "CumulativeQuantityOfOrders" -> Optional.of(cumulativeQuantityOfOrders);
            case "Wap" -> Optional.of(wap);
            case "TotalValue" -> Optional.of(totalValue);
            case "ImpactCost" -> Optional.of(impactCost);
            case "OrderPrice" -> Optional.of(orderPrice);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof SellSide message)) {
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
        if (!(other instanceof SellSide message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
