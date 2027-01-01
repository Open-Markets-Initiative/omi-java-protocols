package omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.BaseLiquidityIndicatorField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.ClOrdIdField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.ClearingFirmField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.DisplayPriceField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.ExpireTimeField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.InFlightField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.LeavesQtyField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.OrdTypeField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.OrderIdField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.OrderQtyField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.OrigClOrdIdField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.PriceField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.SecondaryOrderIdField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.TransactionTimeField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.fields.WorkingPriceField;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.Field;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.Message;
import omi.cboe.dxeequities.binaryorderentry.boe3.v1_3.types.PrintOptions;

/**
 * Represents the OrderModifiedEuEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>Confirms that an order has been modified</p>
 */
public final class OrderModifiedEuEquitiesV implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 112;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Modified Eu Equities V";

    /**
     * Total number of messages received by the order handler which have not yet been acknowledged by the matching engine
     */
    private final InFlightField inFlight = new InFlightField();

    /**
     * The time the event occurred in the Cboe matching engine
     */
    private final TransactionTimeField transactionTime = new TransactionTimeField();

    /**
     * Firm that will clear the trade; if empty (all binary zero), a default is used
     */
    private final ClearingFirmField clearingFirm = new ClearingFirmField();

    /**
     * Day-unique ID chosen by the client
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * ClOrdID of the original order
     */
    private final OrigClOrdIdField origClOrdId = new OrigClOrdIdField();

    /**
     * Order type
     */
    private final OrdTypeField ordType = new OrdTypeField();

    /**
     * Whether the trade added or removed liquidity, or was routed to another market
     */
    private final BaseLiquidityIndicatorField baseLiquidityIndicator = new BaseLiquidityIndicatorField();

    /**
     * Order identifier supplied by Cboe
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * Alternative OrderID present on Cboe market data feeds, or OrderID of the contra side of a prevented match
     */
    private final SecondaryOrderIdField secondaryOrderId = new SecondaryOrderIdField();

    /**
     * Limit price, or an optional cap price for pegged orders
     */
    private final PriceField price = new PriceField();

    /**
     * Date and time (in UTC) that the order expires; required for GTD orders
     */
    private final ExpireTimeField expireTime = new ExpireTimeField();

    /**
     * Price the order is displayed at; zero when the order is not booked
     */
    private final DisplayPriceField displayPrice = new DisplayPriceField();

    /**
     * Price the order is working at; zero when the order is not booked
     */
    private final WorkingPriceField workingPrice = new WorkingPriceField();

    /**
     * Order quantity
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * Quantity still open for further execution; if zero, the order is complete
     */
    private final LeavesQtyField leavesQty = new LeavesQtyField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(inFlight, transactionTime, clearingFirm, clOrdId, origClOrdId, ordType, baseLiquidityIndicator, orderId, secondaryOrderId, price, expireTime, displayPrice, workingPrice, orderQty, leavesQty);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Total number of messages received by the order handler which have not yet been acknowledged by the matching engine
     *
     * @return the InFlight field
     */
    public InFlightField inFlight() {
        return inFlight;
    }

    /**
     * The time the event occurred in the Cboe matching engine
     *
     * @return the TransactionTime field
     */
    public TransactionTimeField transactionTime() {
        return transactionTime;
    }

    /**
     * Firm that will clear the trade; if empty (all binary zero), a default is used
     *
     * @return the ClearingFirm field
     */
    public ClearingFirmField clearingFirm() {
        return clearingFirm;
    }

    /**
     * Day-unique ID chosen by the client
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * ClOrdID of the original order
     *
     * @return the OrigClOrdId field
     */
    public OrigClOrdIdField origClOrdId() {
        return origClOrdId;
    }

    /**
     * Order type
     *
     * @return the OrdType field
     */
    public OrdTypeField ordType() {
        return ordType;
    }

    /**
     * Whether the trade added or removed liquidity, or was routed to another market
     *
     * @return the BaseLiquidityIndicator field
     */
    public BaseLiquidityIndicatorField baseLiquidityIndicator() {
        return baseLiquidityIndicator;
    }

    /**
     * Order identifier supplied by Cboe
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * Alternative OrderID present on Cboe market data feeds, or OrderID of the contra side of a prevented match
     *
     * @return the SecondaryOrderId field
     */
    public SecondaryOrderIdField secondaryOrderId() {
        return secondaryOrderId;
    }

    /**
     * Limit price, or an optional cap price for pegged orders
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Date and time (in UTC) that the order expires; required for GTD orders
     *
     * @return the ExpireTime field
     */
    public ExpireTimeField expireTime() {
        return expireTime;
    }

    /**
     * Price the order is displayed at; zero when the order is not booked
     *
     * @return the DisplayPrice field
     */
    public DisplayPriceField displayPrice() {
        return displayPrice;
    }

    /**
     * Price the order is working at; zero when the order is not booked
     *
     * @return the WorkingPrice field
     */
    public WorkingPriceField workingPrice() {
        return workingPrice;
    }

    /**
     * Order quantity
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * Quantity still open for further execution; if zero, the order is complete
     *
     * @return the LeavesQty field
     */
    public LeavesQtyField leavesQty() {
        return leavesQty;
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
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(transactionTime.value());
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
        if (!inFlight.parse(data, cursor)) {
            return false;
        }
        cursor += InFlightField.BYTE_LENGTH;
        if (!transactionTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionTimeField.BYTE_LENGTH;
        if (!clearingFirm.parse(data, cursor)) {
            return false;
        }
        cursor += ClearingFirmField.BYTE_LENGTH;
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!origClOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += OrigClOrdIdField.BYTE_LENGTH;
        if (!ordType.parse(data, cursor)) {
            return false;
        }
        cursor += OrdTypeField.BYTE_LENGTH;
        if (!baseLiquidityIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BaseLiquidityIndicatorField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!secondaryOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += SecondaryOrderIdField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!expireTime.parse(data, cursor)) {
            return false;
        }
        cursor += ExpireTimeField.BYTE_LENGTH;
        if (!displayPrice.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayPriceField.BYTE_LENGTH;
        if (!workingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += WorkingPriceField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        return leavesQty.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = inFlight.encode(data, cursor);
        cursor = transactionTime.encode(data, cursor);
        cursor = clearingFirm.encode(data, cursor);
        cursor = clOrdId.encode(data, cursor);
        cursor = origClOrdId.encode(data, cursor);
        cursor = ordType.encode(data, cursor);
        cursor = baseLiquidityIndicator.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = secondaryOrderId.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = expireTime.encode(data, cursor);
        cursor = displayPrice.encode(data, cursor);
        cursor = workingPrice.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = leavesQty.encode(data, cursor);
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
            case "InFlight" -> Optional.of(inFlight);
            case "TransactionTime" -> Optional.of(transactionTime);
            case "ClearingFirm" -> Optional.of(clearingFirm);
            case "ClOrdId" -> Optional.of(clOrdId);
            case "OrigClOrdId" -> Optional.of(origClOrdId);
            case "OrdType" -> Optional.of(ordType);
            case "BaseLiquidityIndicator" -> Optional.of(baseLiquidityIndicator);
            case "OrderId" -> Optional.of(orderId);
            case "SecondaryOrderId" -> Optional.of(secondaryOrderId);
            case "Price" -> Optional.of(price);
            case "ExpireTime" -> Optional.of(expireTime);
            case "DisplayPrice" -> Optional.of(displayPrice);
            case "WorkingPrice" -> Optional.of(workingPrice);
            case "OrderQty" -> Optional.of(orderQty);
            case "LeavesQty" -> Optional.of(leavesQty);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderModifiedEuEquitiesV message)) {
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
        if (!(other instanceof OrderModifiedEuEquitiesV message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
