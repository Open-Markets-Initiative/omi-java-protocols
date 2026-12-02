package omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.messages.session;

import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.enums.SupportedRequestMode;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Flyweight;
import omi.flyweights.memx.memxequities.commonheader.tcp.v1_2.types.Message;

/**
 * Represents the LoginAcceptedMessage message from the CommonHeader protocol.
 *
 * <p>
 * Memx Tcp Login Accepted Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginAcceptedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Accepted Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #supportedRequestMode()} starts, from the message's start.
     */
    public static final int SUPPORTED_REQUEST_MODE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginAcceptedMessage() {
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
     * The request mode that this connection supports
     *
     * @return the value, or null when the protocol declares none for {@link #supportedRequestModeRaw()}
     */
    public SupportedRequestMode supportedRequestMode() {
        return SupportedRequestMode.get(supportedRequestModeRaw());
    }

    /**
     * The request mode that this connection supports
     *
     * @return the value as it was sent
     */
    public char supportedRequestModeRaw() {
        return (char) (buffer.getByte(offset + SUPPORTED_REQUEST_MODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        SupportedRequestMode supportedRequestMode = supportedRequestMode();
        if (supportedRequestMode == null) {
            builder.append("supportedRequestMode=").append(supportedRequestModeRaw());
        }
        else {
            builder.append("supportedRequestMode=").append(supportedRequestMode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
