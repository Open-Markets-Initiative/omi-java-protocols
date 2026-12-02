package omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session;

import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.enums.LoginRejectCode;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Flyweight;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Message;

/**
 * Represents the LoginRejectedMessage message from the CommonHeader protocol.
 *
 * <p>
 * Memx Tcp Login Rejected Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Rejected Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #loginRejectCode()} starts, from the message's start.
     */
    public static final int LOGIN_REJECT_CODE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginRejectedMessage() {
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
     * The code for the rejection type
     *
     * @return the value, or null when the protocol declares none for {@link #loginRejectCodeRaw()}
     */
    public LoginRejectCode loginRejectCode() {
        return LoginRejectCode.get(loginRejectCodeRaw());
    }

    /**
     * The code for the rejection type
     *
     * @return the value as it was sent
     */
    public char loginRejectCodeRaw() {
        return (char) (buffer.getByte(offset + LOGIN_REJECT_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        LoginRejectCode loginRejectCode = loginRejectCode();
        if (loginRejectCode == null) {
            builder.append("loginRejectCode=").append(loginRejectCodeRaw());
        }
        else {
            builder.append("loginRejectCode=").append(loginRejectCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
