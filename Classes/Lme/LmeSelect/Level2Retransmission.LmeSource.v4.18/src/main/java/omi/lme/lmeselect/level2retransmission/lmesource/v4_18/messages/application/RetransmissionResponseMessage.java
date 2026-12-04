package omi.lme.lmeselect.level2retransmission.lmesource.v4_18.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.lme.lmeselect.level2retransmission.lmesource.v4_18.fields.BeginSeqNumField;
import omi.lme.lmeselect.level2retransmission.lmesource.v4_18.fields.ChannelIdField;
import omi.lme.lmeselect.level2retransmission.lmesource.v4_18.fields.EndSeqNumField;
import omi.lme.lmeselect.level2retransmission.lmesource.v4_18.fields.FillerStringField3;
import omi.lme.lmeselect.level2retransmission.lmesource.v4_18.fields.RetransStatusField;
import omi.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Field;
import omi.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Message;
import omi.lme.lmeselect.level2retransmission.lmesource.v4_18.types.PrintOptions;

/**
 * Represents the RetransmissionResponseMessage message from the Level2Retransmission protocol.
 *
 * <p>Response to a Retransmission Request, carrying the status of the request and the sequence range being resent.</p>
 */
public final class RetransmissionResponseMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Retransmission Response Message";

    /**
     * Multicast Channel ID to which the retransmission relates.
     */
    private final ChannelIdField channelId = new ChannelIdField();

    /**
     * Status of the Retransmission response.
     */
    private final RetransStatusField retransStatus = new RetransStatusField();

    /**
     * Filler.
     */
    private final FillerStringField3 fillerString = new FillerStringField3();

    /**
     * Beginning of sequence.
     */
    private final BeginSeqNumField beginSeqNum = new BeginSeqNumField();

    /**
     * Message sequence number of the last message in the range to be resent.
     */
    private final EndSeqNumField endSeqNum = new EndSeqNumField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(channelId, retransStatus, fillerString, beginSeqNum, endSeqNum);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Multicast Channel ID to which the retransmission relates.
     *
     * @return the ChannelId field
     */
    public ChannelIdField channelId() {
        return channelId;
    }

    /**
     * Status of the Retransmission response.
     *
     * @return the RetransStatus field
     */
    public RetransStatusField retransStatus() {
        return retransStatus;
    }

    /**
     * Filler.
     *
     * @return the FillerString field
     */
    public FillerStringField3 fillerString() {
        return fillerString;
    }

    /**
     * Beginning of sequence.
     *
     * @return the BeginSeqNum field
     */
    public BeginSeqNumField beginSeqNum() {
        return beginSeqNum;
    }

    /**
     * Message sequence number of the last message in the range to be resent.
     *
     * @return the EndSeqNum field
     */
    public EndSeqNumField endSeqNum() {
        return endSeqNum;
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
        if (!channelId.parse(data, cursor)) {
            return false;
        }
        cursor += ChannelIdField.BYTE_LENGTH;
        if (!retransStatus.parse(data, cursor)) {
            return false;
        }
        cursor += RetransStatusField.BYTE_LENGTH;
        if (!fillerString.parse(data, cursor)) {
            return false;
        }
        cursor += FillerStringField3.BYTE_LENGTH;
        if (!beginSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += BeginSeqNumField.BYTE_LENGTH;
        return endSeqNum.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = channelId.encode(data, cursor);
        cursor = retransStatus.encode(data, cursor);
        cursor = fillerString.encode(data, cursor);
        cursor = beginSeqNum.encode(data, cursor);
        cursor = endSeqNum.encode(data, cursor);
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
            case "ChannelId" -> Optional.of(channelId);
            case "RetransStatus" -> Optional.of(retransStatus);
            case "FillerString" -> Optional.of(fillerString);
            case "BeginSeqNum" -> Optional.of(beginSeqNum);
            case "EndSeqNum" -> Optional.of(endSeqNum);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RetransmissionResponseMessage message)) {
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
        if (!(other instanceof RetransmissionResponseMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
