package omi.eex.eexderivatives.eobi.fbe.v13_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.eex.eexderivatives.eobi.fbe.v13_0.fields.PrevDisplayQtyField;
import omi.eex.eexderivatives.eobi.fbe.v13_0.fields.PrevPriceField;
import omi.eex.eexderivatives.eobi.fbe.v13_0.fields.PrevPriceHhiIndicatorField;
import omi.eex.eexderivatives.eobi.fbe.v13_0.fields.RequestTimeField;
import omi.eex.eexderivatives.eobi.fbe.v13_0.fields.SecurityIdField;
import omi.eex.eexderivatives.eobi.fbe.v13_0.fields.TrdRegTsPrevTimePriorityField;
import omi.eex.eexderivatives.eobi.fbe.v13_0.structs.OrderDetailsComp;
import omi.eex.eexderivatives.eobi.fbe.v13_0.types.Field;
import omi.eex.eexderivatives.eobi.fbe.v13_0.types.Message;
import omi.eex.eexderivatives.eobi.fbe.v13_0.types.PrintOptions;

/**
 * Represents the OrderModify message from the Eobi protocol.
 */
public final class OrderModify implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 80;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Modify";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 59, 5, 73, 7 };

    /**
     * Request Time
     */
    private final RequestTimeField requestTime = new RequestTimeField();

    /**
     * Trd Reg Ts Prev Time Priority
     */
    private final TrdRegTsPrevTimePriorityField trdRegTsPrevTimePriority = new TrdRegTsPrevTimePriorityField();

    /**
     * Prev Price
     */
    private final PrevPriceField prevPrice = new PrevPriceField();

    /**
     * Prev Display Qty
     */
    private final PrevDisplayQtyField prevDisplayQty = new PrevDisplayQtyField();

    /**
     * Unique instrument identifier
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * Prev Price Hhi Indicator
     */
    private final PrevPriceHhiIndicatorField prevPriceHhiIndicator = new PrevPriceHhiIndicatorField();

    /**
     * Order Details Comp
     */
    private final OrderDetailsComp orderDetailsComp = new OrderDetailsComp();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(requestTime), List.<Field>of(trdRegTsPrevTimePriority), List.<Field>of(prevPrice), List.<Field>of(prevDisplayQty), List.<Field>of(securityId), orderDetailsComp.fields(), List.<Field>of(prevPriceHhiIndicator)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Request Time
     *
     * @return the RequestTime field
     */
    public RequestTimeField requestTime() {
        return requestTime;
    }

    /**
     * Trd Reg Ts Prev Time Priority
     *
     * @return the TrdRegTsPrevTimePriority field
     */
    public TrdRegTsPrevTimePriorityField trdRegTsPrevTimePriority() {
        return trdRegTsPrevTimePriority;
    }

    /**
     * Prev Price
     *
     * @return the PrevPrice field
     */
    public PrevPriceField prevPrice() {
        return prevPrice;
    }

    /**
     * Prev Display Qty
     *
     * @return the PrevDisplayQty field
     */
    public PrevDisplayQtyField prevDisplayQty() {
        return prevDisplayQty;
    }

    /**
     * Unique instrument identifier
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * Prev Price Hhi Indicator
     *
     * @return the PrevPriceHhiIndicator field
     */
    public PrevPriceHhiIndicatorField prevPriceHhiIndicator() {
        return prevPriceHhiIndicator;
    }

    /**
     * Order Details Comp
     *
     * @return the OrderDetailsComp record
     */
    public OrderDetailsComp orderDetailsComp() {
        return orderDetailsComp;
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
        return Optional.ofNullable(requestTime.value());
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
        if (!requestTime.parse(data, cursor)) {
            return false;
        }
        cursor += RequestTimeField.BYTE_LENGTH;
        if (!trdRegTsPrevTimePriority.parse(data, cursor)) {
            return false;
        }
        cursor += TrdRegTsPrevTimePriorityField.BYTE_LENGTH;
        if (!prevPrice.parse(data, cursor)) {
            return false;
        }
        cursor += PrevPriceField.BYTE_LENGTH;
        if (!prevDisplayQty.parse(data, cursor)) {
            return false;
        }
        cursor += PrevDisplayQtyField.BYTE_LENGTH;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!orderDetailsComp.parseFrom(data, cursor, end - 8)) {
            return false;
        }
        cursor += orderDetailsComp.byteLength();
        if (!prevPriceHhiIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += PrevPriceHhiIndicatorField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = requestTime.encode(data, cursor);
        cursor = trdRegTsPrevTimePriority.encode(data, cursor);
        cursor = prevPrice.encode(data, cursor);
        cursor = prevDisplayQty.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = orderDetailsComp.encode(data, cursor);
        cursor = prevPriceHhiIndicator.encode(data, cursor);
        if (buffer != null && buffer.length >= 80) {
            System.arraycopy(buffer, 73, data, cursor, 7); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 7, (byte) 0); // padding
        }
        cursor += 7;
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
        orderDetailsComp.clear();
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
            case "RequestTime" -> Optional.of(requestTime);
            case "TrdRegTsPrevTimePriority" -> Optional.of(trdRegTsPrevTimePriority);
            case "PrevPrice" -> Optional.of(prevPrice);
            case "PrevDisplayQty" -> Optional.of(prevDisplayQty);
            case "SecurityId" -> Optional.of(securityId);
            case "PrevPriceHhiIndicator" -> Optional.of(prevPriceHhiIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderModify message)) {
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
        if (!(other instanceof OrderModify message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
