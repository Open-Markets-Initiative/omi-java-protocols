package omi.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.LastReplaySeqNumField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.LoginResultField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.NextExpectedSeqNumField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.fields.SessionIdField;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Field;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.gpw.wse.orderentry.wats.v1_7_6_20.types.PrintOptions;

/**
 * Represents the LoginResponse message from the OrderEntry protocol.
 *
 * <p>The login response message. The result field describes the login status, indicating whether the login was successful or not (i.e. successful login)</p>
 */
public final class LoginResponse implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Login Response";

    /**
     * Login response status code
     */
    private final LoginResultField loginResult = new LoginResultField();

    /**
     * Next expected message sequence number value to be received
     */
    private final NextExpectedSeqNumField nextExpectedSeqNum = new NextExpectedSeqNumField();

    /**
     * Last replay sequence number
     */
    private final LastReplaySeqNumField lastReplaySeqNum = new LastReplaySeqNumField();

    /**
     * ID of the session
     */
    private final SessionIdField sessionId = new SessionIdField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(loginResult, nextExpectedSeqNum, lastReplaySeqNum, sessionId);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Login response status code
     *
     * @return the LoginResult field
     */
    public LoginResultField loginResult() {
        return loginResult;
    }

    /**
     * Next expected message sequence number value to be received
     *
     * @return the NextExpectedSeqNum field
     */
    public NextExpectedSeqNumField nextExpectedSeqNum() {
        return nextExpectedSeqNum;
    }

    /**
     * Last replay sequence number
     *
     * @return the LastReplaySeqNum field
     */
    public LastReplaySeqNumField lastReplaySeqNum() {
        return lastReplaySeqNum;
    }

    /**
     * ID of the session
     *
     * @return the SessionId field
     */
    public SessionIdField sessionId() {
        return sessionId;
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
        if (!loginResult.parse(data, cursor)) {
            return false;
        }
        cursor += LoginResultField.BYTE_LENGTH;
        if (!nextExpectedSeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += NextExpectedSeqNumField.BYTE_LENGTH;
        if (!lastReplaySeqNum.parse(data, cursor)) {
            return false;
        }
        cursor += LastReplaySeqNumField.BYTE_LENGTH;
        return sessionId.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = loginResult.encode(data, cursor);
        cursor = nextExpectedSeqNum.encode(data, cursor);
        cursor = lastReplaySeqNum.encode(data, cursor);
        cursor = sessionId.encode(data, cursor);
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
            case "LoginResult" -> Optional.of(loginResult);
            case "NextExpectedSeqNum" -> Optional.of(nextExpectedSeqNum);
            case "LastReplaySeqNum" -> Optional.of(lastReplaySeqNum);
            case "SessionId" -> Optional.of(sessionId);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LoginResponse message)) {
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
        if (!(other instanceof LoginResponse message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
