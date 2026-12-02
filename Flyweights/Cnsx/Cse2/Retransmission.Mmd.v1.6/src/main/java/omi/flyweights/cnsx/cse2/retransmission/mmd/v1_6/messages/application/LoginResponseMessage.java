package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.messages.application;

import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums.LoginStatus;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Flyweight;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Message;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.TextView;

/**
 * Represents the LoginResponseMessage message from the Retransmission protocol.
 *
 * <p>
 * Reply to a Login Request. Always "Y": an invalid user id or password is signalled by the exchange closing the socket after 5 seconds without a response.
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
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 0;

    /**
     * Where {@link #loginStatus()} starts, from the message's start.
     */
    public static final int LOGIN_STATUS_OFFSET = 16;

    private final TextView userIdView = new TextView(16, (byte) ' ', false, true);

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
     * User ID assigned by CSE.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userId() {
        return userIdView.wrap(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Status.
     *
     * @return the value, or null when the protocol declares none for {@link #loginStatusRaw()}
     */
    public LoginStatus loginStatus() {
        return LoginStatus.get(loginStatusRaw());
    }

    /**
     * Status.
     *
     * @return the value as it was sent
     */
    public char loginStatusRaw() {
        return (char) (buffer.getByte(offset + LOGIN_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userId=").append(userId());
        LoginStatus loginStatus = loginStatus();
        if (loginStatus == null) {
            builder.append(", loginStatus=").append(loginStatusRaw());
        }
        else {
            builder.append(", loginStatus=").append(loginStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
