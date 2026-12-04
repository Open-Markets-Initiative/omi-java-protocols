package omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.MdEntryPxField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.MdEntrySizeField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.MdEntryTypeField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.MdPriceLevelField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.NoOrdersField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.fields.NumberOfOrdersField;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.groups.OrdersEntry;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.groups.OrdersList;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.types.Field;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.types.GroupEntry;
import omi.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.types.PrintOptions;

/**
 * One entry of the MdEntries repeating group.
 *
 * <p>Market data entries disclosing the order book, with the orders at each price level nested inside</p>
 */
public final class MdEntriesEntry implements GroupEntry {

    /**
     * This entry's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 32;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "MdEntries";

    /**
     * Market data entry type
     */
    private final MdEntryTypeField mdEntryType = new MdEntryTypeField();

    /**
     * Price, N18(5)
     */
    private final MdEntryPxField mdEntryPx = new MdEntryPxField();

    /**
     * Quantity. In a spot bond trading snapshot the last price entry (MDEntryType 2) uses it for the trading method that produced the price: 0.001 = matching, 0.002 = click, 0.003 = negotiated, 0.004 = inquiry, 0.005 = bidding
     */
    private final MdEntrySizeField mdEntrySize = new MdEntrySizeField();

    /**
     * Bid or offer book level
     */
    private final MdPriceLevelField mdPriceLevel = new MdPriceLevelField();

    /**
     * Total number of orders at the price level; 0 means not disclosed
     */
    private final NumberOfOrdersField numberOfOrders = new NumberOfOrdersField();

    /**
     * Number of orders disclosed at the price level; 0 means not disclosed
     */
    private final NoOrdersField noOrders = new NoOrdersField();

    /**
     * The individual order quantities disclosed at this price level
     */
    private final OrdersList orders = new OrdersList();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdEntryType, mdEntryPx, mdEntrySize, mdPriceLevel, numberOfOrders, noOrders);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Market data entry type
     *
     * @return the MdEntryType field
     */
    public MdEntryTypeField mdEntryType() {
        return mdEntryType;
    }

    /**
     * Price, N18(5)
     *
     * @return the MdEntryPx field
     */
    public MdEntryPxField mdEntryPx() {
        return mdEntryPx;
    }

    /**
     * Quantity. In a spot bond trading snapshot the last price entry (MDEntryType 2) uses it for the trading method that produced the price: 0.001 = matching, 0.002 = click, 0.003 = negotiated, 0.004 = inquiry, 0.005 = bidding
     *
     * @return the MdEntrySize field
     */
    public MdEntrySizeField mdEntrySize() {
        return mdEntrySize;
    }

    /**
     * Bid or offer book level
     *
     * @return the MdPriceLevel field
     */
    public MdPriceLevelField mdPriceLevel() {
        return mdPriceLevel;
    }

    /**
     * Total number of orders at the price level; 0 means not disclosed
     *
     * @return the NumberOfOrders field
     */
    public NumberOfOrdersField numberOfOrders() {
        return numberOfOrders;
    }

    /**
     * Number of orders disclosed at the price level; 0 means not disclosed
     *
     * @return the NoOrders field
     */
    public NoOrdersField noOrders() {
        return noOrders;
    }

    /**
     * The individual order quantities disclosed at this price level
     *
     * <p>Encode writes this list's size to the NoOrders field.</p>
     *
     * @return the Orders entries
     */
    public OrdersList orders() {
        return orders;
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + orders.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!mdEntryType.parse(data, cursor)) {
            return false;
        }
        cursor += MdEntryTypeField.BYTE_LENGTH;
        if (!mdEntryPx.parse(data, cursor)) {
            return false;
        }
        cursor += MdEntryPxField.BYTE_LENGTH;
        if (!mdEntrySize.parse(data, cursor)) {
            return false;
        }
        cursor += MdEntrySizeField.BYTE_LENGTH;
        if (!mdPriceLevel.parse(data, cursor)) {
            return false;
        }
        cursor += MdPriceLevelField.BYTE_LENGTH;
        if (!numberOfOrders.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfOrdersField.BYTE_LENGTH;
        if (!noOrders.parse(data, cursor)) {
            return false;
        }
        cursor += NoOrdersField.BYTE_LENGTH;
        if (!orders.parse(data, cursor, end, noOrders.value())) {
            return false;
        }
        cursor += orders.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        noOrders.value(orders.size());
        int cursor = offset;
        cursor = mdEntryType.encode(data, cursor);
        cursor = mdEntryPx.encode(data, cursor);
        cursor = mdEntrySize.encode(data, cursor);
        cursor = mdPriceLevel.encode(data, cursor);
        cursor = numberOfOrders.encode(data, cursor);
        cursor = noOrders.encode(data, cursor);
        cursor = orders.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        orders.clear();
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
            if (field != noOrders && !field.isRecognized()) {
                return false;
            }
        }
        return orders.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != noOrders && !field.isValid()) {
                return false;
            }
        }
        if (!orders.isValid()) {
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
        if (!mdEntryType.isDecoded()) {
            return Optional.of(mdEntryType);
        }
        if (!mdEntryPx.isDecoded()) {
            return Optional.of(mdEntryPx);
        }
        if (!mdEntrySize.isDecoded()) {
            return Optional.of(mdEntrySize);
        }
        if (!mdPriceLevel.isDecoded()) {
            return Optional.of(mdPriceLevel);
        }
        if (!numberOfOrders.isDecoded()) {
            return Optional.of(numberOfOrders);
        }
        if (!noOrders.isDecoded()) {
            return Optional.of(noOrders);
        }
        if (!orders.isDecoded()) {
            return Optional.of(orders.failedEntry().flatMap(OrdersEntry::failedAt).orElse(noOrders));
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
            case "MdEntryType" -> Optional.of(mdEntryType);
            case "MdEntryPx" -> Optional.of(mdEntryPx);
            case "MdEntrySize" -> Optional.of(mdEntrySize);
            case "MdPriceLevel" -> Optional.of(mdPriceLevel);
            case "NumberOfOrders" -> Optional.of(numberOfOrders);
            case "NoOrders" -> Optional.of(noOrders);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof MdEntriesEntry message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(orders.diffFields(message.orders));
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
            orders.toFormattedString(builder, options);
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
        orders.toFormattedString(builder, nested);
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
        if (!(other instanceof MdEntriesEntry message)) {
            return false;
        }
        return fields.equals(message.fields) && orders.equals(message.orders);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, orders);
    }
}
