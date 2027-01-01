package omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.enums.SessionStatus;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.level1retransmission.lmesource.v4_18.types.TextView;

/**
 * Represents the LogonResponseMessage message from the Level1Retransmission protocol.
 *
 * <p>
 * Response to a Logon, carrying the status of the session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #sessionStatus()} starts, from the message's start.
     */
    public static final int SESSION_STATUS_OFFSET = 0;

    /**
     * Where {@link #fillerString()} starts, from the message's start.
     */
    public static final int FILLER_STRING_OFFSET = 1;

    private final TextView fillerStringView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonResponseMessage() {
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
     * Status of the session.
     *
     * @return the value, or null when the protocol declares none for {@link #sessionStatusRaw()}
     */
    public SessionStatus sessionStatus() {
        return SessionStatus.get(sessionStatusRaw());
    }

    /**
     * Status of the session.
     *
     * @return the value as it was sent
     */
    public short sessionStatusRaw() {
        return (short) (buffer.getByte(offset + SESSION_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Filler.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fillerString() {
        return fillerStringView.wrap(buffer, offset + FILLER_STRING_OFFSET);
    }

    /**
     * Filler.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long fillerStringRaw() {
        return Codec.getUnsigned3BE(buffer, offset + FILLER_STRING_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        SessionStatus sessionStatus = sessionStatus();
        if (sessionStatus == null) {
            builder.append("sessionStatus=").append(sessionStatusRaw());
        }
        else {
            builder.append("sessionStatus=").append(sessionStatus.name());
        }
        builder.append(", fillerString=").append(fillerString());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
