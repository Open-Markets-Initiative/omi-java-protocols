package omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Flyweight;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Message;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.TextView;

/**
 * Represents the EndOfDayMessage message from the Input protocol.
 *
 * <p>
 * End Of Day Message (cF). SIP signals it has no further data or control messages for the day and is shutting down.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfDayMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Day Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #orig()} starts, from the message's start.
     */
    public static final int ORIG_OFFSET = 0;

    /**
     * Where {@link #sipTime()} starts, from the message's start.
     */
    public static final int SIP_TIME_OFFSET = 2;

    private final TextView origView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfDayMessage() {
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
     * Originating Participant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orig() {
        return origView.wrap(buffer, offset + ORIG_OFFSET);
    }

    /**
     * Originating Participant
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long origRaw() {
        return (Codec.getShortBE(buffer, offset + ORIG_OFFSET) & 0xFFFFL);
    }

    /**
     * SIP Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sipTime() {
        return Codec.getLongBE(buffer, offset + SIP_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orig=").append(orig());
        builder.append(", sipTime=").append(sipTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
