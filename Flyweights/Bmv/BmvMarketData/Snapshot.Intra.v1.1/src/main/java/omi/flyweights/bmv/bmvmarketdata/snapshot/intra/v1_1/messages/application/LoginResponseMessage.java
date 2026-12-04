package omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.enums.LoginResponseStatus;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.snapshot.intra.v1_1.types.Message;

/**
 * Represents the LoginResponseMessage message from the Snapshot protocol.
 *
 * <p>
 * Answers a login request.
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
     * Login status (Document label: Status)
     *
     * @return the value, or null when the protocol declares none for {@link #loginResponseStatusRaw()}
     */
    public LoginResponseStatus loginResponseStatus() {
        return LoginResponseStatus.get(loginResponseStatusRaw());
    }

    /**
     * Login status (Document label: Status)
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
