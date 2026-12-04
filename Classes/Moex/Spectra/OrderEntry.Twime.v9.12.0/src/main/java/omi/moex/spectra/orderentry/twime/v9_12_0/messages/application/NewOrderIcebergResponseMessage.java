package omi.moex.spectra.orderentry.twime.v9_12_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.ClOrdIdField;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.ClOrdLinkIdField;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.ComplianceIdField;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.DisplayOrderIdField;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.DisplayQtyField;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.DisplayVarianceQtyField;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.ExpireDateField;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.Flags2Field;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.FlagsField;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.OrderIdField;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.OrderQtyField;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.PriceField;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.SecurityIdField;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.SideField;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.TimestampField;
import omi.moex.spectra.orderentry.twime.v9_12_0.fields.TradingSessionIdField;
import omi.moex.spectra.orderentry.twime.v9_12_0.types.Field;
import omi.moex.spectra.orderentry.twime.v9_12_0.types.Message;
import omi.moex.spectra.orderentry.twime.v9_12_0.types.PrintOptions;

/**
 * Represents the NewOrderIcebergResponseMessage message from the OrderEntry protocol.
 *
 * <p>NewOrderIcebergResponseMessage</p>
 */
public final class NewOrderIcebergResponseMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 90;

    /**
     * This message's declared name.
     */
    public static final String NAME = "New Order Iceberg Response Message";

    /**
     * ClOrdID
     */
    private final ClOrdIdField clOrdId = new ClOrdIdField();

    /**
     * Timestamp
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * ExpireDate
     */
    private final ExpireDateField expireDate = new ExpireDateField();

    /**
     * OrderID
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * DisplayOrderID
     */
    private final DisplayOrderIdField displayOrderId = new DisplayOrderIdField();

    /**
     * FlagsSet bit set
     */
    private final FlagsField flags = new FlagsField();

    /**
     * Flags2Set bit set
     */
    private final Flags2Field flags2 = new Flags2Field();

    /**
     * Price
     */
    private final PriceField price = new PriceField();

    /**
     * SecurityID
     */
    private final SecurityIdField securityId = new SecurityIdField();

    /**
     * OrderQty
     */
    private final OrderQtyField orderQty = new OrderQtyField();

    /**
     * DisplayQty
     */
    private final DisplayQtyField displayQty = new DisplayQtyField();

    /**
     * DisplayVarianceQty
     */
    private final DisplayVarianceQtyField displayVarianceQty = new DisplayVarianceQtyField();

    /**
     * TradingSessionID
     */
    private final TradingSessionIdField tradingSessionId = new TradingSessionIdField();

    /**
     * ClOrdLinkID
     */
    private final ClOrdLinkIdField clOrdLinkId = new ClOrdLinkIdField();

    /**
     * Side
     */
    private final SideField side = new SideField();

    /**
     * ComplianceID
     */
    private final ComplianceIdField complianceId = new ComplianceIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(clOrdId, timestampField, expireDate, orderId, displayOrderId, flags, flags2, price, securityId, orderQty, displayQty, displayVarianceQty, tradingSessionId, clOrdLinkId, side, complianceId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * ClOrdID
     *
     * @return the ClOrdId field
     */
    public ClOrdIdField clOrdId() {
        return clOrdId;
    }

    /**
     * Timestamp
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * ExpireDate
     *
     * @return the ExpireDate field
     */
    public ExpireDateField expireDate() {
        return expireDate;
    }

    /**
     * OrderID
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * DisplayOrderID
     *
     * @return the DisplayOrderId field
     */
    public DisplayOrderIdField displayOrderId() {
        return displayOrderId;
    }

    /**
     * FlagsSet bit set
     *
     * @return the Flags field
     */
    public FlagsField flags() {
        return flags;
    }

    /**
     * Flags2Set bit set
     *
     * @return the Flags2 field
     */
    public Flags2Field flags2() {
        return flags2;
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
     * SecurityID
     *
     * @return the SecurityId field
     */
    public SecurityIdField securityId() {
        return securityId;
    }

    /**
     * OrderQty
     *
     * @return the OrderQty field
     */
    public OrderQtyField orderQty() {
        return orderQty;
    }

    /**
     * DisplayQty
     *
     * @return the DisplayQty field
     */
    public DisplayQtyField displayQty() {
        return displayQty;
    }

    /**
     * DisplayVarianceQty
     *
     * @return the DisplayVarianceQty field
     */
    public DisplayVarianceQtyField displayVarianceQty() {
        return displayVarianceQty;
    }

    /**
     * TradingSessionID
     *
     * @return the TradingSessionId field
     */
    public TradingSessionIdField tradingSessionId() {
        return tradingSessionId;
    }

    /**
     * ClOrdLinkID
     *
     * @return the ClOrdLinkId field
     */
    public ClOrdLinkIdField clOrdLinkId() {
        return clOrdLinkId;
    }

    /**
     * Side
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * ComplianceID
     *
     * @return the ComplianceId field
     */
    public ComplianceIdField complianceId() {
        return complianceId;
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
        return Optional.ofNullable(timestampField.value());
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
        if (!clOrdId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdIdField.BYTE_LENGTH;
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!expireDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpireDateField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!displayOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayOrderIdField.BYTE_LENGTH;
        if (!flags.parse(data, cursor)) {
            return false;
        }
        cursor += FlagsField.BYTE_LENGTH;
        if (!flags2.parse(data, cursor)) {
            return false;
        }
        cursor += Flags2Field.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!securityId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityIdField.BYTE_LENGTH;
        if (!orderQty.parse(data, cursor)) {
            return false;
        }
        cursor += OrderQtyField.BYTE_LENGTH;
        if (!displayQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayQtyField.BYTE_LENGTH;
        if (!displayVarianceQty.parse(data, cursor)) {
            return false;
        }
        cursor += DisplayVarianceQtyField.BYTE_LENGTH;
        if (!tradingSessionId.parse(data, cursor)) {
            return false;
        }
        cursor += TradingSessionIdField.BYTE_LENGTH;
        if (!clOrdLinkId.parse(data, cursor)) {
            return false;
        }
        cursor += ClOrdLinkIdField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        return complianceId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = clOrdId.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = expireDate.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = displayOrderId.encode(data, cursor);
        cursor = flags.encode(data, cursor);
        cursor = flags2.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = securityId.encode(data, cursor);
        cursor = orderQty.encode(data, cursor);
        cursor = displayQty.encode(data, cursor);
        cursor = displayVarianceQty.encode(data, cursor);
        cursor = tradingSessionId.encode(data, cursor);
        cursor = clOrdLinkId.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = complianceId.encode(data, cursor);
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
            case "ClOrdId" -> Optional.of(clOrdId);
            case "Timestamp" -> Optional.of(timestampField);
            case "ExpireDate" -> Optional.of(expireDate);
            case "OrderId" -> Optional.of(orderId);
            case "DisplayOrderId" -> Optional.of(displayOrderId);
            case "Flags" -> Optional.of(flags);
            case "Flags2" -> Optional.of(flags2);
            case "Price" -> Optional.of(price);
            case "SecurityId" -> Optional.of(securityId);
            case "OrderQty" -> Optional.of(orderQty);
            case "DisplayQty" -> Optional.of(displayQty);
            case "DisplayVarianceQty" -> Optional.of(displayVarianceQty);
            case "TradingSessionId" -> Optional.of(tradingSessionId);
            case "ClOrdLinkId" -> Optional.of(clOrdLinkId);
            case "Side" -> Optional.of(side);
            case "ComplianceId" -> Optional.of(complianceId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof NewOrderIcebergResponseMessage message)) {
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
        if (!(other instanceof NewOrderIcebergResponseMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
