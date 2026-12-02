package omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.messages.session;

import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.types.Flyweight;
import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.types.Message;
import omi.flyweights.nasdaq.nasdaqcanada.chixmd.asciiitch.v3_4_1_23.types.TextView;

/**
 * Represents the LoginAcceptedPacket message from the Chixmd protocol.
 *
 * <p>
 * The SoupTcp server sends a Login Accepted Packet in response to receiving a valid Login Request  from the client.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginAcceptedPacket extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Accepted Packet";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #acceptedSession()} starts, from the message's start.
     */
    public static final int ACCEPTED_SESSION_OFFSET = 0;

    /**
     * Where {@link #acceptedSequenceNumber()} starts, from the message's start.
     */
    public static final int ACCEPTED_SEQUENCE_NUMBER_OFFSET = 10;

    /**
     * Where {@link #comma()} starts, from the message's start.
     */
    public static final int COMMA_OFFSET = 20;

    /**
     * Where {@link #messagesTotal()} starts, from the message's start.
     */
    public static final int MESSAGES_TOTAL_OFFSET = 21;

    private final TextView acceptedSessionView = new TextView(10, (byte) ' ', true, true);

    private final TextView acceptedSequenceNumberView = new TextView(10, (byte) ' ', true, true);

    private final TextView messagesTotalView = new TextView(10, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginAcceptedPacket() {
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
     * The session currently logged into
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView acceptedSession() {
        return acceptedSessionView.wrap(buffer, offset + ACCEPTED_SESSION_OFFSET);
    }

    /**
     * The next sequence number you can expect to receive
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView acceptedSequenceNumber() {
        return acceptedSequenceNumberView.wrap(buffer, offset + ACCEPTED_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Separator
     *
     * @return the character
     */
    public char comma() {
        return (char) (buffer.getByte(offset + COMMA_OFFSET) & 0xFF);
    }

    /**
     * The current total number of messages on the feed
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView messagesTotal() {
        return messagesTotalView.wrap(buffer, offset + MESSAGES_TOTAL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("acceptedSession=").append(acceptedSession());
        builder.append(", acceptedSequenceNumber=").append(acceptedSequenceNumber());
        builder.append(", comma=").append(comma());
        builder.append(", messagesTotal=").append(messagesTotal());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
