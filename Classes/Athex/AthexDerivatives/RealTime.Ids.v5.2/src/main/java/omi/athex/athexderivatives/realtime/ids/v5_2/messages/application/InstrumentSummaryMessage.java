package omi.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.ClosingPriceField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.HighField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.LastField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.LowField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.OpeningPriceField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.StartOfDayPriceField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.SymbolField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.TotalValueField;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.TotalVolumeField;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Field;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.PrintOptions;

/**
 * Represents the InstrumentSummaryMessage message from the RealTime protocol.
 *
 * <p>Transmitted for each instrument right after the corresponding market status changes to End of Day</p>
 */
public final class InstrumentSummaryMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'G';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 103;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Instrument Summary Message";

    /**
     * The Instrument's fifteen character symbol
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * The Instrument's opening price
     */
    private final OpeningPriceField openingPrice = new OpeningPriceField();

    /**
     * The highest price with which the given Instrument was traded, during the trading day
     */
    private final HighField high = new HighField();

    /**
     * The lowest price with which the given Instrument was traded, during the trading day
     */
    private final LowField low = new LowField();

    /**
     * The last price with which the given Instrument was traded, during the trading day
     */
    private final LastField last = new LastField();

    /**
     * The Instrument's closing price
     */
    private final ClosingPriceField closingPrice = new ClosingPriceField();

    /**
     * Usually the previous day's closing price adjusted, if necessary, from various corporate actions
     */
    private final StartOfDayPriceField startOfDayPrice = new StartOfDayPriceField();

    /**
     * The total number of stocks or contracts traded up to that point
     */
    private final TotalVolumeField totalVolume = new TotalVolumeField();

    /**
     * The total value traded in the given Market for the given Instrument, during the trading day
     */
    private final TotalValueField totalValue = new TotalValueField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(symbol, openingPrice, high, low, last, closingPrice, startOfDayPrice, totalVolume, totalValue);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The Instrument's fifteen character symbol
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * The Instrument's opening price
     *
     * @return the OpeningPrice field
     */
    public OpeningPriceField openingPrice() {
        return openingPrice;
    }

    /**
     * The highest price with which the given Instrument was traded, during the trading day
     *
     * @return the High field
     */
    public HighField high() {
        return high;
    }

    /**
     * The lowest price with which the given Instrument was traded, during the trading day
     *
     * @return the Low field
     */
    public LowField low() {
        return low;
    }

    /**
     * The last price with which the given Instrument was traded, during the trading day
     *
     * @return the Last field
     */
    public LastField last() {
        return last;
    }

    /**
     * The Instrument's closing price
     *
     * @return the ClosingPrice field
     */
    public ClosingPriceField closingPrice() {
        return closingPrice;
    }

    /**
     * Usually the previous day's closing price adjusted, if necessary, from various corporate actions
     *
     * @return the StartOfDayPrice field
     */
    public StartOfDayPriceField startOfDayPrice() {
        return startOfDayPrice;
    }

    /**
     * The total number of stocks or contracts traded up to that point
     *
     * @return the TotalVolume field
     */
    public TotalVolumeField totalVolume() {
        return totalVolume;
    }

    /**
     * The total value traded in the given Market for the given Instrument, during the trading day
     *
     * @return the TotalValue field
     */
    public TotalValueField totalValue() {
        return totalValue;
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
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!openingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningPriceField.BYTE_LENGTH;
        if (!high.parse(data, cursor)) {
            return false;
        }
        cursor += HighField.BYTE_LENGTH;
        if (!low.parse(data, cursor)) {
            return false;
        }
        cursor += LowField.BYTE_LENGTH;
        if (!last.parse(data, cursor)) {
            return false;
        }
        cursor += LastField.BYTE_LENGTH;
        if (!closingPrice.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceField.BYTE_LENGTH;
        if (!startOfDayPrice.parse(data, cursor)) {
            return false;
        }
        cursor += StartOfDayPriceField.BYTE_LENGTH;
        if (!totalVolume.parse(data, cursor)) {
            return false;
        }
        cursor += TotalVolumeField.BYTE_LENGTH;
        return totalValue.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = symbol.encode(data, cursor);
        cursor = openingPrice.encode(data, cursor);
        cursor = high.encode(data, cursor);
        cursor = low.encode(data, cursor);
        cursor = last.encode(data, cursor);
        cursor = closingPrice.encode(data, cursor);
        cursor = startOfDayPrice.encode(data, cursor);
        cursor = totalVolume.encode(data, cursor);
        cursor = totalValue.encode(data, cursor);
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
            case "Symbol" -> Optional.of(symbol);
            case "OpeningPrice" -> Optional.of(openingPrice);
            case "High" -> Optional.of(high);
            case "Low" -> Optional.of(low);
            case "Last" -> Optional.of(last);
            case "ClosingPrice" -> Optional.of(closingPrice);
            case "StartOfDayPrice" -> Optional.of(startOfDayPrice);
            case "TotalVolume" -> Optional.of(totalVolume);
            case "TotalValue" -> Optional.of(totalValue);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof InstrumentSummaryMessage message)) {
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
        if (!(other instanceof InstrumentSummaryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
