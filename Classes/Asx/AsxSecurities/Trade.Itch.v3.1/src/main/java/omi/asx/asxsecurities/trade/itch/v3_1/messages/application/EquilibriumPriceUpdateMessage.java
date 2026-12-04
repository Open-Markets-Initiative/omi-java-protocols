package omi.asx.asxsecurities.trade.itch.v3_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.asx.asxsecurities.trade.itch.v3_1.fields.AskQuantityField;
import omi.asx.asxsecurities.trade.itch.v3_1.fields.BestAskPriceField;
import omi.asx.asxsecurities.trade.itch.v3_1.fields.BestAskQuantityField;
import omi.asx.asxsecurities.trade.itch.v3_1.fields.BestBidPriceField;
import omi.asx.asxsecurities.trade.itch.v3_1.fields.BestBidQuantityField;
import omi.asx.asxsecurities.trade.itch.v3_1.fields.BidQuantityField;
import omi.asx.asxsecurities.trade.itch.v3_1.fields.EquilibriumPriceField;
import omi.asx.asxsecurities.trade.itch.v3_1.fields.NanosecondsField;
import omi.asx.asxsecurities.trade.itch.v3_1.fields.OrderBookIdField;
import omi.asx.asxsecurities.trade.itch.v3_1.types.Field;
import omi.asx.asxsecurities.trade.itch.v3_1.types.Message;
import omi.asx.asxsecurities.trade.itch.v3_1.types.PrintOptions;

/**
 * Represents the EquilibriumPriceUpdateMessage message from the Trade protocol.
 *
 * <p>This message is used when auctions occur. The message provides the changes in equilibrium (auction) price. Note that subtracting the Ask Quantity from the Bid Quantity will yield the Surplus Volume.</p>
 */
public final class EquilibriumPriceUpdateMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'Z';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Equilibrium Price Update Message";

    /**
     * Nanoseconds portion of the timestamp.
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * Denotes the primary identifier of an order book (instrument).
     */
    private final OrderBookIdField orderBookId = new OrderBookIdField();

    /**
     * Total Bid Quantity available for execution.
     */
    private final BidQuantityField bidQuantity = new BidQuantityField();

    /**
     * Total Ask Quantity available for execution.
     */
    private final AskQuantityField askQuantity = new AskQuantityField();

    /**
     * The price at which matching will occur.
     */
    private final EquilibriumPriceField equilibriumPrice = new EquilibriumPriceField();

    /**
     * Best Bid Price.
     */
    private final BestBidPriceField bestBidPrice = new BestBidPriceField();

    /**
     * Best Ask Price.
     */
    private final BestAskPriceField bestAskPrice = new BestAskPriceField();

    /**
     * Quantity at Best Bid Price.
     */
    private final BestBidQuantityField bestBidQuantity = new BestBidQuantityField();

    /**
     * Quantity at Best Ask Price.
     */
    private final BestAskQuantityField bestAskQuantity = new BestAskQuantityField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, orderBookId, bidQuantity, askQuantity, equilibriumPrice, bestBidPrice, bestAskPrice, bestBidQuantity, bestAskQuantity);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds portion of the timestamp.
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * Denotes the primary identifier of an order book (instrument).
     *
     * @return the OrderBookId field
     */
    public OrderBookIdField orderBookId() {
        return orderBookId;
    }

    /**
     * Total Bid Quantity available for execution.
     *
     * @return the BidQuantity field
     */
    public BidQuantityField bidQuantity() {
        return bidQuantity;
    }

    /**
     * Total Ask Quantity available for execution.
     *
     * @return the AskQuantity field
     */
    public AskQuantityField askQuantity() {
        return askQuantity;
    }

    /**
     * The price at which matching will occur.
     *
     * @return the EquilibriumPrice field
     */
    public EquilibriumPriceField equilibriumPrice() {
        return equilibriumPrice;
    }

    /**
     * Best Bid Price.
     *
     * @return the BestBidPrice field
     */
    public BestBidPriceField bestBidPrice() {
        return bestBidPrice;
    }

    /**
     * Best Ask Price.
     *
     * @return the BestAskPrice field
     */
    public BestAskPriceField bestAskPrice() {
        return bestAskPrice;
    }

    /**
     * Quantity at Best Bid Price.
     *
     * @return the BestBidQuantity field
     */
    public BestBidQuantityField bestBidQuantity() {
        return bestBidQuantity;
    }

    /**
     * Quantity at Best Ask Price.
     *
     * @return the BestAskQuantity field
     */
    public BestAskQuantityField bestAskQuantity() {
        return bestAskQuantity;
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
        if (!nanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondsField.BYTE_LENGTH;
        if (!orderBookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderBookIdField.BYTE_LENGTH;
        if (!bidQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BidQuantityField.BYTE_LENGTH;
        if (!askQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += AskQuantityField.BYTE_LENGTH;
        if (!equilibriumPrice.parse(data, cursor)) {
            return false;
        }
        cursor += EquilibriumPriceField.BYTE_LENGTH;
        if (!bestBidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BestBidPriceField.BYTE_LENGTH;
        if (!bestAskPrice.parse(data, cursor)) {
            return false;
        }
        cursor += BestAskPriceField.BYTE_LENGTH;
        if (!bestBidQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += BestBidQuantityField.BYTE_LENGTH;
        return bestAskQuantity.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = orderBookId.encode(data, cursor);
        cursor = bidQuantity.encode(data, cursor);
        cursor = askQuantity.encode(data, cursor);
        cursor = equilibriumPrice.encode(data, cursor);
        cursor = bestBidPrice.encode(data, cursor);
        cursor = bestAskPrice.encode(data, cursor);
        cursor = bestBidQuantity.encode(data, cursor);
        cursor = bestAskQuantity.encode(data, cursor);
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
            case "OrderBookId" -> Optional.of(orderBookId);
            case "BidQuantity" -> Optional.of(bidQuantity);
            case "AskQuantity" -> Optional.of(askQuantity);
            case "EquilibriumPrice" -> Optional.of(equilibriumPrice);
            case "BestBidPrice" -> Optional.of(bestBidPrice);
            case "BestAskPrice" -> Optional.of(bestAskPrice);
            case "BestBidQuantity" -> Optional.of(bestBidQuantity);
            case "BestAskQuantity" -> Optional.of(bestAskQuantity);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof EquilibriumPriceUpdateMessage message)) {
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
        if (!(other instanceof EquilibriumPriceUpdateMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
