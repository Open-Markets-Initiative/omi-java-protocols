package omi.jse.itac.basicnativetrading.ntgi.v4_05.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.BuySideAccountField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.BuySideCapacityField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.BuySideClientOrderIdField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.BuySideTraderMnemonicField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.CrossIdField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.CrossTypeField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.LimitPriceField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.OrderQuantityField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.OrderTypeField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.SecurityIdField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.SellSideAccountField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.SellSideCapacityField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.SellSideClientOrderIdField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.SellSideTraderMnemonicField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.fields.TimeInForceField;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.types.Field;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.types.Message;
import omi.jse.itac.basicnativetrading.ntgi.v4_05.types.PrintOptions;

/**
 * Represents the NewOrderCrossMessage message from the BasicNativeTrading protocol.
 *
 * <p>Allows the client to submit an internal cross order.</p>
 */
public final class NewOrderCrossMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'C';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 135;

    /**
     * This message's declared name.
     */
    public static final String NAME = "New Order Cross Message";

    /**
     * Identifier of the Cross Order, unique across the trading day
     */
    private final CrossIdField crossId = new CrossIdField();

    /**
     * The type of the Cross Order
     */
    private final CrossTypeField crossType = new CrossTypeField();

    /**
     * Client specified identifier of the buy side
     */
    private final BuySideClientOrderIdField buySideClientOrderId = new BuySideClientOrderIdField();

    /**
     * Capacity of the buy side
     */
    private final BuySideCapacityField buySideCapacity = new BuySideCapacityField();

    /**
     * Concatenated identifier of the Trader Group and the JSE Trader ID
     */
    private final BuySideTraderMnemonicField buySideTraderMnemonic = new BuySideTraderMnemonicField();

    /**
     * Client Account information of the buy side
     */
    private final BuySideAccountField buySideAccount = new BuySideAccountField();

    /**
     * Client specified identifier of the sell side
     */
    private final SellSideClientOrderIdField sellSideClientOrderId = new SellSideClientOrderIdField();

    /**
     * Capacity of the sell side
     */
    private final SellSideCapacityField sellSideCapacity = new SellSideCapacityField();

    /**
     * Concatenated identifier of the Trader Group and the JSE Trader ID
     */
    private final SellSideTraderMnemonicField sellSideTraderMnemonic = new SellSideTraderMnemonicField();

    /**
     * Client Account information of the sell side
     */
    private final SellSideAccountField sellSideAccount = new SellSideAccountField();

    /**
     * Numeric Identifier of the instrument for which the order is submitted
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * Type of the order
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * How long the order remains in effect
     */
    private final TimeInForceField timeInForce = new TimeInForceField();

    /**
     * Limit price
     */
    private final LimitPriceField limitPrice = new LimitPriceField();

    /**
     * Total order quantity
     */
    private final OrderQuantityField orderQuantity = new OrderQuantityField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(crossId, crossType, buySideClientOrderId, buySideCapacity, buySideTraderMnemonic, buySideAccount, sellSideClientOrderId, sellSideCapacity, sellSideTraderMnemonic, sellSideAccount, securityId, orderType, timeInForce, limitPrice, orderQuantity);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Identifier of the Cross Order, unique across the trading day
     *
     * @return the CrossId field
     */
    public CrossIdField crossId() {
        return crossId;
    }

    /**
     * The type of the Cross Order
     *
     * @return the CrossType field
     */
    public CrossTypeField crossType() {
        return crossType;
    }

    /**
     * Client specified identifier of the buy side
     *
     * @return the BuySideClientOrderId field
     */
    public BuySideClientOrderIdField buySideClientOrderId() {
        return buySideClientOrderId;
    }

    /**
     * Capacity of the buy side
     *
     * @return the BuySideCapacity field
     */
    public BuySideCapacityField buySideCapacity() {
        return buySideCapacity;
    }

    /**
     * Concatenated identifier of the Trader Group and the JSE Trader ID
     *
     * @return the BuySideTraderMnemonic field
     */
    public BuySideTraderMnemonicField buySideTraderMnemonic() {
        return buySideTraderMnemonic;
    }

    /**
     * Client Account information of the buy side
     *
     * @return the BuySideAccount field
     */
    public BuySideAccountField buySideAccount() {
        return buySideAccount;
    }

    /**
     * Client specified identifier of the sell side
     *
     * @return the SellSideClientOrderId field
     */
    public SellSideClientOrderIdField sellSideClientOrderId() {
        return sellSideClientOrderId;
    }

    /**
     * Capacity of the sell side
     *
     * @return the SellSideCapacity field
     */
    public SellSideCapacityField sellSideCapacity() {
        return sellSideCapacity;
    }

    /**
     * Concatenated identifier of the Trader Group and the JSE Trader ID
     *
     * @return the SellSideTraderMnemonic field
     */
    public SellSideTraderMnemonicField sellSideTraderMnemonic() {
        return sellSideTraderMnemonic;
    }

    /**
     * Client Account information of the sell side
     *
     * @return the SellSideAccount field
     */
    public SellSideAccountField sellSideAccount() {
        return sellSideAccount;
    }

    /**
     * Numeric Identifier of the instrument for which the order is submitted
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * Type of the order
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * How long the order remains in effect
     *
     * @return the TimeInForce field
     */
    public TimeInForceField timeInForce() {
        return timeInForce;
    }

    /**
     * Limit price
     *
     * @return the LimitPrice field
     */
    public LimitPriceField limitPrice() {
        return limitPrice;
    }

    /**
     * Total order quantity
     *
     * @return the OrderQuantity field
     */
    public OrderQuantityField orderQuantity() {
        return orderQuantity;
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
        if (!crossId.parse(data, cursor)) {
            return false;
        }
        cursor += CrossIdField.BYTE_LENGTH;
        if (!crossType.parse(data, cursor)) {
            return false;
        }
        cursor += CrossTypeField.BYTE_LENGTH;
        if (!buySideClientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideClientOrderIdField.BYTE_LENGTH;
        if (!buySideCapacity.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideCapacityField.BYTE_LENGTH;
        if (!buySideTraderMnemonic.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideTraderMnemonicField.BYTE_LENGTH;
        if (!buySideAccount.parse(data, cursor)) {
            return false;
        }
        cursor += BuySideAccountField.BYTE_LENGTH;
        if (!sellSideClientOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideClientOrderIdField.BYTE_LENGTH;
        if (!sellSideCapacity.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideCapacityField.BYTE_LENGTH;
        if (!sellSideTraderMnemonic.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideTraderMnemonicField.BYTE_LENGTH;
        if (!sellSideAccount.parse(data, cursor)) {
            return false;
        }
        cursor += SellSideAccountField.BYTE_LENGTH;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        if (!timeInForce.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceField.BYTE_LENGTH;
        if (!limitPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LimitPriceField.BYTE_LENGTH;
        return orderQuantity.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = crossId.encode(data, cursor);
        cursor = crossType.encode(data, cursor);
        cursor = buySideClientOrderId.encode(data, cursor);
        cursor = buySideCapacity.encode(data, cursor);
        cursor = buySideTraderMnemonic.encode(data, cursor);
        cursor = buySideAccount.encode(data, cursor);
        cursor = sellSideClientOrderId.encode(data, cursor);
        cursor = sellSideCapacity.encode(data, cursor);
        cursor = sellSideTraderMnemonic.encode(data, cursor);
        cursor = sellSideAccount.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = orderType.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = limitPrice.encode(data, cursor);
        cursor = orderQuantity.encode(data, cursor);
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
            case "CrossId" -> Optional.of(crossId);
            case "CrossType" -> Optional.of(crossType);
            case "BuySideClientOrderId" -> Optional.of(buySideClientOrderId);
            case "BuySideCapacity" -> Optional.of(buySideCapacity);
            case "BuySideTraderMnemonic" -> Optional.of(buySideTraderMnemonic);
            case "BuySideAccount" -> Optional.of(buySideAccount);
            case "SellSideClientOrderId" -> Optional.of(sellSideClientOrderId);
            case "SellSideCapacity" -> Optional.of(sellSideCapacity);
            case "SellSideTraderMnemonic" -> Optional.of(sellSideTraderMnemonic);
            case "SellSideAccount" -> Optional.of(sellSideAccount);
            case "SecurityId" -> Optional.of(securityId);
            case "OrderType" -> Optional.of(orderType);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "LimitPrice" -> Optional.of(limitPrice);
            case "OrderQuantity" -> Optional.of(orderQuantity);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof NewOrderCrossMessage message)) {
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
        if (!(other instanceof NewOrderCrossMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
