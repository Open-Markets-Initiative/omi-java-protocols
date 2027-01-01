package omi.bitnomial.bitnomialexchange.pricefeed.btp.v3.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v3.fields.AuthTokenField;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v3.fields.ConnectionIdField;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v3.fields.HeartbeatIntervalField;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v3.types.Field;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v3.types.Message;
import omi.bitnomial.bitnomialexchange.pricefeed.btp.v3.types.PrintOptions;

/**
 * Represents the LoginRequest message from the Pricefeed protocol.
 *
 * <p>Login request. The Bitnomial trading system requires a Connection to be provisioned in order to login; ConnectionIDs are provided as a hex-encoded byte string that must be converted into a single uint64, and AuthTokens as hex-encoded byte strings</p>
 */
public final class LoginRequest implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'L';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Login Request";

    /**
     * Connection ID
     */
    private final ConnectionIdField connectionId = new ConnectionIdField();

    /**
     * Shared secret
     */
    private final AuthTokenField authToken = new AuthTokenField();

    /**
     * Heartbeat interval in seconds. If the heartbeat interval is less than or equal to 5 seconds, a default value of 30 seconds will be used instead
     */
    private final HeartbeatIntervalField heartbeatInterval = new HeartbeatIntervalField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(connectionId, authToken, heartbeatInterval);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Connection ID
     *
     * @return the ConnectionId field
     */
    public ConnectionIdField connectionId() {
        return connectionId;
    }

    /**
     * Shared secret
     *
     * @return the AuthToken field
     */
    public AuthTokenField authToken() {
        return authToken;
    }

    /**
     * Heartbeat interval in seconds. If the heartbeat interval is less than or equal to 5 seconds, a default value of 30 seconds will be used instead
     *
     * @return the HeartbeatInterval field
     */
    public HeartbeatIntervalField heartbeatInterval() {
        return heartbeatInterval;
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
        if (!connectionId.parse(data, cursor)) {
            return false;
        }
        cursor += ConnectionIdField.BYTE_LENGTH;
        if (!authToken.parse(data, cursor)) {
            return false;
        }
        cursor += AuthTokenField.BYTE_LENGTH;
        return heartbeatInterval.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = connectionId.encode(data, cursor);
        cursor = authToken.encode(data, cursor);
        cursor = heartbeatInterval.encode(data, cursor);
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
            case "ConnectionId" -> Optional.of(connectionId);
            case "AuthToken" -> Optional.of(authToken);
            case "HeartbeatInterval" -> Optional.of(heartbeatInterval);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LoginRequest message)) {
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
        if (!(other instanceof LoginRequest message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
