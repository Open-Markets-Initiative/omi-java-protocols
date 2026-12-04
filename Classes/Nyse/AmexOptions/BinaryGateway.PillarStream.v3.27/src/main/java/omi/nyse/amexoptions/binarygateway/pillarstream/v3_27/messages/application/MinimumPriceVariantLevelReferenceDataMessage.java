package omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.fields.TransactTimeTimestampField;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.groups.MpvLevelDefinitionEntry;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.groups.MpvLevelDefinitionList;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Field;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Message;
import omi.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.PrintOptions;

/**
 * Represents the MinimumPriceVariantLevelReferenceDataMessage message from the BinaryGateway protocol.
 *
 * <p>Defines one or more minimum price variant levels within a single MPV class</p>
 */
public final class MinimumPriceVariantLevelReferenceDataMessage implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 8;

    /**
     * This message takes the rest of the bytes it is given, so where those bytes end is its own end.
     */
    public static final boolean RUNS_TO_END = true;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Minimum Price Variant Level Reference Data Message";

    /**
     * Exchange application time
     */
    private final TransactTimeTimestampField transactTimeTimestamp = new TransactTimeTimestampField();

    /**
     * Defines a single minimum price variant level within an MPV class
     */
    private final MpvLevelDefinitionList mpvLevelDefinition = new MpvLevelDefinitionList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(transactTimeTimestamp);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Exchange application time
     *
     * @return the TransactTimeTimestamp field
     */
    public TransactTimeTimestampField transactTimeTimestamp() {
        return transactTimeTimestamp;
    }

    /**
     * Defines a single minimum price variant level within an MPV class
     *
     * <p>This list takes the rest of the bytes its record was given.</p>
     *
     * @return the MpvLevelDefinition entries
     */
    public MpvLevelDefinitionList mpvLevelDefinition() {
        return mpvLevelDefinition;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + mpvLevelDefinition.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.ofNullable(transactTimeTimestamp.value());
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
        if (!transactTimeTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += TransactTimeTimestampField.BYTE_LENGTH;
        if (!mpvLevelDefinition.parse(data, cursor, end)) {
            return false;
        }
        cursor += mpvLevelDefinition.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        int cursor = offset;
        cursor = transactTimeTimestamp.encode(data, cursor);
        cursor = mpvLevelDefinition.encode(data, cursor);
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
        mpvLevelDefinition.clear();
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
        return mpvLevelDefinition.isRecognized();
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
        if (!mpvLevelDefinition.isValid()) {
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
        if (!transactTimeTimestamp.isDecoded()) {
            return Optional.of(transactTimeTimestamp);
        }
        if (!mpvLevelDefinition.isDecoded()) {
            return mpvLevelDefinition.failedEntry().flatMap(MpvLevelDefinitionEntry::failedAt);
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return "TransactTimeTimestamp".equals(name) ? Optional.of(transactTimeTimestamp) : Optional.empty();
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof MinimumPriceVariantLevelReferenceDataMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(mpvLevelDefinition.diffFields(message.mpvLevelDefinition));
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
            mpvLevelDefinition.toFormattedString(builder, options);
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
        mpvLevelDefinition.toFormattedString(builder, nested);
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
        if (!(other instanceof MinimumPriceVariantLevelReferenceDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && mpvLevelDefinition.equals(message.mpvLevelDefinition);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, mpvLevelDefinition);
    }
}
