package omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.fields.DealCountField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.fields.DealSourceField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.fields.HighField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.fields.LowField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.fields.OpenField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.fields.OrderbookIdField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.fields.PriceField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.fields.SessionField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.fields.StatisticsAggregateQuantityField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.fields.TradeReportVolumeField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.fields.TurnoverField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.Field;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.Message;
import omi.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.PrintOptions;

/**
 * Represents the TradeStatisticsMessage message from the CombinedRetrans protocol.
 *
 * <p>Trade information for completed deals</p>
 */
public final class TradeStatisticsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Trade Statistics Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 10, 2, 32, 4 };

    /**
     * Uniquely identifies a series
     */
    private final OrderbookIdField orderbookId = new OrderbookIdField();

    /**
     * Price
     */
    private final PriceField price = new PriceField();

    /**
     * Deal Source of the last trade
     */
    private final DealSourceField dealSource = new DealSourceField();

    /**
     * Session
     */
    private final SessionField session = new SessionField();

    /**
     * Volume – total within the latest
     */
    private final StatisticsAggregateQuantityField statisticsAggregateQuantity = new StatisticsAggregateQuantityField();

    /**
     * Price of the first committed
     */
    private final OpenField open = new OpenField();

    /**
     * Highest price paid for the series calculated after all trades
     */
    private final HighField high = new HighField();

    /**
     * Lowest price paid for the series trades, trades cancellations
     */
    private final LowField low = new LowField();

    /**
     * Total volume of reported trades
     */
    private final TradeReportVolumeField tradeReportVolume = new TradeReportVolumeField();

    /**
     * Deal Count of the current business
     */
    private final DealCountField dealCount = new DealCountField();

    /**
     * Turnover of the current business day up to the close of the session
     */
    private final TurnoverField turnover = new TurnoverField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orderbookId, price, dealSource, session, statisticsAggregateQuantity, open, high, low, tradeReportVolume, dealCount, turnover);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Uniquely identifies a series
     *
     * @return the OrderbookId field
     */
    public OrderbookIdField orderbookId() {
        return orderbookId;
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
     * Deal Source of the last trade
     *
     * @return the DealSource field
     */
    public DealSourceField dealSource() {
        return dealSource;
    }

    /**
     * Session
     *
     * @return the Session field
     */
    public SessionField session() {
        return session;
    }

    /**
     * Volume – total within the latest
     *
     * @return the StatisticsAggregateQuantity field
     */
    public StatisticsAggregateQuantityField statisticsAggregateQuantity() {
        return statisticsAggregateQuantity;
    }

    /**
     * Price of the first committed
     *
     * @return the Open field
     */
    public OpenField open() {
        return open;
    }

    /**
     * Highest price paid for the series calculated after all trades
     *
     * @return the High field
     */
    public HighField high() {
        return high;
    }

    /**
     * Lowest price paid for the series trades, trades cancellations
     *
     * @return the Low field
     */
    public LowField low() {
        return low;
    }

    /**
     * Total volume of reported trades
     *
     * @return the TradeReportVolume field
     */
    public TradeReportVolumeField tradeReportVolume() {
        return tradeReportVolume;
    }

    /**
     * Deal Count of the current business
     *
     * @return the DealCount field
     */
    public DealCountField dealCount() {
        return dealCount;
    }

    /**
     * Turnover of the current business day up to the close of the session
     *
     * @return the Turnover field
     */
    public TurnoverField turnover() {
        return turnover;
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
        if (!orderbookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderbookIdField.BYTE_LENGTH;
        if (!price.parse(data, cursor)) {
            return false;
        }
        cursor += PriceField.BYTE_LENGTH;
        if (!dealSource.parse(data, cursor)) {
            return false;
        }
        cursor += DealSourceField.BYTE_LENGTH;
        if (!session.parse(data, cursor)) {
            return false;
        }
        cursor += SessionField.BYTE_LENGTH;
        cursor += 2; // padding
        if (!statisticsAggregateQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += StatisticsAggregateQuantityField.BYTE_LENGTH;
        if (!open.parse(data, cursor)) {
            return false;
        }
        cursor += OpenField.BYTE_LENGTH;
        if (!high.parse(data, cursor)) {
            return false;
        }
        cursor += HighField.BYTE_LENGTH;
        if (!low.parse(data, cursor)) {
            return false;
        }
        cursor += LowField.BYTE_LENGTH;
        cursor += 4; // padding
        if (!tradeReportVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TradeReportVolumeField.BYTE_LENGTH;
        if (!dealCount.parse(data, cursor)) {
            return false;
        }
        cursor += DealCountField.BYTE_LENGTH;
        return turnover.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orderbookId.encode(data, cursor);
        cursor = price.encode(data, cursor);
        cursor = dealSource.encode(data, cursor);
        cursor = session.encode(data, cursor);
        if (buffer != null && buffer.length >= 12) {
            System.arraycopy(buffer, 10, data, cursor, 2); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 2, (byte) 0); // padding
        }
        cursor += 2;
        cursor = statisticsAggregateQuantity.encode(data, cursor);
        cursor = open.encode(data, cursor);
        cursor = high.encode(data, cursor);
        cursor = low.encode(data, cursor);
        if (buffer != null && buffer.length >= 36) {
            System.arraycopy(buffer, 32, data, cursor, 4); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 4, (byte) 0); // padding
        }
        cursor += 4;
        cursor = tradeReportVolume.encode(data, cursor);
        cursor = dealCount.encode(data, cursor);
        cursor = turnover.encode(data, cursor);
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
            case "OrderbookId" -> Optional.of(orderbookId);
            case "Price" -> Optional.of(price);
            case "DealSource" -> Optional.of(dealSource);
            case "Session" -> Optional.of(session);
            case "StatisticsAggregateQuantity" -> Optional.of(statisticsAggregateQuantity);
            case "Open" -> Optional.of(open);
            case "High" -> Optional.of(high);
            case "Low" -> Optional.of(low);
            case "TradeReportVolume" -> Optional.of(tradeReportVolume);
            case "DealCount" -> Optional.of(dealCount);
            case "Turnover" -> Optional.of(turnover);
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
