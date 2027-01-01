package omi.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.athex.athexderivatives.realtime.ids.v5_2.dispatch.ControlMessageTextDispatch;
import omi.athex.athexderivatives.realtime.ids.v5_2.enums.MessageType;
import omi.athex.athexderivatives.realtime.ids.v5_2.fields.MessageTypeField;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.AdministrativeMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.EndOfDayControlMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.LineVerificationControlMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.messages.application.StartOfDayControlMessage;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Field;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.PrintOptions;
import omi.athex.athexderivatives.realtime.ids.v5_2.types.UnknownMessage;

/**
 * Represents the ControlMessage message from the RealTime protocol.
 *
 * <p>System specific information the Ids provides to Data Vendors, of one of four types</p>
 */
public final class ControlMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'K';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 1;

    /**
     * This message takes the rest of the bytes it is given, so where those bytes end is its own end.
     */
    public static final boolean RUNS_TO_END = true;

    /**
     * How many of the bytes it is given this message leaves after itself, which its frame holds next.
     */
    public static final int LEAVES_AT_END = 2;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Control Message";

    /**
     * The Category's type
     */
    private final MessageTypeField messageType = new MessageTypeField();

    /**
     * Branch
     */
    private Message controlMessageText = new UnknownMessage();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * The Category's type
     *
     * @return the MessageType field
     */
    public MessageTypeField messageType() {
        return messageType;
    }

    /**
     * Branch
     *
     * <p>The message its MessageType selected, or an {@link UnknownMessage} holding the bytes of one this library does not decode.</p>
     *
     * @return the ControlMessageText message
     */
    public Message controlMessageText() {
        return controlMessageText;
    }

    /**
     * Sets the message to hold. Encode writes the MessageType that selects it; an unknown message keeps the one it arrived with.
     *
     * @param message the message
     */
    public void controlMessageText(Message message) {
        this.controlMessageText = Objects.requireNonNull(message, "message");
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + controlMessageText.byteLength();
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
        if (!messageType.parse(data, cursor)) {
            return false;
        }
        cursor += MessageTypeField.BYTE_LENGTH;
        Optional<Message> controlMessageTextSelected = ControlMessageTextDispatch.decode(messageType.rawValue(), data, cursor, end);
        if (controlMessageTextSelected.isPresent()) {
            if (!controlMessageTextSelected.get().isDecoded()) {
                return false;
            }
            controlMessageText = controlMessageTextSelected.get();
        } else {
            UnknownMessage controlMessageTextUnknown = new UnknownMessage();
            if (!controlMessageTextUnknown.parseFrom(data, cursor, end - 2)) {
                return false;
            }
            controlMessageText = controlMessageTextUnknown;
        }
        cursor += controlMessageText.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (controlMessageText instanceof StartOfDayControlMessage) {
            messageType.value(MessageType.START_OF_DAY_CONTROL_MESSAGE);
        } else if (controlMessageText instanceof AdministrativeMessage) {
            messageType.value(MessageType.ADMINISTRATIVE_MESSAGE);
        } else if (controlMessageText instanceof EndOfDayControlMessage) {
            messageType.value(MessageType.END_OF_DAY_CONTROL_MESSAGE);
        } else if (controlMessageText instanceof LineVerificationControlMessage) {
            messageType.value(MessageType.LINE_VERIFICATION_CONTROL_MESSAGE);
        }
        int cursor = offset;
        cursor = messageType.encode(data, cursor);
        cursor = controlMessageText.encode(data, cursor);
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
        this.controlMessageText = new UnknownMessage();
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
            if (field != messageType && !field.isRecognized()) {
                return false;
            }
        }
        return controlMessageText.isRecognized();
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != messageType && !field.isValid()) {
                return false;
            }
        }
        if (!controlMessageText.isValid()) {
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
        return "MessageType".equals(name) ? Optional.of(messageType) : Optional.empty();
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ControlMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(controlMessageText.diffFields(message.controlMessageText));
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
            builder.append(", ");
            controlMessageText.toFormattedString(builder, options);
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
        controlMessageText.toFormattedString(builder, nested);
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
        if (!(other instanceof ControlMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && controlMessageText.equals(message.controlMessageText);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, controlMessageText);
    }
}
