package omi.miax.sapphireoptions.expressorders.meo.v1_1_e.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.fields.EngineSequenceNumberField;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.fields.EngineTransactionTimeField;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.fields.OpenSizeField;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.fields.OrderStatusField;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.types.Field;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.types.GroupEntry;
import omi.miax.sapphireoptions.expressorders.meo.v1_1_e.types.PrintOptions;

/**
 * One entry of the OrderResponse repeating group.
 *
 * <p>1 to N single-side order responses</p>
 */
public final class OrderResponseEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "OrderResponse";

    /**
     * Order status
     */
    private final OrderStatusField orderStatus = new OrderStatusField();

    /**
     * Sapphire Engine sequence number of this cancel
     */
    private final EngineSequenceNumberField engineSequenceNumber = new EngineSequenceNumberField();

    /**
     * Unique timestamp, assigned by the Sapphire Matching Engine, for orders processed successfully and zero if rejected
     */
    private final EngineTransactionTimeField engineTransactionTime = new EngineTransactionTimeField();

    /**
     * Indicates the remaining size open after processing the new order, cancel/replace or cancel. Zero for rejected orders
     */
    private final OpenSizeField openSize = new OpenSizeField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(orderStatus, engineSequenceNumber, engineTransactionTime, openSize);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Order status
     *
     * @return the OrderStatus field
     */
    public OrderStatusField orderStatus() {
        return orderStatus;
    }

    /**
     * Sapphire Engine sequence number of this cancel
     *
     * @return the EngineSequenceNumber field
     */
    public EngineSequenceNumberField engineSequenceNumber() {
        return engineSequenceNumber;
    }

    /**
     * Unique timestamp, assigned by the Sapphire Matching Engine, for orders processed successfully and zero if rejected
     *
     * @return the EngineTransactionTime field
     */
    public EngineTransactionTimeField engineTransactionTime() {
        return engineTransactionTime;
    }

    /**
     * Indicates the remaining size open after processing the new order, cancel/replace or cancel. Zero for rejected orders
     *
     * @return the OpenSize field
     */
    public OpenSizeField openSize() {
        return openSize;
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
        if (!orderStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OrderStatusField.BYTE_LENGTH;
        if (!engineSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += EngineSequenceNumberField.BYTE_LENGTH;
        if (!engineTransactionTime.parse(data, cursor)) {
            return false;
        }
        cursor += EngineTransactionTimeField.BYTE_LENGTH;
        return openSize.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orderStatus.encode(data, cursor);
        cursor = engineSequenceNumber.encode(data, cursor);
        cursor = engineTransactionTime.encode(data, cursor);
        cursor = openSize.encode(data, cursor);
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
            case "OrderStatus" -> Optional.of(orderStatus);
            case "EngineSequenceNumber" -> Optional.of(engineSequenceNumber);
            case "EngineTransactionTime" -> Optional.of(engineTransactionTime);
            case "OpenSize" -> Optional.of(openSize);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof OrderResponseEntry message)) {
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
        if (!(other instanceof OrderResponseEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
