package omi.a2x.a2xequities.tradingprotocol.atp.v3_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.a2x.a2xequities.tradingprotocol.atp.v3_0.fields.AtpSeqNoField;
import omi.a2x.a2xequities.tradingprotocol.atp.v3_0.fields.InactivityTimeoutField;
import omi.a2x.a2xequities.tradingprotocol.atp.v3_0.fields.PasswordField;
import omi.a2x.a2xequities.tradingprotocol.atp.v3_0.fields.ProtocolVersionField;
import omi.a2x.a2xequities.tradingprotocol.atp.v3_0.fields.SenderIdField;
import omi.a2x.a2xequities.tradingprotocol.atp.v3_0.types.Field;
import omi.a2x.a2xequities.tradingprotocol.atp.v3_0.types.Message;
import omi.a2x.a2xequities.tradingprotocol.atp.v3_0.types.PrintOptions;

/**
 * Represents the LoginMessage message from the TradingProtocol protocol.
 *
 * <p>The Login message is the initial message used to establish a trading session. It is also used to re-establish a session after a break.</p>
 */
public final class LoginMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = '\u0001';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Login Message";

    /**
     * A two byte field to represent the version of the ATP protocol that the user conforms to with major version number in the most significant byte and minor version number in the least significant byte. The current version v2.11 is represented by value 0x020B i.e. MSB = 2, LSB = 11 (previously v2.9, 0x0209).
     */
    private final ProtocolVersionField protocolVersion = new ProtocolVersionField();

    /**
     * Value as agreed with A2X to identify the Member's ATP session
     */
    private final SenderIdField senderId = new SenderIdField();

    /**
     * Password as agreed with A2X to verify the user
     */
    private final PasswordField password = new PasswordField();

    /**
     * Optional inactivity timeout in seconds. If there are no messages received for this period of time then A2X will close the session (triggering cancel on disconnect)
     */
    private final InactivityTimeoutField inactivityTimeout = new InactivityTimeoutField();

    /**
     * The next sequence number from A2X that the trading Member is expecting. After a drop or break in the session this can be used by A2X to identify a gap and trigger any missed messages to be re-sent (see Login Response).
     */
    private final AtpSeqNoField atpSeqNo = new AtpSeqNoField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(protocolVersion, senderId, password, inactivityTimeout, atpSeqNo);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A two byte field to represent the version of the ATP protocol that the user conforms to with major version number in the most significant byte and minor version number in the least significant byte. The current version v2.11 is represented by value 0x020B i.e. MSB = 2, LSB = 11 (previously v2.9, 0x0209).
     *
     * @return the ProtocolVersion field
     */
    public ProtocolVersionField protocolVersion() {
        return protocolVersion;
    }

    /**
     * Value as agreed with A2X to identify the Member's ATP session
     *
     * @return the SenderId field
     */
    public SenderIdField senderId() {
        return senderId;
    }

    /**
     * Password as agreed with A2X to verify the user
     *
     * @return the Password field
     */
    public PasswordField password() {
        return password;
    }

    /**
     * Optional inactivity timeout in seconds. If there are no messages received for this period of time then A2X will close the session (triggering cancel on disconnect)
     *
     * @return the InactivityTimeout field
     */
    public InactivityTimeoutField inactivityTimeout() {
        return inactivityTimeout;
    }

    /**
     * The next sequence number from A2X that the trading Member is expecting. After a drop or break in the session this can be used by A2X to identify a gap and trigger any missed messages to be re-sent (see Login Response).
     *
     * @return the AtpSeqNo field
     */
    public AtpSeqNoField atpSeqNo() {
        return atpSeqNo;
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
        if (!protocolVersion.parse(data, cursor)) {
            return false;
        }
        cursor += ProtocolVersionField.BYTE_LENGTH;
        if (!senderId.parse(data, cursor)) {
            return false;
        }
        cursor += SenderIdField.BYTE_LENGTH;
        if (!password.parse(data, cursor)) {
            return false;
        }
        cursor += PasswordField.BYTE_LENGTH;
        if (!inactivityTimeout.parse(data, cursor)) {
            return false;
        }
        cursor += InactivityTimeoutField.BYTE_LENGTH;
        return atpSeqNo.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = protocolVersion.encode(data, cursor);
        cursor = senderId.encode(data, cursor);
        cursor = password.encode(data, cursor);
        cursor = inactivityTimeout.encode(data, cursor);
        cursor = atpSeqNo.encode(data, cursor);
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
            case "ProtocolVersion" -> Optional.of(protocolVersion);
            case "SenderId" -> Optional.of(senderId);
            case "Password" -> Optional.of(password);
            case "InactivityTimeout" -> Optional.of(inactivityTimeout);
            case "AtpSeqNo" -> Optional.of(atpSeqNo);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LoginMessage message)) {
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
        if (!(other instanceof LoginMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
