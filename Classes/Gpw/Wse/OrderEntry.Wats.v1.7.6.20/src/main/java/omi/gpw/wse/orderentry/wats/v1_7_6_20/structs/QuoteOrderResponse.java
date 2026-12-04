package omi.gpw.wse.orderentry.wats.v1_7_6_20.structs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.AskOrderIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.BidOrderIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.InstrumentIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.OrderRejectionReasonField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.OrderStatusField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Field;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.GroupEntry;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.PrintOptions;

/**
 * The QuoteOrderResponse record a message holds.
 *
 * <p>QuoteOrderResponse</p>
 */
public final class QuoteOrderResponse implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "QuoteOrderResponse";

    /**
     * ID of the instrument being traded
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     */
    private final BidOrderIdField bidOrderId = new BidOrderIdField();

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     */
    private final AskOrderIdField askOrderId = new AskOrderIdField();

    /**
     * Status of the given order
     */
    private final OrderStatusField orderStatus = new OrderStatusField();

    /**
     * Reason for rejecting the given order
     */
    private final OrderRejectionReasonField orderRejectionReason = new OrderRejectionReasonField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(instrumentId, bidOrderId, askOrderId, orderStatus, orderRejectionReason);

    private byte[] buffer;

    private boolean decoded;

    /**
     * ID of the instrument being traded
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     *
     * @return the BidOrderId field
     */
    public BidOrderIdField bidOrderId() {
        return bidOrderId;
    }

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     *
     * @return the AskOrderId field
     */
    public AskOrderIdField askOrderId() {
        return askOrderId;
    }

    /**
     * Status of the given order
     *
     * @return the OrderStatus field
     */
    public OrderStatusField orderStatus() {
        return orderStatus;
    }

    /**
     * Reason for rejecting the given order
     *
     * @return the OrderRejectionReason field
     */
    public OrderRejectionReasonField orderRejectionReason() {
        return orderRejectionReason;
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
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!bidOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += BidOrderIdField.BYTE_LENGTH;
        if (!askOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += AskOrderIdField.BYTE_LENGTH;
        if (!orderStatus.parse(data, cursor)) {
            return false;
        }
        cursor += OrderStatusField.BYTE_LENGTH;
        return orderRejectionReason.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = instrumentId.encode(data, cursor);
        cursor = bidOrderId.encode(data, cursor);
        cursor = askOrderId.encode(data, cursor);
        cursor = orderStatus.encode(data, cursor);
        cursor = orderRejectionReason.encode(data, cursor);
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
            case "InstrumentId" -> Optional.of(instrumentId);
            case "BidOrderId" -> Optional.of(bidOrderId);
            case "AskOrderId" -> Optional.of(askOrderId);
            case "OrderStatus" -> Optional.of(orderStatus);
            case "OrderRejectionReason" -> Optional.of(orderRejectionReason);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof QuoteOrderResponse message)) {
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
        if (!(other instanceof QuoteOrderResponse message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
