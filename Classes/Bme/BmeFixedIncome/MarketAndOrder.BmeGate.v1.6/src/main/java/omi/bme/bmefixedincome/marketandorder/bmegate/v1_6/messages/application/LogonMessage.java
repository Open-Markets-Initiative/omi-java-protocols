package omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.ExpectedSequenceNumberField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.PasswordField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.ProtocolVersionField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SoftwareNameField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SubscriptionsField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.UsernameField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.PrintOptions;

/**
 * Represents the LogonMessage message from the MarketAndOrder protocol.
 *
 * <p>The Logon message is used to start a session by the client application</p>
 */
public final class LogonMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 53;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Logon Message";

    /**
     * Identifier of the user as assigned by BME
     */
    private final UsernameField username = new UsernameField();

    /**
     * User password
     */
    private final PasswordField password = new PasswordField();

    /**
     * Descriptive string of the software name used
     */
    private final SoftwareNameField softwareName = new SoftwareNameField();

    /**
     * Requested sequence number
     */
    private final ExpectedSequenceNumberField expectedSequenceNumber = new ExpectedSequenceNumberField();

    /**
     * Bit mask: 0: Snapshot mode (only relevant in the Market and Order channel) 1: Public orders (only relevant in the Market &amp; Order channel) 2: Public trades (only relevant in the Market &amp; Order channel) 3: RFQ information (only relevant in the Market &amp; Order channel) and Indications of Interest (relevant in the Market &amp; Order channel and in the Order channel) 4: Security List (only relevant in the Order channel) 5: Trading Session Status and News (only relevant in the Order channel) 6: Security Status / Family Status (only relevant in the Order channel) 7: Statistics (only relevant in the Order channel)
     */
    private final SubscriptionsField subscriptions = new SubscriptionsField();

    /**
     * Identification of the binary protocol version
     */
    private final ProtocolVersionField protocolVersion = new ProtocolVersionField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(username, password, softwareName, expectedSequenceNumber, subscriptions, protocolVersion);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Identifier of the user as assigned by BME
     *
     * @return the Username field
     */
    public UsernameField username() {
        return username;
    }

    /**
     * User password
     *
     * @return the Password field
     */
    public PasswordField password() {
        return password;
    }

    /**
     * Descriptive string of the software name used
     *
     * @return the SoftwareName field
     */
    public SoftwareNameField softwareName() {
        return softwareName;
    }

    /**
     * Requested sequence number
     *
     * @return the ExpectedSequenceNumber field
     */
    public ExpectedSequenceNumberField expectedSequenceNumber() {
        return expectedSequenceNumber;
    }

    /**
     * Bit mask: 0: Snapshot mode (only relevant in the Market and Order channel) 1: Public orders (only relevant in the Market &amp; Order channel) 2: Public trades (only relevant in the Market &amp; Order channel) 3: RFQ information (only relevant in the Market &amp; Order channel) and Indications of Interest (relevant in the Market &amp; Order channel and in the Order channel) 4: Security List (only relevant in the Order channel) 5: Trading Session Status and News (only relevant in the Order channel) 6: Security Status / Family Status (only relevant in the Order channel) 7: Statistics (only relevant in the Order channel)
     *
     * @return the Subscriptions field
     */
    public SubscriptionsField subscriptions() {
        return subscriptions;
    }

    /**
     * Identification of the binary protocol version
     *
     * @return the ProtocolVersion field
     */
    public ProtocolVersionField protocolVersion() {
        return protocolVersion;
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
        if (!username.parse(data, cursor)) {
            return false;
        }
        cursor += UsernameField.BYTE_LENGTH;
        if (!password.parse(data, cursor)) {
            return false;
        }
        cursor += PasswordField.BYTE_LENGTH;
        if (!softwareName.parse(data, cursor)) {
            return false;
        }
        cursor += SoftwareNameField.BYTE_LENGTH;
        if (!expectedSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ExpectedSequenceNumberField.BYTE_LENGTH;
        if (!subscriptions.parse(data, cursor)) {
            return false;
        }
        cursor += SubscriptionsField.BYTE_LENGTH;
        return protocolVersion.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = username.encode(data, cursor);
        cursor = password.encode(data, cursor);
        cursor = softwareName.encode(data, cursor);
        cursor = expectedSequenceNumber.encode(data, cursor);
        cursor = subscriptions.encode(data, cursor);
        cursor = protocolVersion.encode(data, cursor);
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
            case "Username" -> Optional.of(username);
            case "Password" -> Optional.of(password);
            case "SoftwareName" -> Optional.of(softwareName);
            case "ExpectedSequenceNumber" -> Optional.of(expectedSequenceNumber);
            case "Subscriptions" -> Optional.of(subscriptions);
            case "ProtocolVersion" -> Optional.of(protocolVersion);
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
