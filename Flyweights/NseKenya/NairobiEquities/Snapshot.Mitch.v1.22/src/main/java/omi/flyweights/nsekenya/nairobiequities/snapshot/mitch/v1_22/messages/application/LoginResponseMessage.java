package omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.enums.LoginStatus;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.snapshot.mitch.v1_22.types.Message;

/**
 * Represents the LoginResponseMessage message from the Snapshot protocol.
 *
 * <p>
 * Used by the server to accept or reject a login request to the Replay or Snapshot channel.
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
     * Where {@link #loginStatus()} starts, from the message's start.
     */
    public static final int LOGIN_STATUS_OFFSET = 0;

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
     * Status of the login request. The document names this field Status.
     *
     * @return the value, or null when the protocol declares none for {@link #loginStatusRaw()}
     */
    public LoginStatus loginStatus() {
        return LoginStatus.get(loginStatusRaw());
    }

    /**
     * Status of the login request. The document names this field Status.
     *
     * @return the value as it was sent
     */
    public char loginStatusRaw() {
        return (char) (buffer.getByte(offset + LOGIN_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        LoginStatus loginStatus = loginStatus();
        if (loginStatus == null) {
            builder.append("loginStatus=").append(loginStatusRaw());
        }
        else {
            builder.append("loginStatus=").append(loginStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
