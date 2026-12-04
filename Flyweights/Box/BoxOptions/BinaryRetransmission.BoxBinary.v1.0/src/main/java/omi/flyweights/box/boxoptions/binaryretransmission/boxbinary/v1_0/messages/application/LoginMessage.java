package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.messages.application;

import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Flyweight;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.Message;
import omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.types.TextView;

/**
 * Represents the LoginMessage message from the BinaryRetransmission protocol.
 *
 * <p>
 * This message is used by Data Recipients to login to the TCP Retransmission Service.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #user()} starts, from the message's start.
     */
    public static final int USER_OFFSET = 0;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 16;

    private final TextView userView = new TextView(16, (byte) '0', true, false);

    private final TextView passwordView = new TextView(16, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginMessage() {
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
     * As provided by BOX (for future use)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView user() {
        return userView.wrap(buffer, offset + USER_OFFSET);
    }

    /**
     * As provided by BOX (for future use)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("user=").append(user());
        builder.append(", password=").append(password());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
