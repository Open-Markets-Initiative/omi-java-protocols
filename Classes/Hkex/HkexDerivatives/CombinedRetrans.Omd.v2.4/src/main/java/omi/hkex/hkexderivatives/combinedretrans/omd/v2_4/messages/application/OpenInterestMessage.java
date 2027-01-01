package omi.hkex.hkexderivatives.combinedretrans.omd.v2_4.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_4.fields.DayIndicatorField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_4.fields.GrossOiField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_4.fields.NetOiField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_4.fields.OrderbookIdField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_4.fields.SettlementPriceField;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_4.types.Field;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_4.types.Message;
import omi.hkex.hkexderivatives.combinedretrans.omd.v2_4.types.PrintOptions;

/**
 * Represents the OpenInterestMessage message from the CombinedRetrans protocol.
 *
 * <p>Issued to show the Previous Day settlement price and open interest</p>
 */
public final class OpenInterestMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Open Interest Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 2, 6 };

    /**
     * Session indicator used to distinguish between the previous and current business days for Settlement, GrossOI and NetOI
     */
    private final DayIndicatorField dayIndicator = new DayIndicatorField();

    /**
     * Uniquely identifies an instrument available for trading
     */
    private final OrderbookIdField orderbookId = new OrderbookIdField();

    /**
     * If DayIndicator = 1, Settlement Price determined after the T session of the previous business day; if DayIndicator = 0, Settlement Price determined after the T session of the current business day
     */
    private final SettlementPriceField settlementPrice = new SettlementPriceField();

    /**
     * If DayIndicator = 1, Gross Open Interest right before the start of the current business day; if DayIndicator = 0, Gross Open Interest up to the close of the T session of the current business day
     */
    private final GrossOiField grossOi = new GrossOiField();

    /**
     * If DayIndicator = 1, Net Open Interest right before the start of the current business day; if DayIndicator = 0, Net Open Interest up to the close of the T session of the current business day
     */
    private final NetOiField netOi = new NetOiField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(dayIndicator, orderbookId, settlementPrice, grossOi, netOi);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Session indicator used to distinguish between the previous and current business days for Settlement, GrossOI and NetOI
     *
     * @return the DayIndicator field
     */
    public DayIndicatorField dayIndicator() {
        return dayIndicator;
    }

    /**
     * Uniquely identifies an instrument available for trading
     *
     * @return the OrderbookId field
     */
    public OrderbookIdField orderbookId() {
        return orderbookId;
    }

    /**
     * If DayIndicator = 1, Settlement Price determined after the T session of the previous business day; if DayIndicator = 0, Settlement Price determined after the T session of the current business day
     *
     * @return the SettlementPrice field
     */
    public SettlementPriceField settlementPrice() {
        return settlementPrice;
    }

    /**
     * If DayIndicator = 1, Gross Open Interest right before the start of the current business day; if DayIndicator = 0, Gross Open Interest up to the close of the T session of the current business day
     *
     * @return the GrossOi field
     */
    public GrossOiField grossOi() {
        return grossOi;
    }

    /**
     * If DayIndicator = 1, Net Open Interest right before the start of the current business day; if DayIndicator = 0, Net Open Interest up to the close of the T session of the current business day
     *
     * @return the NetOi field
     */
    public NetOiField netOi() {
        return netOi;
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
        if (!dayIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += DayIndicatorField.BYTE_LENGTH;
        cursor += 6; // padding
        if (!orderbookId.parse(data, cursor)) {
            return false;
        }
        cursor += OrderbookIdField.BYTE_LENGTH;
        if (!settlementPrice.parse(data, cursor)) {
            return false;
        }
        cursor += SettlementPriceField.BYTE_LENGTH;
        if (!grossOi.parse(data, cursor)) {
            return false;
        }
        cursor += GrossOiField.BYTE_LENGTH;
        return netOi.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = dayIndicator.encode(data, cursor);
        if (buffer != null && buffer.length >= 8) {
            System.arraycopy(buffer, 2, data, cursor, 6); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 6, (byte) 0); // padding
        }
        cursor += 6;
        cursor = orderbookId.encode(data, cursor);
        cursor = settlementPrice.encode(data, cursor);
        cursor = grossOi.encode(data, cursor);
        cursor = netOi.encode(data, cursor);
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
            case "DayIndicator" -> Optional.of(dayIndicator);
            case "OrderbookId" -> Optional.of(orderbookId);
            case "SettlementPrice" -> Optional.of(settlementPrice);
            case "GrossOi" -> Optional.of(grossOi);
            case "NetOi" -> Optional.of(netOi);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OpenInterestMessage message)) {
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
        if (!(other instanceof OpenInterestMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
