package omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.BrokerNumberField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.OrderIdField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.OrderSideField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.PriceField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.PriorityTimeStampField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.SymbolField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.TradingSystemTimeStampField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.VolumeField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.Field;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.Message;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.PrintOptions;

/**
 * Represents the OrderPriceTimeAssignedMessage message from the QuantumFeedLevel2Recovery protocol.
 */
public final class OrderPriceTimeAssignedMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'R';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Order Price Time Assigned Message";

    /**
     * A Unique Alphanumeric Identifier For A Security
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * An Exchange Assigned Public Number Uniquely Identifying A Participating Organization
     */
    private final BrokerNumberField brokerNumber = new BrokerNumberField();

    /**
     * Market Side Of An Order
     */
    private final OrderSideField orderSide = new OrderSideField();

    /**
     * Public Numeric Identifier Assigned To An Order By The Trading System
     */
    private final OrderIdField orderId = new OrderIdField();

    /**
     * The Price In A Valid Currency
     */
    private final PriceField price = new PriceField();

    /**
     * The Quantity Of Shares For An Order Or Fill
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Time Stamp Assigned By The Trading Engine To Specify Time Priority Of An Order Orders Are Sequenced In The Order Book Based On Symbol Price And Priority Time Stamp
     */
    private final PriorityTimeStampField priorityTimeStamp = new PriorityTimeStampField();

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     */
    private final TradingSystemTimeStampField tradingSystemTimeStamp = new TradingSystemTimeStampField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbol, brokerNumber, orderSide, orderId, price, volume, priorityTimeStamp, tradingSystemTimeStamp);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A Unique Alphanumeric Identifier For A Security
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * An Exchange Assigned Public Number Uniquely Identifying A Participating Organization
     *
     * @return the BrokerNumber field
     */
    public BrokerNumberField brokerNumber() {
        return brokerNumber;
    }

    /**
     * Market Side Of An Order
     *
     * @return the OrderSide field
     */
    public OrderSideField orderSide() {
        return orderSide;
    }

    /**
     * Public Numeric Identifier Assigned To An Order By The Trading System
     *
     * @return the OrderId field
     */
    public OrderIdField orderId() {
        return orderId;
    }

    /**
     * The Price In A Valid Currency
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * The Quantity Of Shares For An Order Or Fill
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Time Stamp Assigned By The Trading Engine To Specify Time Priority Of An Order Orders Are Sequenced In The Order Book Based On Symbol Price And Priority Time Stamp
     *
     * @return the PriorityTimeStamp field
     */
    public PriorityTimeStampField priorityTimeStamp() {
        return priorityTimeStamp;
    }

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     *
     * @return the TradingSystemTimeStamp field
     */
    public TradingSystemTimeStampField tradingSystemTimeStamp() {
        return tradingSystemTimeStamp;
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
        return Optional.ofNullable(tradingSystemTimeStamp.value());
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
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!brokerNumber.parse(data, cursor)) {
            return false;
        }
        cursor += BrokerNumberField.BYTE_LENGTH;
        if (!orderSide.parse(data, cursor)) {
            return false;
        }
        cursor += OrderSideField.BYTE_LENGTH;
        if (!orderId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderIdField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!priorityTimeStamp.parse(data, cursor)) {
            return false;
        }
        cursor += PriorityTimeStampField.BYTE_LENGTH;
        return tradingSystemTimeStamp.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbol.encode(data, cursor);
        cursor = brokerNumber.encode(data, cursor);
        cursor = orderSide.encode(data, cursor);
        cursor = orderId.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = priorityTimeStamp.encode(data, cursor);
        cursor = tradingSystemTimeStamp.encode(data, cursor);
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
            case "Symbol" -> Optional.of(symbol);
            case "BrokerNumber" -> Optional.of(brokerNumber);
            case "OrderSide" -> Optional.of(orderSide);
            case "OrderId" -> Optional.of(orderId);
            case "Price" -> Optional.of(price);
            case "Volume" -> Optional.of(volume);
            case "PriorityTimeStamp" -> Optional.of(priorityTimeStamp);
            case "TradingSystemTimeStamp" -> Optional.of(tradingSystemTimeStamp);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OrderPriceTimeAssignedMessage message)) {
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
        if (!(other instanceof OrderPriceTimeAssignedMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
