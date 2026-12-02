package omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.messages.session;

import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Flyweight;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.Message;
import omi.flyweights.nasdaq.nasdaqcanada.chixmmd.asciiitch.v1_1_3_5.types.TextView;

/**
 * Represents the Heartbeat message from the Chixmmd protocol.
 *
 * <p>
 * The heartbeat carries the current session of the market data stream, to be used in the Login Request of the recovery service
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Heartbeat extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Heartbeat";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #session()} starts, from the message's start.
     */
    public static final int SESSION_OFFSET = 0;

    private final TextView sessionView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Heartbeat() {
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
     * Current session of the market data stream
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView session() {
        return sessionView.wrap(buffer, offset + SESSION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("session=").append(session());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
