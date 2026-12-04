package omi.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.ExchangeMessageIdField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.InactivityIntervalField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.NumberOfMessageTypesToBeReceivedField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.PasswordMd5EncryptionField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.ProtocolVersionField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.SessionIdField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.TimeHhmmssField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.fields.UserIdField;
import omi.box.boxoptions.solaorderentry.sail.v2_25.groups.UserConnectionOccurrenceEntry;
import omi.box.boxoptions.solaorderentry.sail.v2_25.groups.UserConnectionOccurrenceList;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Field;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.box.boxoptions.solaorderentry.sail.v2_25.types.PrintOptions;

/**
 * Represents the UserConnection message from the SolaOrderEntry protocol.
 */
public final class UserConnection implements Message {

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 38;

    /**
     * This message's declared name.
     */
    public static final String NAME = "User Connection";

    /**
     * Protocol ID: Versions A0, A1, A2, and A5 are no longer supported. A6 (includes Complex Order), A7, A8, B1, B3
     */
    private final ProtocolVersionField protocolVersion = new ProtocolVersionField();

    /**
     * Identifies the User for a connection. The User ID must be referenced in the SOLA® configuration database.
     */
    private final UserIdField userId = new UserIdField();

    /**
     * Contact Technical Help Desk for details Used when establishing a SAIL Logical connection See section 7 for details on how to encode it.
     */
    private final PasswordMd5EncryptionField passwordMd5Encryption = new PasswordMd5EncryptionField();

    /**
     * Identifies current session ID If set to blank spaces, this means the Participant wants to connect to the current session ID.
     */
    private final SessionIdField sessionId = new SessionIdField();

    /**
     * HHMMSS
     */
    private final TimeHhmmssField timeHhmmss = new TimeHhmmssField();

    /**
     * Identifies a message sent by the exchange for a Participant connection. It represents the exchange identifier of the message for the current session. It is used in a Connection message as a retransmission starting point. If equal to zeroes: start from 1st message of the session. If equal to blanks: start from next message for Participant. If valid Exchange Message ID: start at this message ID or the next message for the Participant. If it contains spaces, it means that this field is not subject to re-transmission.
     */
    private final ExchangeMessageIdField exchangeMessageId = new ExchangeMessageIdField();

    /**
     * Number of missed heartbeats before considering the user disconnected. If set to 0, the user is never considered as disconnected by the system.
     */
    private final InactivityIntervalField inactivityInterval = new InactivityIntervalField();

    /**
     * Indicates the number of message types (specified further in the message) the
     */
    private final NumberOfMessageTypesToBeReceivedField numberOfMessageTypesToBeReceived = new NumberOfMessageTypesToBeReceivedField();

    /**
     * The guide states this block as (1 to 99 occurrences).
     */
    private final UserConnectionOccurrenceList userConnectionOccurrence = new UserConnectionOccurrenceList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(protocolVersion, userId, passwordMd5Encryption, sessionId, timeHhmmss, exchangeMessageId, inactivityInterval, numberOfMessageTypesToBeReceived);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Protocol ID: Versions A0, A1, A2, and A5 are no longer supported. A6 (includes Complex Order), A7, A8, B1, B3
     *
     * @return the ProtocolVersion field
     */
    public ProtocolVersionField protocolVersion() {
        return protocolVersion;
    }

    /**
     * Identifies the User for a connection. The User ID must be referenced in the SOLA® configuration database.
     *
     * @return the UserId field
     */
    public UserIdField userId() {
        return userId;
    }

    /**
     * Contact Technical Help Desk for details Used when establishing a SAIL Logical connection See section 7 for details on how to encode it.
     *
     * @return the PasswordMd5Encryption field
     */
    public PasswordMd5EncryptionField passwordMd5Encryption() {
        return passwordMd5Encryption;
    }

    /**
     * Identifies current session ID If set to blank spaces, this means the Participant wants to connect to the current session ID.
     *
     * @return the SessionId field
     */
    public SessionIdField sessionId() {
        return sessionId;
    }

    /**
     * HHMMSS
     *
     * @return the TimeHhmmss field
     */
    public TimeHhmmssField timeHhmmss() {
        return timeHhmmss;
    }

    /**
     * Identifies a message sent by the exchange for a Participant connection. It represents the exchange identifier of the message for the current session. It is used in a Connection message as a retransmission starting point. If equal to zeroes: start from 1st message of the session. If equal to blanks: start from next message for Participant. If valid Exchange Message ID: start at this message ID or the next message for the Participant. If it contains spaces, it means that this field is not subject to re-transmission.
     *
     * @return the ExchangeMessageId field
     */
    public ExchangeMessageIdField exchangeMessageId() {
        return exchangeMessageId;
    }

    /**
     * Number of missed heartbeats before considering the user disconnected. If set to 0, the user is never considered as disconnected by the system.
     *
     * @return the InactivityInterval field
     */
    public InactivityIntervalField inactivityInterval() {
        return inactivityInterval;
    }

    /**
     * Indicates the number of message types (specified further in the message) the
     *
     * @return the NumberOfMessageTypesToBeReceived field
     */
    public NumberOfMessageTypesToBeReceivedField numberOfMessageTypesToBeReceived() {
        return numberOfMessageTypesToBeReceived;
    }

    /**
     * The guide states this block as (1 to 99 occurrences).
     *
     * <p>Encode writes this list's size to the NumberOfMessageTypesToBeReceived field.</p>
     *
     * @return the UserConnectionOccurrence entries
     */
    public UserConnectionOccurrenceList userConnectionOccurrence() {
        return userConnectionOccurrence;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + userConnectionOccurrence.byteLength();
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
        if (!protocolVersion.parse(data, cursor)) {
            return false;
        }
        cursor += ProtocolVersionField.BYTE_LENGTH;
        if (!userId.parse(data, cursor)) {
            return false;
        }
        cursor += UserIdField.BYTE_LENGTH;
        if (!passwordMd5Encryption.parse(data, cursor)) {
            return false;
        }
        cursor += PasswordMd5EncryptionField.BYTE_LENGTH;
        if (!sessionId.parse(data, cursor)) {
            return false;
        }
        cursor += SessionIdField.BYTE_LENGTH;
        if (!timeHhmmss.parse(data, cursor)) {
            return false;
        }
        cursor += TimeHhmmssField.BYTE_LENGTH;
        if (!exchangeMessageId.parse(data, cursor)) {
            return false;
        }
        cursor += ExchangeMessageIdField.BYTE_LENGTH;
        if (!inactivityInterval.parse(data, cursor)) {
            return false;
        }
        cursor += InactivityIntervalField.BYTE_LENGTH;
        if (!numberOfMessageTypesToBeReceived.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfMessageTypesToBeReceivedField.BYTE_LENGTH;
        if (numberOfMessageTypesToBeReceived.value() == null) {
            return false;
        }
        if (!userConnectionOccurrence.parse(data, cursor, end, numberOfMessageTypesToBeReceived.value())) {
            return false;
        }
        cursor += userConnectionOccurrence.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (userConnectionOccurrence.size() > 99) {
            throw new IllegalStateException("userConnectionOccurrence holds " + userConnectionOccurrence.size() + " entries, more than its count field can state");
        }
        numberOfMessageTypesToBeReceived.value((long) userConnectionOccurrence.size());
        int cursor = offset;
        cursor = protocolVersion.encode(data, cursor);
        cursor = userId.encode(data, cursor);
        cursor = passwordMd5Encryption.encode(data, cursor);
        cursor = sessionId.encode(data, cursor);
        cursor = timeHhmmss.encode(data, cursor);
        cursor = exchangeMessageId.encode(data, cursor);
        cursor = inactivityInterval.encode(data, cursor);
        cursor = numberOfMessageTypesToBeReceived.encode(data, cursor);
        cursor = userConnectionOccurrence.encode(data, cursor);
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
        userConnectionOccurrence.clear();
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
            if (field != numberOfMessageTypesToBeReceived && !field.isRecognized()) {
                return false;
            }
        }
        return userConnectionOccurrence.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfMessageTypesToBeReceived && !field.isValid()) {
                return false;
            }
        }
        if (!userConnectionOccurrence.isValid()) {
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
        if (!protocolVersion.isDecoded()) {
            return Optional.of(protocolVersion);
        }
        if (!userId.isDecoded()) {
            return Optional.of(userId);
        }
        if (!passwordMd5Encryption.isDecoded()) {
            return Optional.of(passwordMd5Encryption);
        }
        if (!sessionId.isDecoded()) {
            return Optional.of(sessionId);
        }
        if (!timeHhmmss.isDecoded()) {
            return Optional.of(timeHhmmss);
        }
        if (!exchangeMessageId.isDecoded()) {
            return Optional.of(exchangeMessageId);
        }
        if (!inactivityInterval.isDecoded()) {
            return Optional.of(inactivityInterval);
        }
        if (!numberOfMessageTypesToBeReceived.isDecoded()) {
            return Optional.of(numberOfMessageTypesToBeReceived);
        }
        if (!userConnectionOccurrence.isDecoded()) {
            return Optional.of(userConnectionOccurrence.failedEntry().flatMap(UserConnectionOccurrenceEntry::failedAt).orElse(numberOfMessageTypesToBeReceived));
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
            case "UserId" -> Optional.of(userId);
            case "PasswordMd5Encryption" -> Optional.of(passwordMd5Encryption);
            case "SessionId" -> Optional.of(sessionId);
            case "TimeHhmmss" -> Optional.of(timeHhmmss);
            case "ExchangeMessageId" -> Optional.of(exchangeMessageId);
            case "InactivityInterval" -> Optional.of(inactivityInterval);
            case "NumberOfMessageTypesToBeReceived" -> Optional.of(numberOfMessageTypesToBeReceived);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof UserConnection message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(userConnectionOccurrence.diffFields(message.userConnectionOccurrence));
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
            userConnectionOccurrence.toFormattedString(builder, options);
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
        userConnectionOccurrence.toFormattedString(builder, nested);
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
        if (!(other instanceof UserConnection message)) {
            return false;
        }
        return fields.equals(message.fields) && userConnectionOccurrence.equals(message.userConnectionOccurrence);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, userConnectionOccurrence);
    }
}
