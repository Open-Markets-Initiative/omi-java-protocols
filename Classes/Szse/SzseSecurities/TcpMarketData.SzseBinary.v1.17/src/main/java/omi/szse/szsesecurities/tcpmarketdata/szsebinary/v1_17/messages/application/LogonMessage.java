package omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.fields.DefaultApplVerIdField;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.fields.HeartBtIntField;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.fields.PasswordField;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.fields.SenderCompIdField;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.fields.TargetCompIdField;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.types.Field;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.types.Message;
import omi.szse.szsesecurities.tcpmarketdata.szsebinary.v1_17.types.PrintOptions;

/**
 * Represents the LogonMessage message from the TcpMarketData protocol.
 *
 * <p>Logon message is the first message sent out to Market Data GateWay by Vendor Supplied System. Vendor Supplied System sets up a connection with Market Data GateWay through a logon message, and Market Data GateWay confirms the logon success through a logon message of its own, so both sides transmit this message type.</p>
 */
public final class LogonMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 92;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Logon Message";

    /**
     * ID number of the sender
     */
    private final SenderCompIdField senderCompId = new SenderCompIdField();

    /**
     * ID number of the receiver
     */
    private final TargetCompIdField targetCompId = new TargetCompIdField();

    /**
     * Interval of heartbeats, in seconds, provided to Market Data GateWay by Vendor Supplied System upon a logon
     */
    private final HeartBtIntField heartBtInt = new HeartBtIntField();

    /**
     * Pass word
     */
    private final PasswordField password = new PasswordField();

    /**
     * Binary protocol version, in the form n.xy; the communication version of this specification is 1.02
     */
    private final DefaultApplVerIdField defaultApplVerId = new DefaultApplVerIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(senderCompId, targetCompId, heartBtInt, password, defaultApplVerId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * ID number of the sender
     *
     * @return the SenderCompId field
     */
    public SenderCompIdField senderCompId() {
        return senderCompId;
    }

    /**
     * ID number of the receiver
     *
     * @return the TargetCompId field
     */
    public TargetCompIdField targetCompId() {
        return targetCompId;
    }

    /**
     * Interval of heartbeats, in seconds, provided to Market Data GateWay by Vendor Supplied System upon a logon
     *
     * @return the HeartBtInt field
     */
    public HeartBtIntField heartBtInt() {
        return heartBtInt;
    }

    /**
     * Pass word
     *
     * @return the Password field
     */
    public PasswordField password() {
        return password;
    }

    /**
     * Binary protocol version, in the form n.xy; the communication version of this specification is 1.02
     *
     * @return the DefaultApplVerId field
     */
    public DefaultApplVerIdField defaultApplVerId() {
        return defaultApplVerId;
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
        if (!senderCompId.parse(data, cursor)) {
            return false;
        }
        cursor += SenderCompIdField.BYTE_LENGTH;
        if (!targetCompId.parse(data, cursor)) {
            return false;
        }
        cursor += TargetCompIdField.BYTE_LENGTH;
        if (!heartBtInt.parse(data, cursor)) {
            return false;
        }
        cursor += HeartBtIntField.BYTE_LENGTH;
        if (!password.parse(data, cursor)) {
            return false;
        }
        cursor += PasswordField.BYTE_LENGTH;
        return defaultApplVerId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = senderCompId.encode(data, cursor);
        cursor = targetCompId.encode(data, cursor);
        cursor = heartBtInt.encode(data, cursor);
        cursor = password.encode(data, cursor);
        cursor = defaultApplVerId.encode(data, cursor);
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
            case "SenderCompId" -> Optional.of(senderCompId);
            case "TargetCompId" -> Optional.of(targetCompId);
            case "HeartBtInt" -> Optional.of(heartBtInt);
            case "Password" -> Optional.of(password);
            case "DefaultApplVerId" -> Optional.of(defaultApplVerId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LogonMessage message)) {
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
        if (!(other instanceof LogonMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
