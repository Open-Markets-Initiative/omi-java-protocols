package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.messages.application;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.UserStatus;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Codec;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Message;

/**
 * Represents the UserNotificationMessage message from the Memo protocol.
 *
 * <p>
 * UserNotificationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UserNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "User Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #userStatus()} starts, from the message's start.
     */
    public static final int USER_STATUS_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UserNotificationMessage() {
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
     * Time of message transmission always expressed in UTC (Universal Time Coordinated, also known as GMT)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongBE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Reason for notification.
     *
     * @return the value, or null when the protocol declares none for {@link #userStatusRaw()}
     */
    public UserStatus userStatus() {
        return UserStatus.get(userStatusRaw());
    }

    /**
     * Reason for notification.
     *
     * @return the value as it was sent
     */
    public short userStatusRaw() {
        return (short) (buffer.getByte(offset + USER_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        UserStatus userStatus = userStatus();
        if (userStatus == null) {
            builder.append(", userStatus=").append(userStatusRaw());
        }
        else {
            builder.append(", userStatus=").append(userStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
