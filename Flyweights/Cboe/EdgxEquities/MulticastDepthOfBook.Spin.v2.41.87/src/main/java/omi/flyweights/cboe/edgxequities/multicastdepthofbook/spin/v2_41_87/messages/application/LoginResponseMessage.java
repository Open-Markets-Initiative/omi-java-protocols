package omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_87.messages.application;

import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_87.enums.LoginResponseStatus;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_87.types.Flyweight;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_87.types.Message;

/**
 * Represents the LoginResponseMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * The Login Response message is sent by the Spin Server to a user's process in response to a Login message. The status field is used to reflect an accepted login or the reason the session was not accepted. If login fails, the connection will be dropped after the Login Response message is sent.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #loginResponseStatus()} starts, from the message's start.
     */
    public static final int LOGIN_RESPONSE_STATUS_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginResponseMessage() {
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
     * Accepted or reason for reject. A = Login accepted, N = Not authorized (invalid username/password), B = Session in use, S = Invalid session.
     *
     * @return the value, or null when the protocol declares none for {@link #loginResponseStatusRaw()}
     */
    public LoginResponseStatus loginResponseStatus() {
        return LoginResponseStatus.get(loginResponseStatusRaw());
    }

    /**
     * Accepted or reason for reject. A = Login accepted, N = Not authorized (invalid username/password), B = Session in use, S = Invalid session.
     *
     * @return the value as it was sent
     */
    public char loginResponseStatusRaw() {
        return (char) (buffer.getByte(offset + LOGIN_RESPONSE_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        LoginResponseStatus loginResponseStatus = loginResponseStatus();
        if (loginResponseStatus == null) {
            builder.append("loginResponseStatus=").append(loginResponseStatusRaw());
        }
        else {
            builder.append("loginResponseStatus=").append(loginResponseStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
