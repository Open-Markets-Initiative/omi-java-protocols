package omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.messages.application;

import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.enums.SessionStatus;
import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.Codec;
import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.mmdh.omd.v2_1.types.Message;

/**
 * Represents the LogonResponseMessage message from the Mmdh protocol.
 *
 * <p>
 * Server response to a Logon request. Carries HeartBtInterval (heartbeat interval the client must honour), SessionStatus, and PasswordExpiryDays. A TCP disconnect follows SessionStatus 5, 6, 104 or 105 — client should reconnect and wait for a new SendKey before re-attempting Logon.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #heartBtInterval()} starts, from the message's start.
     */
    public static final int HEART_BT_INTERVAL_OFFSET = 0;

    /**
     * Where {@link #sessionStatus()} starts, from the message's start.
     */
    public static final int SESSION_STATUS_OFFSET = 2;

    /**
     * Where {@link #passwordExpiryDays()} starts, from the message's start.
     */
    public static final int PASSWORD_EXPIRY_DAYS_OFFSET = 3;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonResponseMessage() {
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
     * Heartbeat interval (seconds) the client and server must honour to keep the session alive.
     *
     * @return the value
     */
    public int heartBtInterval() {
        return Codec.getShortLE(buffer, offset + HEART_BT_INTERVAL_OFFSET) & 0xFFFF;
    }

    /**
     * Status of the session.
     *
     * @return the value, or null when the protocol declares none for {@link #sessionStatusRaw()}
     */
    public SessionStatus sessionStatus() {
        return SessionStatus.get(sessionStatusRaw());
    }

    /**
     * Status of the session.
     *
     * @return the value as it was sent
     */
    public short sessionStatusRaw() {
        return (short) (buffer.getByte(offset + SESSION_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Number of days left before password expires.
     *
     * @return the value
     */
    public short passwordExpiryDays() {
        return (short) (buffer.getByte(offset + PASSWORD_EXPIRY_DAYS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("heartBtInterval=").append(heartBtInterval());
        SessionStatus sessionStatus = sessionStatus();
        if (sessionStatus == null) {
            builder.append(", sessionStatus=").append(sessionStatusRaw());
        }
        else {
            builder.append(", sessionStatus=").append(sessionStatus.name());
        }
        builder.append(", passwordExpiryDays=").append(passwordExpiryDays());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
