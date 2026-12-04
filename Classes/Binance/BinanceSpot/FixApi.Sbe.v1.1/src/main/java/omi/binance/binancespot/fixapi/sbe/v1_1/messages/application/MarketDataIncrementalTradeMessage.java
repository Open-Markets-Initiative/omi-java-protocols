package omi.binance.binancespot.fixapi.sbe.v1_1.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.PriceExponentField;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.QtyExponentField;
import omi.binance.binancespot.fixapi.sbe.v1_1.fields.TransactTimeField;
import omi.binance.binancespot.fixapi.sbe.v1_1.structs.MarketDataIncrementalTradeMessageMDEntriesGroups;
import omi.binance.binancespot.fixapi.sbe.v1_1.structs.Symbol;
import omi.binance.binancespot.fixapi.sbe.v1_1.types.Field;
import omi.binance.binancespot.fixapi.sbe.v1_1.types.Message;
import omi.binance.binancespot.fixapi.sbe.v1_1.types.PrintOptions;

/**
 * Represents the MarketDataIncrementalTradeMessage message from the FixApi protocol.
 *
 * <p>MarketDataIncrementalTradeMessage</p>
 */
public final class MarketDataIncrementalTradeMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 17;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Market Data Incremental Trade Message";

    /**
     * TransactTime
     */
    private final TransactTimeField transactTime = new TransactTimeField();

    /**
     * PriceExponent
     */
    private final PriceExponentField priceExponent = new PriceExponentField();

    /**
     * QtyExponent
     */
    private final QtyExponentField qtyExponent = new QtyExponentField();

    /**
     * MDEntries Block
     */
    private final MarketDataIncrementalTradeMessageMDEntriesGroups marketDataIncrementalTradeMessageMDEntriesGroups = new MarketDataIncrementalTradeMessageMDEntriesGroups();

    /**
     * Symbol data struct
     */
    private final Symbol symbol = new Symbol();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(transactTime), List.<Field>of(priceExponent), List.<Field>of(qtyExponent), symbol.fields()).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * TransactTime
     *
     * @return the TransactTime field
     */
    public TransactTimeField transactTime() {
        return transactTime;
    }

    /**
     * PriceExponent
     *
     * @return the PriceExponent field
     */
    public PriceExponentField priceExponent() {
        return priceExponent;
    }

    /**
     * QtyExponent
     *
     * @return the QtyExponent field
     */
    public QtyExponentField qtyExponent() {
        return qtyExponent;
    }

    /**
     * MDEntries Block
     *
     * @return the MarketDataIncrementalTradeMessageMDEntriesGroups record
     */
    public MarketDataIncrementalTradeMessageMDEntriesGroups marketDataIncrementalTradeMessageMDEntriesGroups() {
        return marketDataIncrementalTradeMessageMDEntriesGroups;
    }

    /**
     * Symbol data struct
     *
     * @return the Symbol record
     */
    public Symbol symbol() {
        return symbol;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + marketDataIncrementalTradeMessageMDEntriesGroups.byteLength() - MarketDataIncrementalTradeMessageMDEntriesGroups.MINIMUM_BYTE_LENGTH + symbol.byteLength() - Symbol.MINIMUM_BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!transactTime.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeField.BYTE_LENGTH;
        if (!priceExponent.parse(data, cursor)) {
            return false;
        }
        cursor += PriceExponentField.BYTE_LENGTH;
        if (!qtyExponent.parse(data, cursor)) {
            return false;
        }
        cursor += QtyExponentField.BYTE_LENGTH;
        if (!marketDataIncrementalTradeMessageMDEntriesGroups.parseFrom(data, cursor, end - 1)) {
            return false;
        }
        cursor += marketDataIncrementalTradeMessageMDEntriesGroups.byteLength();
        if (end - cursor < 1) {
            return false;
        }
        if (!symbol.parseFrom(data, cursor, end)) {
            return false;
        }
        cursor += symbol.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = transactTime.encode(data, cursor);
        cursor = priceExponent.encode(data, cursor);
        cursor = qtyExponent.encode(data, cursor);
        cursor = marketDataIncrementalTradeMessageMDEntriesGroups.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        marketDataIncrementalTradeMessageMDEntriesGroups.clear();
        symbol.clear();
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
            if (field != symbol.symbolLength() && !field.isRecognized()) {
                return false;
            }
        }
        return marketDataIncrementalTradeMessageMDEntriesGroups.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != symbol.symbolLength() && !field.isValid()) {
                return false;
            }
        }
        if (!marketDataIncrementalTradeMessageMDEntriesGroups.isValid()) {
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
        if (!transactTime.isDecoded()) {
            return Optional.of(transactTime);
        }
        if (!priceExponent.isDecoded()) {
            return Optional.of(priceExponent);
        }
        if (!qtyExponent.isDecoded()) {
            return Optional.of(qtyExponent);
        }
        if (!marketDataIncrementalTradeMessageMDEntriesGroups.isDecoded()) {
            return marketDataIncrementalTradeMessageMDEntriesGroups.failedAt();
        }
        if (!symbol.isDecoded()) {
            return symbol.failedAt();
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
            case "TransactTime" -> Optional.of(transactTime);
            case "PriceExponent" -> Optional.of(priceExponent);
            case "QtyExponent" -> Optional.of(qtyExponent);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MarketDataIncrementalTradeMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(marketDataIncrementalTradeMessageMDEntriesGroups.diffFields(message.marketDataIncrementalTradeMessageMDEntriesGroups));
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
            marketDataIncrementalTradeMessageMDEntriesGroups.toFormattedString(builder, options);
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
        marketDataIncrementalTradeMessageMDEntriesGroups.toFormattedString(builder, nested);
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
        if (!(other instanceof MarketDataIncrementalTradeMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && marketDataIncrementalTradeMessageMDEntriesGroups.equals(message.marketDataIncrementalTradeMessageMDEntriesGroups);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, marketDataIncrementalTradeMessageMDEntriesGroups);
    }
}
