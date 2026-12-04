package omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.ClosingPriceField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.DataSourceField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.FirstRegularHoursTradePriceField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.HighPriceField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.LowPriceField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.NationalCumulativeVolumeField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.OpeningPriceField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.SymbolField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.fields.TimestampField;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.types.Field;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.types.Message;
import omi.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_16.types.PrintOptions;

/**
 * Represents the FractionalEndOfDaySummaryMessage message from the MulticastOneEquities protocol.
 *
 * <p>The Fractional End of Day Summary message is used to give a consolidated, high-level overview of a security for the day.</p>
 */
public final class FractionalEndOfDaySummaryMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 65;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Fractional End Of Day Summary Message";

    /**
     * Timestamp of when the Market Status changed for the specified Market Center. Encoded as the number of nanoseconds since midnight (effective 11/02/26, since epoch).
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Symbol right padded with spaces.
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * C=CTA U=UTP
     */
    private final DataSourceField dataSource = new DataSourceField();

    /**
     * Opening Price. 0 if the system has not received an opening price for the security.
     */
    private final OpeningPriceField openingPrice = new OpeningPriceField();

    /**
     * Closing Price.
     */
    private final ClosingPriceField closingPrice = new ClosingPriceField();

    /**
     * Highest trade price of the day.
     */
    private final HighPriceField highPrice = new HighPriceField();

    /**
     * Lowest trade price of the day.
     */
    private final LowPriceField lowPrice = new LowPriceField();

    /**
     * Cumulative number of shares traded today as reported to the CTA and UTP SIPs.
     */
    private final NationalCumulativeVolumeField nationalCumulativeVolume = new NationalCumulativeVolumeField();

    /**
     * Represents the first eligible regular-hours SIP trade. Uses the applicable CTA or UTP market-center designation. Coexists with all existing Opening Price messages. Excludes trades with SIP sale condition C, B, H, I, M, N, Q, R, T, U, V, 7, or 8.
     */
    private final FirstRegularHoursTradePriceField firstRegularHoursTradePrice = new FirstRegularHoursTradePriceField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timestampField, symbol, dataSource, openingPrice, closingPrice, highPrice, lowPrice, nationalCumulativeVolume, firstRegularHoursTradePrice);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Timestamp of when the Market Status changed for the specified Market Center. Encoded as the number of nanoseconds since midnight (effective 11/02/26, since epoch).
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Symbol right padded with spaces.
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * C=CTA U=UTP
     *
     * @return the DataSource field
     */
    public DataSourceField dataSource() {
        return dataSource;
    }

    /**
     * Opening Price. 0 if the system has not received an opening price for the security.
     *
     * @return the OpeningPrice field
     */
    public OpeningPriceField openingPrice() {
        return openingPrice;
    }

    /**
     * Closing Price.
     *
     * @return the ClosingPrice field
     */
    public ClosingPriceField closingPrice() {
        return closingPrice;
    }

    /**
     * Highest trade price of the day.
     *
     * @return the HighPrice field
     */
    public HighPriceField highPrice() {
        return highPrice;
    }

    /**
     * Lowest trade price of the day.
     *
     * @return the LowPrice field
     */
    public LowPriceField lowPrice() {
        return lowPrice;
    }

    /**
     * Cumulative number of shares traded today as reported to the CTA and UTP SIPs.
     *
     * @return the NationalCumulativeVolume field
     */
    public NationalCumulativeVolumeField nationalCumulativeVolume() {
        return nationalCumulativeVolume;
    }

    /**
     * Represents the first eligible regular-hours SIP trade. Uses the applicable CTA or UTP market-center designation. Coexists with all existing Opening Price messages. Excludes trades with SIP sale condition C, B, H, I, M, N, Q, R, T, U, V, 7, or 8.
     *
     * @return the FirstRegularHoursTradePrice field
     */
    public FirstRegularHoursTradePriceField firstRegularHoursTradePrice() {
        return firstRegularHoursTradePrice;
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
        return Optional.ofNullable(timestampField.value());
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
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!dataSource.parse(data, cursor)) {
            return false;
        }
        cursor += DataSourceField.BYTE_LENGTH;
        if (!openingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningPriceField.BYTE_LENGTH;
        if (!closingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceField.BYTE_LENGTH;
        if (!highPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighPriceField.BYTE_LENGTH;
        if (!lowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowPriceField.BYTE_LENGTH;
        if (!nationalCumulativeVolume.parse(data, cursor)) {
            return false;
        }
        cursor += NationalCumulativeVolumeField.BYTE_LENGTH;
        return firstRegularHoursTradePrice.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = timestampField.encode(data, cursor);
        cursor = symbol.encode(data, cursor);
        cursor = dataSource.encode(data, cursor);
        cursor = openingPrice.encode(data, cursor);
        cursor = closingPrice.encode(data, cursor);
        cursor = highPrice.encode(data, cursor);
        cursor = lowPrice.encode(data, cursor);
        cursor = nationalCumulativeVolume.encode(data, cursor);
        cursor = firstRegularHoursTradePrice.encode(data, cursor);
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
            case "Symbol" -> Optional.of(symbol);
            case "DataSource" -> Optional.of(dataSource);
            case "OpeningPrice" -> Optional.of(openingPrice);
            case "ClosingPrice" -> Optional.of(closingPrice);
            case "HighPrice" -> Optional.of(highPrice);
            case "LowPrice" -> Optional.of(lowPrice);
            case "NationalCumulativeVolume" -> Optional.of(nationalCumulativeVolume);
            case "FirstRegularHoursTradePrice" -> Optional.of(firstRegularHoursTradePrice);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FractionalEndOfDaySummaryMessage message)) {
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
        if (!(other instanceof FractionalEndOfDaySummaryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
