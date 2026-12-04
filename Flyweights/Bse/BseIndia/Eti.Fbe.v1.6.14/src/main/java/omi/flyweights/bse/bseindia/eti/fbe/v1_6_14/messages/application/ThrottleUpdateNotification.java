package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;

/**
 * Represents the ThrottleUpdateNotification message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ThrottleUpdateNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Throttle Update Notification";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #throttleTimeInterval()} starts, from the message's start.
     */
    public static final int THROTTLE_TIME_INTERVAL_OFFSET = 10;

    /**
     * Where {@link #throttleNoMsgs()} starts, from the message's start.
     */
    public static final int THROTTLE_NO_MSGS_OFFSET = 18;

    /**
     * Where {@link #throttleDisconnectLimit()} starts, from the message's start.
     */
    public static final int THROTTLE_DISCONNECT_LIMIT_OFFSET = 22;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ThrottleUpdateNotification() {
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
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Throttle Time Interval
     *
     * @return the value
     */
    public long throttleTimeInterval() {
        return Codec.getLongLE(buffer, offset + THROTTLE_TIME_INTERVAL_OFFSET);
    }

    /**
     * Throttle No Msgs
     *
     * @return the value
     */
    public long throttleNoMsgs() {
        return Codec.getIntLE(buffer, offset + THROTTLE_NO_MSGS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Throttle Disconnect Limit
     *
     * @return the value
     */
    public long throttleDisconnectLimit() {
        return Codec.getIntLE(buffer, offset + THROTTLE_DISCONNECT_LIMIT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", throttleTimeInterval=").append(throttleTimeInterval());
        builder.append(", throttleNoMsgs=").append(throttleNoMsgs());
        builder.append(", throttleDisconnectLimit=").append(throttleDisconnectLimit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
