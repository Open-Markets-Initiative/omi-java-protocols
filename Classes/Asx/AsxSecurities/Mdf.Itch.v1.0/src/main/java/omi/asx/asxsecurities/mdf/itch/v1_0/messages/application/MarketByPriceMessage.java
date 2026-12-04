package omi.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.MaximumLevelField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.NumberOfLevelItemsField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.OrderBookIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TimestampNanosecondsField;
import omi.asx.asxsecurities.mdf.itch.v1_0.groups.ArrayOfLevelItemsEntry;
import omi.asx.asxsecurities.mdf.itch.v1_0.groups.ArrayOfLevelItemsList;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Field;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.PrintOptions;

/**
 * Represents the MarketByPriceMessage message from the Mdf protocol.
 *
 * <p>Publishes order book Prices per Price level.</p>
 */
public final class MarketByPriceMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'b';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 10;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Market By Price Message";

    /**
     * Nanoseconds portion of the timestamp.
     */
    private final TimestampNanosecondsField timestampNanoseconds = new TimestampNanosecondsField();

    /**
     * Denotes the primary identifier of an order book.
     */
    private final OrderBookIdField orderBookId = new OrderBookIdField();

    /**
     * The maximum price level. Price levels above Maximum Level shall be deleted by a consumer.
     */
    private final MaximumLevelField maximumLevel = new MaximumLevelField();

    /**
     * The number of times the item fields below are repeated.
     */
    private final NumberOfLevelItemsField numberOfLevelItems = new NumberOfLevelItemsField();

    /**
     * Array of Level items
     */
    private final ArrayOfLevelItemsList arrayOfLevelItems = new ArrayOfLevelItemsList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampNanoseconds, orderBookId, maximumLevel, numberOfLevelItems);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds portion of the timestamp.
     *
     * @return the TimestampNanoseconds field
     */
    public TimestampNanosecondsField timestampNanoseconds() {
        return timestampNanoseconds;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the OrderBookId field
     */
    public OrderBookIdField orderBookId() {
        return orderBookId;
    }

    /**
     * The maximum price level. Price levels above Maximum Level shall be deleted by a consumer.
     *
     * @return the MaximumLevel field
     */
    public MaximumLevelField maximumLevel() {
        return maximumLevel;
    }

    /**
     * The number of times the item fields below are repeated.
     *
     * @return the NumberOfLevelItems field
     */
    public NumberOfLevelItemsField numberOfLevelItems() {
        return numberOfLevelItems;
    }

    /**
     * Array of Level items
     *
     * <p>Encode writes this list's size to the NumberOfLevelItems field.</p>
     *
     * @return the ArrayOfLevelItems entries
     */
    public ArrayOfLevelItemsList arrayOfLevelItems() {
        return arrayOfLevelItems;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + arrayOfLevelItems.byteLength();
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
        if (!timestampNanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampNanosecondsField.BYTE_LENGTH;
        if (!orderBookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderBookIdField.BYTE_LENGTH;
        if (!maximumLevel.parse(data, cursor)) {
            return false;
        }
        cursor += MaximumLevelField.BYTE_LENGTH;
        if (!numberOfLevelItems.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfLevelItemsField.BYTE_LENGTH;
        if (!arrayOfLevelItems.parse(data, cursor, end, numberOfLevelItems.value())) {
            return false;
        }
        cursor += arrayOfLevelItems.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (arrayOfLevelItems.size() > 255) {
            throw new IllegalStateException("arrayOfLevelItems holds " + arrayOfLevelItems.size() + " entries, more than its count field can state");
        }
        numberOfLevelItems.value((short) arrayOfLevelItems.size());
        int cursor = offset;
        cursor = timestampNanoseconds.encode(data, cursor);
        cursor = orderBookId.encode(data, cursor);
        cursor = maximumLevel.encode(data, cursor);
        cursor = numberOfLevelItems.encode(data, cursor);
        cursor = arrayOfLevelItems.encode(data, cursor);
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
        arrayOfLevelItems.clear();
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
            if (field != numberOfLevelItems && !field.isRecognized()) {
                return false;
            }
        }
        return arrayOfLevelItems.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfLevelItems && !field.isValid()) {
                return false;
            }
        }
        if (!arrayOfLevelItems.isValid()) {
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
        if (!timestampNanoseconds.isDecoded()) {
            return Optional.of(timestampNanoseconds);
        }
        if (!orderBookId.isDecoded()) {
            return Optional.of(orderBookId);
        }
        if (!maximumLevel.isDecoded()) {
            return Optional.of(maximumLevel);
        }
        if (!numberOfLevelItems.isDecoded()) {
            return Optional.of(numberOfLevelItems);
        }
        if (!arrayOfLevelItems.isDecoded()) {
            return Optional.of(arrayOfLevelItems.failedEntry().flatMap(ArrayOfLevelItemsEntry::failedAt).orElse(numberOfLevelItems));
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
            case "TimestampNanoseconds" -> Optional.of(timestampNanoseconds);
            case "OrderBookId" -> Optional.of(orderBookId);
            case "MaximumLevel" -> Optional.of(maximumLevel);
            case "NumberOfLevelItems" -> Optional.of(numberOfLevelItems);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MarketByPriceMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(arrayOfLevelItems.diffFields(message.arrayOfLevelItems));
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
            arrayOfLevelItems.toFormattedString(builder, options);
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
        arrayOfLevelItems.toFormattedString(builder, nested);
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
        if (!(other instanceof MarketByPriceMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && arrayOfLevelItems.equals(message.arrayOfLevelItems);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, arrayOfLevelItems);
    }
}
