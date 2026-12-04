package omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.CallAveragedImpliedVolatilityField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.HistoricalVolatility90DaysField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.PutAveragedImpliedVolatilityField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.fields.RepresentativeImpliedVolatilityField;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.nightderivatives.exture.v2_018.types.PrintOptions;

/**
 * Represents the OptionsImpliedVolatilityMessage message from the NightDerivatives protocol.
 *
 * <p>Options Implied Volatility per option contract.</p>
 */
public final class OptionsImpliedVolatilityMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 45;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Options Implied Volatility Message";

    /**
     * Call_Averaged Implied Volatility.
     */
    private final CallAveragedImpliedVolatilityField callAveragedImpliedVolatility = new CallAveragedImpliedVolatilityField();

    /**
     * Put_Averaged Implied Volatility.
     */
    private final PutAveragedImpliedVolatilityField putAveragedImpliedVolatility = new PutAveragedImpliedVolatilityField();

    /**
     * Representative Implied Volatility.
     */
    private final RepresentativeImpliedVolatilityField representativeImpliedVolatility = new RepresentativeImpliedVolatilityField();

    /**
     * Historical Volatility (90 days).
     */
    private final HistoricalVolatility90DaysField historicalVolatility90Days = new HistoricalVolatility90DaysField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(callAveragedImpliedVolatility, putAveragedImpliedVolatility, representativeImpliedVolatility, historicalVolatility90Days, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Call_Averaged Implied Volatility.
     *
     * @return the CallAveragedImpliedVolatility field
     */
    public CallAveragedImpliedVolatilityField callAveragedImpliedVolatility() {
        return callAveragedImpliedVolatility;
    }

    /**
     * Put_Averaged Implied Volatility.
     *
     * @return the PutAveragedImpliedVolatility field
     */
    public PutAveragedImpliedVolatilityField putAveragedImpliedVolatility() {
        return putAveragedImpliedVolatility;
    }

    /**
     * Representative Implied Volatility.
     *
     * @return the RepresentativeImpliedVolatility field
     */
    public RepresentativeImpliedVolatilityField representativeImpliedVolatility() {
        return representativeImpliedVolatility;
    }

    /**
     * Historical Volatility (90 days).
     *
     * @return the HistoricalVolatility90Days field
     */
    public HistoricalVolatility90DaysField historicalVolatility90Days() {
        return historicalVolatility90Days;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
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
        if (!callAveragedImpliedVolatility.parse(data, cursor)) {
            return false;
        }
        cursor += CallAveragedImpliedVolatilityField.BYTE_LENGTH;
        if (!putAveragedImpliedVolatility.parse(data, cursor)) {
            return false;
        }
        cursor += PutAveragedImpliedVolatilityField.BYTE_LENGTH;
        if (!representativeImpliedVolatility.parse(data, cursor)) {
            return false;
        }
        cursor += RepresentativeImpliedVolatilityField.BYTE_LENGTH;
        if (!historicalVolatility90Days.parse(data, cursor)) {
            return false;
        }
        cursor += HistoricalVolatility90DaysField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = callAveragedImpliedVolatility.encode(data, cursor);
        cursor = putAveragedImpliedVolatility.encode(data, cursor);
        cursor = representativeImpliedVolatility.encode(data, cursor);
        cursor = historicalVolatility90Days.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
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
            case "CallAveragedImpliedVolatility" -> Optional.of(callAveragedImpliedVolatility);
            case "PutAveragedImpliedVolatility" -> Optional.of(putAveragedImpliedVolatility);
            case "RepresentativeImpliedVolatility" -> Optional.of(representativeImpliedVolatility);
            case "HistoricalVolatility90Days" -> Optional.of(historicalVolatility90Days);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof OptionsImpliedVolatilityMessage message)) {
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
        if (!(other instanceof OptionsImpliedVolatilityMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
