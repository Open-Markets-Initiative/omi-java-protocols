package omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.messages.session;

import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Message;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.TextView;

/**
 * Represents the LoginRequestPacket message from the Quoting protocol.
 *
 * <p>
 * The SoupBinTCP client must send a Login Request Packet immediately upon establishing a new TCP/IP socket connection to the server
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginRequestPacket extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Request Packet";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 0;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 6;

    /**
     * Where {@link #requestedSession()} starts, from the message's start.
     */
    public static final int REQUESTED_SESSION_OFFSET = 16;

    /**
     * Where {@link #requestedSequenceNumber()} starts, from the message's start.
     */
    public static final int REQUESTED_SEQUENCE_NUMBER_OFFSET = 26;

    /**
     * Where {@link #heartbeatTimeout()} starts, from the message's start.
     */
    public static final int HEARTBEAT_TIMEOUT_OFFSET = 46;

    private final TextView usernameView = new TextView(6, (byte) ' ', false, true);

    private final TextView passwordView = new TextView(10, (byte) ' ', false, true);

    private final TextView requestedSessionView = new TextView(10, (byte) ' ', true, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginRequestPacket() {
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
     * Session username
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * Session username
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
     * Login password
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * Specifies the session the client would like to log into, or all blanks to log into the currently active session.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView requestedSession() {
        return requestedSessionView.wrap(buffer, offset + REQUESTED_SESSION_OFFSET);
    }

    /**
     * Specifies the next sequence number in ASCII the client wants to receive upon connection, or 0 to start receiving the most recently generated message.
     *
     * @return the number the digits spell, or -1 when the characters are blank, not digits, or a number past {@code Long.MAX_VALUE}
     */
    public long requestedSequenceNumber() {
        return Codec.getDigits(buffer, offset + REQUESTED_SEQUENCE_NUMBER_OFFSET, 20);
    }

    /**
     * Client Heartbeat Timeout in milliseconds, in ASCII. Failure to receive a message or a heartbeat for the specified duration causes the server socket to close
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long heartbeatTimeout() {
        return Codec.getDigits(buffer, offset + HEARTBEAT_TIMEOUT_OFFSET, 5);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("username=").append(username());
        builder.append(", password=").append(password());
        builder.append(", requestedSession=").append(requestedSession());
        builder.append(", requestedSequenceNumber=");
        Codec.appendText(builder, buffer, offset + REQUESTED_SEQUENCE_NUMBER_OFFSET, 20);
        builder.append(", heartbeatTimeout=");
        Codec.appendText(builder, buffer, offset + HEARTBEAT_TIMEOUT_OFFSET, 5);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
