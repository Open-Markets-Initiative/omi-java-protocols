package omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.groups;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.fields.MsgTypeField;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.fields.MsgVersionField;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.fields.RejectedMsgLengthField;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.fields.RejectedSequenceField;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.fields.SequenceField;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.fields.SourceIdField;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.fields.StreamIdField;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.types.Field;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.types.GroupEntry;
import omi.tmx.tsxalpha.quantumfeedlevel1recovery.xmt.v2_2.types.PrintOptions;

/**
 * One entry of the RejectedBusinessHeader repeating group.
 *
 * <p>Business header reference without a business payload.</p>
 */
public final class RejectedBusinessHeaderEntry implements GroupEntry {

    /**
     * This entry's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * This entry's declared name.
     */
    public static final String NAME = "RejectedBusinessHeader";

    /**
     * Length of this message (BusHdr) in bytes including this field.
     */
    private final RejectedMsgLengthField rejectedMsgLength = new RejectedMsgLengthField();

    /**
     * Msg Type
     */
    private final MsgTypeField msgType = new MsgTypeField();

    /**
     * Message version number
     */
    private final MsgVersionField msgVersion = new MsgVersionField();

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
     * Starting sequence per stream ID of the Business message that results in the rejection.
     */
    private final RejectedSequenceField rejectedSequence = new RejectedSequenceField();

    /**
     * This entry's fields, in wire order.
     */
    private final List<Field> fields = List.of(rejectedMsgLength, msgType, msgVersion, sourceId, streamId, sequence, rejectedSequence);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Length of this message (BusHdr) in bytes including this field.
     *
     * @return the RejectedMsgLength field
     */
    public RejectedMsgLengthField rejectedMsgLength() {
        return rejectedMsgLength;
    }

    /**
     * Msg Type
     *
     * @return the MsgType field
     */
    public MsgTypeField msgType() {
        return msgType;
    }

    /**
     * Message version number
     *
     * @return the MsgVersion field
     */
    public MsgVersionField msgVersion() {
        return msgVersion;
    }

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
     * Starting sequence per stream ID of the Business message that results in the rejection.
     *
     * @return the RejectedSequence field
     */
    public RejectedSequenceField rejectedSequence() {
        return rejectedSequence;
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
        if (!rejectedMsgLength.parse(data, cursor)) {
            return false;
        }
        cursor += RejectedMsgLengthField.BYTE_LENGTH;
        if (!msgType.parse(data, cursor)) {
            return false;
        }
        cursor += MsgTypeField.BYTE_LENGTH;
        if (!msgVersion.parse(data, cursor)) {
            return false;
        }
        cursor += MsgVersionField.BYTE_LENGTH;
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
        return rejectedSequence.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = rejectedMsgLength.encode(data, cursor);
        cursor = msgType.encode(data, cursor);
        cursor = msgVersion.encode(data, cursor);
        cursor = sourceId.encode(data, cursor);
        cursor = streamId.encode(data, cursor);
        cursor = sequence.encode(data, cursor);
        cursor = rejectedSequence.encode(data, cursor);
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
            case "RejectedMsgLength" -> Optional.of(rejectedMsgLength);
            case "MsgType" -> Optional.of(msgType);
            case "MsgVersion" -> Optional.of(msgVersion);
            case "SourceId" -> Optional.of(sourceId);
            case "StreamId" -> Optional.of(streamId);
            case "Sequence" -> Optional.of(sequence);
            case "RejectedSequence" -> Optional.of(rejectedSequence);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(GroupEntry other) {
        if (!(other instanceof RejectedBusinessHeaderEntry message)) {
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
        if (!(other instanceof RejectedBusinessHeaderEntry message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
