package omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_13.types.Message;

/**
 * Represents the LoginResponseMessage message from the TcpOneEquities protocol.
 *
 * <p>
 * The Login Response message is sent by the server to a user's process in response to a Login message.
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
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 0;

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
     * Accepted or reason for reject
     *
     * @return the character
     */
    public char status() {
        return (char) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("status=").append(status());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
