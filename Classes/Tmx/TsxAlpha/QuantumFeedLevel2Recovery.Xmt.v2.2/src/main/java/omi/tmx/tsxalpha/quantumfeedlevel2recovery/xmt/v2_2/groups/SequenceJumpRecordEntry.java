package omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.Sequence1CurrentField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.Sequence1NewField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.SequenceField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.SourceIdField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.fields.StreamIdField;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.Field;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.GroupEntry;
import omi.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.PrintOptions;

/**
 * One entry of the SequenceJumpRecord repeating group.
 *
 * <p>Sequence Jump Record</p>
 */
public final class SequenceJumpRecordEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "SequenceJumpRecord";

    /**
     * Source Id of the Business message
     */
    private final SourceIdField sourceId = new SourceIdField();

    /**
     * Stream Id per Source Id of the Business message
     */
    private final StreamIdField streamId = new StreamIdField();

    /**
     * Reserved for future expansion, Value is 0
     */
    private final SequenceField sequence = new SequenceField();

    /**
     * Current next sequence per stream ID.
     */
    private final Sequence1CurrentField sequence1Current = new Sequence1CurrentField();

    /**
     * New next sequence per stream ID.
     */
    private final Sequence1NewField sequence1New = new Sequence1NewField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(sourceId, streamId, sequence, sequence1Current, sequence1New);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Source Id of the Business message
     *
     * @return the SourceId field
     */
    public SourceIdField sourceId() {
        return sourceId;
    }

    /**
     * Stream Id per Source Id of the Business message
     *
     * @return the StreamId field
     */
    public StreamIdField streamId() {
        return streamId;
    }

    /**
     * Reserved for future expansion, Value is 0
     *
     * @return the Sequence field
     */
    public SequenceField sequence() {
        return sequence;
    }

    /**
     * Current next sequence per stream ID.
     *
     * @return the Sequence1Current field
     */
    public Sequence1CurrentField sequence1Current() {
        return sequence1Current;
    }

    /**
     * New next sequence per stream ID.
     *
     * @return the Sequence1New field
     */
    public Sequence1NewField sequence1New() {
        return sequence1New;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this entry's declared padding runs, as consecutive offset and length pairs relative to the start of the entry.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a entry assembled from values. Use this to check a received entry's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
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
        if (!sourceId.parse(data, cursor)) {
            return false;
        }
        cursor += SourceIdField.BYTE_LENGTH;
        if (!streamId.parse(data, cursor)) {
            return false;
        }
        cursor += StreamIdField.BYTE_LENGTH;
        if (!sequence.parse(data, cursor)) {
            return false;
        }
        cursor += SequenceField.BYTE_LENGTH;
        if (!sequence1Current.parse(data, cursor)) {
            return false;
        }
        cursor += Sequence1CurrentField.BYTE_LENGTH;
        return sequence1New.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sourceId.encode(data, cursor);
        cursor = streamId.encode(data, cursor);
        cursor = sequence.encode(data, cursor);
        cursor = sequence1Current.encode(data, cursor);
        cursor = sequence1New.encode(data, cursor);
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
     * Returns a copy of the bytes this entry was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the entry bytes, or empty when no decode has been attempted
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
            case "SourceId" -> Optional.of(sourceId);
            case "StreamId" -> Optional.of(streamId);
            case "Sequence" -> Optional.of(sequence);
            case "Sequence1Current" -> Optional.of(sequence1Current);
            case "Sequence1New" -> Optional.of(sequence1New);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof SequenceJumpRecordEntry message)) {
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
     * Appends this entry's formatted representation.
     *
     * <p>The identifier form renders the entry name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof SequenceJumpRecordEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
