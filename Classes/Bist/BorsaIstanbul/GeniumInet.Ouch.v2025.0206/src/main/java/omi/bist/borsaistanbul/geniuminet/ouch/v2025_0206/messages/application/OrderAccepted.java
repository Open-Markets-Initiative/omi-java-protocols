package omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.ClientAccountField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.ClientCategoryField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.CustomerInfoField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.DisplayQuantityField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.ExchangeInfoAlphaField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.NanosecondsField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.OffHoursField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.OpenCloseField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.OrderBookIdField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.OrderIdField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.OrderStateField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.OrderTokenField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.PreTradeQuantityField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.PriceField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.QuantityField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.SideField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.SmpIdField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.SmpLevelField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.SmpMethodField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.fields.TimeInForceField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.Field;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.Message;
import omi.bist.borsaistanbul.geniuminet.ouch.v2025_0206.types.PrintOptions;

/**
 * Represents the OrderAccepted message from the GeniumInet protocol.
 *
 * <p>Acknowledges the receipt and acceptance of a valid Enter Order message. The data fields from the Enter Order message are echoed back, though accepted values may differ from entered values for some fields. Accepted messages are guaranteed to come before any Executed or Canceled messages for an order.</p>
 */
public final class OrderAccepted implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'A';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 136;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Accepted";

    /**
     * UNIX time (number of nanoseconds since 1970-01-01 00:00:00 UTC)
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * Client-generated order identifier
     */
    private final OrderTokenField orderToken = new OrderTokenField();

    /**
     * Order book identifier
     */
    private final OrderBookIdField orderBookId = new OrderBookIdField();

    /**
     * Order side
     */
    private final SideField side = new SideField();

    /**
     * The identifier assigned to the order by the system
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Order quantity. Must be a multiple of the Round Lot Size for the order book
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Signed integer price. Number of decimals and allowed tick steps are given by the Order book Directory message in ITCH
     */
    private final PriceField price = new PriceField();

    /**
     * Time in force
     */
    private final TimeInForceField timeInForce = new TimeInForceField();

    /**
     * Position update for the account
     */
    private final OpenCloseField openClose = new OpenCloseField();

    /**
     * Pass-thru field. Mandatory for Fund orders (Agency/Fund Code). Account Info should use this field for the derivatives market
     */
    private final ClientAccountField clientAccount = new ClientAccountField();

    /**
     * Order state
     */
    private final OrderStateField orderState = new OrderStateField();

    /**
     * Pass-thru client reference field. Non-printable ASCII characters should not exist in this field
     */
    private final CustomerInfoField customerInfo = new CustomerInfoField();

    /**
     * Client account number. Only the first 16 bytes are used. Account Info should use this field for the equity market
     */
    private final ExchangeInfoAlphaField exchangeInfoAlpha = new ExchangeInfoAlphaField();

    /**
     * Pre-trade quantity
     */
    private final PreTradeQuantityField preTradeQuantity = new PreTradeQuantityField();

    /**
     * Display quantity if reserved order, otherwise set to zero (0)
     */
    private final DisplayQuantityField displayQuantity = new DisplayQuantityField();

    /**
     * Type of client. Not used by the derivatives market
     */
    private final ClientCategoryField clientCategory = new ClientCategoryField();

    /**
     * Off-hours indicator. Used by the derivatives market
     */
    private final OffHoursField offHours = new OffHoursField();

    /**
     * Indicates the scope of self-match prevention
     */
    private final SmpLevelField smpLevel = new SmpLevelField();

    /**
     * Indicates the action that should be undertaken by the trading system in case of a potential self-match
     */
    private final SmpMethodField smpMethod = new SmpMethodField();

    /**
     * Defines that the order is eligible for self-match prevention. For SMP Level 1, assigned by member; for SMP Level 2, assigned by the exchange
     */
    private final SmpIdField smpId = new SmpIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, orderToken, orderBookId, side, orderId, quantity, price, timeInForce, openClose, clientAccount, orderState, customerInfo, exchangeInfoAlpha, preTradeQuantity, displayQuantity, clientCategory, offHours, smpLevel, smpMethod, smpId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * UNIX time (number of nanoseconds since 1970-01-01 00:00:00 UTC)
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * Client-generated order identifier
     *
     * @return the OrderToken field
     */
    public OrderTokenField orderToken() {
        return orderToken;
    }

    /**
     * Order book identifier
     *
     * @return the OrderBookId field
     */
    public OrderBookIdField orderBookId() {
        return orderBookId;
    }

    /**
     * Order side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * The identifier assigned to the order by the system
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Order quantity. Must be a multiple of the Round Lot Size for the order book
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Signed integer price. Number of decimals and allowed tick steps are given by the Order book Directory message in ITCH
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Time in force
     *
     * @return the TimeInForce field
     */
    public TimeInForceField timeInForce() {
        return timeInForce;
    }

    /**
     * Position update for the account
     *
     * @return the OpenClose field
     */
    public OpenCloseField openClose() {
        return openClose;
    }

    /**
     * Pass-thru field. Mandatory for Fund orders (Agency/Fund Code). Account Info should use this field for the derivatives market
     *
     * @return the ClientAccount field
     */
    public ClientAccountField clientAccount() {
        return clientAccount;
    }

    /**
     * Order state
     *
     * @return the OrderState field
     */
    public OrderStateField orderState() {
        return orderState;
    }

    /**
     * Pass-thru client reference field. Non-printable ASCII characters should not exist in this field
     *
     * @return the CustomerInfo field
     */
    public CustomerInfoField customerInfo() {
        return customerInfo;
    }

    /**
     * Client account number. Only the first 16 bytes are used. Account Info should use this field for the equity market
     *
     * @return the ExchangeInfoAlpha field
     */
    public ExchangeInfoAlphaField exchangeInfoAlpha() {
        return exchangeInfoAlpha;
    }

    /**
     * Pre-trade quantity
     *
     * @return the PreTradeQuantity field
     */
    public PreTradeQuantityField preTradeQuantity() {
        return preTradeQuantity;
    }

    /**
     * Display quantity if reserved order, otherwise set to zero (0)
     *
     * @return the DisplayQuantity field
     */
    public DisplayQuantityField displayQuantity() {
        return displayQuantity;
    }

    /**
     * Type of client. Not used by the derivatives market
     *
     * @return the ClientCategory field
     */
    public ClientCategoryField clientCategory() {
        return clientCategory;
    }

    /**
     * Off-hours indicator. Used by the derivatives market
     *
     * @return the OffHours field
     */
    public OffHoursField offHours() {
        return offHours;
    }

    /**
     * Indicates the scope of self-match prevention
     *
     * @return the SmpLevel field
     */
    public SmpLevelField smpLevel() {
        return smpLevel;
    }

    /**
     * Indicates the action that should be undertaken by the trading system in case of a potential self-match
     *
     * @return the SmpMethod field
     */
    public SmpMethodField smpMethod() {
        return smpMethod;
    }

    /**
     * Defines that the order is eligible for self-match prevention. For SMP Level 1, assigned by member; for SMP Level 2, assigned by the exchange
     *
     * @return the SmpId field
     */
    public SmpIdField smpId() {
        return smpId;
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
        return Optional.ofNullable(nanoseconds.value());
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
        if (!orderToken.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTokenField.BYTE_LENGTH;
        if (!orderBookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderBookIdField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!timeInForce.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceField.BYTE_LENGTH;
        if (!openClose.parse(data, cursor)) {
            return false;
        }
        cursor += OpenCloseField.BYTE_LENGTH;
        if (!clientAccount.parse(data, cursor)) {
            return false;
        }
        cursor += ClientAccountField.BYTE_LENGTH;
        if (!orderState.parse(data, cursor)) {
            return false;
        }
        cursor += OrderStateField.BYTE_LENGTH;
        if (!customerInfo.parse(data, cursor)) {
            return false;
        }
        cursor += CustomerInfoField.BYTE_LENGTH;
        if (!exchangeInfoAlpha.parse(data, cursor)) {
            return false;
        }
        cursor += ExchangeInfoAlphaField.BYTE_LENGTH;
        if (!preTradeQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += PreTradeQuantityField.BYTE_LENGTH;
        if (!displayQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayQuantityField.BYTE_LENGTH;
        if (!clientCategory.parse(data, cursor)) {
            return false;
        }
        cursor += ClientCategoryField.BYTE_LENGTH;
        if (!offHours.parse(data, cursor)) {
            return false;
        }
        cursor += OffHoursField.BYTE_LENGTH;
        if (!smpLevel.parse(data, cursor)) {
            return false;
        }
        cursor += SmpLevelField.BYTE_LENGTH;
        if (!smpMethod.parse(data, cursor)) {
            return false;
        }
        cursor += SmpMethodField.BYTE_LENGTH;
        return smpId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = orderToken.encode(data, cursor);
        cursor = orderBookId.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = openClose.encode(data, cursor);
        cursor = clientAccount.encode(data, cursor);
        cursor = orderState.encode(data, cursor);
        cursor = customerInfo.encode(data, cursor);
        cursor = exchangeInfoAlpha.encode(data, cursor);
        cursor = preTradeQuantity.encode(data, cursor);
        cursor = displayQuantity.encode(data, cursor);
        cursor = clientCategory.encode(data, cursor);
        cursor = offHours.encode(data, cursor);
        cursor = smpLevel.encode(data, cursor);
        cursor = smpMethod.encode(data, cursor);
        cursor = smpId.encode(data, cursor);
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
            case "OrderToken" -> Optional.of(orderToken);
            case "OrderBookId" -> Optional.of(orderBookId);
            case "Side" -> Optional.of(side);
            case "OrderId" -> Optional.of(orderId);
            case "Quantity" -> Optional.of(quantity);
            case "Price" -> Optional.of(price);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "OpenClose" -> Optional.of(openClose);
            case "ClientAccount" -> Optional.of(clientAccount);
            case "OrderState" -> Optional.of(orderState);
            case "CustomerInfo" -> Optional.of(customerInfo);
            case "ExchangeInfoAlpha" -> Optional.of(exchangeInfoAlpha);
            case "PreTradeQuantity" -> Optional.of(preTradeQuantity);
            case "DisplayQuantity" -> Optional.of(displayQuantity);
            case "ClientCategory" -> Optional.of(clientCategory);
            case "OffHours" -> Optional.of(offHours);
            case "SmpLevel" -> Optional.of(smpLevel);
            case "SmpMethod" -> Optional.of(smpMethod);
            case "SmpId" -> Optional.of(smpId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderAccepted message)) {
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
        if (!(other instanceof OrderAccepted message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
