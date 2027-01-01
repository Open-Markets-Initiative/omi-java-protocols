package omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application;

import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Codec;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Flyweight;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Message;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.TextView;

/**
 * Represents the DcSignonInMessage message from the DropCopy protocol.
 *
 * <p>
 * Logs the member on to a partition of the drop copy service
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcSignonInMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Signon In Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 0;

    /**
     * Where {@link #sessionKey()} starts, from the message's start.
     */
    public static final int SESSION_KEY_OFFSET = 8;

    private final TextView passwordView = new TextView(8, (byte) ' ', false, true);

    private final TextView sessionKeyView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcSignonInMessage() {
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
     * Password entered by the user, blank padded when shorter than eight characters
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * Password entered by the user, blank padded when shorter than eight characters
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long passwordRaw() {
        return Codec.getLongBE(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * Session Key for the validated session
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sessionKey() {
        return sessionKeyView.wrap(buffer, offset + SESSION_KEY_OFFSET);
    }

    /**
     * Session Key for the validated session
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sessionKeyRaw() {
        return Codec.getLongBE(buffer, offset + SESSION_KEY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("password=").append(password());
        builder.append(", sessionKey=").append(sessionKey());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
