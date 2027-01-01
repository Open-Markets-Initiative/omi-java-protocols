package omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.ClosingPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.HighPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.LowPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.OpenPriceField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.StIndicatorField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.TotalBuyQuantityDoubleField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.fields.TotalSellQuantityDoubleField;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.groups.StMbpInfoEntry;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.groups.StMbpInfoList;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.structs.StInteractiveMboData;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.Field;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.Message;
import omi.nseindia.nsefo.broadcast.nnfbcast.v9_51.types.PrintOptions;

/**
 * Represents the MarketByOrderAndMarketByPriceMessage message from the Broadcast protocol.
 *
 * <p>Broadcasts the order book of a contract, order by order and aggregated by price</p>
 */
public final class MarketByOrderAndMarketByPriceMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 369;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Market By Order And Market By Price Message";

    /**
     * The number of entries that StMbpInfo carries on the wire.
     */
    public static final int ST_MBP_INFO_COUNT = 10;

    /**
     * Total quantity on the buy side
     */
    private final TotalBuyQuantityDoubleField totalBuyQuantityDouble = new TotalBuyQuantityDoubleField();

    /**
     * Total quantity on the sell side
     */
    private final TotalSellQuantityDoubleField totalSellQuantityDouble = new TotalSellQuantityDoubleField();

    /**
     * Side and last trade direction indicators
     */
    private final StIndicatorField stIndicator = new StIndicatorField();

    /**
     * Closing price
     */
    private final ClosingPriceField closingPrice = new ClosingPriceField();

    /**
     * Opening price
     */
    private final OpenPriceField openPrice = new OpenPriceField();

    /**
     * Highest price
     */
    private final HighPriceField highPrice = new HighPriceField();

    /**
     * Lowest price
     */
    private final LowPriceField lowPrice = new LowPriceField();

    /**
     * ST_MBP_INFO
     */
    private final StMbpInfoList stMbpInfo = new StMbpInfoList(ST_MBP_INFO_COUNT);

    /**
     * ST_INTERACTIVE_MBO_DATA
     */
    private final StInteractiveMboData stInteractiveMboData = new StInteractiveMboData();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(totalBuyQuantityDouble, totalSellQuantityDouble, stIndicator, closingPrice, openPrice, highPrice, lowPrice);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Total quantity on the buy side
     *
     * @return the TotalBuyQuantityDouble field
     */
    public TotalBuyQuantityDoubleField totalBuyQuantityDouble() {
        return totalBuyQuantityDouble;
    }

    /**
     * Total quantity on the sell side
     *
     * @return the TotalSellQuantityDouble field
     */
    public TotalSellQuantityDoubleField totalSellQuantityDouble() {
        return totalSellQuantityDouble;
    }

    /**
     * Side and last trade direction indicators
     *
     * @return the StIndicator field
     */
    public StIndicatorField stIndicator() {
        return stIndicator;
    }

    /**
     * Closing price
     *
     * @return the ClosingPrice field
     */
    public ClosingPriceField closingPrice() {
        return closingPrice;
    }

    /**
     * Opening price
     *
     * @return the OpenPrice field
     */
    public OpenPriceField openPrice() {
        return openPrice;
    }

    /**
     * Highest price
     *
     * @return the HighPrice field
     */
    public HighPriceField highPrice() {
        return highPrice;
    }

    /**
     * Lowest price
     *
     * @return the LowPrice field
     */
    public LowPriceField lowPrice() {
        return lowPrice;
    }

    /**
     * ST_MBP_INFO
     *
     * <p>This list always holds 10 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the StMbpInfo entries
     */
    public StMbpInfoList stMbpInfo() {
        return stMbpInfo;
    }

    /**
     * ST_INTERACTIVE_MBO_DATA
     *
     * @return the StInteractiveMboData record
     */
    public StInteractiveMboData stInteractiveMboData() {
        return stInteractiveMboData;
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
        if (!stInteractiveMboData.parseFrom(data, cursor, end - 134)) {
            return false;
        }
        cursor += stInteractiveMboData.byteLength();
        if (!stMbpInfo.parse(data, cursor, end - 34, ST_MBP_INFO_COUNT)) {
            return false;
        }
        cursor += stMbpInfo.byteLength();
        if (!totalBuyQuantityDouble.parse(data, cursor)) {
            return false;
        }
        cursor += TotalBuyQuantityDoubleField.BYTE_LENGTH;
        if (!totalSellQuantityDouble.parse(data, cursor)) {
            return false;
        }
        cursor += TotalSellQuantityDoubleField.BYTE_LENGTH;
        if (!stIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += StIndicatorField.BYTE_LENGTH;
        if (!closingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceField.BYTE_LENGTH;
        if (!openPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OpenPriceField.BYTE_LENGTH;
        if (!highPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighPriceField.BYTE_LENGTH;
        return lowPrice.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = stInteractiveMboData.encode(data, cursor);
        cursor = stMbpInfo.encode(data, cursor);
        cursor = totalBuyQuantityDouble.encode(data, cursor);
        cursor = totalSellQuantityDouble.encode(data, cursor);
        cursor = stIndicator.encode(data, cursor);
        cursor = closingPrice.encode(data, cursor);
        cursor = openPrice.encode(data, cursor);
        cursor = highPrice.encode(data, cursor);
        cursor = lowPrice.encode(data, cursor);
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
        stInteractiveMboData.clear();
        stMbpInfo.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        if (!stInteractiveMboData.isRecognized()) {
            return false;
        }
        return stMbpInfo.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        if (!stInteractiveMboData.isValid()) {
            return false;
        }
        if (!stMbpInfo.isValid()) {
            return false;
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
        if (!stInteractiveMboData.isDecoded()) {
            return stInteractiveMboData.failedAt();
        }
        if (!stMbpInfo.isDecoded()) {
            return stMbpInfo.failedEntry().flatMap(StMbpInfoEntry::failedAt);
        }
        if (!totalBuyQuantityDouble.isDecoded()) {
            return Optional.of(totalBuyQuantityDouble);
        }
        if (!totalSellQuantityDouble.isDecoded()) {
            return Optional.of(totalSellQuantityDouble);
        }
        if (!stIndicator.isDecoded()) {
            return Optional.of(stIndicator);
        }
        if (!closingPrice.isDecoded()) {
            return Optional.of(closingPrice);
        }
        if (!openPrice.isDecoded()) {
            return Optional.of(openPrice);
        }
        if (!highPrice.isDecoded()) {
            return Optional.of(highPrice);
        }
        if (!lowPrice.isDecoded()) {
            return Optional.of(lowPrice);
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
            case "TotalBuyQuantityDouble" -> Optional.of(totalBuyQuantityDouble);
            case "TotalSellQuantityDouble" -> Optional.of(totalSellQuantityDouble);
            case "StIndicator" -> Optional.of(stIndicator);
            case "ClosingPrice" -> Optional.of(closingPrice);
            case "OpenPrice" -> Optional.of(openPrice);
            case "HighPrice" -> Optional.of(highPrice);
            case "LowPrice" -> Optional.of(lowPrice);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MarketByOrderAndMarketByPriceMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(stInteractiveMboData.diffFields(message.stInteractiveMboData));
        changed.addAll(stMbpInfo.diffFields(message.stMbpInfo));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            stInteractiveMboData.toFormattedString(builder, options);
            builder.append(", ");
            stMbpInfo.toFormattedString(builder, options);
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
        stInteractiveMboData.toFormattedString(builder, nested);
        stMbpInfo.toFormattedString(builder, nested);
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
        if (!(other instanceof MarketByOrderAndMarketByPriceMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && stInteractiveMboData.equals(message.stInteractiveMboData) && stMbpInfo.equals(message.stMbpInfo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, stInteractiveMboData, stMbpInfo);
    }
}
