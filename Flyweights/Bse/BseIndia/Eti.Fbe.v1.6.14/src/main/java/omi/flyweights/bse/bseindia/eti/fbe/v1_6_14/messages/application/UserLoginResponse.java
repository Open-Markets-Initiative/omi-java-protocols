package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;

/**
 * Represents the UserLoginResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UserLoginResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "User Login Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 10;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 18;

    /**
     * Where {@link #lastLoginTime()} starts, from the message's start.
     */
    public static final int LAST_LOGIN_TIME_OFFSET = 26;

    /**
     * Where {@link #daysLeftForPasswdExpiry()} starts, from the message's start.
     */
    public static final int DAYS_LEFT_FOR_PASSWD_EXPIRY_OFFSET = 34;

    /**
     * Where {@link #graceLoginsLeft()} starts, from the message's start.
     */
    public static final int GRACE_LOGINS_LEFT_OFFSET = 35;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UserLoginResponse() {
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
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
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
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Login Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long lastLoginTime() {
        return Codec.getLongLE(buffer, offset + LAST_LOGIN_TIME_OFFSET);
    }

    /**
     * Days Left For Passwd Expiry
     *
     * @return the value
     */
    public short daysLeftForPasswdExpiry() {
        return (short) (buffer.getByte(offset + DAYS_LEFT_FOR_PASSWD_EXPIRY_OFFSET) & 0xFF);
    }

    /**
     * Grace Logins Left
     *
     * @return the value
     */
    public short graceLoginsLeft() {
        return (short) (buffer.getByte(offset + GRACE_LOGINS_LEFT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", lastLoginTime=").append(lastLoginTime());
        builder.append(", daysLeftForPasswdExpiry=").append(daysLeftForPasswdExpiry());
        builder.append(", graceLoginsLeft=").append(graceLoginsLeft());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
