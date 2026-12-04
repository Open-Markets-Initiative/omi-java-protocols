package omi.bme.meff.marketandorder.bmegate.v1_6.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.bme.meff.marketandorder.bmegate.v1_6.fields.DeltaProtectionTimeField;
import omi.bme.meff.marketandorder.bmegate.v1_6.fields.DeltaProtectionVolumeField;
import omi.bme.meff.marketandorder.bmegate.v1_6.fields.ProductTypeField;
import omi.bme.meff.marketandorder.bmegate.v1_6.fields.RequestIdField;
import omi.bme.meff.marketandorder.bmegate.v1_6.fields.SecurityGroupField;
import omi.bme.meff.marketandorder.bmegate.v1_6.fields.SequenceNumberField;
import omi.bme.meff.marketandorder.bmegate.v1_6.fields.StatusField;
import omi.bme.meff.marketandorder.bmegate.v1_6.types.Field;
import omi.bme.meff.marketandorder.bmegate.v1_6.types.Message;
import omi.bme.meff.marketandorder.bmegate.v1_6.types.PrintOptions;

/**
 * Represents the DeltaProtectionParametersAckNackMessage message from the MarketAndOrder protocol.
 *
 * <p>Sent by the server to confirm a Delta Protection Parameters message</p>
 */
public final class DeltaProtectionParametersAckNackMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Delta Protection Parameters Ack Nack Message";

    /**
     * Message sequence number
     */
    private final SequenceNumberField sequenceNumber = new SequenceNumberField();

    /**
     * Request ID (for application feedback)
     */
    private final RequestIdField requestId = new RequestIdField();

    /**
     * Request accepted or rejected
     */
    private final StatusField status = new StatusField();

    /**
     * Underlying code
     */
    private final SecurityGroupField securityGroup = new SecurityGroupField();

    /**
     * Derivative type
     */
    private final ProductTypeField productType = new ProductTypeField();

    /**
     * Number of seconds for Delta Protection control. Valid values: 0-60 (between 1 and 60 seconds; zero when the trader is not interested in delta protection)
     */
    private final DeltaProtectionTimeField deltaProtectionTime = new DeltaProtectionTimeField();

    /**
     * Total maximum volume during DeltaProtectionTime
     */
    private final DeltaProtectionVolumeField deltaProtectionVolume = new DeltaProtectionVolumeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(sequenceNumber, requestId, status, securityGroup, productType, deltaProtectionTime, deltaProtectionVolume);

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
     * Request ID (for application feedback)
     *
     * @return the RequestId field
     */
    public RequestIdField requestId() {
        return requestId;
    }

    /**
     * Request accepted or rejected
     *
     * @return the Status field
     */
    public StatusField status() {
        return status;
    }

    /**
     * Underlying code
     *
     * @return the SecurityGroup field
     */
    public SecurityGroupField securityGroup() {
        return securityGroup;
    }

    /**
     * Derivative type
     *
     * @return the ProductType field
     */
    public ProductTypeField productType() {
        return productType;
    }

    /**
     * Number of seconds for Delta Protection control. Valid values: 0-60 (between 1 and 60 seconds; zero when the trader is not interested in delta protection)
     *
     * @return the DeltaProtectionTime field
     */
    public DeltaProtectionTimeField deltaProtectionTime() {
        return deltaProtectionTime;
    }

    /**
     * Total maximum volume during DeltaProtectionTime
     *
     * @return the DeltaProtectionVolume field
     */
    public DeltaProtectionVolumeField deltaProtectionVolume() {
        return deltaProtectionVolume;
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
        if (!requestId.parse(data, cursor)) {
            return false;
        }
        cursor += RequestIdField.BYTE_LENGTH;
        if (!status.parse(data, cursor)) {
            return false;
        }
        cursor += StatusField.BYTE_LENGTH;
        if (!securityGroup.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityGroupField.BYTE_LENGTH;
        if (!productType.parse(data, cursor)) {
            return false;
        }
        cursor += ProductTypeField.BYTE_LENGTH;
        if (!deltaProtectionTime.parse(data, cursor)) {
            return false;
        }
        cursor += DeltaProtectionTimeField.BYTE_LENGTH;
        return deltaProtectionVolume.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = sequenceNumber.encode(data, cursor);
        cursor = requestId.encode(data, cursor);
        cursor = status.encode(data, cursor);
        cursor = securityGroup.encode(data, cursor);
        cursor = productType.encode(data, cursor);
        cursor = deltaProtectionTime.encode(data, cursor);
        cursor = deltaProtectionVolume.encode(data, cursor);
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
            case "RequestId" -> Optional.of(requestId);
            case "Status" -> Optional.of(status);
            case "SecurityGroup" -> Optional.of(securityGroup);
            case "ProductType" -> Optional.of(productType);
            case "DeltaProtectionTime" -> Optional.of(deltaProtectionTime);
            case "DeltaProtectionVolume" -> Optional.of(deltaProtectionVolume);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof DeltaProtectionParametersAckNackMessage message)) {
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
        if (!(other instanceof DeltaProtectionParametersAckNackMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
