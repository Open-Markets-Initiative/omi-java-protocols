package omi.nseindia.nseix.recovery.tbt.v1_4.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseix.recovery.tbt.v1_4.fields.BuyOrderIdField;
import omi.nseindia.nseix.recovery.tbt.v1_4.fields.SellOrderIdField;
import omi.nseindia.nseix.recovery.tbt.v1_4.fields.TimestampField;
import omi.nseindia.nseix.recovery.tbt.v1_4.fields.TokenField;
import omi.nseindia.nseix.recovery.tbt.v1_4.fields.TradePriceField;
import omi.nseindia.nseix.recovery.tbt.v1_4.fields.TradeQuantityField;
import omi.nseindia.nseix.recovery.tbt.v1_4.types.Field;
import omi.nseindia.nseix.recovery.tbt.v1_4.types.Message;
import omi.nseindia.nseix.recovery.tbt.v1_4.types.PrintOptions;

/**
 * Represents the TradeMessage message from the Recovery protocol.
 *
 * <p>Sent whenever an order in the order book gets executed fully or partially (section 6.2). Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored; both are never zero at the same time.</p>
 */
public final class TradeMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'T';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Message";

    /**
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Day Unique Order Reference Number for Buy-Side Order
     */
    private final BuyOrderIdField buyOrderId = new BuyOrderIdField();

    /**
     * Day Unique Order Reference Number for Sell-Side Order
     */
    private final SellOrderIdField sellOrderId = new SellOrderIdField();

    /**
     * Unique Contract Identifier
     */
    private final TokenField token = new TokenField();

    /**
     * Trade Price (In cents), at which the trade took place, in multiples of the tick size; divided by 10000 for converting into USD
     */
    private final TradePriceField tradePrice = new TradePriceField();

    /**
     * Trade Quantity
     */
    private final TradeQuantityField tradeQuantity = new TradeQuantityField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, buyOrderId, sellOrderId, token, tradePrice, tradeQuantity);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Day Unique Order Reference Number for Buy-Side Order
     *
     * @return the BuyOrderId field
     */
    public BuyOrderIdField buyOrderId() {
        return buyOrderId;
    }

    /**
     * Day Unique Order Reference Number for Sell-Side Order
     *
     * @return the SellOrderId field
     */
    public SellOrderIdField sellOrderId() {
        return sellOrderId;
    }

    /**
     * Unique Contract Identifier
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Trade Price (In cents), at which the trade took place, in multiples of the tick size; divided by 10000 for converting into USD
     *
     * @return the TradePrice field
     */
    public TradePriceField tradePrice() {
        return tradePrice;
    }

    /**
     * Trade Quantity
     *
     * @return the TradeQuantity field
     */
    public TradeQuantityField tradeQuantity() {
        return tradeQuantity;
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
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!buyOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += BuyOrderIdField.BYTE_LENGTH;
        if (!sellOrderId.parse(data, cursor)) {
            return false;
        }
        cursor += SellOrderIdField.BYTE_LENGTH;
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!tradePrice.parse(data, cursor)) {
            return false;
        }
        cursor += TradePriceField.BYTE_LENGTH;
        return tradeQuantity.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = buyOrderId.encode(data, cursor);
        cursor = sellOrderId.encode(data, cursor);
        cursor = token.encode(data, cursor);
        cursor = tradePrice.encode(data, cursor);
        cursor = tradeQuantity.encode(data, cursor);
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
            case "Timestamp" -> Optional.of(timestampField);
            case "BuyOrderId" -> Optional.of(buyOrderId);
            case "SellOrderId" -> Optional.of(sellOrderId);
            case "Token" -> Optional.of(token);
            case "TradePrice" -> Optional.of(tradePrice);
            case "TradeQuantity" -> Optional.of(tradeQuantity);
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
