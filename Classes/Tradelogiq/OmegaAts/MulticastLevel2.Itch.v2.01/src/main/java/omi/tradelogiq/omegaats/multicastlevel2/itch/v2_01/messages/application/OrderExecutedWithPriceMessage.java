package omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.fields.ContraBrokerIdField;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.fields.ExecutedSharesField;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.fields.ExecutionPriceField;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.fields.InstrumentIdField;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.fields.MarkerField;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.fields.MatchNumberField;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.fields.OrderReferenceNumberField;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.fields.TimestampField;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Field;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Message;
import omi.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.PrintOptions;

/**
 * Represents the OrderExecutedWithPriceMessage message from the MulticastLevel2 protocol.
 *
 * <p>This message is sent whenever an order on the book is executed at a display price different from the original.</p>
 */
public final class OrderExecutedWithPriceMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'C';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Executed With Price Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 29, 2 };

    /**
     * Used to denote specialty markers
     */
    private final MarkerField marker = new MarkerField();

    /**
     * Internal instrument identifier for Omega ATS and Lynx ATS
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Nanoseconds since midnight.
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Unique reference number assigned to the new order.
     */
    private final OrderReferenceNumberField orderReferenceNumber = new OrderReferenceNumberField();

    /**
     * The number of shares executed
     */
    private final ExecutedSharesField executedShares = new ExecutedSharesField();

    /**
     * The display price of this execution if different from the original.
     */
    private final ExecutionPriceField executionPrice = new ExecutionPriceField();

    /**
     * Day unique Match Number for this execution.
     */
    private final MatchNumberField matchNumber = new MatchNumberField();

    /**
     * Broker number for contra side or '1' for anonymous
     */
    private final ContraBrokerIdField contraBrokerId = new ContraBrokerIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(marker, instrumentId, timestampField, orderReferenceNumber, executedShares, executionPrice, matchNumber, contraBrokerId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Used to denote specialty markers
     *
     * @return the Marker field
     */
    public MarkerField marker() {
        return marker;
    }

    /**
     * Internal instrument identifier for Omega ATS and Lynx ATS
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Unique reference number assigned to the new order.
     *
     * @return the OrderReferenceNumber field
     */
    public OrderReferenceNumberField orderReferenceNumber() {
        return orderReferenceNumber;
    }

    /**
     * The number of shares executed
     *
     * @return the ExecutedShares field
     */
    public ExecutedSharesField executedShares() {
        return executedShares;
    }

    /**
     * The display price of this execution if different from the original.
     *
     * @return the ExecutionPrice field
     */
    public ExecutionPriceField executionPrice() {
        return executionPrice;
    }

    /**
     * Day unique Match Number for this execution.
     *
     * @return the MatchNumber field
     */
    public MatchNumberField matchNumber() {
        return matchNumber;
    }

    /**
     * Broker number for contra side or '1' for anonymous
     *
     * @return the ContraBrokerId field
     */
    public ContraBrokerIdField contraBrokerId() {
        return contraBrokerId;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        return PADDING.clone();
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!marker.parse(data, cursor)) {
            return false;
        }
        cursor += MarkerField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!orderReferenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += OrderReferenceNumberField.BYTE_LENGTH;
        if (!executedShares.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutedSharesField.BYTE_LENGTH;
        if (!executionPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionPriceField.BYTE_LENGTH;
        if (!matchNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MatchNumberField.BYTE_LENGTH;
        if (!contraBrokerId.parse(data, cursor)) {
            return false;
        }
        cursor += ContraBrokerIdField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = marker.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = orderReferenceNumber.encode(data, cursor);
        cursor = executedShares.encode(data, cursor);
        cursor = executionPrice.encode(data, cursor);
        cursor = matchNumber.encode(data, cursor);
        cursor = contraBrokerId.encode(data, cursor);
        if (buffer != null && buffer.length >= 31) {
            System.arraycopy(buffer, 29, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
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
            case "Marker" -> Optional.of(marker);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "Timestamp" -> Optional.of(timestampField);
            case "OrderReferenceNumber" -> Optional.of(orderReferenceNumber);
            case "ExecutedShares" -> Optional.of(executedShares);
            case "ExecutionPrice" -> Optional.of(executionPrice);
            case "MatchNumber" -> Optional.of(matchNumber);
            case "ContraBrokerId" -> Optional.of(contraBrokerId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderExecutedWithPriceMessage message)) {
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
        if (!(other instanceof OrderExecutedWithPriceMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
