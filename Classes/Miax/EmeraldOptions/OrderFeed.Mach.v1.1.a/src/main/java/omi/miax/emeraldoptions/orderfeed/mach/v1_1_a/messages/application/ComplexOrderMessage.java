package omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.fields.ActionField;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.fields.AttributedIdField;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.fields.NanosecondsField;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.fields.OrderIdField;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.fields.OrderOriginalVolumeField;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.fields.OrderPriceLongField;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.fields.OrderSideField;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.fields.OrderTypeField;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.fields.OriginField;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.fields.RemainingVolumeOpenField;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.fields.StrategyIdField;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.fields.TimeInForceTifField;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.types.Field;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.types.Message;
import omi.miax.emeraldoptions.orderfeed.mach.v1_1_a.types.PrintOptions;

/**
 * Represents the ComplexOrderMessage message from the OrderFeed protocol.
 *
 * <p>This is the message format that will be used to disseminate Emerald Options Complex Orders.</p>
 */
public final class ComplexOrderMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'R';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 69;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Complex Order Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 41, 28 };

    /**
     * Time at which this product is added/updated on Emerald system today.
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * Order Status.
     */
    private final ActionField action = new ActionField();

    /**
     * Emerald Strategy ID is assigned per trading day and is valid only for that day.
     */
    private final StrategyIdField strategyId = new StrategyIdField();

    /**
     * Emerald assigned Order ID
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Side of order.
     */
    private final OrderSideField orderSide = new OrderSideField();

    /**
     * Order price type.
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * Effective limit price of the order (see notes). Not applicable for Market Orders.
     */
    private final OrderPriceLongField orderPriceLong = new OrderPriceLongField();

    /**
     * Number of contracts specified on the order.
     */
    private final OrderOriginalVolumeField orderOriginalVolume = new OrderOriginalVolumeField();

    /**
     * Number of contracts that are still open for trading at Emerald.
     */
    private final RemainingVolumeOpenField remainingVolumeOpen = new RemainingVolumeOpenField();

    /**
     * Specifies how long the order remains in effect.
     */
    private final TimeInForceTifField timeInForceTif = new TimeInForceTifField();

    /**
     * Specifies the order origin type.
     */
    private final OriginField origin = new OriginField();

    /**
     * Emerald assigned Attributable ID (Executing Broker MPID) of an Order. Otherwise, it is space filled.
     */
    private final AttributedIdField attributedId = new AttributedIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, action, strategyId, orderId, orderSide, orderType, orderPriceLong, orderOriginalVolume, remainingVolumeOpen, timeInForceTif, origin, attributedId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time at which this product is added/updated on Emerald system today.
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * Order Status.
     *
     * @return the Action field
     */
    public ActionField action() {
        return action;
    }

    /**
     * Emerald Strategy ID is assigned per trading day and is valid only for that day.
     *
     * @return the StrategyId field
     */
    public StrategyIdField strategyId() {
        return strategyId;
    }

    /**
     * Emerald assigned Order ID
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Side of order.
     *
     * @return the OrderSide field
     */
    public OrderSideField orderSide() {
        return orderSide;
    }

    /**
     * Order price type.
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * Effective limit price of the order (see notes). Not applicable for Market Orders.
     *
     * @return the OrderPriceLong field
     */
    public OrderPriceLongField orderPriceLong() {
        return orderPriceLong;
    }

    /**
     * Number of contracts specified on the order.
     *
     * @return the OrderOriginalVolume field
     */
    public OrderOriginalVolumeField orderOriginalVolume() {
        return orderOriginalVolume;
    }

    /**
     * Number of contracts that are still open for trading at Emerald.
     *
     * @return the RemainingVolumeOpen field
     */
    public RemainingVolumeOpenField remainingVolumeOpen() {
        return remainingVolumeOpen;
    }

    /**
     * Specifies how long the order remains in effect.
     *
     * @return the TimeInForceTif field
     */
    public TimeInForceTifField timeInForceTif() {
        return timeInForceTif;
    }

    /**
     * Specifies the order origin type.
     *
     * @return the Origin field
     */
    public OriginField origin() {
        return origin;
    }

    /**
     * Emerald assigned Attributable ID (Executing Broker MPID) of an Order. Otherwise, it is space filled.
     *
     * @return the AttributedId field
     */
    public AttributedIdField attributedId() {
        return attributedId;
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
        if (!nanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondsField.BYTE_LENGTH;
        if (!action.parse(data, cursor)) {
            return false;
        }
        cursor += ActionField.BYTE_LENGTH;
        if (!strategyId.parse(data, cursor)) {
            return false;
        }
        cursor += StrategyIdField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!orderSide.parse(data, cursor)) {
            return false;
        }
        cursor += OrderSideField.BYTE_LENGTH;
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        if (!orderPriceLong.parse(data, cursor)) {
            return false;
        }
        cursor += OrderPriceLongField.BYTE_LENGTH;
        if (!orderOriginalVolume.parse(data, cursor)) {
            return false;
        }
        cursor += OrderOriginalVolumeField.BYTE_LENGTH;
        if (!remainingVolumeOpen.parse(data, cursor)) {
            return false;
        }
        cursor += RemainingVolumeOpenField.BYTE_LENGTH;
        if (!timeInForceTif.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceTifField.BYTE_LENGTH;
        if (!origin.parse(data, cursor)) {
            return false;
        }
        cursor += OriginField.BYTE_LENGTH;
        if (!attributedId.parse(data, cursor)) {
            return false;
        }
        cursor += AttributedIdField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = action.encode(data, cursor);
        cursor = strategyId.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = orderSide.encode(data, cursor);
        cursor = orderType.encode(data, cursor);
        cursor = orderPriceLong.encode(data, cursor);
        cursor = orderOriginalVolume.encode(data, cursor);
        cursor = remainingVolumeOpen.encode(data, cursor);
        cursor = timeInForceTif.encode(data, cursor);
        cursor = origin.encode(data, cursor);
        cursor = attributedId.encode(data, cursor);
        if (buffer != null && buffer.length >= 69) {
            System.arraycopy(buffer, 41, data, cursor, 28); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 28, (byte) 0); // padding
        }
        cursor += 28;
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
            case "Nanoseconds" -> Optional.of(nanoseconds);
            case "Action" -> Optional.of(action);
            case "StrategyId" -> Optional.of(strategyId);
            case "OrderId" -> Optional.of(orderId);
            case "OrderSide" -> Optional.of(orderSide);
            case "OrderType" -> Optional.of(orderType);
            case "OrderPriceLong" -> Optional.of(orderPriceLong);
            case "OrderOriginalVolume" -> Optional.of(orderOriginalVolume);
            case "RemainingVolumeOpen" -> Optional.of(remainingVolumeOpen);
            case "TimeInForceTif" -> Optional.of(timeInForceTif);
            case "Origin" -> Optional.of(origin);
            case "AttributedId" -> Optional.of(attributedId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ComplexOrderMessage message)) {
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
        if (!(other instanceof ComplexOrderMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
