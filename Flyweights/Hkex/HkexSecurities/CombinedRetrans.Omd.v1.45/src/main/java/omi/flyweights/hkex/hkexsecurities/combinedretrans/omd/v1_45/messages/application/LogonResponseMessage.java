package omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_45.messages.application;

import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_45.enums.SessionStatus;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_45.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.combinedretrans.omd.v1_45.types.Message;

/**
 * Represents the LogonResponseMessage message from the CombinedRetrans protocol.
 *
 * <p>
 * Response to a Logon request indicating session status.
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
     * Where {@link #sessionStatus()} starts, from the message's start.
     */
    public static final int SESSION_STATUS_OFFSET = 0;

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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        SessionStatus sessionStatus = sessionStatus();
        if (sessionStatus == null) {
            builder.append("sessionStatus=").append(sessionStatusRaw());
        }
        else {
            builder.append("sessionStatus=").append(sessionStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
