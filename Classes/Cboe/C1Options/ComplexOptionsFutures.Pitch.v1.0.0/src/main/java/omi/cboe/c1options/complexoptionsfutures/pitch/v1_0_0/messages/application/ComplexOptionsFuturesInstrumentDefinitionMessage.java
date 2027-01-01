package omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.ComplexInstrumentIdShortField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.ComplexInstrumentTypeField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.ComplexInstrumentUnderlyingField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.FuturesPriceLegCountField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.LegCountField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.fields.TimeOffsetField;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.groups.ComplexLegEntry;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.groups.ComplexLegList;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.groups.FuturesPriceLegEntry;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.groups.FuturesPriceLegList;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Field;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Message;
import omi.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.PrintOptions;

/**
 * Represents the ComplexOptionsFuturesInstrumentDefinitionMessage message from the ComplexOptionsFutures protocol.
 *
 * <p>A Complex Options Futures Instrument Definition message represents a complex instrument that is available to place orders. It is sent as a sequenced message the first time a Complex Options Futures Instrument Definition message is sent for a symbol. These messages will also be sent continuously through the day as an unsequenced message (sequence = 0) at variable rates as bandwidth allows. The Time offset field should be ignored on an unsequenced Complex Options Futures Instrument Definition message. The Complex Options Futures Instrument Definition message will contain two or more repeating groups of leg definitions. There is a limit of 16 leg definitions, one of which is a futures leg.</p>
 */
public final class ComplexOptionsFuturesInstrumentDefinitionMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 24;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Complex Options Futures Instrument Definition Message";

    /**
     * Nanosecond offset from last unit timestamp.
     */
    private final TimeOffsetField timeOffset = new TimeOffsetField();

    /**
     * Complex Instrument Id right padded with spaces.
     */
    private final ComplexInstrumentIdShortField complexInstrumentIdShort = new ComplexInstrumentIdShortField();

    /**
     * Complex Instrument Underlying right padded with spaces.
     */
    private final ComplexInstrumentUnderlyingField complexInstrumentUnderlying = new ComplexInstrumentUnderlyingField();

    /**
     * Complex Option Type F = One leg is a futures leg
     */
    private final ComplexInstrumentTypeField complexInstrumentType = new ComplexInstrumentTypeField();

    /**
     * The number of legs in the complex instrument. The maximum number of legs is 16.
     */
    private final LegCountField legCount = new LegCountField();

    /**
     * The number of futures leg prices. This must match the number of futures legs.
     */
    private final FuturesPriceLegCountField futuresPriceLegCount = new FuturesPriceLegCountField();

    /**
     * The following fields repeat Leg Count times for multi-leg strategies. Leg Index is zero-based.
     */
    private final ComplexLegList complexLeg = new ComplexLegList();

    /**
     * The following fields repeat Futures Leg Price Count times. Futures Price Leg Index is zero-based.
     */
    private final FuturesPriceLegList futuresPriceLeg = new FuturesPriceLegList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(timeOffset, complexInstrumentIdShort, complexInstrumentUnderlying, complexInstrumentType, legCount, futuresPriceLegCount);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanosecond offset from last unit timestamp.
     *
     * @return the TimeOffset field
     */
    public TimeOffsetField timeOffset() {
        return timeOffset;
    }

    /**
     * Complex Instrument Id right padded with spaces.
     *
     * @return the ComplexInstrumentIdShort field
     */
    public ComplexInstrumentIdShortField complexInstrumentIdShort() {
        return complexInstrumentIdShort;
    }

    /**
     * Complex Instrument Underlying right padded with spaces.
     *
     * @return the ComplexInstrumentUnderlying field
     */
    public ComplexInstrumentUnderlyingField complexInstrumentUnderlying() {
        return complexInstrumentUnderlying;
    }

    /**
     * Complex Option Type F = One leg is a futures leg
     *
     * @return the ComplexInstrumentType field
     */
    public ComplexInstrumentTypeField complexInstrumentType() {
        return complexInstrumentType;
    }

    /**
     * The number of legs in the complex instrument. The maximum number of legs is 16.
     *
     * @return the LegCount field
     */
    public LegCountField legCount() {
        return legCount;
    }

    /**
     * The number of futures leg prices. This must match the number of futures legs.
     *
     * @return the FuturesPriceLegCount field
     */
    public FuturesPriceLegCountField futuresPriceLegCount() {
        return futuresPriceLegCount;
    }

    /**
     * The following fields repeat Leg Count times for multi-leg strategies. Leg Index is zero-based.
     *
     * <p>Encode writes this list's size to the LegCount field.</p>
     *
     * @return the ComplexLeg entries
     */
    public ComplexLegList complexLeg() {
        return complexLeg;
    }

    /**
     * The following fields repeat Futures Leg Price Count times. Futures Price Leg Index is zero-based.
     *
     * <p>Encode writes this list's size to the FuturesPriceLegCount field.</p>
     *
     * @return the FuturesPriceLeg entries
     */
    public FuturesPriceLegList futuresPriceLeg() {
        return futuresPriceLeg;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + complexLeg.byteLength() + futuresPriceLeg.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        IntStream.Builder runs = IntStream.builder();
        padding(runs, 0);
        return runs.build().toArray();
    }

    /**
     * Adds the declared padding runs, as offset and length pairs.
     *
     * @param runs   the destination
     * @param offset the offset of this class's first byte, relative to the start of the message
     * @return the offset just past this class's last byte
     */
    public int padding(IntStream.Builder runs, int offset) {
        int cursor = offset;
        cursor += 4;
        cursor += 6;
        cursor += 8;
        cursor += 1;
        runs.add(cursor).add(3);
        cursor += 3;
        cursor += 1;
        cursor += 1;
        cursor += complexLeg.byteLength();
        cursor += futuresPriceLeg.byteLength();
        return cursor;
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
        if (!timeOffset.parse(data, cursor)) {
            return false;
        }
        cursor += TimeOffsetField.BYTE_LENGTH;
        if (!complexInstrumentIdShort.parse(data, cursor)) {
            return false;
        }
        cursor += ComplexInstrumentIdShortField.BYTE_LENGTH;
        if (!complexInstrumentUnderlying.parse(data, cursor)) {
            return false;
        }
        cursor += ComplexInstrumentUnderlyingField.BYTE_LENGTH;
        if (!complexInstrumentType.parse(data, cursor)) {
            return false;
        }
        cursor += ComplexInstrumentTypeField.BYTE_LENGTH;
        cursor += 3; // padding
        if (!legCount.parse(data, cursor)) {
            return false;
        }
        cursor += LegCountField.BYTE_LENGTH;
        if (!futuresPriceLegCount.parse(data, cursor)) {
            return false;
        }
        cursor += FuturesPriceLegCountField.BYTE_LENGTH;
        if (!complexLeg.parse(data, cursor, end, legCount.value())) {
            return false;
        }
        cursor += complexLeg.byteLength();
        if (end - cursor < 0) {
            return false;
        }
        if (!futuresPriceLeg.parse(data, cursor, end, futuresPriceLegCount.value())) {
            return false;
        }
        cursor += futuresPriceLeg.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (complexLeg.size() > 255) {
            throw new IllegalStateException("complexLeg holds " + complexLeg.size() + " entries, more than its count field can state");
        }
        if (futuresPriceLeg.size() > 255) {
            throw new IllegalStateException("futuresPriceLeg holds " + futuresPriceLeg.size() + " entries, more than its count field can state");
        }
        legCount.value((short) complexLeg.size());
        futuresPriceLegCount.value((short) futuresPriceLeg.size());
        int cursor = offset;
        cursor = timeOffset.encode(data, cursor);
        cursor = complexInstrumentIdShort.encode(data, cursor);
        cursor = complexInstrumentUnderlying.encode(data, cursor);
        cursor = complexInstrumentType.encode(data, cursor);
        if (buffer != null && buffer.length >= 22) {
            System.arraycopy(buffer, 19, data, cursor, 3); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 3, (byte) 0); // padding
        }
        cursor += 3;
        cursor = legCount.encode(data, cursor);
        cursor = futuresPriceLegCount.encode(data, cursor);
        cursor = complexLeg.encode(data, cursor);
        cursor = futuresPriceLeg.encode(data, cursor);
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
        complexLeg.clear();
        futuresPriceLeg.clear();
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
            if (field != legCount && field != futuresPriceLegCount && !field.isRecognized()) {
                return false;
            }
        }
        if (!complexLeg.isRecognized()) {
            return false;
        }
        return futuresPriceLeg.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != legCount && field != futuresPriceLegCount && !field.isValid()) {
                return false;
            }
        }
        if (!complexLeg.isValid()) {
            return false;
        }
        if (!futuresPriceLeg.isValid()) {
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
        if (!timeOffset.isDecoded()) {
            return Optional.of(timeOffset);
        }
        if (!complexInstrumentIdShort.isDecoded()) {
            return Optional.of(complexInstrumentIdShort);
        }
        if (!complexInstrumentUnderlying.isDecoded()) {
            return Optional.of(complexInstrumentUnderlying);
        }
        if (!complexInstrumentType.isDecoded()) {
            return Optional.of(complexInstrumentType);
        }
        if (!legCount.isDecoded()) {
            return Optional.of(legCount);
        }
        if (!futuresPriceLegCount.isDecoded()) {
            return Optional.of(futuresPriceLegCount);
        }
        if (!complexLeg.isDecoded()) {
            return Optional.of(complexLeg.failedEntry().flatMap(ComplexLegEntry::failedAt).orElse(legCount));
        }
        if (!futuresPriceLeg.isDecoded()) {
            return Optional.of(futuresPriceLeg.failedEntry().flatMap(FuturesPriceLegEntry::failedAt).orElse(futuresPriceLegCount));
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
            case "TimeOffset" -> Optional.of(timeOffset);
            case "ComplexInstrumentIdShort" -> Optional.of(complexInstrumentIdShort);
            case "ComplexInstrumentUnderlying" -> Optional.of(complexInstrumentUnderlying);
            case "ComplexInstrumentType" -> Optional.of(complexInstrumentType);
            case "LegCount" -> Optional.of(legCount);
            case "FuturesPriceLegCount" -> Optional.of(futuresPriceLegCount);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ComplexOptionsFuturesInstrumentDefinitionMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(complexLeg.diffFields(message.complexLeg));
        changed.addAll(futuresPriceLeg.diffFields(message.futuresPriceLeg));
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
            complexLeg.toFormattedString(builder, options);
            builder.append(", ");
            futuresPriceLeg.toFormattedString(builder, options);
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
        complexLeg.toFormattedString(builder, nested);
        futuresPriceLeg.toFormattedString(builder, nested);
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
        if (!(other instanceof ComplexOptionsFuturesInstrumentDefinitionMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && complexLeg.equals(message.complexLeg) && futuresPriceLeg.equals(message.futuresPriceLeg);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, complexLeg, futuresPriceLeg);
    }
}
