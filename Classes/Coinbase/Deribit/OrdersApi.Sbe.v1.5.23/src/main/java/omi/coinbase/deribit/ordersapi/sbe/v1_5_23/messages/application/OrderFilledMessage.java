package omi.coinbase.deribit.ordersapi.sbe.v1_5_23.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.fields.ExecIdField;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.fields.TimestampField;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.structs.OrderFilledFillsGroups;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.structs.OrderFilledLegsGroups;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Field;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Message;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.types.PrintOptions;

/**
 * Represents the OrderFilledMessage message from the OrdersApi protocol.
 *
 * <p>OrderFilledMessage</p>
 */
public final class OrderFilledMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 24;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Filled Message";

    /**
     * timestamp
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * execId
     */
    private final ExecIdField execId = new ExecIdField();

    /**
     * fills Block
     */
    private final OrderFilledFillsGroups orderFilledFillsGroups = new OrderFilledFillsGroups();

    /**
     * legs Block
     */
    private final OrderFilledLegsGroups orderFilledLegsGroups = new OrderFilledLegsGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, execId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * timestamp
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * execId
     *
     * @return the ExecId field
     */
    public ExecIdField execId() {
        return execId;
    }

    /**
     * fills Block
     *
     * @return the OrderFilledFillsGroups record
     */
    public OrderFilledFillsGroups orderFilledFillsGroups() {
        return orderFilledFillsGroups;
    }

    /**
     * legs Block
     *
     * @return the OrderFilledLegsGroups record
     */
    public OrderFilledLegsGroups orderFilledLegsGroups() {
        return orderFilledLegsGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + orderFilledFillsGroups.byteLength() - OrderFilledFillsGroups.MINIMUM_BYTE_LENGTH + orderFilledLegsGroups.byteLength() - OrderFilledLegsGroups.MINIMUM_BYTE_LENGTH;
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
        return Optional.ofNullable(timestampField.value());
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
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!execId.parse(data, cursor)) {
            return false;
        }
        cursor += ExecIdField.BYTE_LENGTH;
        if (!orderFilledFillsGroups.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += orderFilledFillsGroups.byteLength();
        if (end - cursor < 4) {
            return false;
        }
        if (!orderFilledLegsGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += orderFilledLegsGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = execId.encode(data, cursor);
        cursor = orderFilledFillsGroups.encode(data, cursor);
        cursor = orderFilledLegsGroups.encode(data, cursor);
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
        orderFilledFillsGroups.clear();
        orderFilledLegsGroups.clear();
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
            if (!field.isRecognized()) {
                return false;
            }
        }
        if (!orderFilledFillsGroups.isRecognized()) {
            return false;
        }
        return orderFilledLegsGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!orderFilledFillsGroups.isValid()) {
            return false;
        }
        if (!orderFilledLegsGroups.isValid()) {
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
        if (!timestampField.isDecoded()) {
            return Optional.of(timestampField);
        }
        if (!execId.isDecoded()) {
            return Optional.of(execId);
        }
        if (!orderFilledFillsGroups.isDecoded()) {
            return orderFilledFillsGroups.failedAt();
        }
        if (!orderFilledLegsGroups.isDecoded()) {
            return orderFilledLegsGroups.failedAt();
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
            case "Timestamp" -> Optional.of(timestampField);
            case "ExecId" -> Optional.of(execId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderFilledMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(orderFilledFillsGroups.diffFields(message.orderFilledFillsGroups));
        changed.addAll(orderFilledLegsGroups.diffFields(message.orderFilledLegsGroups));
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
            orderFilledFillsGroups.toFormattedString(builder, options);
            builder.append(", ");
            orderFilledLegsGroups.toFormattedString(builder, options);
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
        orderFilledFillsGroups.toFormattedString(builder, nested);
        orderFilledLegsGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof OrderFilledMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && orderFilledFillsGroups.equals(message.orderFilledFillsGroups) && orderFilledLegsGroups.equals(message.orderFilledLegsGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, orderFilledFillsGroups, orderFilledLegsGroups);
    }
}
