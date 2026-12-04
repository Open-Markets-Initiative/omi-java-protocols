package omi.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.BadgeField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.CumQtyField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.IntervalField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.PercentageField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.fields.UnderlyingSymbolField;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Field;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Message;
import omi.nasdaq.phlxoptions.quoting.sqf.v9_0.types.PrintOptions;

/**
 * Represents the RapidFireConfigRequestMessage message from the Quoting protocol.
 *
 * <p>Rapid Fire/Curtailment Config Request. Supported on Phlx, NOM and NTX; replaced by the MM Parameter Definition messages.</p>
 */
public final class RapidFireConfigRequestMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Rapid Fire Config Request Message";

    /**
     * Participant identifier
     */
    private final BadgeField badge = new BadgeField();

    /**
     * Denotes the unique underlying stock symbol for the option symbol. Normally matches the stock symbol.
     */
    private final UnderlyingSymbolField underlyingSymbol = new UnderlyingSymbolField();

    /**
     * Displayed size percentage 1 &lt;= n &lt;= MAX INT
     */
    private final PercentageField percentage = new PercentageField();

    /**
     * Time interval (in milliseconds) 100 &lt;= n &lt;= 30,000
     */
    private final IntervalField interval = new IntervalField();

    /**
     * Total execution volume that will trigger a rapid fire within the interval 1 &lt;= n &lt;= MAX_INT
     */
    private final CumQtyField cumQty = new CumQtyField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(badge, underlyingSymbol, percentage, interval, cumQty);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Participant identifier
     *
     * @return the Badge field
     */
    public BadgeField badge() {
        return badge;
    }

    /**
     * Denotes the unique underlying stock symbol for the option symbol. Normally matches the stock symbol.
     *
     * @return the UnderlyingSymbol field
     */
    public UnderlyingSymbolField underlyingSymbol() {
        return underlyingSymbol;
    }

    /**
     * Displayed size percentage 1 &lt;= n &lt;= MAX INT
     *
     * @return the Percentage field
     */
    public PercentageField percentage() {
        return percentage;
    }

    /**
     * Time interval (in milliseconds) 100 &lt;= n &lt;= 30,000
     *
     * @return the Interval field
     */
    public IntervalField interval() {
        return interval;
    }

    /**
     * Total execution volume that will trigger a rapid fire within the interval 1 &lt;= n &lt;= MAX_INT
     *
     * @return the CumQty field
     */
    public CumQtyField cumQty() {
        return cumQty;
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
        if (!badge.parse(data, cursor)) {
            return false;
        }
        cursor += BadgeField.BYTE_LENGTH;
        if (!underlyingSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingSymbolField.BYTE_LENGTH;
        if (!percentage.parse(data, cursor)) {
            return false;
        }
        cursor += PercentageField.BYTE_LENGTH;
        if (!interval.parse(data, cursor)) {
            return false;
        }
        cursor += IntervalField.BYTE_LENGTH;
        return cumQty.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = badge.encode(data, cursor);
        cursor = underlyingSymbol.encode(data, cursor);
        cursor = percentage.encode(data, cursor);
        cursor = interval.encode(data, cursor);
        cursor = cumQty.encode(data, cursor);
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
            case "Badge" -> Optional.of(badge);
            case "UnderlyingSymbol" -> Optional.of(underlyingSymbol);
            case "Percentage" -> Optional.of(percentage);
            case "Interval" -> Optional.of(interval);
            case "CumQty" -> Optional.of(cumQty);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RapidFireConfigRequestMessage message)) {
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
        if (!(other instanceof RapidFireConfigRequestMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
