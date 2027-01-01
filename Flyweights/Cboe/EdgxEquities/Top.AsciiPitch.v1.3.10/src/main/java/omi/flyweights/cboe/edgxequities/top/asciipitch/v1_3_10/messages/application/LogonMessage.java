package omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.messages.application;

import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Codec;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Flyweight;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.Message;
import omi.flyweights.cboe.edgxequities.top.asciipitch.v1_3_10.types.TextView;

/**
 * Represents the LogonMessage message from the Top protocol.
 *
 * <p>
 * Logon Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 0;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 6;

    /**
     * Where {@link #spinFlag()} starts, from the message's start.
     */
    public static final int SPIN_FLAG_OFFSET = 16;

    private final TextView usernameView = new TextView(6, (byte) ' ', false, true);

    private final TextView passwordView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonMessage() {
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
     * Username, assigned by Cboe
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * Username, assigned by Cboe
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long usernameRaw() {
        return Codec.getUnsigned6BE(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * Password, assigned by Cboe
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * If "Y", spin current top of book
     *
     * @return the character
     */
    public char spinFlag() {
        return (char) (buffer.getByte(offset + SPIN_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("username=").append(username());
        builder.append(", password=").append(password());
        builder.append(", spinFlag=").append(spinFlag());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
