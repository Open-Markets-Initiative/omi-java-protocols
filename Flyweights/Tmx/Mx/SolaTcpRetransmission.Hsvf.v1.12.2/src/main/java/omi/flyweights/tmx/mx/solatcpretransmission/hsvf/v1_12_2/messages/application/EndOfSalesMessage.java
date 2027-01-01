package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.messages.application;

import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.types.Codec;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.types.Flyweight;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_12_2.types.Message;

/**
 * Represents the EndOfSalesMessage message from the SolaTcpRetransmission protocol.
 *
 * <p>
 * The S: End of Sales message is sent when there is no more trading activity to be transmitted. This occurs after the closing of the market.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfSalesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Sales Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #messageTimestamp()} starts, from the message's start.
     */
    public static final int MESSAGE_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 13;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfSalesMessage() {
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
     * Message Timestamp
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long messageTimestamp() {
        return Codec.getClock(buffer, offset + MESSAGE_TIMESTAMP_OFFSET, 12, "hhiissffffff");
    }

    /**
     * Time
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long time() {
        return Codec.getClock(buffer, offset + TIME_OFFSET, 6, "hhiiss");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageTimestamp=");
        Codec.appendText(builder, buffer, offset + MESSAGE_TIMESTAMP_OFFSET, 12);
        builder.append(", time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
