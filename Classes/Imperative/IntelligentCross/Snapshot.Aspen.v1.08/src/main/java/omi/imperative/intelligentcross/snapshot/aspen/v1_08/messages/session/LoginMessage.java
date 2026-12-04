package omi.imperative.intelligentcross.snapshot.aspen.v1_08.messages.session;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.imperative.intelligentcross.snapshot.aspen.v1_08.fields.FeedIdentifierField;
import omi.imperative.intelligentcross.snapshot.aspen.v1_08.fields.LoginSequenceField;
import omi.imperative.intelligentcross.snapshot.aspen.v1_08.fields.MarketDayIdentifierField;
import omi.imperative.intelligentcross.snapshot.aspen.v1_08.fields.PassField;
import omi.imperative.intelligentcross.snapshot.aspen.v1_08.fields.UserField;
import omi.imperative.intelligentcross.snapshot.aspen.v1_08.types.Field;
import omi.imperative.intelligentcross.snapshot.aspen.v1_08.types.Message;
import omi.imperative.intelligentcross.snapshot.aspen.v1_08.types.PrintOptions;

/**
 * Represents the LoginMessage message from the Snapshot protocol.
 *
 * <p>The client must login to the server before it will receive data</p>
 */
public final class LoginMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'L';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Login Message";

    /**
     * Username
     */
    private final UserField user = new UserField();

    /**
     * Password
     */
    private final PassField pass = new PassField();

    /**
     * Unique identifier for trading day
     */
    private final MarketDayIdentifierField marketDayIdentifier = new MarketDayIdentifierField();

    /**
     * Unique code for feed
     */
    private final FeedIdentifierField feedIdentifier = new FeedIdentifierField();

    /**
     * Requested starting sequence, or with Successful Login the sequence number of the next Binary Data message, in ASCII; 0 starts at the latest message and a snapshot connection must specify 1
     */
    private final LoginSequenceField loginSequence = new LoginSequenceField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(user, pass, marketDayIdentifier, feedIdentifier, loginSequence);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Username
     *
     * @return the User field
     */
    public UserField user() {
        return user;
    }

    /**
     * Password
     *
     * @return the Pass field
     */
    public PassField pass() {
        return pass;
    }

    /**
     * Unique identifier for trading day
     *
     * @return the MarketDayIdentifier field
     */
    public MarketDayIdentifierField marketDayIdentifier() {
        return marketDayIdentifier;
    }

    /**
     * Unique code for feed
     *
     * @return the FeedIdentifier field
     */
    public FeedIdentifierField feedIdentifier() {
        return feedIdentifier;
    }

    /**
     * Requested starting sequence, or with Successful Login the sequence number of the next Binary Data message, in ASCII; 0 starts at the latest message and a snapshot connection must specify 1
     *
     * @return the LoginSequence field
     */
    public LoginSequenceField loginSequence() {
        return loginSequence;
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
        if (!user.parse(data, cursor)) {
            return false;
        }
        cursor += UserField.BYTE_LENGTH;
        if (!pass.parse(data, cursor)) {
            return false;
        }
        cursor += PassField.BYTE_LENGTH;
        if (!marketDayIdentifier.parse(data, cursor)) {
            return false;
        }
        cursor += MarketDayIdentifierField.BYTE_LENGTH;
        if (!feedIdentifier.parse(data, cursor)) {
            return false;
        }
        cursor += FeedIdentifierField.BYTE_LENGTH;
        return loginSequence.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = user.encode(data, cursor);
        cursor = pass.encode(data, cursor);
        cursor = marketDayIdentifier.encode(data, cursor);
        cursor = feedIdentifier.encode(data, cursor);
        cursor = loginSequence.encode(data, cursor);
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
            case "User" -> Optional.of(user);
            case "Pass" -> Optional.of(pass);
            case "MarketDayIdentifier" -> Optional.of(marketDayIdentifier);
            case "FeedIdentifier" -> Optional.of(feedIdentifier);
            case "LoginSequence" -> Optional.of(loginSequence);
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
