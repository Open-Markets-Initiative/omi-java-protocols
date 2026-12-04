package omi.aquis.aquisequities.tradingprotocol.atp.v4_5.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.AccountField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.DesignatedOrderIdField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.DisplayHighQtyField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.DisplayLowQtyField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.DisplayQuantityField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.ExtendedOrderFlagsField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.FlagsField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.MinQtyField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.OrderCapacityField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.OrderFlagsField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.OrderTypeField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.PegDifferenceField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.PriceField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.QuantityField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.SecurityIdShortField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.ShortCode1Field;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.ShortCode2Field;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.ShortCode3Field;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.SideField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.TableSelect1Field;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.TableSelect2Field;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.TableSelect3Field;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.TimeInForceField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.fields.UserTagField;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.types.Field;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.types.Message;
import omi.aquis.aquisequities.tradingprotocol.atp.v4_5.types.PrintOptions;

/**
 * Represents the OrderAddExtendedMessage message from the TradingProtocol protocol.
 *
 * <p>The Order Add Extended message is sent by the trading Member to enter an order for a particular security with additional attributes.</p>
 */
public final class OrderAddExtendedMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u0015';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 88;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Add Extended Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 52, 8, 68, 2 };

    /**
     * Numeric security identifier
     */
    private final SecurityIdShortField securityIdShort = new SecurityIdShortField();

    /**
     * Order type
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * Time in force
     */
    private final TimeInForceField timeInForce = new TimeInForceField();

    /**
     * Side of the order
     */
    private final SideField side = new SideField();

    /**
     * Number of shares
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Price of the order or trade
     */
    private final PriceField price = new PriceField();

    /**
     * Order capacity
     */
    private final OrderCapacityField orderCapacity = new OrderCapacityField();

    /**
     * Clearing account identifier
     */
    private final AccountField account = new AccountField();

    /**
     * Free form tag assigned by trading Member
     */
    private final UserTagField userTag = new UserTagField();

    /**
     * Order flags
     */
    private final FlagsField flags = new FlagsField();

    /**
     * Party role qualifier and role for party 1
     */
    private final TableSelect1Field tableSelect1 = new TableSelect1Field();

    /**
     * Short code for party 1, as qualified by tableSelect1
     */
    private final ShortCode1Field shortCode1 = new ShortCode1Field();

    /**
     * Party role qualifier and role for party 2
     */
    private final TableSelect2Field tableSelect2 = new TableSelect2Field();

    /**
     * Short code for party 2, as qualified by tableSelect2
     */
    private final ShortCode2Field shortCode2 = new ShortCode2Field();

    /**
     * Party role qualifier and role for party 3
     */
    private final TableSelect3Field tableSelect3 = new TableSelect3Field();

    /**
     * Short code for party 3, as qualified by tableSelect3
     */
    private final ShortCode3Field shortCode3 = new ShortCode3Field();

    /**
     * Display quantity for an iceberg order
     */
    private final DisplayQuantityField displayQuantity = new DisplayQuantityField();

    /**
     * Minimum quantity (shares) of an order to be executed
     */
    private final MinQtyField minQty = new MinQtyField();

    /**
     * Extended order flags
     */
    private final ExtendedOrderFlagsField extendedOrderFlags = new ExtendedOrderFlagsField();

    /**
     * The order ID of the contra as provided by OptimX
     */
    private final DesignatedOrderIdField designatedOrderId = new DesignatedOrderIdField();

    /**
     * Only applicable for AoD Near Touch Pegged orders. Value will be added to the peg calculation. Value should be &lt; 0 for an aggressive offset on a sell order. PegDifference is rounded (down for buy, up for sell) to fit the tick size.
     */
    private final PegDifferenceField pegDifference = new PegDifferenceField();

    /**
     * Minimum display quantity - used by iceberg orders with random refill. Must provide value if displayHighQty is not 0.
     */
    private final DisplayLowQtyField displayLowQty = new DisplayLowQtyField();

    /**
     * Maximum display quantity - used by iceberg orders with random refill. Must provide value if displayLowQty is not 0.
     */
    private final DisplayHighQtyField displayHighQty = new DisplayHighQtyField();

    /**
     * Order flags 2
     */
    private final OrderFlagsField orderFlags = new OrderFlagsField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(securityIdShort, orderType, timeInForce, side, quantity, price, orderCapacity, account, userTag, flags, tableSelect1, shortCode1, tableSelect2, shortCode2, tableSelect3, shortCode3, displayQuantity, minQty, extendedOrderFlags, designatedOrderId, pegDifference, displayLowQty, displayHighQty, orderFlags);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Numeric security identifier
     *
     * @return the SecurityIdShort field
     */
    public SecurityIdShortField securityIdShort() {
        return securityIdShort;
    }

    /**
     * Order type
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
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
     * Side of the order
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Number of shares
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Price of the order or trade
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Order capacity
     *
     * @return the OrderCapacity field
     */
    public OrderCapacityField orderCapacity() {
        return orderCapacity;
    }

    /**
     * Clearing account identifier
     *
     * @return the Account field
     */
    public AccountField account() {
        return account;
    }

    /**
     * Free form tag assigned by trading Member
     *
     * @return the UserTag field
     */
    public UserTagField userTag() {
        return userTag;
    }

    /**
     * Order flags
     *
     * @return the Flags field
     */
    public FlagsField flags() {
        return flags;
    }

    /**
     * Party role qualifier and role for party 1
     *
     * @return the TableSelect1 field
     */
    public TableSelect1Field tableSelect1() {
        return tableSelect1;
    }

    /**
     * Short code for party 1, as qualified by tableSelect1
     *
     * @return the ShortCode1 field
     */
    public ShortCode1Field shortCode1() {
        return shortCode1;
    }

    /**
     * Party role qualifier and role for party 2
     *
     * @return the TableSelect2 field
     */
    public TableSelect2Field tableSelect2() {
        return tableSelect2;
    }

    /**
     * Short code for party 2, as qualified by tableSelect2
     *
     * @return the ShortCode2 field
     */
    public ShortCode2Field shortCode2() {
        return shortCode2;
    }

    /**
     * Party role qualifier and role for party 3
     *
     * @return the TableSelect3 field
     */
    public TableSelect3Field tableSelect3() {
        return tableSelect3;
    }

    /**
     * Short code for party 3, as qualified by tableSelect3
     *
     * @return the ShortCode3 field
     */
    public ShortCode3Field shortCode3() {
        return shortCode3;
    }

    /**
     * Display quantity for an iceberg order
     *
     * @return the DisplayQuantity field
     */
    public DisplayQuantityField displayQuantity() {
        return displayQuantity;
    }

    /**
     * Minimum quantity (shares) of an order to be executed
     *
     * @return the MinQty field
     */
    public MinQtyField minQty() {
        return minQty;
    }

    /**
     * Extended order flags
     *
     * @return the ExtendedOrderFlags field
     */
    public ExtendedOrderFlagsField extendedOrderFlags() {
        return extendedOrderFlags;
    }

    /**
     * The order ID of the contra as provided by OptimX
     *
     * @return the DesignatedOrderId field
     */
    public DesignatedOrderIdField designatedOrderId() {
        return designatedOrderId;
    }

    /**
     * Only applicable for AoD Near Touch Pegged orders. Value will be added to the peg calculation. Value should be &lt; 0 for an aggressive offset on a sell order. PegDifference is rounded (down for buy, up for sell) to fit the tick size.
     *
     * @return the PegDifference field
     */
    public PegDifferenceField pegDifference() {
        return pegDifference;
    }

    /**
     * Minimum display quantity - used by iceberg orders with random refill. Must provide value if displayHighQty is not 0.
     *
     * @return the DisplayLowQty field
     */
    public DisplayLowQtyField displayLowQty() {
        return displayLowQty;
    }

    /**
     * Maximum display quantity - used by iceberg orders with random refill. Must provide value if displayLowQty is not 0.
     *
     * @return the DisplayHighQty field
     */
    public DisplayHighQtyField displayHighQty() {
        return displayHighQty;
    }

    /**
     * Order flags 2
     *
     * @return the OrderFlags field
     */
    public OrderFlagsField orderFlags() {
        return orderFlags;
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
        if (!securityIdShort.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdShortField.BYTE_LENGTH;
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        if (!timeInForce.parse(data, cursor)) {
            return false;
        }
        cursor += TimeInForceField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!orderCapacity.parse(data, cursor)) {
            return false;
        }
        cursor += OrderCapacityField.BYTE_LENGTH;
        if (!account.parse(data, cursor)) {
            return false;
        }
        cursor += AccountField.BYTE_LENGTH;
        if (!userTag.parse(data, cursor)) {
            return false;
        }
        cursor += UserTagField.BYTE_LENGTH;
        if (!flags.parse(data, cursor)) {
            return false;
        }
        cursor += FlagsField.BYTE_LENGTH;
        if (!tableSelect1.parse(data, cursor)) {
            return false;
        }
        cursor += TableSelect1Field.BYTE_LENGTH;
        if (!shortCode1.parse(data, cursor)) {
            return false;
        }
        cursor += ShortCode1Field.BYTE_LENGTH;
        if (!tableSelect2.parse(data, cursor)) {
            return false;
        }
        cursor += TableSelect2Field.BYTE_LENGTH;
        if (!shortCode2.parse(data, cursor)) {
            return false;
        }
        cursor += ShortCode2Field.BYTE_LENGTH;
        if (!tableSelect3.parse(data, cursor)) {
            return false;
        }
        cursor += TableSelect3Field.BYTE_LENGTH;
        if (!shortCode3.parse(data, cursor)) {
            return false;
        }
        cursor += ShortCode3Field.BYTE_LENGTH;
        if (!displayQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayQuantityField.BYTE_LENGTH;
        if (!minQty.parse(data, cursor)) {
            return false;
        }
        cursor += MinQtyField.BYTE_LENGTH;
        if (!extendedOrderFlags.parse(data, cursor)) {
            return false;
        }
        cursor += ExtendedOrderFlagsField.BYTE_LENGTH;
        cursor += 8; // padding
        if (!designatedOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += DesignatedOrderIdField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!pegDifference.parse(data, cursor)) {
            return false;
        }
        cursor += PegDifferenceField.BYTE_LENGTH;
        if (!displayLowQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayLowQtyField.BYTE_LENGTH;
        if (!displayHighQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayHighQtyField.BYTE_LENGTH;
        return orderFlags.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = securityIdShort.encode(data, cursor);
        cursor = orderType.encode(data, cursor);
        cursor = timeInForce.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = orderCapacity.encode(data, cursor);
        cursor = account.encode(data, cursor);
        cursor = userTag.encode(data, cursor);
        cursor = flags.encode(data, cursor);
        cursor = tableSelect1.encode(data, cursor);
        cursor = shortCode1.encode(data, cursor);
        cursor = tableSelect2.encode(data, cursor);
        cursor = shortCode2.encode(data, cursor);
        cursor = tableSelect3.encode(data, cursor);
        cursor = shortCode3.encode(data, cursor);
        cursor = displayQuantity.encode(data, cursor);
        cursor = minQty.encode(data, cursor);
        cursor = extendedOrderFlags.encode(data, cursor);
        if (buffer != null && buffer.length >= 60) {
            System.arraycopy(buffer, 52, data, cursor, 8); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 8, (byte) 0); // padding
        }
        cursor += 8;
        cursor = designatedOrderId.encode(data, cursor);
        if (buffer != null && buffer.length >= 70) {
            System.arraycopy(buffer, 68, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = pegDifference.encode(data, cursor);
        cursor = displayLowQty.encode(data, cursor);
        cursor = displayHighQty.encode(data, cursor);
        cursor = orderFlags.encode(data, cursor);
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
            case "SecurityIdShort" -> Optional.of(securityIdShort);
            case "OrderType" -> Optional.of(orderType);
            case "TimeInForce" -> Optional.of(timeInForce);
            case "Side" -> Optional.of(side);
            case "Quantity" -> Optional.of(quantity);
            case "Price" -> Optional.of(price);
            case "OrderCapacity" -> Optional.of(orderCapacity);
            case "Account" -> Optional.of(account);
            case "UserTag" -> Optional.of(userTag);
            case "Flags" -> Optional.of(flags);
            case "TableSelect1" -> Optional.of(tableSelect1);
            case "ShortCode1" -> Optional.of(shortCode1);
            case "TableSelect2" -> Optional.of(tableSelect2);
            case "ShortCode2" -> Optional.of(shortCode2);
            case "TableSelect3" -> Optional.of(tableSelect3);
            case "ShortCode3" -> Optional.of(shortCode3);
            case "DisplayQuantity" -> Optional.of(displayQuantity);
            case "MinQty" -> Optional.of(minQty);
            case "ExtendedOrderFlags" -> Optional.of(extendedOrderFlags);
            case "DesignatedOrderId" -> Optional.of(designatedOrderId);
            case "PegDifference" -> Optional.of(pegDifference);
            case "DisplayLowQty" -> Optional.of(displayLowQty);
            case "DisplayHighQty" -> Optional.of(displayHighQty);
            case "OrderFlags" -> Optional.of(orderFlags);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderAddExtendedMessage message)) {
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
        if (!(other instanceof OrderAddExtendedMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
