package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.TradSesMode;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.TextView;

/**
 * Represents the LogonResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 98;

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
     * Where {@link #throttleTimeInterval()} starts, from the message's start.
     */
    public static final int THROTTLE_TIME_INTERVAL_OFFSET = 26;

    /**
     * Where {@link #lastLoginTime()} starts, from the message's start.
     */
    public static final int LAST_LOGIN_TIME_OFFSET = 34;

    /**
     * Where {@link #lastLoginIp()} starts, from the message's start.
     */
    public static final int LAST_LOGIN_IP_OFFSET = 42;

    /**
     * Where {@link #throttleNoMsgs()} starts, from the message's start.
     */
    public static final int THROTTLE_NO_MSGS_OFFSET = 46;

    /**
     * Where {@link #throttleDisconnectLimit()} starts, from the message's start.
     */
    public static final int THROTTLE_DISCONNECT_LIMIT_OFFSET = 50;

    /**
     * Where {@link #heartBtInt()} starts, from the message's start.
     */
    public static final int HEART_BT_INT_OFFSET = 54;

    /**
     * Where {@link #sessionInstanceId()} starts, from the message's start.
     */
    public static final int SESSION_INSTANCE_ID_OFFSET = 58;

    /**
     * Where {@link #tradSesMode()} starts, from the message's start.
     */
    public static final int TRAD_SES_MODE_OFFSET = 62;

    /**
     * Where {@link #noOfPartition()} starts, from the message's start.
     */
    public static final int NO_OF_PARTITION_OFFSET = 63;

    /**
     * Where {@link #daysLeftForPasswdExpiry()} starts, from the message's start.
     */
    public static final int DAYS_LEFT_FOR_PASSWD_EXPIRY_OFFSET = 64;

    /**
     * Where {@link #graceLoginsLeft()} starts, from the message's start.
     */
    public static final int GRACE_LOGINS_LEFT_OFFSET = 65;

    /**
     * Where {@link #defaultCstmApplVerId()} starts, from the message's start.
     */
    public static final int DEFAULT_CSTM_APPL_VER_ID_OFFSET = 66;

    private final TextView defaultCstmApplVerIdView = new TextView(30, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonResponse() {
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
     * Throttle Time Interval
     *
     * @return the value
     */
    public long throttleTimeInterval() {
        return Codec.getLongLE(buffer, offset + THROTTLE_TIME_INTERVAL_OFFSET);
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
     * Last Login Ip
     *
     * @return the value
     */
    public long lastLoginIp() {
        return Codec.getIntLE(buffer, offset + LAST_LOGIN_IP_OFFSET) & 0xFFFFFFFFL;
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

    /**
     * Heart Bt Int
     *
     * @return the value
     */
    public long heartBtInt() {
        return Codec.getIntLE(buffer, offset + HEART_BT_INT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Session Instance Id
     *
     * @return the value
     */
    public long sessionInstanceId() {
        return Codec.getIntLE(buffer, offset + SESSION_INSTANCE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trad Ses Mode
     *
     * @return the value, or null when the protocol declares none for {@link #tradSesModeRaw()}
     */
    public TradSesMode tradSesMode() {
        return TradSesMode.get(tradSesModeRaw());
    }

    /**
     * Trad Ses Mode
     *
     * @return the value as it was sent
     */
    public short tradSesModeRaw() {
        return (short) (buffer.getByte(offset + TRAD_SES_MODE_OFFSET) & 0xFF);
    }

    /**
     * No Of Partition
     *
     * @return the value
     */
    public short noOfPartition() {
        return (short) (buffer.getByte(offset + NO_OF_PARTITION_OFFSET) & 0xFF);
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

    /**
     * Default Cstm Appl Ver Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView defaultCstmApplVerId() {
        return defaultCstmApplVerIdView.wrap(buffer, offset + DEFAULT_CSTM_APPL_VER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", throttleTimeInterval=").append(throttleTimeInterval());
        builder.append(", lastLoginTime=").append(lastLoginTime());
        builder.append(", lastLoginIp=").append(lastLoginIp());
        builder.append(", throttleNoMsgs=").append(throttleNoMsgs());
        builder.append(", throttleDisconnectLimit=").append(throttleDisconnectLimit());
        builder.append(", heartBtInt=").append(heartBtInt());
        builder.append(", sessionInstanceId=").append(sessionInstanceId());
        TradSesMode tradSesMode = tradSesMode();
        if (tradSesMode == null) {
            builder.append(", tradSesMode=").append(tradSesModeRaw());
        }
        else {
            builder.append(", tradSesMode=").append(tradSesMode.name());
        }
        builder.append(", noOfPartition=").append(noOfPartition());
        builder.append(", daysLeftForPasswdExpiry=").append(daysLeftForPasswdExpiry());
        builder.append(", graceLoginsLeft=").append(graceLoginsLeft());
        builder.append(", defaultCstmApplVerId=").append(defaultCstmApplVerId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
