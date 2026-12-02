package omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.messages.application;

import omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.types.Message;
import omi.flyweights.asianext.asianextderivatives.replay.amd.v1_3.types.TextView;

/**
 * Represents the LoginMessage message from the Replay protocol.
 *
 * <p>
 * If a recipient wishes to use the message replay service, they must first be authenticated by sending a Login message to the relevant replay server.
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
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 0;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 10;

    private final TextView usernameView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView passwordView = new TextView(10, (byte) '\u0000', false, true);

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
     * As assigned by AsiaNext for the recipient
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * As assigned by AsiaNext for the recipient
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
        builder.append("username=").append(username());
        builder.append(", password=").append(password());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
