package omi.coinbase.deribit.ordersapi.sbe.v1_5_23.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.fields.ExecIdField;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.fields.MmpGroupIdField;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.fields.TimestampField;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.structs.LegsGroups;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.structs.OrdersPlacedFillsGroups;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.structs.OrdersPlacedGroups;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Field;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Message;
import omi.coinbase.deribit.ordersapi.sbe.v1_5_23.types.PrintOptions;

/**
 * Represents the MassQuoteOrdersPlacedMessage message from the OrdersApi protocol.
 *
 * <p>MassQuoteOrdersPlacedMessage</p>
 */
public final class MassQuoteOrdersPlacedMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 36;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Mass Quote Orders Placed Message";

    /**
     * timestamp
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * execId
     */
    private final ExecIdField execId = new ExecIdField();

    /**
     * mmpGroupId
     */
    private final MmpGroupIdField mmpGroupId = new MmpGroupIdField();

    /**
     * orders Block
     */
    private final OrdersPlacedGroups ordersPlacedGroups = new OrdersPlacedGroups();

    /**
     * fills Block
     */
    private final OrdersPlacedFillsGroups ordersPlacedFillsGroups = new OrdersPlacedFillsGroups();

    /**
     * legs Block
     */
    private final LegsGroups legsGroups = new LegsGroups();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, execId, mmpGroupId);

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
     * mmpGroupId
     *
     * @return the MmpGroupId field
     */
    public MmpGroupIdField mmpGroupId() {
        return mmpGroupId;
    }

    /**
     * orders Block
     *
     * @return the OrdersPlacedGroups record
     */
    public OrdersPlacedGroups ordersPlacedGroups() {
        return ordersPlacedGroups;
    }

    /**
     * fills Block
     *
     * @return the OrdersPlacedFillsGroups record
     */
    public OrdersPlacedFillsGroups ordersPlacedFillsGroups() {
        return ordersPlacedFillsGroups;
    }

    /**
     * legs Block
     *
     * @return the LegsGroups record
     */
    public LegsGroups legsGroups() {
        return legsGroups;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + ordersPlacedGroups.byteLength() - OrdersPlacedGroups.MINIMUM_BYTE_LENGTH + ordersPlacedFillsGroups.byteLength() - OrdersPlacedFillsGroups.MINIMUM_BYTE_LENGTH + legsGroups.byteLength() - LegsGroups.MINIMUM_BYTE_LENGTH;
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
        if (!mmpGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += MmpGroupIdField.BYTE_LENGTH;
        if (!ordersPlacedGroups.parseFrom(data, cursor, end - 8)) {
            return false;
        }
        cursor += ordersPlacedGroups.byteLength();
        if (end - cursor < 8) {
            return false;
        }
        if (!ordersPlacedFillsGroups.parseFrom(data, cursor, end - 4)) {
            return false;
        }
        cursor += ordersPlacedFillsGroups.byteLength();
        if (end - cursor < 4) {
            return false;
        }
        if (!legsGroups.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += legsGroups.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = execId.encode(data, cursor);
        cursor = mmpGroupId.encode(data, cursor);
        cursor = ordersPlacedGroups.encode(data, cursor);
        cursor = ordersPlacedFillsGroups.encode(data, cursor);
        cursor = legsGroups.encode(data, cursor);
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
        ordersPlacedGroups.clear();
        ordersPlacedFillsGroups.clear();
        legsGroups.clear();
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
        if (!ordersPlacedGroups.isRecognized()) {
            return false;
        }
        if (!ordersPlacedFillsGroups.isRecognized()) {
            return false;
        }
        return legsGroups.isRecognized();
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
        if (!ordersPlacedGroups.isValid()) {
            return false;
        }
        if (!ordersPlacedFillsGroups.isValid()) {
            return false;
        }
        if (!legsGroups.isValid()) {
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
        if (!mmpGroupId.isDecoded()) {
            return Optional.of(mmpGroupId);
        }
        if (!ordersPlacedGroups.isDecoded()) {
            return ordersPlacedGroups.failedAt();
        }
        if (!ordersPlacedFillsGroups.isDecoded()) {
            return ordersPlacedFillsGroups.failedAt();
        }
        if (!legsGroups.isDecoded()) {
            return legsGroups.failedAt();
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
            case "MmpGroupId" -> Optional.of(mmpGroupId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MassQuoteOrdersPlacedMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(ordersPlacedGroups.diffFields(message.ordersPlacedGroups));
        changed.addAll(ordersPlacedFillsGroups.diffFields(message.ordersPlacedFillsGroups));
        changed.addAll(legsGroups.diffFields(message.legsGroups));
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
            ordersPlacedGroups.toFormattedString(builder, options);
            builder.append(", ");
            ordersPlacedFillsGroups.toFormattedString(builder, options);
            builder.append(", ");
            legsGroups.toFormattedString(builder, options);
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
        ordersPlacedGroups.toFormattedString(builder, nested);
        ordersPlacedFillsGroups.toFormattedString(builder, nested);
        legsGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof MassQuoteOrdersPlacedMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && ordersPlacedGroups.equals(message.ordersPlacedGroups) && ordersPlacedFillsGroups.equals(message.ordersPlacedFillsGroups) && legsGroups.equals(message.legsGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, ordersPlacedGroups, ordersPlacedFillsGroups, legsGroups);
    }
}
