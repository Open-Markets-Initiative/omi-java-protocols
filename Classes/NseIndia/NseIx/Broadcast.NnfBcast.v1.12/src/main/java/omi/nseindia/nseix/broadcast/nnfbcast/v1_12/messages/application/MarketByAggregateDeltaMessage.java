package omi.nseindia.nseix.broadcast.nnfbcast.v1_12.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.IdealPriceField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.MarketBuyPriceField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.MarketSellPriceField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.NoOfRecordsField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.fields.TokenField;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.groups.MbaDataEntry;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.groups.MbaDataList;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Field;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.Message;
import omi.nseindia.nseix.broadcast.nnfbcast.v1_12.types.PrintOptions;

/**
 * Represents the MarketByAggregateDeltaMessage message from the Broadcast protocol.
 *
 * <p>Broadcasts the market by aggregate figures for the exchange defined quantity or value points of a contract. Transaction Code names which</p>
 */
public final class MarketByAggregateDeltaMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 258;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Market By Aggregate Delta Message";

    /**
     * The number of entries that MbaData carries on the wire.
     */
    public static final int MBA_DATA_COUNT = 5;

    /**
     * Token number of the security, unique for a symbol and series
     */
    private final TokenField token = new TokenField();

    /**
     * Number of contract records
     */
    private final NoOfRecordsField noOfRecords = new NoOfRecordsField();

    /**
     * Best buy price for the contract
     */
    private final MarketBuyPriceField marketBuyPrice = new MarketBuyPriceField();

    /**
     * Best sell price for the contract
     */
    private final MarketSellPriceField marketSellPrice = new MarketSellPriceField();

    /**
     * Average of the best bid and ask prices
     */
    private final IdealPriceField idealPrice = new IdealPriceField();

    /**
     * MBA_DATA
     */
    private final MbaDataList mbaData = new MbaDataList(MBA_DATA_COUNT);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(token, noOfRecords, marketBuyPrice, marketSellPrice, idealPrice);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Token number of the security, unique for a symbol and series
     *
     * @return the Token field
     */
    public TokenField token() {
        return token;
    }

    /**
     * Number of contract records
     *
     * @return the NoOfRecords field
     */
    public NoOfRecordsField noOfRecords() {
        return noOfRecords;
    }

    /**
     * Best buy price for the contract
     *
     * @return the MarketBuyPrice field
     */
    public MarketBuyPriceField marketBuyPrice() {
        return marketBuyPrice;
    }

    /**
     * Best sell price for the contract
     *
     * @return the MarketSellPrice field
     */
    public MarketSellPriceField marketSellPrice() {
        return marketSellPrice;
    }

    /**
     * Average of the best bid and ask prices
     *
     * @return the IdealPrice field
     */
    public IdealPriceField idealPrice() {
        return idealPrice;
    }

    /**
     * MBA_DATA
     *
     * <p>This list always holds 5 entries: replace one with {@code set}, or set the values of those it holds.</p>
     *
     * @return the MbaData entries
     */
    public MbaDataList mbaData() {
        return mbaData;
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
        if (!token.parse(data, cursor)) {
            return false;
        }
        cursor += TokenField.BYTE_LENGTH;
        if (!noOfRecords.parse(data, cursor)) {
            return false;
        }
        cursor += NoOfRecordsField.BYTE_LENGTH;
        if (!marketBuyPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MarketBuyPriceField.BYTE_LENGTH;
        if (!marketSellPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MarketSellPriceField.BYTE_LENGTH;
        if (!idealPrice.parse(data, cursor)) {
            return false;
        }
        cursor += IdealPriceField.BYTE_LENGTH;
        if (!mbaData.parse(data, cursor, end, MBA_DATA_COUNT)) {
            return false;
        }
        cursor += mbaData.byteLength();

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = token.encode(data, cursor);
        cursor = noOfRecords.encode(data, cursor);
        cursor = marketBuyPrice.encode(data, cursor);
        cursor = marketSellPrice.encode(data, cursor);
        cursor = idealPrice.encode(data, cursor);
        cursor = mbaData.encode(data, cursor);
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
        mbaData.clear();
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
        return mbaData.isRecognized();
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
        if (!mbaData.isValid()) {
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
        if (!token.isDecoded()) {
            return Optional.of(token);
        }
        if (!noOfRecords.isDecoded()) {
            return Optional.of(noOfRecords);
        }
        if (!marketBuyPrice.isDecoded()) {
            return Optional.of(marketBuyPrice);
        }
        if (!marketSellPrice.isDecoded()) {
            return Optional.of(marketSellPrice);
        }
        if (!idealPrice.isDecoded()) {
            return Optional.of(idealPrice);
        }
        if (!mbaData.isDecoded()) {
            return mbaData.failedEntry().flatMap(MbaDataEntry::failedAt);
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
            case "Token" -> Optional.of(token);
            case "NoOfRecords" -> Optional.of(noOfRecords);
            case "MarketBuyPrice" -> Optional.of(marketBuyPrice);
            case "MarketSellPrice" -> Optional.of(marketSellPrice);
            case "IdealPrice" -> Optional.of(idealPrice);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MarketByAggregateDeltaMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(mbaData.diffFields(message.mbaData));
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
            mbaData.toFormattedString(builder, options);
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
        mbaData.toFormattedString(builder, nested);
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
        if (!(other instanceof MarketByAggregateDeltaMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && mbaData.equals(message.mbaData);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, mbaData);
    }
}
