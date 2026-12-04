package omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.ClientAccountField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.ClientCategoryField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.CustomerInfoField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.DisplayQuantityField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.ExchangeInfoAlphaField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.NanosecondsField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.OrderBookIdField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.OrderIdField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.OrderStateField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.PreTradeQuantityField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.PreviousOrderTokenField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.PriceField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.QuantityField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.ReplaceOpenCloseField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.ReplacementOrderTokenField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.SideField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.fields.TimeInForceField;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.Field;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.Message;
import omi.bist.borsaistanbul.geniuminet.ouch.v2026_0917.types.PrintOptions;

/**
 * Represents the OrderReplaced message from the GeniumInet protocol.
 *
 * <p>Acknowledges the receipt and acceptance of a valid Replace Order message. The data fields from the Replace Order message are echoed back, though accepted values may differ from entered values for some fields. Uses the Order State field to denote that a replace was accepted and then automatically canceled when the Order State is Not on book.</p>
 */
public final class OrderReplaced implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'U';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 144;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Replaced";

    /**
     * UNIX time (number of nanoseconds since 1970-01-01 00:00:00 UTC)
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * Client-generated replacement order identifier. Must not be a token previously used in Enter Order or Replace Order transactions
     */
    private final ReplacementOrderTokenField replacementOrderToken = new ReplacementOrderTokenField();

    /**
     * Order token of the order that was replaced
     */
    private final PreviousOrderTokenField previousOrderToken = new PreviousOrderTokenField();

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
    private final ReplaceOpenCloseField replaceOpenClose = new ReplaceOpenCloseField();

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
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, replacementOrderToken, previousOrderToken, orderBookId, side, orderId, quantity, price, timeInForce, replaceOpenClose, clientAccount, orderState, customerInfo, exchangeInfoAlpha, preTradeQuantity, displayQuantity, clientCategory);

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
     * Client-generated replacement order identifier. Must not be a token previously used in Enter Order or Replace Order transactions
     *
     * @return the ReplacementOrderToken field
     */
    public ReplacementOrderTokenField replacementOrderToken() {
        return replacementOrderToken;
    }

    /**
     * Order token of the order that was replaced
     *
     * @return the PreviousOrderToken field
     */
    public PreviousOrderTokenField previousOrderToken() {
        return previousOrderToken;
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
     * @return the ReplaceOpenClose field
     */
    public ReplaceOpenCloseField replaceOpenClose() {
        return replaceOpenClose;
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
        if (!replacementOrderToken.parse(data, cursor)) {
            return false;
        }
        cursor += ReplacementOrderTokenField.BYTE_LENGTH;
        if (!previousOrderToken.parse(data, cursor)) {
            return false;
        }
        cursor += PreviousOrderTokenField.BYTE_LENGTH;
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
        if (!replaceOpenClose.parse(data, cursor)) {
            return false;
        }
        cursor += ReplaceOpenCloseField.BYTE_LENGTH;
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
        return clientCategory.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = replacementOrderToken.encode(data, cursor);
        cursor = previousOrderToken.encode(data, cursor);
        cursor = orderBookId.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = replaceOpenClose.encode(data, cursor);
        cursor = clientAccount.encode(data, cursor);
        cursor = orderState.encode(data, cursor);
        cursor = customerInfo.encode(data, cursor);
        cursor = exchangeInfoAlpha.encode(data, cursor);
        cursor = preTradeQuantity.encode(data, cursor);
        cursor = displayQuantity.encode(data, cursor);
        cursor = clientCategory.encode(data, cursor);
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
            case "ReplacementOrderToken" -> Optional.of(replacementOrderToken);
            case "PreviousOrderToken" -> Optional.of(previousOrderToken);
            case "OrderBookId" -> Optional.of(orderBookId);
            case "Side" -> Optional.of(side);
            case "OrderId" -> Optional.of(orderId);
            case "Quantity" -> Optional.of(quantity);
            case "Price" -> Optional.of(price);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "ReplaceOpenClose" -> Optional.of(replaceOpenClose);
            case "ClientAccount" -> Optional.of(clientAccount);
            case "OrderState" -> Optional.of(orderState);
            case "CustomerInfo" -> Optional.of(customerInfo);
            case "ExchangeInfoAlpha" -> Optional.of(exchangeInfoAlpha);
            case "PreTradeQuantity" -> Optional.of(preTradeQuantity);
            case "DisplayQuantity" -> Optional.of(displayQuantity);
            case "ClientCategory" -> Optional.of(clientCategory);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderReplaced message)) {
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
        if (!(other instanceof OrderReplaced message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
