package omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.ClientIdField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.ComplexInstrumentIdLongField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.CustomerIndicatorField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.OrderIdField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.ParticipantIdField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.QuantityLongField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.SideIndicatorField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.SignedPriceLongField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.TimeOffsetField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Field;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Message;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.PrintOptions;

/**
 * Represents the AddOrderExpandedMessage message from the ComplexOptionsFutures protocol.
 *
 * <p>An Add Order message represents a newly accepted visible order on the Cboe complex book. It includes a day-specific Order Id assigned by Cboe to the complex order.</p>
 */
public final class AddOrderExpandedMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Add Order Expanded Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 33, 1, 43, 5 };

    /**
     * Nanosecond offset from last unit timestamp.
     */
    private final TimeOffsetField timeOffset = new TimeOffsetField();

    /**
     * Day-specific identifier assigned to this order
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * B = Buy Order S = Sell Order
     */
    private final SideIndicatorField sideIndicator = new SideIndicatorField();

    /**
     * Instrument quantity added to the complex book (may be less than the number entered).
     */
    private final QuantityLongField quantityLong = new QuantityLongField();

    /**
     * Complex Instrument Id right padded with spaces.
     */
    private final ComplexInstrumentIdLongField complexInstrumentIdLong = new ComplexInstrumentIdLongField();

    /**
     * The limit order price. This is the price of the option legs only and does not include the futures leg price.
     */
    private final SignedPriceLongField signedPriceLong = new SignedPriceLongField();

    /**
     * Optionally specified.If specified the Executing Broker of firm attributed to this quote. Space filled otherwise.
     */
    private final ParticipantIdField participantId = new ParticipantIdField();

    /**
     * N = Non-Customer C = Customer
     */
    private final CustomerIndicatorField customerIndicator = new CustomerIndicatorField();

    /**
     * Optional user specified value attributed to this quote. Space filled otherwise.
     */
    private final ClientIdField clientId = new ClientIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timeOffset, orderId, sideIndicator, quantityLong, complexInstrumentIdLong, signedPriceLong, participantId, customerIndicator, clientId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanosecond offset from last unit timestamp.
     *
     * @return the TimeOffset field
     */
    public TimeOffsetField timeOffset() {
        return timeOffset;
    }

    /**
     * Day-specific identifier assigned to this order
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * B = Buy Order S = Sell Order
     *
     * @return the SideIndicator field
     */
    public SideIndicatorField sideIndicator() {
        return sideIndicator;
    }

    /**
     * Instrument quantity added to the complex book (may be less than the number entered).
     *
     * @return the QuantityLong field
     */
    public QuantityLongField quantityLong() {
        return quantityLong;
    }

    /**
     * Complex Instrument Id right padded with spaces.
     *
     * @return the ComplexInstrumentIdLong field
     */
    public ComplexInstrumentIdLongField complexInstrumentIdLong() {
        return complexInstrumentIdLong;
    }

    /**
     * The limit order price. This is the price of the option legs only and does not include the futures leg price.
     *
     * @return the SignedPriceLong field
     */
    public SignedPriceLongField signedPriceLong() {
        return signedPriceLong;
    }

    /**
     * Optionally specified.If specified the Executing Broker of firm attributed to this quote. Space filled otherwise.
     *
     * @return the ParticipantId field
     */
    public ParticipantIdField participantId() {
        return participantId;
    }

    /**
     * N = Non-Customer C = Customer
     *
     * @return the CustomerIndicator field
     */
    public CustomerIndicatorField customerIndicator() {
        return customerIndicator;
    }

    /**
     * Optional user specified value attributed to this quote. Space filled otherwise.
     *
     * @return the ClientId field
     */
    public ClientIdField clientId() {
        return clientId;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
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
        if (!timeOffset.parse(data, cursor)) {
            return false;
        }
        cursor += TimeOffsetField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!sideIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += SideIndicatorField.BYTE_LENGTH;
        if (!quantityLong.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityLongField.BYTE_LENGTH;
        if (!complexInstrumentIdLong.parse(data, cursor)) {
            return false;
        }
        cursor += ComplexInstrumentIdLongField.BYTE_LENGTH;
        if (!signedPriceLong.parse(data, cursor)) {
            return false;
        }
        cursor += SignedPriceLongField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!participantId.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantIdField.BYTE_LENGTH;
        if (!customerIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += CustomerIndicatorField.BYTE_LENGTH;
        if (!clientId.parse(data, cursor)) {
            return false;
        }
        cursor += ClientIdField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timeOffset.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = sideIndicator.encode(data, cursor);
        cursor = quantityLong.encode(data, cursor);
        cursor = complexInstrumentIdLong.encode(data, cursor);
        cursor = signedPriceLong.encode(data, cursor);
        if (buffer != null && buffer.length >= 34) {
            System.arraycopy(buffer, 33, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = participantId.encode(data, cursor);
        cursor = customerIndicator.encode(data, cursor);
        cursor = clientId.encode(data, cursor);
        if (buffer != null && buffer.length >= 48) {
            System.arraycopy(buffer, 43, data, cursor, 5); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 5, (byte) 0); // padding
        }
        cursor += 5;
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
            case "TimeOffset" -> Optional.of(timeOffset);
            case "OrderId" -> Optional.of(orderId);
            case "SideIndicator" -> Optional.of(sideIndicator);
            case "QuantityLong" -> Optional.of(quantityLong);
            case "ComplexInstrumentIdLong" -> Optional.of(complexInstrumentIdLong);
            case "SignedPriceLong" -> Optional.of(signedPriceLong);
            case "ParticipantId" -> Optional.of(participantId);
            case "CustomerIndicator" -> Optional.of(customerIndicator);
            case "ClientId" -> Optional.of(clientId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof AddOrderExpandedMessage message)) {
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
        if (!(other instanceof AddOrderExpandedMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
