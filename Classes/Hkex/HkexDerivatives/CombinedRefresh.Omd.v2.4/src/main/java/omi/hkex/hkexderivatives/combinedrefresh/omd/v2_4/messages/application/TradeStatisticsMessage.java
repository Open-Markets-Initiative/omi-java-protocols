package omi.hkex.hkexderivatives.combinedrefresh.omd.v2_4.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v2_4.fields.BlockTradeTurnoverField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v2_4.fields.HighPriceField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v2_4.fields.LastPriceField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v2_4.fields.LowPriceField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v2_4.fields.OpenPriceField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v2_4.fields.OrderbookIdField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v2_4.fields.SessionField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v2_4.fields.TurnoverField;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v2_4.types.Field;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v2_4.types.Message;
import omi.hkex.hkexderivatives.combinedrefresh.omd.v2_4.types.PrintOptions;

/**
 * Represents the TradeStatisticsMessage message from the CombinedRefresh protocol.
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
    private static final int[] PADDING = { 53, 3 };

    /**
     * Uniquely identifies an instrument available for trading
     */
    private final OrderbookIdField orderbookId = new OrderbookIdField();

    /**
     * Last Traded Price
     */
    private final LastPriceField lastPrice = new LastPriceField();

    /**
     * Session indicator used to distinguish between the T and T+1 sessions
     */
    private final SessionField session = new SessionField();

    /**
     * Price of the first committed Trade in the instrument during the respective Session
     */
    private final OpenPriceField openPrice = new OpenPriceField();

    /**
     * Highest price of normal trades in the session
     */
    private final HighPriceField highPrice = new HighPriceField();

    /**
     * Lowest price of normal trades in the session
     */
    private final LowPriceField lowPrice = new LowPriceField();

    /**
     * Total turnover of block trades for the respective Session
     */
    private final BlockTradeTurnoverField blockTradeTurnover = new BlockTradeTurnoverField();

    /**
     * Cumulative turnover for the respective Session
     */
    private final TurnoverField turnover = new TurnoverField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(orderbookId, lastPrice, session, openPrice, highPrice, lowPrice, blockTradeTurnover, turnover);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Uniquely identifies an instrument available for trading
     *
     * @return the OrderbookId field
     */
    public OrderbookIdField orderbookId() {
        return orderbookId;
    }

    /**
     * Last Traded Price
     *
     * @return the LastPrice field
     */
    public LastPriceField lastPrice() {
        return lastPrice;
    }

    /**
     * Session indicator used to distinguish between the T and T+1 sessions
     *
     * @return the Session field
     */
    public SessionField session() {
        return session;
    }

    /**
     * Price of the first committed Trade in the instrument during the respective Session
     *
     * @return the OpenPrice field
     */
    public OpenPriceField openPrice() {
        return openPrice;
    }

    /**
     * Highest price of normal trades in the session
     *
     * @return the HighPrice field
     */
    public HighPriceField highPrice() {
        return highPrice;
    }

    /**
     * Lowest price of normal trades in the session
     *
     * @return the LowPrice field
     */
    public LowPriceField lowPrice() {
        return lowPrice;
    }

    /**
     * Total turnover of block trades for the respective Session
     *
     * @return the BlockTradeTurnover field
     */
    public BlockTradeTurnoverField blockTradeTurnover() {
        return blockTradeTurnover;
    }

    /**
     * Cumulative turnover for the respective Session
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
        if (!lastPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LastPriceField.BYTE_LENGTH;
        if (!session.parse(data, cursor)) {
            return false;
        }
        cursor += SessionField.BYTE_LENGTH;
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
        if (!blockTradeTurnover.parse(data, cursor)) {
            return false;
        }
        cursor += BlockTradeTurnoverField.BYTE_LENGTH;
        if (!turnover.parse(data, cursor)) {
            return false;
        }
        cursor += TurnoverField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = orderbookId.encode(data, cursor);
        cursor = lastPrice.encode(data, cursor);
        cursor = session.encode(data, cursor);
        cursor = openPrice.encode(data, cursor);
        cursor = highPrice.encode(data, cursor);
        cursor = lowPrice.encode(data, cursor);
        cursor = blockTradeTurnover.encode(data, cursor);
        cursor = turnover.encode(data, cursor);
        if (buffer != null && buffer.length >= 56) {
            System.arraycopy(buffer, 53, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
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
            case "LastPrice" -> Optional.of(lastPrice);
            case "Session" -> Optional.of(session);
            case "OpenPrice" -> Optional.of(openPrice);
            case "HighPrice" -> Optional.of(highPrice);
            case "LowPrice" -> Optional.of(lowPrice);
            case "BlockTradeTurnover" -> Optional.of(blockTradeTurnover);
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
