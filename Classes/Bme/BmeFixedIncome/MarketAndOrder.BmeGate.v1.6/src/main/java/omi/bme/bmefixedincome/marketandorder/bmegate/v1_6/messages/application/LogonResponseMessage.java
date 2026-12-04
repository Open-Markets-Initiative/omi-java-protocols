package omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.EnvironmentCodeField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.ExpectedSequenceNumberField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.HeartBtIntField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.ProtocolVersionField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SequenceNumberField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SequenceNumberToField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.SessionDateField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.fields.TestProductionIndField;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Field;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;
import omi.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.PrintOptions;

/**
 * Represents the LogonResponseMessage message from the MarketAndOrder protocol.
 *
 * <p>The Logon Response message is used by the Server to accept a new session. In this message the sequence number will always be 0</p>
 */
public final class LogonResponseMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Logon Response Message";

    /**
     * Message sequence number
     */
    private final SequenceNumberField sequenceNumber = new SequenceNumberField();

    /**
     * Interval at which messages are sent to verify the connection (Heartbeat message) expressed in seconds
     */
    private final HeartBtIntField heartBtInt = new HeartBtIntField();

    /**
     * Identification of the binary protocol version
     */
    private final ProtocolVersionField protocolVersion = new ProtocolVersionField();

    /**
     * T: Test P: Production
     */
    private final TestProductionIndField testProductionInd = new TestProductionIndField();

    /**
     * Environment code
     */
    private final EnvironmentCodeField environmentCode = new EnvironmentCodeField();

    /**
     * Session Date
     */
    private final SessionDateField sessionDate = new SessionDateField();

    /**
     * Requested sequence number
     */
    private final ExpectedSequenceNumberField expectedSequenceNumber = new ExpectedSequenceNumberField();

    /**
     * Actual sequence number corresponding to the Snapshot
     */
    private final SequenceNumberToField sequenceNumberTo = new SequenceNumberToField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sequenceNumber, heartBtInt, protocolVersion, testProductionInd, environmentCode, sessionDate, expectedSequenceNumber, sequenceNumberTo);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Message sequence number
     *
     * @return the SequenceNumber field
     */
    public SequenceNumberField sequenceNumber() {
        return sequenceNumber;
    }

    /**
     * Interval at which messages are sent to verify the connection (Heartbeat message) expressed in seconds
     *
     * @return the HeartBtInt field
     */
    public HeartBtIntField heartBtInt() {
        return heartBtInt;
    }

    /**
     * Identification of the binary protocol version
     *
     * @return the ProtocolVersion field
     */
    public ProtocolVersionField protocolVersion() {
        return protocolVersion;
    }

    /**
     * T: Test P: Production
     *
     * @return the TestProductionInd field
     */
    public TestProductionIndField testProductionInd() {
        return testProductionInd;
    }

    /**
     * Environment code
     *
     * @return the EnvironmentCode field
     */
    public EnvironmentCodeField environmentCode() {
        return environmentCode;
    }

    /**
     * Session Date
     *
     * @return the SessionDate field
     */
    public SessionDateField sessionDate() {
        return sessionDate;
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
     * Actual sequence number corresponding to the Snapshot
     *
     * @return the SequenceNumberTo field
     */
    public SequenceNumberToField sequenceNumberTo() {
        return sequenceNumberTo;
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
        if (!sequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += SequenceNumberField.BYTE_LENGTH;
        if (!heartBtInt.parse(data, cursor)) {
            return false;
        }
        cursor += HeartBtIntField.BYTE_LENGTH;
        if (!protocolVersion.parse(data, cursor)) {
            return false;
        }
        cursor += ProtocolVersionField.BYTE_LENGTH;
        if (!testProductionInd.parse(data, cursor)) {
            return false;
        }
        cursor += TestProductionIndField.BYTE_LENGTH;
        if (!environmentCode.parse(data, cursor)) {
            return false;
        }
        cursor += EnvironmentCodeField.BYTE_LENGTH;
        if (!sessionDate.parse(data, cursor)) {
            return false;
        }
        cursor += SessionDateField.BYTE_LENGTH;
        if (!expectedSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ExpectedSequenceNumberField.BYTE_LENGTH;
        return sequenceNumberTo.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sequenceNumber.encode(data, cursor);
        cursor = heartBtInt.encode(data, cursor);
        cursor = protocolVersion.encode(data, cursor);
        cursor = testProductionInd.encode(data, cursor);
        cursor = environmentCode.encode(data, cursor);
        cursor = sessionDate.encode(data, cursor);
        cursor = expectedSequenceNumber.encode(data, cursor);
        cursor = sequenceNumberTo.encode(data, cursor);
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
            case "SequenceNumber" -> Optional.of(sequenceNumber);
            case "HeartBtInt" -> Optional.of(heartBtInt);
            case "ProtocolVersion" -> Optional.of(protocolVersion);
            case "TestProductionInd" -> Optional.of(testProductionInd);
            case "EnvironmentCode" -> Optional.of(environmentCode);
            case "SessionDate" -> Optional.of(sessionDate);
            case "ExpectedSequenceNumber" -> Optional.of(expectedSequenceNumber);
            case "SequenceNumberTo" -> Optional.of(sequenceNumberTo);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof LogonResponseMessage message)) {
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
        if (!(other instanceof LogonResponseMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
