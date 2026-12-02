package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application;

import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.LoginStatus;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Flyweight;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Message;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.TextView;

/**
 * Represents the LoginResponseMessage message from the Retransmission protocol.
 *
 * <p>
 * "a". The Login Response Message is sent to a client's response to a TCP/IP Login Message. The status field is used to reflect an accepted login or the reason the session was not accepted. If login fails, the TCP/IP connection will be dropped.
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
     * User id assigned by system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userId() {
        return userIdView.wrap(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Always "Y". If it is an invalid userid, system will close socket after 5 seconds without sending back a login response. Field renamed from "Status" in the PDF to disambiguate from sibling Status fields.
     *
     * @return the value, or null when the protocol declares none for {@link #loginStatusRaw()}
     */
    public LoginStatus loginStatus() {
        return LoginStatus.get(loginStatusRaw());
    }

    /**
     * Always "Y". If it is an invalid userid, system will close socket after 5 seconds without sending back a login response. Field renamed from "Status" in the PDF to disambiguate from sibling Status fields.
     *
     * @return the value as it was sent
     */
    public short loginStatusRaw() {
        return (short) (buffer.getByte(offset + LOGIN_STATUS_OFFSET) & 0xFF);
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
