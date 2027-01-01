package omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.DeleteFlagField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.ParticipantIdField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.ParticipantNameField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.ParticipantStatusField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.fields.ParticipantUpdateDateTimeField;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Field;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.Message;
import omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.types.PrintOptions;

/**
 * Represents the ParticipantMasterChangeMessage message from the Broadcast protocol.
 *
 * <p>Sent whenever there is any participant change</p>
 */
public final class ParticipantMasterChangeMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Participant Master Change Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 43, 1 };

    /**
     * Participant Id.
     */
    private final ParticipantIdField participantId = new ParticipantIdField();

    /**
     * Name of the participant that is changed.
     */
    private final ParticipantNameField participantName = new ParticipantNameField();

    /**
     * Status of the participant which is changed.
     */
    private final ParticipantStatusField participantStatus = new ParticipantStatusField();

    /**
     * Time when the participant information was changed.
     */
    private final ParticipantUpdateDateTimeField participantUpdateDateTime = new ParticipantUpdateDateTimeField();

    /**
     * Whether the security is deleted.
     */
    private final DeleteFlagField deleteFlag = new DeleteFlagField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(participantId, participantName, participantStatus, participantUpdateDateTime, deleteFlag);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Participant Id.
     *
     * @return the ParticipantId field
     */
    public ParticipantIdField participantId() {
        return participantId;
    }

    /**
     * Name of the participant that is changed.
     *
     * @return the ParticipantName field
     */
    public ParticipantNameField participantName() {
        return participantName;
    }

    /**
     * Status of the participant which is changed.
     *
     * @return the ParticipantStatus field
     */
    public ParticipantStatusField participantStatus() {
        return participantStatus;
    }

    /**
     * Time when the participant information was changed.
     *
     * @return the ParticipantUpdateDateTime field
     */
    public ParticipantUpdateDateTimeField participantUpdateDateTime() {
        return participantUpdateDateTime;
    }

    /**
     * Whether the security is deleted.
     *
     * @return the DeleteFlag field
     */
    public DeleteFlagField deleteFlag() {
        return deleteFlag;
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
        if (!participantId.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantIdField.BYTE_LENGTH;
        if (!participantName.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantNameField.BYTE_LENGTH;
        if (!participantStatus.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantStatusField.BYTE_LENGTH;
        if (!participantUpdateDateTime.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantUpdateDateTimeField.BYTE_LENGTH;
        if (!deleteFlag.parse(data, cursor)) {
            return false;
        }
        cursor += DeleteFlagField.BYTE_LENGTH;

        return true;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = participantId.encode(data, cursor);
        cursor = participantName.encode(data, cursor);
        cursor = participantStatus.encode(data, cursor);
        cursor = participantUpdateDateTime.encode(data, cursor);
        cursor = deleteFlag.encode(data, cursor);
        if (buffer != null && buffer.length >= 44) {
            System.arraycopy(buffer, 43, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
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
            case "ParticipantId" -> Optional.of(participantId);
            case "ParticipantName" -> Optional.of(participantName);
            case "ParticipantStatus" -> Optional.of(participantStatus);
            case "ParticipantUpdateDateTime" -> Optional.of(participantUpdateDateTime);
            case "DeleteFlag" -> Optional.of(deleteFlag);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ParticipantMasterChangeMessage message)) {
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
        if (!(other instanceof ParticipantMasterChangeMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
