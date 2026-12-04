package omi.six.sixswissexchange.totalview.itch.v1_24_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.AggressorSideField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.FarPriceField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.FarQuantityRemainingField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.FarSideField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.NumberOfExecutionsField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.OrderbookField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.RestingCancelledQuantityField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.RestingHiddenQuantityField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.TimestampField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.TotalClobqdmQuantityField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.TotalEbboBookQuantityField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.fields.TotalMpobQuantityField;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.types.Field;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.types.Message;
import omi.six.sixswissexchange.totalview.itch.v1_24_0.types.PrintOptions;

/**
 * Represents the ExecutionSummaryMessage message from the TotalView protocol.
 *
 * <p>Sent prior to the individual order execution and trade messages for an incoming order that executes in the CLOB or QDM order book</p>
 */
public final class ExecutionSummaryMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'Y';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Execution Summary Message";

    /**
     * Nanoseconds since last Time Stamp Seconds Message
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Identifies whether the event applies to a single Orderbook within the Group; 0 if the event applies at Group level
     */
    private final OrderbookField orderbook = new OrderbookField();

    /**
     * Indicates if aggressor was a buyer or a seller
     */
    private final AggressorSideField aggressorSide = new AggressorSideField();

    /**
     * Sum of resting MPOB quantity executed in the matching cycle
     */
    private final TotalMpobQuantityField totalMpobQuantity = new TotalMpobQuantityField();

    /**
     * Sum of resting EBBO book quantity executed in the matching cycle
     */
    private final TotalEbboBookQuantityField totalEbboBookQuantity = new TotalEbboBookQuantityField();

    /**
     * Sum of resting CLOB/QDM quantity executed in the matching cycle including resting hidden quantity
     */
    private final TotalClobqdmQuantityField totalClobqdmQuantity = new TotalClobqdmQuantityField();

    /**
     * Sum of quantity executed in CLOB/QDM which was hidden
     */
    private final RestingHiddenQuantityField restingHiddenQuantity = new RestingHiddenQuantityField();

    /**
     * Sum of resting displayed CLOB/QDM quantity cancelled due to the matching cycle
     */
    private final RestingCancelledQuantityField restingCancelledQuantity = new RestingCancelledQuantityField();

    /**
     * Indicates the side of the CLOB/QDM orderbook for Far Price and Far Quantity Remaining
     */
    private final FarSideField farSide = new FarSideField();

    /**
     * Worst price executed in the matching cycle in CLOB/QDM
     */
    private final FarPriceField farPrice = new FarPriceField();

    /**
     * The CLOB/QDM quantity remaining at Far Price
     */
    private final FarQuantityRemainingField farQuantityRemaining = new FarQuantityRemainingField();

    /**
     * Total number of (partial) executions in CLOB/QDM, MPOB and EBBO book summarized in the message (1 or more)
     */
    private final NumberOfExecutionsField numberOfExecutions = new NumberOfExecutionsField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, orderbook, aggressorSide, totalMpobQuantity, totalEbboBookQuantity, totalClobqdmQuantity, restingHiddenQuantity, restingCancelledQuantity, farSide, farPrice, farQuantityRemaining, numberOfExecutions);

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
     * Identifies whether the event applies to a single Orderbook within the Group; 0 if the event applies at Group level
     *
     * @return the Orderbook field
     */
    public OrderbookField orderbook() {
        return orderbook;
    }

    /**
     * Indicates if aggressor was a buyer or a seller
     *
     * @return the AggressorSide field
     */
    public AggressorSideField aggressorSide() {
        return aggressorSide;
    }

    /**
     * Sum of resting MPOB quantity executed in the matching cycle
     *
     * @return the TotalMpobQuantity field
     */
    public TotalMpobQuantityField totalMpobQuantity() {
        return totalMpobQuantity;
    }

    /**
     * Sum of resting EBBO book quantity executed in the matching cycle
     *
     * @return the TotalEbboBookQuantity field
     */
    public TotalEbboBookQuantityField totalEbboBookQuantity() {
        return totalEbboBookQuantity;
    }

    /**
     * Sum of resting CLOB/QDM quantity executed in the matching cycle including resting hidden quantity
     *
     * @return the TotalClobqdmQuantity field
     */
    public TotalClobqdmQuantityField totalClobqdmQuantity() {
        return totalClobqdmQuantity;
    }

    /**
     * Sum of quantity executed in CLOB/QDM which was hidden
     *
     * @return the RestingHiddenQuantity field
     */
    public RestingHiddenQuantityField restingHiddenQuantity() {
        return restingHiddenQuantity;
    }

    /**
     * Sum of resting displayed CLOB/QDM quantity cancelled due to the matching cycle
     *
     * @return the RestingCancelledQuantity field
     */
    public RestingCancelledQuantityField restingCancelledQuantity() {
        return restingCancelledQuantity;
    }

    /**
     * Indicates the side of the CLOB/QDM orderbook for Far Price and Far Quantity Remaining
     *
     * @return the FarSide field
     */
    public FarSideField farSide() {
        return farSide;
    }

    /**
     * Worst price executed in the matching cycle in CLOB/QDM
     *
     * @return the FarPrice field
     */
    public FarPriceField farPrice() {
        return farPrice;
    }

    /**
     * The CLOB/QDM quantity remaining at Far Price
     *
     * @return the FarQuantityRemaining field
     */
    public FarQuantityRemainingField farQuantityRemaining() {
        return farQuantityRemaining;
    }

    /**
     * Total number of (partial) executions in CLOB/QDM, MPOB and EBBO book summarized in the message (1 or more)
     *
     * @return the NumberOfExecutions field
     */
    public NumberOfExecutionsField numberOfExecutions() {
        return numberOfExecutions;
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
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!orderbook.parse(data, cursor)) {
            return false;
        }
        cursor += OrderbookField.BYTE_LENGTH;
        if (!aggressorSide.parse(data, cursor)) {
            return false;
        }
        cursor += AggressorSideField.BYTE_LENGTH;
        if (!totalMpobQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalMpobQuantityField.BYTE_LENGTH;
        if (!totalEbboBookQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalEbboBookQuantityField.BYTE_LENGTH;
        if (!totalClobqdmQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TotalClobqdmQuantityField.BYTE_LENGTH;
        if (!restingHiddenQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += RestingHiddenQuantityField.BYTE_LENGTH;
        if (!restingCancelledQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += RestingCancelledQuantityField.BYTE_LENGTH;
        if (!farSide.parse(data, cursor)) {
            return false;
        }
        cursor += FarSideField.BYTE_LENGTH;
        if (!farPrice.parse(data, cursor)) {
            return false;
        }
        cursor += FarPriceField.BYTE_LENGTH;
        if (!farQuantityRemaining.parse(data, cursor)) {
            return false;
        }
        cursor += FarQuantityRemainingField.BYTE_LENGTH;
        return numberOfExecutions.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = orderbook.encode(data, cursor);
        cursor = aggressorSide.encode(data, cursor);
        cursor = totalMpobQuantity.encode(data, cursor);
        cursor = totalEbboBookQuantity.encode(data, cursor);
        cursor = totalClobqdmQuantity.encode(data, cursor);
        cursor = restingHiddenQuantity.encode(data, cursor);
        cursor = restingCancelledQuantity.encode(data, cursor);
        cursor = farSide.encode(data, cursor);
        cursor = farPrice.encode(data, cursor);
        cursor = farQuantityRemaining.encode(data, cursor);
        cursor = numberOfExecutions.encode(data, cursor);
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
            case "Orderbook" -> Optional.of(orderbook);
            case "AggressorSide" -> Optional.of(aggressorSide);
            case "TotalMpobQuantity" -> Optional.of(totalMpobQuantity);
            case "TotalEbboBookQuantity" -> Optional.of(totalEbboBookQuantity);
            case "TotalClobqdmQuantity" -> Optional.of(totalClobqdmQuantity);
            case "RestingHiddenQuantity" -> Optional.of(restingHiddenQuantity);
            case "RestingCancelledQuantity" -> Optional.of(restingCancelledQuantity);
            case "FarSide" -> Optional.of(farSide);
            case "FarPrice" -> Optional.of(farPrice);
            case "FarQuantityRemaining" -> Optional.of(farQuantityRemaining);
            case "NumberOfExecutions" -> Optional.of(numberOfExecutions);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExecutionSummaryMessage message)) {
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
        if (!(other instanceof ExecutionSummaryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
