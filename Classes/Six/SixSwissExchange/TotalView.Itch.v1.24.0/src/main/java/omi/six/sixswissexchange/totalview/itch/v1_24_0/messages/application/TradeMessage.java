package omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.BookTypeField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.ExecutedQuantityField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.ExecutionPriceField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.ExecutionTimeField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.MatchNumberField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.OrderbookField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.TimestampField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.TradingSessionIdField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.types.Field;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.types.Message;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.types.PrintOptions;

/**
 * Represents the TradeMessage message from the TotalView protocol.
 *
 * <p>Informs about a trade without pre-trade transparency</p>
 */
public final class TradeMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'P';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Message";

    /**
     * Nanoseconds since last Time Stamp Seconds Message
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * In case of delayed trade publication the nanoseconds since epoch (UTC); 0 in case of immediate trade publication
     */
    private final ExecutionTimeField executionTime = new ExecutionTimeField();

    /**
     * Identifies whether the event applies to a single Orderbook within the Group; 0 if the event applies at Group level
     */
    private final OrderbookField orderbook = new OrderbookField();

    /**
     * The number of units executed
     */
    private final ExecutedQuantityField executedQuantity = new ExecutedQuantityField();

    /**
     * The price at which the execution occurred
     */
    private final ExecutionPriceField executionPrice = new ExecutionPriceField();

    /**
     * The day unique match identifier
     */
    private final MatchNumberField matchNumber = new MatchNumberField();

    /**
     * Book Type
     */
    private final BookTypeField bookType = new BookTypeField();

    /**
     * Trading Session Id
     */
    private final TradingSessionIdField tradingSessionId = new TradingSessionIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, executionTime, orderbook, executedQuantity, executionPrice, matchNumber, bookType, tradingSessionId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds since last Time Stamp Seconds Message
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * In case of delayed trade publication the nanoseconds since epoch (UTC); 0 in case of immediate trade publication
     *
     * @return the ExecutionTime field
     */
    public ExecutionTimeField executionTime() {
        return executionTime;
    }

    /**
     * Identifies whether the event applies to a single Orderbook within the Group; 0 if the event applies at Group level
     *
     * @return the Orderbook field
     */
    public OrderbookField orderbook() {
        return orderbook;
    }

    /**
     * The number of units executed
     *
     * @return the ExecutedQuantity field
     */
    public ExecutedQuantityField executedQuantity() {
        return executedQuantity;
    }

    /**
     * The price at which the execution occurred
     *
     * @return the ExecutionPrice field
     */
    public ExecutionPriceField executionPrice() {
        return executionPrice;
    }

    /**
     * The day unique match identifier
     *
     * @return the MatchNumber field
     */
    public MatchNumberField matchNumber() {
        return matchNumber;
    }

    /**
     * Book Type
     *
     * @return the BookType field
     */
    public BookTypeField bookType() {
        return bookType;
    }

    /**
     * Trading Session Id
     *
     * @return the TradingSessionId field
     */
    public TradingSessionIdField tradingSessionId() {
        return tradingSessionId;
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
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(executionTime.value());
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
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!executionTime.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionTimeField.BYTE_LENGTH;
        if (!orderbook.parse(data, cursor)) {
            return false;
        }
        cursor += OrderbookField.BYTE_LENGTH;
        if (!executedQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutedQuantityField.BYTE_LENGTH;
        if (!executionPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ExecutionPriceField.BYTE_LENGTH;
        if (!matchNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MatchNumberField.BYTE_LENGTH;
        if (!bookType.parse(data, cursor)) {
            return false;
        }
        cursor += BookTypeField.BYTE_LENGTH;
        return tradingSessionId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = executionTime.encode(data, cursor);
        cursor = orderbook.encode(data, cursor);
        cursor = executedQuantity.encode(data, cursor);
        cursor = executionPrice.encode(data, cursor);
        cursor = matchNumber.encode(data, cursor);
        cursor = bookType.encode(data, cursor);
        cursor = tradingSessionId.encode(data, cursor);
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
            case "Timestamp" -> Optional.of(timestampField);
            case "ExecutionTime" -> Optional.of(executionTime);
            case "Orderbook" -> Optional.of(orderbook);
            case "ExecutedQuantity" -> Optional.of(executedQuantity);
            case "ExecutionPrice" -> Optional.of(executionPrice);
            case "MatchNumber" -> Optional.of(matchNumber);
            case "BookType" -> Optional.of(bookType);
            case "TradingSessionId" -> Optional.of(tradingSessionId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeMessage message)) {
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
        if (!(other instanceof TradeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
