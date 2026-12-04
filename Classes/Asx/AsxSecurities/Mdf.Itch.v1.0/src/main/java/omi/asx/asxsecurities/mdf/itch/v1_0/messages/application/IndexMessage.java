package omi.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ChangePreviousField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ChangeYesterdayField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.LastPriceField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.OrderBookIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.PointOfMovementField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TimestampField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TimestampNanosecondsField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TrendIndicatorField;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Field;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.PrintOptions;

/**
 * Represents the IndexMessage message from the Mdf protocol.
 *
 * <p>Used for sending index price information.</p>
 */
public final class IndexMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'J';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Index Message";

    /**
     * Nanoseconds portion of the timestamp.
     */
    private final TimestampNanosecondsField timestampNanoseconds = new TimestampNanosecondsField();

    /**
     * Denotes the primary identifier of an order book.
     */
    private final OrderBookIdField orderBookId = new OrderBookIdField();

    /**
     * Last Traded price
     */
    private final LastPriceField lastPrice = new LastPriceField();

    /**
     * The time (in UTC) when the Price was updated (if available).
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Change since previous
     */
    private final ChangePreviousField changePrevious = new ChangePreviousField();

    /**
     * Change since yesterday
     */
    private final ChangeYesterdayField changeYesterday = new ChangeYesterdayField();

    /**
     * Trend indicator
     */
    private final TrendIndicatorField trendIndicator = new TrendIndicatorField();

    /**
     * Number of points of movement.
     */
    private final PointOfMovementField pointOfMovement = new PointOfMovementField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampNanoseconds, orderBookId, lastPrice, timestampField, changePrevious, changeYesterday, trendIndicator, pointOfMovement);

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
     * Last Traded price
     *
     * @return the LastPrice field
     */
    public LastPriceField lastPrice() {
        return lastPrice;
    }

    /**
     * The time (in UTC) when the Price was updated (if available).
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Change since previous
     *
     * @return the ChangePrevious field
     */
    public ChangePreviousField changePrevious() {
        return changePrevious;
    }

    /**
     * Change since yesterday
     *
     * @return the ChangeYesterday field
     */
    public ChangeYesterdayField changeYesterday() {
        return changeYesterday;
    }

    /**
     * Trend indicator
     *
     * @return the TrendIndicator field
     */
    public TrendIndicatorField trendIndicator() {
        return trendIndicator;
    }

    /**
     * Number of points of movement.
     *
     * @return the PointOfMovement field
     */
    public PointOfMovementField pointOfMovement() {
        return pointOfMovement;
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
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
        if (!lastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastPriceField.BYTE_LENGTH;
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!changePrevious.parse(data, cursor)) {
            return false;
        }
        cursor += ChangePreviousField.BYTE_LENGTH;
        if (!changeYesterday.parse(data, cursor)) {
            return false;
        }
        cursor += ChangeYesterdayField.BYTE_LENGTH;
        if (!trendIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += TrendIndicatorField.BYTE_LENGTH;
        return pointOfMovement.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampNanoseconds.encode(data, cursor);
        cursor = orderBookId.encode(data, cursor);
        cursor = lastPrice.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = changePrevious.encode(data, cursor);
        cursor = changeYesterday.encode(data, cursor);
        cursor = trendIndicator.encode(data, cursor);
        cursor = pointOfMovement.encode(data, cursor);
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
            case "TimestampNanoseconds" -> Optional.of(timestampNanoseconds);
            case "OrderBookId" -> Optional.of(orderBookId);
            case "LastPrice" -> Optional.of(lastPrice);
            case "Timestamp" -> Optional.of(timestampField);
            case "ChangePrevious" -> Optional.of(changePrevious);
            case "ChangeYesterday" -> Optional.of(changeYesterday);
            case "TrendIndicator" -> Optional.of(trendIndicator);
            case "PointOfMovement" -> Optional.of(pointOfMovement);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof IndexMessage message)) {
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
        if (!(other instanceof IndexMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
