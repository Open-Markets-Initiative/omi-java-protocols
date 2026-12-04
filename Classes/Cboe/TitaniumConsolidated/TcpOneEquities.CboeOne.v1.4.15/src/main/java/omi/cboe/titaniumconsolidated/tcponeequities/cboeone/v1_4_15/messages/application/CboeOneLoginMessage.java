package omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.fields.FillerField;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.fields.NextSequenceField;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.fields.PasswordField;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.fields.SessionSubIdField;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.fields.UsernameField;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.types.Field;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.types.Message;
import omi.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.types.PrintOptions;

/**
 * Represents the CboeOneLoginMessage message from the TcpOneEquities protocol.
 *
 * <p>The Cboe One Login message is the first message sent to the server by a user's process after its connection to the server is established.</p>
 */
public final class CboeOneLoginMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Cboe One Login Message";

    /**
     * SessionSubId supplied by Cboe.
     */
    private final SessionSubIdField sessionSubId = new SessionSubIdField();

    /**
     * Username supplied by Cboe
     */
    private final UsernameField username = new UsernameField();

    /**
     * (space filled)
     */
    private final FillerField filler = new FillerField();

    /**
     * Password supplied by Cboe
     */
    private final PasswordField password = new PasswordField();

    /**
     * Sequence number of the next sequenced message expected by the user.
     */
    private final NextSequenceField nextSequence = new NextSequenceField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sessionSubId, username, filler, password, nextSequence);

    private byte[] buffer;

    private boolean decoded;

    /**
     * SessionSubId supplied by Cboe.
     *
     * @return the SessionSubId field
     */
    public SessionSubIdField sessionSubId() {
        return sessionSubId;
    }

    /**
     * Username supplied by Cboe
     *
     * @return the Username field
     */
    public UsernameField username() {
        return username;
    }

    /**
     * (space filled)
     *
     * @return the Filler field
     */
    public FillerField filler() {
        return filler;
    }

    /**
     * Password supplied by Cboe
     *
     * @return the Password field
     */
    public PasswordField password() {
        return password;
    }

    /**
     * Sequence number of the next sequenced message expected by the user.
     *
     * @return the NextSequence field
     */
    public NextSequenceField nextSequence() {
        return nextSequence;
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
        if (!sessionSubId.parse(data, cursor)) {
            return false;
        }
        cursor += SessionSubIdField.BYTE_LENGTH;
        if (!username.parse(data, cursor)) {
            return false;
        }
        cursor += UsernameField.BYTE_LENGTH;
        if (!filler.parse(data, cursor)) {
            return false;
        }
        cursor += FillerField.BYTE_LENGTH;
        if (!password.parse(data, cursor)) {
            return false;
        }
        cursor += PasswordField.BYTE_LENGTH;
        return nextSequence.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sessionSubId.encode(data, cursor);
        cursor = username.encode(data, cursor);
        cursor = filler.encode(data, cursor);
        cursor = password.encode(data, cursor);
        cursor = nextSequence.encode(data, cursor);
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
            case "SessionSubId" -> Optional.of(sessionSubId);
            case "Username" -> Optional.of(username);
            case "Filler" -> Optional.of(filler);
            case "Password" -> Optional.of(password);
            case "NextSequence" -> Optional.of(nextSequence);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CboeOneLoginMessage message)) {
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
        if (!(other instanceof CboeOneLoginMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
