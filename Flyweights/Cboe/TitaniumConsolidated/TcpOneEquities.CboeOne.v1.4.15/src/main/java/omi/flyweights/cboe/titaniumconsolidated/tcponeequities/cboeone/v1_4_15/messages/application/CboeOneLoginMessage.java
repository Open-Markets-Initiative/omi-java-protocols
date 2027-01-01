package omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.tcponeequities.cboeone.v1_4_15.types.TextView;

/**
 * Represents the CboeOneLoginMessage message from the TcpOneEquities protocol.
 *
 * <p>
 * The Cboe One Login message is the first message sent to the server by a user's process after its connection to the server is established.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CboeOneLoginMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cboe One Login Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #sessionSubId()} starts, from the message's start.
     */
    public static final int SESSION_SUB_ID_OFFSET = 0;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 4;

    /**
     * Where {@link #filler()} starts, from the message's start.
     */
    public static final int FILLER_OFFSET = 8;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 10;

    /**
     * Where {@link #nextSequence()} starts, from the message's start.
     */
    public static final int NEXT_SEQUENCE_OFFSET = 20;

    private final TextView sessionSubIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView usernameView = new TextView(4, (byte) ' ', false, true);

    private final TextView fillerView = new TextView(2, (byte) ' ', false, true);

    private final TextView passwordView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CboeOneLoginMessage() {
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
     * SessionSubId supplied by Cboe.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionSubId() {
        return sessionSubIdView.wrap(buffer, offset + SESSION_SUB_ID_OFFSET);
    }

    /**
     * SessionSubId supplied by Cboe.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sessionSubIdRaw() {
        return (Codec.getIntBE(buffer, offset + SESSION_SUB_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Username supplied by Cboe
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * Username supplied by Cboe
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long usernameRaw() {
        return (Codec.getIntBE(buffer, offset + USERNAME_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * (space filled)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView filler() {
        return fillerView.wrap(buffer, offset + FILLER_OFFSET);
    }

    /**
     * (space filled)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long fillerRaw() {
        return (Codec.getShortBE(buffer, offset + FILLER_OFFSET) & 0xFFFFL);
    }

    /**
     * Password supplied by Cboe
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * Sequence number of the next sequenced message expected by the user.
     *
     * @return the value
     */
    public long nextSequence() {
        return Codec.getIntLE(buffer, offset + NEXT_SEQUENCE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionSubId=").append(sessionSubId());
        builder.append(", username=").append(username());
        builder.append(", filler=").append(filler());
        builder.append(", password=").append(password());
        builder.append(", nextSequence=").append(nextSequence());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
