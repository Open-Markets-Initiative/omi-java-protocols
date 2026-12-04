package omi.jse.itac.marketdata.mitch.v4_07.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.jse.itac.marketdata.mitch.v4_07.fields.ActionField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.InstrumentIdField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.MarketOrderQuantityField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.NanosecondField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.PriceField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.QuantityField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.ReserveFieldField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.SideField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.SplitsField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.SubBookFlagsField;
import omi.jse.itac.marketdata.mitch.v4_07.types.Field;
import omi.jse.itac.marketdata.mitch.v4_07.types.Message;
import omi.jse.itac.marketdata.mitch.v4_07.types.PrintOptions;

/**
 * Represents the TopOfBookMessage message from the MarketData protocol.
 *
 * <p>Disseminates the best price on one side of an instrument for recipients that do not maintain an order by order book.</p>
 */
public final class TopOfBookMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Top Of Book Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 29, 2 };

    /**
     * Nanoseconds since the last Time message.
     */
    private final NanosecondField nanosecond = new NanosecondField();

    /**
     * Instrument the request relates to. Contains only spaces if it does not relate to an instrument and the Segment field is populated.
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Reserved for future use.
     */
    private final ReserveFieldField reserveField = new ReserveFieldField();

    /**
     * Order books a message relates to, as a bitmask. The document labels this field Sub Book, the same label it gives the single valued order book code on the trade and statistics messages; the two are different encodings. Bit 0 is the rightmost bit of the byte.
     */
    private final SubBookFlagsField subBookFlags = new SubBookFlagsField();

    /**
     * Whether the update revises or removes the price level.
     */
    private final ActionField action = new ActionField();

    /**
     * Whether the order is a buy or a sell.
     */
    private final SideField side = new SideField();

    /**
     * Limit price of the order.
     */
    private final PriceField price = new PriceField();

    /**
     * Displayed quantity of the order.
     */
    private final QuantityField quantity = new QuantityField();

    /**
     * Cumulative visible size of market orders.
     */
    private final MarketOrderQuantityField marketOrderQuantity = new MarketOrderQuantityField();

    /**
     * Cumulative visible orders at the best price, including all market orders during auctions. Zero on a delete action.
     */
    private final SplitsField splits = new SplitsField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanosecond, instrumentId, reserveField, subBookFlags, action, side, price, quantity, marketOrderQuantity, splits);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds since the last Time message.
     *
     * @return the Nanosecond field
     */
    public NanosecondField nanosecond() {
        return nanosecond;
    }

    /**
     * Instrument the request relates to. Contains only spaces if it does not relate to an instrument and the Segment field is populated.
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Reserved for future use.
     *
     * @return the ReserveField field
     */
    public ReserveFieldField reserveField() {
        return reserveField;
    }

    /**
     * Order books a message relates to, as a bitmask. The document labels this field Sub Book, the same label it gives the single valued order book code on the trade and statistics messages; the two are different encodings. Bit 0 is the rightmost bit of the byte.
     *
     * @return the SubBookFlags field
     */
    public SubBookFlagsField subBookFlags() {
        return subBookFlags;
    }

    /**
     * Whether the update revises or removes the price level.
     *
     * @return the Action field
     */
    public ActionField action() {
        return action;
    }

    /**
     * Whether the order is a buy or a sell.
     *
     * @return the Side field
     */
    public SideField side() {
        return side;
    }

    /**
     * Limit price of the order.
     *
     * @return the Price field
     */
    public PriceField price() {
        return price;
    }

    /**
     * Displayed quantity of the order.
     *
     * @return the Quantity field
     */
    public QuantityField quantity() {
        return quantity;
    }

    /**
     * Cumulative visible size of market orders.
     *
     * @return the MarketOrderQuantity field
     */
    public MarketOrderQuantityField marketOrderQuantity() {
        return marketOrderQuantity;
    }

    /**
     * Cumulative visible orders at the best price, including all market orders during auctions. Zero on a delete action.
     *
     * @return the Splits field
     */
    public SplitsField splits() {
        return splits;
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
        if (!nanosecond.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!reserveField.parse(data, cursor)) {
            return false;
        }
        cursor += ReserveFieldField.BYTE_LENGTH;
        if (!subBookFlags.parse(data, cursor)) {
            return false;
        }
        cursor += SubBookFlagsField.BYTE_LENGTH;
        if (!action.parse(data, cursor)) {
            return false;
        }
        cursor += ActionField.BYTE_LENGTH;
        if (!side.parse(data, cursor)) {
            return false;
        }
        cursor += SideField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!quantity.parse(data, cursor)) {
            return false;
        }
        cursor += QuantityField.BYTE_LENGTH;
        if (!marketOrderQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MarketOrderQuantityField.BYTE_LENGTH;
        cursor += 2; // padding
        return splits.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = nanosecond.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = reserveField.encode(data, cursor);
        cursor = subBookFlags.encode(data, cursor);
        cursor = action.encode(data, cursor);
        cursor = side.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = quantity.encode(data, cursor);
        cursor = marketOrderQuantity.encode(data, cursor);
        if (buffer != null && buffer.length >= 31) {
            System.arraycopy(buffer, 29, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = splits.encode(data, cursor);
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
            case "Nanosecond" -> Optional.of(nanosecond);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "ReserveField" -> Optional.of(reserveField);
            case "SubBookFlags" -> Optional.of(subBookFlags);
            case "Action" -> Optional.of(action);
            case "Side" -> Optional.of(side);
            case "Price" -> Optional.of(price);
            case "Quantity" -> Optional.of(quantity);
            case "MarketOrderQuantity" -> Optional.of(marketOrderQuantity);
            case "Splits" -> Optional.of(splits);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof TopOfBookMessage message)) {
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
        if (!(other instanceof TopOfBookMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
