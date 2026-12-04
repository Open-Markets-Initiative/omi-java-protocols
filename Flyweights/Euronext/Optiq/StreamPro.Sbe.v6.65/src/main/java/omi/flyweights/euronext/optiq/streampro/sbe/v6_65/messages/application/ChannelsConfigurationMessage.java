package omi.flyweights.euronext.optiq.streampro.sbe.v6_65.messages.application;

import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.ChannelType;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.EmitterType;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.Environment;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.OptiqSegmentOptional;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.enums.Subsegment;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.types.Codec;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.types.Flyweight;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.types.Message;
import omi.flyweights.euronext.optiq.streampro.sbe.v6_65.types.TextView;

/**
 * Represents the ChannelsConfigurationMessage message from the StreamPro protocol.
 *
 * <p>
 * ChannelsConfigurationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ChannelsConfigurationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Channels Configuration Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 793;

    /**
     * Where {@link #messageName()} starts, from the message's start.
     */
    public static final int MESSAGE_NAME_OFFSET = 0;

    /**
     * Where {@link #sessionTradingDay()} starts, from the message's start.
     */
    public static final int SESSION_TRADING_DAY_OFFSET = 255;

    /**
     * Where {@link #kafkaTopicName()} starts, from the message's start.
     */
    public static final int KAFKA_TOPIC_NAME_OFFSET = 257;

    /**
     * Where {@link #kafkaTopicContentLabel()} starts, from the message's start.
     */
    public static final int KAFKA_TOPIC_CONTENT_LABEL_OFFSET = 277;

    /**
     * Where {@link #dataSetFamily()} starts, from the message's start.
     */
    public static final int DATA_SET_FAMILY_OFFSET = 532;

    /**
     * Where {@link #environment()} starts, from the message's start.
     */
    public static final int ENVIRONMENT_OFFSET = 787;

    /**
     * Where {@link #partitionNumber()} starts, from the message's start.
     */
    public static final int PARTITION_NUMBER_OFFSET = 788;

    /**
     * Where {@link #optiqSegmentOptional()} starts, from the message's start.
     */
    public static final int OPTIQ_SEGMENT_OPTIONAL_OFFSET = 789;

    /**
     * Where {@link #subsegment()} starts, from the message's start.
     */
    public static final int SUBSEGMENT_OFFSET = 790;

    /**
     * Where {@link #channelType()} starts, from the message's start.
     */
    public static final int CHANNEL_TYPE_OFFSET = 791;

    /**
     * Where {@link #emitterType()} starts, from the message's start.
     */
    public static final int EMITTER_TYPE_OFFSET = 792;

    private final TextView messageNameView = new TextView(255, (byte) '\u0000', false, true);

    private final TextView kafkaTopicNameView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView kafkaTopicContentLabelView = new TextView(255, (byte) '\u0000', false, true);

    private final TextView dataSetFamilyView = new TextView(255, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ChannelsConfigurationMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * messageName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView messageName() {
        return messageNameView.wrap(buffer, offset + MESSAGE_NAME_OFFSET);
    }

    /**
     * sessionTradingDay
     *
     * @return the value
     */
    public int sessionTradingDay() {
        return Codec.getShortLE(buffer, offset + SESSION_TRADING_DAY_OFFSET) & 0xFFFF;
    }

    /**
     * kafkaTopicName
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView kafkaTopicName() {
        return kafkaTopicNameView.wrap(buffer, offset + KAFKA_TOPIC_NAME_OFFSET);
    }

    /**
     * kafkaTopicContentLabel
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView kafkaTopicContentLabel() {
        return kafkaTopicContentLabelView.wrap(buffer, offset + KAFKA_TOPIC_CONTENT_LABEL_OFFSET);
    }

    /**
     * dataSetFamily
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView dataSetFamily() {
        return dataSetFamilyView.wrap(buffer, offset + DATA_SET_FAMILY_OFFSET);
    }

    /**
     * environment
     *
     * @return the value, or null when the protocol declares none for {@link #environmentRaw()}
     */
    public Environment environment() {
        return Environment.get(environmentRaw());
    }

    /**
     * environment
     *
     * @return the value as it was sent
     */
    public short environmentRaw() {
        return (short) (buffer.getByte(offset + ENVIRONMENT_OFFSET) & 0xFF);
    }

    /**
     * partitionNumber
     *
     * @return the value
     */
    public short partitionNumber() {
        return (short) (buffer.getByte(offset + PARTITION_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * optiqSegment
     *
     * @return the value, or null when the protocol declares none for {@link #optiqSegmentOptionalRaw()}
     */
    public OptiqSegmentOptional optiqSegmentOptional() {
        return OptiqSegmentOptional.get(optiqSegmentOptionalRaw());
    }

    /**
     * optiqSegment
     *
     * @return the value as it was sent
     */
    public short optiqSegmentOptionalRaw() {
        return (short) (buffer.getByte(offset + OPTIQ_SEGMENT_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * subsegment
     *
     * @return the value, or null when the protocol declares none for {@link #subsegmentRaw()}
     */
    public Subsegment subsegment() {
        return Subsegment.get(subsegmentRaw());
    }

    /**
     * subsegment
     *
     * @return the value as it was sent
     */
    public short subsegmentRaw() {
        return (short) (buffer.getByte(offset + SUBSEGMENT_OFFSET) & 0xFF);
    }

    /**
     * channelType
     *
     * @return the value, or null when the protocol declares none for {@link #channelTypeRaw()}
     */
    public ChannelType channelType() {
        return ChannelType.get(channelTypeRaw());
    }

    /**
     * channelType
     *
     * @return the value as it was sent
     */
    public short channelTypeRaw() {
        return (short) (buffer.getByte(offset + CHANNEL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * emitterType
     *
     * @return the value, or null when the protocol declares none for {@link #emitterTypeRaw()}
     */
    public EmitterType emitterType() {
        return EmitterType.get(emitterTypeRaw());
    }

    /**
     * emitterType
     *
     * @return the value as it was sent
     */
    public short emitterTypeRaw() {
        return (short) (buffer.getByte(offset + EMITTER_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageName=").append(messageName());
        builder.append(", sessionTradingDay=").append(sessionTradingDay());
        builder.append(", kafkaTopicName=").append(kafkaTopicName());
        builder.append(", kafkaTopicContentLabel=").append(kafkaTopicContentLabel());
        builder.append(", dataSetFamily=").append(dataSetFamily());
        Environment environment = environment();
        if (environment == null) {
            builder.append(", environment=").append(environmentRaw());
        }
        else {
            builder.append(", environment=").append(environment.name());
        }
        builder.append(", partitionNumber=").append(partitionNumber());
        OptiqSegmentOptional optiqSegmentOptional = optiqSegmentOptional();
        if (optiqSegmentOptional == null) {
            builder.append(", optiqSegmentOptional=").append(optiqSegmentOptionalRaw());
        }
        else {
            builder.append(", optiqSegmentOptional=").append(optiqSegmentOptional.name());
        }
        Subsegment subsegment = subsegment();
        if (subsegment == null) {
            builder.append(", subsegment=").append(subsegmentRaw());
        }
        else {
            builder.append(", subsegment=").append(subsegment.name());
        }
        ChannelType channelType = channelType();
        if (channelType == null) {
            builder.append(", channelType=").append(channelTypeRaw());
        }
        else {
            builder.append(", channelType=").append(channelType.name());
        }
        EmitterType emitterType = emitterType();
        if (emitterType == null) {
            builder.append(", emitterType=").append(emitterTypeRaw());
        }
        else {
            builder.append(", emitterType=").append(emitterType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
