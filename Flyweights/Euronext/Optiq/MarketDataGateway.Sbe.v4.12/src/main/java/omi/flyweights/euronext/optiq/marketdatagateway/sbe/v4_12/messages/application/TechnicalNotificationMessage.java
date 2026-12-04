package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_12.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_12.enums.TechnicalNotificationType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_12.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_12.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_12.types.Message;

/**
 * Represents the TechnicalNotificationMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * TechnicalNotificationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TechnicalNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Technical Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #mdSeqNumOptional()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #technicalNotificationType()} starts, from the message's start.
     */
    public static final int TECHNICAL_NOTIFICATION_TYPE_OFFSET = 8;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 9;

    /**
     * Where {@link #retransmissionStartTime()} starts, from the message's start.
     */
    public static final int RETRANSMISSION_START_TIME_OFFSET = 10;

    /**
     * Where {@link #retransmissionEndTime()} starts, from the message's start.
     */
    public static final int RETRANSMISSION_END_TIME_OFFSET = 18;

    /**
     * Where {@link #symbolIndexOptional()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OPTIONAL_OFFSET = 26;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TechnicalNotificationMessage() {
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
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNumOptional() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OPTIONAL_OFFSET);
    }

    /**
     * technicalNotificationType
     *
     * @return the value, or null when the protocol declares none for {@link #technicalNotificationTypeRaw()}
     */
    public TechnicalNotificationType technicalNotificationType() {
        return TechnicalNotificationType.get(technicalNotificationTypeRaw());
    }

    /**
     * technicalNotificationType
     *
     * @return the value as it was sent
     */
    public short technicalNotificationTypeRaw() {
        return (short) (buffer.getByte(offset + TECHNICAL_NOTIFICATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * rebroadcastIndicator
     *
     * @return the value
     */
    public short rebroadcastIndicator() {
        return (short) (buffer.getByte(offset + REBROADCAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * retransmissionStartTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long retransmissionStartTime() {
        return Codec.getLongLE(buffer, offset + RETRANSMISSION_START_TIME_OFFSET);
    }

    /**
     * retransmissionEndTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long retransmissionEndTime() {
        return Codec.getLongLE(buffer, offset + RETRANSMISSION_END_TIME_OFFSET);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndexOptional() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNumOptional=").append(Long.toUnsignedString(mdSeqNumOptional()));
        TechnicalNotificationType technicalNotificationType = technicalNotificationType();
        if (technicalNotificationType == null) {
            builder.append(", technicalNotificationType=").append(technicalNotificationTypeRaw());
        }
        else {
            builder.append(", technicalNotificationType=").append(technicalNotificationType.name());
        }
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        builder.append(", retransmissionStartTime=").append(retransmissionStartTime());
        builder.append(", retransmissionEndTime=").append(retransmissionEndTime());
        builder.append(", symbolIndexOptional=").append(symbolIndexOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
