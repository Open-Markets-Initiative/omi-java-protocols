package omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application;

import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Codec;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Flyweight;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Message;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.TextView;

/**
 * Represents the EstablishMessage message from the OrderEntry protocol.
 *
 * <p>
 * EstablishMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EstablishMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Establish Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #keepAliveInterval()} starts, from the message's start.
     */
    public static final int KEEP_ALIVE_INTERVAL_OFFSET = 8;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 10;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 22;

    private final TextView usernameView = new TextView(12, (byte) ' ', false, true);

    private final TextView passwordView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EstablishMessage() {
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
     * SendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * KeepAliveInterval
     *
     * @return the value
     */
    public int keepAliveInterval() {
        return Codec.getShortLE(buffer, offset + KEEP_ALIVE_INTERVAL_OFFSET) & 0xFFFF;
    }

    /**
     * Username
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * Password
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * Password
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long passwordRaw() {
        return Codec.getLongBE(buffer, offset + PASSWORD_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", keepAliveInterval=").append(keepAliveInterval());
        builder.append(", username=").append(username());
        builder.append(", password=").append(password());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
