package omi.miax.sapphireoptions.expressorders.meo.v1_1_e.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.fields.BulkOrderStatusField;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.fields.ClientMessageIdField;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.fields.InvalidOrderCountField;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.fields.OrderAckTimeField;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.fields.OrderCountField;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.groups.OrderResponseEntry;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.groups.OrderResponseList;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.types.Field;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.types.Message;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.types.PrintOptions;

/**
 * Represents the SimpleBulkLiquidityMessageResponse message from the ExpressOrders protocol.
 *
 * <p>This message format will be used to inform the firm of the status of Orders sent in the Bulk Liquidity Message request</p>
 */
public final class SimpleBulkLiquidityMessageResponse implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 15;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Simple Bulk Liquidity Message Response";

    /**
     * Unique message ID assigned by the firm
     */
    private final ClientMessageIdField clientMessageId = new ClientMessageIdField();

    /**
     * Bulk order status
     */
    private final BulkOrderStatusField bulkOrderStatus = new BulkOrderStatusField();

    /**
     * Number of orders that were submitted in the Bulk liquidity block
     */
    private final OrderCountField orderCount = new OrderCountField();

    /**
     * Number of orders that were rejected (orders with status other than space)
     */
    private final InvalidOrderCountField invalidOrderCount = new InvalidOrderCountField();

    /**
     * Time at which Sapphire engine generated this response
     */
    private final OrderAckTimeField orderAckTime = new OrderAckTimeField();

    /**
     * 1 to N single-side order responses
     */
    private final OrderResponseList orderResponse = new OrderResponseList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clientMessageId, bulkOrderStatus, orderCount, invalidOrderCount, orderAckTime);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Unique message ID assigned by the firm
     *
     * @return the ClientMessageId field
     */
    public ClientMessageIdField clientMessageId() {
        return clientMessageId;
    }

    /**
     * Bulk order status
     *
     * @return the BulkOrderStatus field
     */
    public BulkOrderStatusField bulkOrderStatus() {
        return bulkOrderStatus;
    }

    /**
     * Number of orders that were submitted in the Bulk liquidity block
     *
     * @return the OrderCount field
     */
    public OrderCountField orderCount() {
        return orderCount;
    }

    /**
     * Number of orders that were rejected (orders with status other than space)
     *
     * @return the InvalidOrderCount field
     */
    public InvalidOrderCountField invalidOrderCount() {
        return invalidOrderCount;
    }

    /**
     * Time at which Sapphire engine generated this response
     *
     * @return the OrderAckTime field
     */
    public OrderAckTimeField orderAckTime() {
        return orderAckTime;
    }

    /**
     * 1 to N single-side order responses
     *
     * <p>Encode writes this list's size to the OrderCount field.</p>
     *
     * @return the OrderResponse entries
     */
    public OrderResponseList orderResponse() {
        return orderResponse;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + orderResponse.byteLength();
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!clientMessageId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientMessageIdField.BYTE_LENGTH;
        if (!bulkOrderStatus.parse(data, cursor)) {
            return false;
        }
        cursor += BulkOrderStatusField.BYTE_LENGTH;
        if (!orderCount.parse(data, cursor)) {
            return false;
        }
        cursor += OrderCountField.BYTE_LENGTH;
        if (!invalidOrderCount.parse(data, cursor)) {
            return false;
        }
        cursor += InvalidOrderCountField.BYTE_LENGTH;
        if (!orderAckTime.parse(data, cursor)) {
            return false;
        }
        cursor += OrderAckTimeField.BYTE_LENGTH;
        if (!orderResponse.parse(data, cursor, end, orderCount.value())) {
            return false;
        }
        cursor += orderResponse.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (orderResponse.size() > 255) {
            throw new IllegalStateException("orderResponse holds " + orderResponse.size() + " entries, more than its count field can state");
        }
        orderCount.value((short) orderResponse.size());
        int cursor = offset;
        cursor = clientMessageId.encode(data, cursor);
        cursor = bulkOrderStatus.encode(data, cursor);
        cursor = orderCount.encode(data, cursor);
        cursor = invalidOrderCount.encode(data, cursor);
        cursor = orderAckTime.encode(data, cursor);
        cursor = orderResponse.encode(data, cursor);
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
        orderResponse.clear();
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
            if (field != orderCount && !field.isRecognized()) {
                return false;
            }
        }
        return orderResponse.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != orderCount && !field.isValid()) {
                return false;
            }
        }
        if (!orderResponse.isValid()) {
            return false;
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
        if (!clientMessageId.isDecoded()) {
            return Optional.of(clientMessageId);
        }
        if (!bulkOrderStatus.isDecoded()) {
            return Optional.of(bulkOrderStatus);
        }
        if (!orderCount.isDecoded()) {
            return Optional.of(orderCount);
        }
        if (!invalidOrderCount.isDecoded()) {
            return Optional.of(invalidOrderCount);
        }
        if (!orderAckTime.isDecoded()) {
            return Optional.of(orderAckTime);
        }
        if (!orderResponse.isDecoded()) {
            return Optional.of(orderResponse.failedEntry().flatMap(OrderResponseEntry::failedAt).orElse(orderCount));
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
            case "ClientMessageId" -> Optional.of(clientMessageId);
            case "BulkOrderStatus" -> Optional.of(bulkOrderStatus);
            case "OrderCount" -> Optional.of(orderCount);
            case "InvalidOrderCount" -> Optional.of(invalidOrderCount);
            case "OrderAckTime" -> Optional.of(orderAckTime);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SimpleBulkLiquidityMessageResponse message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(orderResponse.diffFields(message.orderResponse));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            orderResponse.toFormattedString(builder, options);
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
        orderResponse.toFormattedString(builder, nested);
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
        if (!(other instanceof SimpleBulkLiquidityMessageResponse message)) {
            return false;
        }
        return fields.equals(message.fields) && orderResponse.equals(message.orderResponse);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, orderResponse);
    }
}
