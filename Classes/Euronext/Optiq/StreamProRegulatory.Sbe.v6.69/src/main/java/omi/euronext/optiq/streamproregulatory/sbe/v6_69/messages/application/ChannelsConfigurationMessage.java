package omi.euronext.optiq.streamproregulatory.sbe.v6_69.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.ChannelTypeField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.DataSetFamilyField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.EmitterTypeField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.EnvironmentField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.KafkaTopicContentLabelField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.KafkaTopicNameField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.MessageNameField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.OptiqSegmentField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.PartitionNumberField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.SessionTradingDayField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.fields.SubsegmentField;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.types.Field;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.types.Message;
import omi.euronext.optiq.streamproregulatory.sbe.v6_69.types.PrintOptions;

/**
 * Represents the ChannelsConfigurationMessage message from the StreamProRegulatory protocol.
 *
 * <p>ChannelsConfigurationMessage</p>
 */
public final class ChannelsConfigurationMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 793;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Channels Configuration Message";

    /**
     * messageName
     */
    private final MessageNameField messageName = new MessageNameField();

    /**
     * sessionTradingDay
     */
    private final SessionTradingDayField sessionTradingDay = new SessionTradingDayField();

    /**
     * kafkaTopicName
     */
    private final KafkaTopicNameField kafkaTopicName = new KafkaTopicNameField();

    /**
     * kafkaTopicContentLabel
     */
    private final KafkaTopicContentLabelField kafkaTopicContentLabel = new KafkaTopicContentLabelField();

    /**
     * dataSetFamily
     */
    private final DataSetFamilyField dataSetFamily = new DataSetFamilyField();

    /**
     * environment
     */
    private final EnvironmentField environment = new EnvironmentField();

    /**
     * partitionNumber
     */
    private final PartitionNumberField partitionNumber = new PartitionNumberField();

    /**
     * optiqSegment
     */
    private final OptiqSegmentField optiqSegment = new OptiqSegmentField();

    /**
     * subsegment
     */
    private final SubsegmentField subsegment = new SubsegmentField();

    /**
     * channelType
     */
    private final ChannelTypeField channelType = new ChannelTypeField();

    /**
     * emitterType
     */
    private final EmitterTypeField emitterType = new EmitterTypeField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageName, sessionTradingDay, kafkaTopicName, kafkaTopicContentLabel, dataSetFamily, environment, partitionNumber, optiqSegment, subsegment, channelType, emitterType);

    private byte[] buffer;

    private boolean decoded;

    /**
     * messageName
     *
     * @return the MessageName field
     */
    public MessageNameField messageName() {
        return messageName;
    }

    /**
     * sessionTradingDay
     *
     * @return the SessionTradingDay field
     */
    public SessionTradingDayField sessionTradingDay() {
        return sessionTradingDay;
    }

    /**
     * kafkaTopicName
     *
     * @return the KafkaTopicName field
     */
    public KafkaTopicNameField kafkaTopicName() {
        return kafkaTopicName;
    }

    /**
     * kafkaTopicContentLabel
     *
     * @return the KafkaTopicContentLabel field
     */
    public KafkaTopicContentLabelField kafkaTopicContentLabel() {
        return kafkaTopicContentLabel;
    }

    /**
     * dataSetFamily
     *
     * @return the DataSetFamily field
     */
    public DataSetFamilyField dataSetFamily() {
        return dataSetFamily;
    }

    /**
     * environment
     *
     * @return the Environment field
     */
    public EnvironmentField environment() {
        return environment;
    }

    /**
     * partitionNumber
     *
     * @return the PartitionNumber field
     */
    public PartitionNumberField partitionNumber() {
        return partitionNumber;
    }

    /**
     * optiqSegment
     *
     * @return the OptiqSegment field
     */
    public OptiqSegmentField optiqSegment() {
        return optiqSegment;
    }

    /**
     * subsegment
     *
     * @return the Subsegment field
     */
    public SubsegmentField subsegment() {
        return subsegment;
    }

    /**
     * channelType
     *
     * @return the ChannelType field
     */
    public ChannelTypeField channelType() {
        return channelType;
    }

    /**
     * emitterType
     *
     * @return the EmitterType field
     */
    public EmitterTypeField emitterType() {
        return emitterType;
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
        if (!messageName.parse(data, cursor)) {
            return false;
        }
        cursor += MessageNameField.BYTE_LENGTH;
        if (!sessionTradingDay.parse(data, cursor)) {
            return false;
        }
        cursor += SessionTradingDayField.BYTE_LENGTH;
        if (!kafkaTopicName.parse(data, cursor)) {
            return false;
        }
        cursor += KafkaTopicNameField.BYTE_LENGTH;
        if (!kafkaTopicContentLabel.parse(data, cursor)) {
            return false;
        }
        cursor += KafkaTopicContentLabelField.BYTE_LENGTH;
        if (!dataSetFamily.parse(data, cursor)) {
            return false;
        }
        cursor += DataSetFamilyField.BYTE_LENGTH;
        if (!environment.parse(data, cursor)) {
            return false;
        }
        cursor += EnvironmentField.BYTE_LENGTH;
        if (!partitionNumber.parse(data, cursor)) {
            return false;
        }
        cursor += PartitionNumberField.BYTE_LENGTH;
        if (!optiqSegment.parse(data, cursor)) {
            return false;
        }
        cursor += OptiqSegmentField.BYTE_LENGTH;
        if (!subsegment.parse(data, cursor)) {
            return false;
        }
        cursor += SubsegmentField.BYTE_LENGTH;
        if (!channelType.parse(data, cursor)) {
            return false;
        }
        cursor += ChannelTypeField.BYTE_LENGTH;
        return emitterType.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageName.encode(data, cursor);
        cursor = sessionTradingDay.encode(data, cursor);
        cursor = kafkaTopicName.encode(data, cursor);
        cursor = kafkaTopicContentLabel.encode(data, cursor);
        cursor = dataSetFamily.encode(data, cursor);
        cursor = environment.encode(data, cursor);
        cursor = partitionNumber.encode(data, cursor);
        cursor = optiqSegment.encode(data, cursor);
        cursor = subsegment.encode(data, cursor);
        cursor = channelType.encode(data, cursor);
        cursor = emitterType.encode(data, cursor);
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
            case "MessageName" -> Optional.of(messageName);
            case "SessionTradingDay" -> Optional.of(sessionTradingDay);
            case "KafkaTopicName" -> Optional.of(kafkaTopicName);
            case "KafkaTopicContentLabel" -> Optional.of(kafkaTopicContentLabel);
            case "DataSetFamily" -> Optional.of(dataSetFamily);
            case "Environment" -> Optional.of(environment);
            case "PartitionNumber" -> Optional.of(partitionNumber);
            case "OptiqSegment" -> Optional.of(optiqSegment);
            case "Subsegment" -> Optional.of(subsegment);
            case "ChannelType" -> Optional.of(channelType);
            case "EmitterType" -> Optional.of(emitterType);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ChannelsConfigurationMessage message)) {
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
        if (!(other instanceof ChannelsConfigurationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
