package omi.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.HighPriceField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.LastAuctionPriceField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.LastPriceField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.LastQuantityField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.LowPriceField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.NumberOfTradesField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.OpenPriceField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.OrderBookIdField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.ReportedTradesTurnoverQuantityField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TimestampNanosecondsField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TrendIndicatorField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TurnoverQuantityField;
import omi.asx.asxsecurities.mdf.itch.v1_0.fields.TurnoverValueField;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Field;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.Message;
import omi.asx.asxsecurities.mdf.itch.v1_0.types.PrintOptions;

/**
 * Represents the TradeStatisticsMessage message from the Mdf protocol.
 *
 * <p>Publishes Trade Statistics per Orderbook ID for the current Trading Day.</p>
 */
public final class TradeStatisticsMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'I';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 89;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Statistics Message";

    /**
     * Nanoseconds portion of the timestamp.
     */
    private final TimestampNanosecondsField timestampNanoseconds = new TimestampNanosecondsField();

    /**
     * Denotes the primary identifier of an order book.
     */
    private final OrderBookIdField orderBookId = new OrderBookIdField();

    /**
     * Open price of the Order Book.
     */
    private final OpenPriceField openPrice = new OpenPriceField();

    /**
     * Highest price of the Order Book during the current day.
     */
    private final HighPriceField highPrice = new HighPriceField();

    /**
     * Lowest price of the Order Book during the current day.
     */
    private final LowPriceField lowPrice = new LowPriceField();

    /**
     * Last Traded price
     */
    private final LastPriceField lastPrice = new LastPriceField();

    /**
     * Last Auction price
     */
    private final LastAuctionPriceField lastAuctionPrice = new LastAuctionPriceField();

    /**
     * Quantity of last trade
     */
    private final LastQuantityField lastQuantity = new LastQuantityField();

    /**
     * Calculated as sum of Traded Quantity. Includes Reported Trades Quantity.
     */
    private final TurnoverQuantityField turnoverQuantity = new TurnoverQuantityField();

    /**
     * Calculated as sum of Reported Trades Quantity.
     */
    private final ReportedTradesTurnoverQuantityField reportedTradesTurnoverQuantity = new ReportedTradesTurnoverQuantityField();

    /**
     * Calculated as sum of Traded Price * Traded Quantity.
     */
    private final TurnoverValueField turnoverValue = new TurnoverValueField();

    /**
     * The total number of trades.
     */
    private final NumberOfTradesField numberOfTrades = new NumberOfTradesField();

    /**
     * Trend indicator
     */
    private final TrendIndicatorField trendIndicator = new TrendIndicatorField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampNanoseconds, orderBookId, openPrice, highPrice, lowPrice, lastPrice, lastAuctionPrice, lastQuantity, turnoverQuantity, reportedTradesTurnoverQuantity, turnoverValue, numberOfTrades, trendIndicator);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds portion of the timestamp.
     *
     * @return the TimestampNanoseconds field
     */
    public TimestampNanosecondsField timestampNanoseconds() {
        return timestampNanoseconds;
    }

    /**
     * Denotes the primary identifier of an order book.
     *
     * @return the OrderBookId field
     */
    public OrderBookIdField orderBookId() {
        return orderBookId;
    }

    /**
     * Open price of the Order Book.
     *
     * @return the OpenPrice field
     */
    public OpenPriceField openPrice() {
        return openPrice;
    }

    /**
     * Highest price of the Order Book during the current day.
     *
     * @return the HighPrice field
     */
    public HighPriceField highPrice() {
        return highPrice;
    }

    /**
     * Lowest price of the Order Book during the current day.
     *
     * @return the LowPrice field
     */
    public LowPriceField lowPrice() {
        return lowPrice;
    }

    /**
     * Last Traded price
     *
     * @return the LastPrice field
     */
    public LastPriceField lastPrice() {
        return lastPrice;
    }

    /**
     * Last Auction price
     *
     * @return the LastAuctionPrice field
     */
    public LastAuctionPriceField lastAuctionPrice() {
        return lastAuctionPrice;
    }

    /**
     * Quantity of last trade
     *
     * @return the LastQuantity field
     */
    public LastQuantityField lastQuantity() {
        return lastQuantity;
    }

    /**
     * Calculated as sum of Traded Quantity. Includes Reported Trades Quantity.
     *
     * @return the TurnoverQuantity field
     */
    public TurnoverQuantityField turnoverQuantity() {
        return turnoverQuantity;
    }

    /**
     * Calculated as sum of Reported Trades Quantity.
     *
     * @return the ReportedTradesTurnoverQuantity field
     */
    public ReportedTradesTurnoverQuantityField reportedTradesTurnoverQuantity() {
        return reportedTradesTurnoverQuantity;
    }

    /**
     * Calculated as sum of Traded Price * Traded Quantity.
     *
     * @return the TurnoverValue field
     */
    public TurnoverValueField turnoverValue() {
        return turnoverValue;
    }

    /**
     * The total number of trades.
     *
     * @return the NumberOfTrades field
     */
    public NumberOfTradesField numberOfTrades() {
        return numberOfTrades;
    }

    /**
     * Trend indicator
     *
     * @return the TrendIndicator field
     */
    public TrendIndicatorField trendIndicator() {
        return trendIndicator;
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
        if (!timestampNanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampNanosecondsField.BYTE_LENGTH;
        if (!orderBookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderBookIdField.BYTE_LENGTH;
        if (!openPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OpenPriceField.BYTE_LENGTH;
        if (!highPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighPriceField.BYTE_LENGTH;
        if (!lowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowPriceField.BYTE_LENGTH;
        if (!lastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastPriceField.BYTE_LENGTH;
        if (!lastAuctionPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastAuctionPriceField.BYTE_LENGTH;
        if (!lastQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += LastQuantityField.BYTE_LENGTH;
        if (!turnoverQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += TurnoverQuantityField.BYTE_LENGTH;
        if (!reportedTradesTurnoverQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += ReportedTradesTurnoverQuantityField.BYTE_LENGTH;
        if (!turnoverValue.parse(data, cursor)) {
            return false;
        }
        cursor += TurnoverValueField.BYTE_LENGTH;
        if (!numberOfTrades.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfTradesField.BYTE_LENGTH;
        return trendIndicator.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampNanoseconds.encode(data, cursor);
        cursor = orderBookId.encode(data, cursor);
        cursor = openPrice.encode(data, cursor);
        cursor = highPrice.encode(data, cursor);
        cursor = lowPrice.encode(data, cursor);
        cursor = lastPrice.encode(data, cursor);
        cursor = lastAuctionPrice.encode(data, cursor);
        cursor = lastQuantity.encode(data, cursor);
        cursor = turnoverQuantity.encode(data, cursor);
        cursor = reportedTradesTurnoverQuantity.encode(data, cursor);
        cursor = turnoverValue.encode(data, cursor);
        cursor = numberOfTrades.encode(data, cursor);
        cursor = trendIndicator.encode(data, cursor);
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
            case "TimestampNanoseconds" -> Optional.of(timestampNanoseconds);
            case "OrderBookId" -> Optional.of(orderBookId);
            case "OpenPrice" -> Optional.of(openPrice);
            case "HighPrice" -> Optional.of(highPrice);
            case "LowPrice" -> Optional.of(lowPrice);
            case "LastPrice" -> Optional.of(lastPrice);
            case "LastAuctionPrice" -> Optional.of(lastAuctionPrice);
            case "LastQuantity" -> Optional.of(lastQuantity);
            case "TurnoverQuantity" -> Optional.of(turnoverQuantity);
            case "ReportedTradesTurnoverQuantity" -> Optional.of(reportedTradesTurnoverQuantity);
            case "TurnoverValue" -> Optional.of(turnoverValue);
            case "NumberOfTrades" -> Optional.of(numberOfTrades);
            case "TrendIndicator" -> Optional.of(trendIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TradeStatisticsMessage message)) {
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
        if (!(other instanceof TradeStatisticsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
