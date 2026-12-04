package omi.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.ActionTypeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.AggregatedVolumeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.LinkIdField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.NumberOrdersField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.OrderDateField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.OrderIdField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.OrderOriginField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.OrderPriorityDateField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.OrderPriorityMicroSecsField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.OrderPriorityTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.OrderTypeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PriceField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.PriceScaleCodeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SideField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceSeqNumField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SourceTimeMicroSecsField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SymbolIndexField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.SystemIdField;
import omi.qse.qsecash.marketdata.xdp.v2_6.fields.VolumeField;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Field;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.Message;
import omi.qse.qsecash.marketdata.xdp.v2_6.types.PrintOptions;

/**
 * Represents the OrderUpdateMarketSheetMessage message from the MarketData protocol.
 *
 * <p>An Order Update message carries a single order of the market sheet, so that the order book of an instrument may be rebuilt and maintained.</p>
 */
public final class OrderUpdateMarketSheetMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 60;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Update Market Sheet Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 59, 1 };

    /**
     * UTP-MD proprietary identification of the instrument
     */
    private final SymbolIndexField symbolIndex = new SymbolIndexField();

    /**
     * This field specifies the message generation time
     */
    private final SourceTimeField sourceTime = new SourceTimeField();

    /**
     * This field specifies the sequence number assigned by the source system to this message
     */
    private final SourceSeqNumField sourceSeqNum = new SourceSeqNumField();

    /**
     * Price of the trade (To be calculated with the PriceScaleCode)
     */
    private final PriceField price = new PriceField();

    /**
     * Total quantity at the price of the current order
     */
    private final AggregatedVolumeField aggregatedVolume = new AggregatedVolumeField();

    /**
     * Number of shares transacted in this trade
     */
    private final VolumeField volume = new VolumeField();

    /**
     * The LinkID identifies a unique transaction in the matching and allows you to correlate execution reports and quotes to the last sale
     */
    private final LinkIdField linkId = new LinkIdField();

    /**
     * Identifies the uniqueness of the order, when combined with OrderDate
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * The ID of the originating Exchange/System of the message
     */
    private final SystemIdField systemId = new SystemIdField();

    /**
     * Number of micro seconds to be combined with SourceTime
     */
    private final SourceTimeMicroSecsField sourceTimeMicroSecs = new SourceTimeMicroSecsField();

    /**
     * Number of orders in the Book at the price of the current order
     */
    private final NumberOrdersField numberOrders = new NumberOrdersField();

    /**
     * Indicates the side of the order
     */
    private final SideField side = new SideField();

    /**
     * Type of Order
     */
    private final OrderTypeField orderType = new OrderTypeField();

    /**
     * This field identifies why the volume (size) at the (current order) price was modified
     */
    private final ActionTypeField actionType = new ActionTypeField();

    /**
     * To be combined with IMPrice
     */
    private final PriceScaleCodeField priceScaleCode = new PriceScaleCodeField();

    /**
     * Date of order (YYYYMMDD)
     */
    private final OrderDateField orderDate = new OrderDateField();

    /**
     * Date giving the priority of the order (YYYYMMDD)
     */
    private final OrderPriorityDateField orderPriorityDate = new OrderPriorityDateField();

    /**
     * Time giving the priority of the order (HHMMSSsss)
     */
    private final OrderPriorityTimeField orderPriorityTime = new OrderPriorityTimeField();

    /**
     * Number of micro seconds in the current millisecond
     */
    private final OrderPriorityMicroSecsField orderPriorityMicroSecs = new OrderPriorityMicroSecsField();

    /**
     * QATAR EXCHANGE ONLY: Order Origin (so that the FIFO-Origin priority can be determined)
     */
    private final OrderOriginField orderOrigin = new OrderOriginField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbolIndex, sourceTime, sourceSeqNum, price, aggregatedVolume, volume, linkId, orderId, systemId, sourceTimeMicroSecs, numberOrders, side, orderType, actionType, priceScaleCode, orderDate, orderPriorityDate, orderPriorityTime, orderPriorityMicroSecs, orderOrigin);

    private byte[] buffer;

    private boolean decoded;

    /**
     * UTP-MD proprietary identification of the instrument
     *
     * @return the SymbolIndex field
     */
    public SymbolIndexField symbolIndex() {
        return symbolIndex;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the SourceTime field
     */
    public SourceTimeField sourceTime() {
        return sourceTime;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the SourceSeqNum field
     */
    public SourceSeqNumField sourceSeqNum() {
        return sourceSeqNum;
    }

    /**
     * Price of the trade (To be calculated with the PriceScaleCode)
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Total quantity at the price of the current order
     *
     * @return the AggregatedVolume field
     */
    public AggregatedVolumeField aggregatedVolume() {
        return aggregatedVolume;
    }

    /**
     * Number of shares transacted in this trade
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * The LinkID identifies a unique transaction in the matching and allows you to correlate execution reports and quotes to the last sale
     *
     * @return the LinkId field
     */
    public LinkIdField linkId() {
        return linkId;
    }

    /**
     * Identifies the uniqueness of the order, when combined with OrderDate
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the SystemId field
     */
    public SystemIdField systemId() {
        return systemId;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the SourceTimeMicroSecs field
     */
    public SourceTimeMicroSecsField sourceTimeMicroSecs() {
        return sourceTimeMicroSecs;
    }

    /**
     * Number of orders in the Book at the price of the current order
     *
     * @return the NumberOrders field
     */
    public NumberOrdersField numberOrders() {
        return numberOrders;
    }

    /**
     * Indicates the side of the order
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Type of Order
     *
     * @return the OrderType field
     */
    public OrderTypeField orderType() {
        return orderType;
    }

    /**
     * This field identifies why the volume (size) at the (current order) price was modified
     *
     * @return the ActionType field
     */
    public ActionTypeField actionType() {
        return actionType;
    }

    /**
     * To be combined with IMPrice
     *
     * @return the PriceScaleCode field
     */
    public PriceScaleCodeField priceScaleCode() {
        return priceScaleCode;
    }

    /**
     * Date of order (YYYYMMDD)
     *
     * @return the OrderDate field
     */
    public OrderDateField orderDate() {
        return orderDate;
    }

    /**
     * Date giving the priority of the order (YYYYMMDD)
     *
     * @return the OrderPriorityDate field
     */
    public OrderPriorityDateField orderPriorityDate() {
        return orderPriorityDate;
    }

    /**
     * Time giving the priority of the order (HHMMSSsss)
     *
     * @return the OrderPriorityTime field
     */
    public OrderPriorityTimeField orderPriorityTime() {
        return orderPriorityTime;
    }

    /**
     * Number of micro seconds in the current millisecond
     *
     * @return the OrderPriorityMicroSecs field
     */
    public OrderPriorityMicroSecsField orderPriorityMicroSecs() {
        return orderPriorityMicroSecs;
    }

    /**
     * QATAR EXCHANGE ONLY: Order Origin (so that the FIFO-Origin priority can be determined)
     *
     * @return the OrderOrigin field
     */
    public OrderOriginField orderOrigin() {
        return orderOrigin;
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
        if (!symbolIndex.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolIndexField.BYTE_LENGTH;
        if (!sourceTime.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeField.BYTE_LENGTH;
        if (!sourceSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += SourceSeqNumField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!aggregatedVolume.parse(data, cursor)) {
            return false;
        }
        cursor += AggregatedVolumeField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!linkId.parse(data, cursor)) {
            return false;
        }
        cursor += LinkIdField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!systemId.parse(data, cursor)) {
            return false;
        }
        cursor += SystemIdField.BYTE_LENGTH;
        if (!sourceTimeMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += SourceTimeMicroSecsField.BYTE_LENGTH;
        if (!numberOrders.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOrdersField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!orderType.parse(data, cursor)) {
            return false;
        }
        cursor += OrderTypeField.BYTE_LENGTH;
        if (!actionType.parse(data, cursor)) {
            return false;
        }
        cursor += ActionTypeField.BYTE_LENGTH;
        if (!priceScaleCode.parse(data, cursor)) {
            return false;
        }
        cursor += PriceScaleCodeField.BYTE_LENGTH;
        if (!orderDate.parse(data, cursor)) {
            return false;
        }
        cursor += OrderDateField.BYTE_LENGTH;
        if (!orderPriorityDate.parse(data, cursor)) {
            return false;
        }
        cursor += OrderPriorityDateField.BYTE_LENGTH;
        if (!orderPriorityTime.parse(data, cursor)) {
            return false;
        }
        cursor += OrderPriorityTimeField.BYTE_LENGTH;
        if (!orderPriorityMicroSecs.parse(data, cursor)) {
            return false;
        }
        cursor += OrderPriorityMicroSecsField.BYTE_LENGTH;
        if (!orderOrigin.parse(data, cursor)) {
            return false;
        }
        cursor += OrderOriginField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbolIndex.encode(data, cursor);
        cursor = sourceTime.encode(data, cursor);
        cursor = sourceSeqNum.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = aggregatedVolume.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = linkId.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = systemId.encode(data, cursor);
        cursor = sourceTimeMicroSecs.encode(data, cursor);
        cursor = numberOrders.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = orderType.encode(data, cursor);
        cursor = actionType.encode(data, cursor);
        cursor = priceScaleCode.encode(data, cursor);
        cursor = orderDate.encode(data, cursor);
        cursor = orderPriorityDate.encode(data, cursor);
        cursor = orderPriorityTime.encode(data, cursor);
        cursor = orderPriorityMicroSecs.encode(data, cursor);
        cursor = orderOrigin.encode(data, cursor);
        if (buffer != null && buffer.length >= 60) {
            System.arraycopy(buffer, 59, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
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
            case "SymbolIndex" -> Optional.of(symbolIndex);
            case "SourceTime" -> Optional.of(sourceTime);
            case "SourceSeqNum" -> Optional.of(sourceSeqNum);
            case "Price" -> Optional.of(price);
            case "AggregatedVolume" -> Optional.of(aggregatedVolume);
            case "Volume" -> Optional.of(volume);
            case "LinkId" -> Optional.of(linkId);
            case "OrderId" -> Optional.of(orderId);
            case "SystemId" -> Optional.of(systemId);
            case "SourceTimeMicroSecs" -> Optional.of(sourceTimeMicroSecs);
            case "NumberOrders" -> Optional.of(numberOrders);
            case "Side" -> Optional.of(side);
            case "OrderType" -> Optional.of(orderType);
            case "ActionType" -> Optional.of(actionType);
            case "PriceScaleCode" -> Optional.of(priceScaleCode);
            case "OrderDate" -> Optional.of(orderDate);
            case "OrderPriorityDate" -> Optional.of(orderPriorityDate);
            case "OrderPriorityTime" -> Optional.of(orderPriorityTime);
            case "OrderPriorityMicroSecs" -> Optional.of(orderPriorityMicroSecs);
            case "OrderOrigin" -> Optional.of(orderOrigin);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderUpdateMarketSheetMessage message)) {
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
        if (!(other instanceof OrderUpdateMarketSheetMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
