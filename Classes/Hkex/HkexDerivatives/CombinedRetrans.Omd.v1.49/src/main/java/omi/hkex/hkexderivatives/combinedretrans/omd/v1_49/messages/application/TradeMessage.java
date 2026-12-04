package omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.fields.ComboGroupIdField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.fields.DealInfoField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.fields.DealTypeField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.fields.OrderIdField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.fields.OrderbookIdField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.fields.PriceField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.fields.QuantityField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.fields.TradeConditionField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.fields.TradeIdField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.fields.TradeSideField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.fields.TradeTimeField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.types.Field;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.types.Message;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_49.types.PrintOptions;

/**
 * Represents the TradeMessage message from the CombinedRetrans protocol.
 *
 * <p>The trade message is generated each time a trade has been performed</p>
 */
public final class TradeMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 34, 2 };

    /**
     * Uniquely identifies a series
     */
    private final OrderbookIdField orderbookId = new OrderbookIdField();

    /**
     * Unique identifier per series
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Price
     */
    private final PriceField price = new PriceField();

    /**
     * Unique trade identification
     */
    private final TradeIdField tradeId = new TradeIdField();

    /**
     * Used to group combo and
     */
    private final ComboGroupIdField comboGroupId = new ComboGroupIdField();

    /**
     * Side of Orderbook ID
     */
    private final TradeSideField tradeSide = new TradeSideField();

    /**
     * Deal type bitmap
     */
    private final DealTypeField dealType = new DealTypeField();

    /**
     * Trade condition bitmap
     */
    private final TradeConditionField tradeCondition = new TradeConditionField();

    /**
     * Trade condition bitmap
     */
    private final DealInfoField dealInfo = new DealInfoField();

    /**
     * Shows the quantity available at Calculated Opening Price
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Date and time of the last
     */
    private final TradeTimeField tradeTime = new TradeTimeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orderbookId, orderId, price, tradeId, comboGroupId, tradeSide, dealType, tradeCondition, dealInfo, quantity, tradeTime);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Uniquely identifies a series
     *
     * @return the OrderbookId field
     */
    public OrderbookIdField orderbookId() {
        return orderbookId;
    }

    /**
     * Unique identifier per series
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Price
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Unique trade identification
     *
     * @return the TradeId field
     */
    public TradeIdField tradeId() {
        return tradeId;
    }

    /**
     * Used to group combo and
     *
     * @return the ComboGroupId field
     */
    public ComboGroupIdField comboGroupId() {
        return comboGroupId;
    }

    /**
     * Side of Orderbook ID
     *
     * @return the TradeSide field
     */
    public TradeSideField tradeSide() {
        return tradeSide;
    }

    /**
     * Deal type bitmap
     *
     * @return the DealType field
     */
    public DealTypeField dealType() {
        return dealType;
    }

    /**
     * Trade condition bitmap
     *
     * @return the TradeCondition field
     */
    public TradeConditionField tradeCondition() {
        return tradeCondition;
    }

    /**
     * Trade condition bitmap
     *
     * @return the DealInfo field
     */
    public DealInfoField dealInfo() {
        return dealInfo;
    }

    /**
     * Shows the quantity available at Calculated Opening Price
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Date and time of the last
     *
     * @return the TradeTime field
     */
    public TradeTimeField tradeTime() {
        return tradeTime;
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
        return Optional.ofNullable(tradeTime.value());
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
        if (!orderbookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderbookIdField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!tradeId.parse(data, cursor)) {
            return false;
        }
        cursor += TradeIdField.BYTE_LENGTH;
        if (!comboGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += ComboGroupIdField.BYTE_LENGTH;
        if (!tradeSide.parse(data, cursor)) {
            return false;
        }
        cursor += TradeSideField.BYTE_LENGTH;
        if (!dealType.parse(data, cursor)) {
            return false;
        }
        cursor += DealTypeField.BYTE_LENGTH;
        if (!tradeCondition.parse(data, cursor)) {
            return false;
        }
        cursor += TradeConditionField.BYTE_LENGTH;
        if (!dealInfo.parse(data, cursor)) {
            return false;
        }
        cursor += DealInfoField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        return tradeTime.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orderbookId.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = tradeId.encode(data, cursor);
        cursor = comboGroupId.encode(data, cursor);
        cursor = tradeSide.encode(data, cursor);
        cursor = dealType.encode(data, cursor);
        cursor = tradeCondition.encode(data, cursor);
        cursor = dealInfo.encode(data, cursor);
        if (buffer != null && buffer.length >= 36) {
            System.arraycopy(buffer, 34, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = quantity.encode(data, cursor);
        cursor = tradeTime.encode(data, cursor);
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
            case "OrderbookId" -> Optional.of(orderbookId);
            case "OrderId" -> Optional.of(orderId);
            case "Price" -> Optional.of(price);
            case "TradeId" -> Optional.of(tradeId);
            case "ComboGroupId" -> Optional.of(comboGroupId);
            case "TradeSide" -> Optional.of(tradeSide);
            case "DealType" -> Optional.of(dealType);
            case "TradeCondition" -> Optional.of(tradeCondition);
            case "DealInfo" -> Optional.of(dealInfo);
            case "Quantity" -> Optional.of(quantity);
            case "TradeTime" -> Optional.of(tradeTime);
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
