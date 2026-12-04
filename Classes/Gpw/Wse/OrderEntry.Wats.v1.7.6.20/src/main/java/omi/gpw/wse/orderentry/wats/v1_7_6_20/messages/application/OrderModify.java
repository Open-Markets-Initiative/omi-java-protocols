package omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.ClientOrderIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.DisplayQtyField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.ExpireField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.OrderIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.PriceField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.QuantityField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.TriggerPriceField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.structs.MifidFields;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Field;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.PrintOptions;

/**
 * Represents the OrderModify message from the OrderEntry protocol.
 *
 * <p>Message used to modify the submitted order</p>
 */
public final class OrderModify implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 83;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Modify";

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Indicates the price of the order
     */
    private final PriceField price = new PriceField();

    /**
     * Indicates the trigger price (Last Trade Price - LTP) after which the order should be added to the order book. Optional: Required for OrderType::StopLimit and OrderType::StopLoss, otherwise 0
     */
    private final TriggerPriceField triggerPrice = new TriggerPriceField();

    /**
     * Indicates the quantity of the instrument included in the order
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Used only for iceberg order. The quantity to be displayed. Optional: Required for OrderType::Iceberg, otherwise 0
     */
    private final DisplayQtyField displayQty = new DisplayQtyField();

    /**
     * Expiration time indicating the validity of the order - relevant only when TimeInForce is set to GTD (Good Till Date) or GTT (Good Till Time). Optional: Required for TimeInForce::GTD or TimeInForce::GTT, otherwise 0
     */
    private final ExpireField expire = new ExpireField();

    /**
     * Arbitrary user provided value associated with the order. Optional: Never required, if unused filled with 0x0
     */
    private final ClientOrderIdField clientOrderId = new ClientOrderIdField();

    /**
     * MifidFields
     */
    private final MifidFields mifidFields = new MifidFields();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(orderId), List.<Field>of(price), List.<Field>of(triggerPrice), List.<Field>of(quantity), List.<Field>of(displayQty), List.<Field>of(expire), mifidFields.fields(), List.<Field>of(clientOrderId)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Indicates the price of the order
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Indicates the trigger price (Last Trade Price - LTP) after which the order should be added to the order book. Optional: Required for OrderType::StopLimit and OrderType::StopLoss, otherwise 0
     *
     * @return the TriggerPrice field
     */
    public TriggerPriceField triggerPrice() {
        return triggerPrice;
    }

    /**
     * Indicates the quantity of the instrument included in the order
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Used only for iceberg order. The quantity to be displayed. Optional: Required for OrderType::Iceberg, otherwise 0
     *
     * @return the DisplayQty field
     */
    public DisplayQtyField displayQty() {
        return displayQty;
    }

    /**
     * Expiration time indicating the validity of the order - relevant only when TimeInForce is set to GTD (Good Till Date) or GTT (Good Till Time). Optional: Required for TimeInForce::GTD or TimeInForce::GTT, otherwise 0
     *
     * @return the Expire field
     */
    public ExpireField expire() {
        return expire;
    }

    /**
     * Arbitrary user provided value associated with the order. Optional: Never required, if unused filled with 0x0
     *
     * @return the ClientOrderId field
     */
    public ClientOrderIdField clientOrderId() {
        return clientOrderId;
    }

    /**
     * MifidFields
     *
     * @return the MifidFields record
     */
    public MifidFields mifidFields() {
        return mifidFields;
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
        return Optional.ofNullable(expire.value());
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
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!triggerPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TriggerPriceField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!displayQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayQtyField.BYTE_LENGTH;
        if (!expire.parse(data, cursor)) {
            return false;
        }
        cursor += ExpireField.BYTE_LENGTH;
        if (!mifidFields.parseFrom(data, cursor, end - 20)) {
            return false;
        }
        cursor += mifidFields.byteLength();
        return clientOrderId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orderId.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = triggerPrice.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = displayQty.encode(data, cursor);
        cursor = expire.encode(data, cursor);
        cursor = mifidFields.encode(data, cursor);
        cursor = clientOrderId.encode(data, cursor);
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
        mifidFields.clear();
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
            case "OrderId" -> Optional.of(orderId);
            case "Price" -> Optional.of(price);
            case "TriggerPrice" -> Optional.of(triggerPrice);
            case "Quantity" -> Optional.of(quantity);
            case "DisplayQty" -> Optional.of(displayQty);
            case "Expire" -> Optional.of(expire);
            case "ClientOrderId" -> Optional.of(clientOrderId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderModify message)) {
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
        if (!(other instanceof OrderModify message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
