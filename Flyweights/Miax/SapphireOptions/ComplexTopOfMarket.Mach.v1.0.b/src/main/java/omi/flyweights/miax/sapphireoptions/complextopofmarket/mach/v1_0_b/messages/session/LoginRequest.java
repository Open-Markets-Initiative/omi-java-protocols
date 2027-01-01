package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.session;

import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Codec;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Message;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.TextView;

/**
 * Represents the LoginRequest message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * The SesM client uses this packet to allow the server to authenticate the client and to convey to the server the last sequenced packet that the client received
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #sesmVersion()} starts, from the message's start.
     */
    public static final int SESM_VERSION_OFFSET = 0;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 5;

    /**
     * Where {@link #computerId()} starts, from the message's start.
     */
    public static final int COMPUTER_ID_OFFSET = 10;

    /**
     * Where {@link #applicationProtocol()} starts, from the message's start.
     */
    public static final int APPLICATION_PROTOCOL_OFFSET = 18;

    /**
     * Where {@link #requestedSession()} starts, from the message's start.
     */
    public static final int REQUESTED_SESSION_OFFSET = 26;

    /**
     * Where {@link #requestedSequenceNumber()} starts, from the message's start.
     */
    public static final int REQUESTED_SEQUENCE_NUMBER_OFFSET = 27;

    private final TextView sesmVersionView = new TextView(5, (byte) ' ', false, true);

    private final TextView usernameView = new TextView(5, (byte) ' ', false, true);

    private final TextView computerIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView applicationProtocolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginRequest() {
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
     * 1.1 (right padded with spaces)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sesmVersion() {
        return sesmVersionView.wrap(buffer, offset + SESM_VERSION_OFFSET);
    }

    /**
     * 1.1 (right padded with spaces)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sesmVersionRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SESM_VERSION_OFFSET);
    }

    /**
     * Username issued by MIAX during initial setup
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * Username issued by MIAX during initial setup
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long usernameRaw() {
        return Codec.getUnsigned5BE(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * ID issued by MIAX during initial setup
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView computerId() {
        return computerIdView.wrap(buffer, offset + COMPUTER_ID_OFFSET);
    }

    /**
     * ID issued by MIAX during initial setup
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long computerIdRaw() {
        return Codec.getLongBE(buffer, offset + COMPUTER_ID_OFFSET);
    }

    /**
     * Eg: MEI1.0 (right padded with spaces)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applicationProtocol() {
        return applicationProtocolView.wrap(buffer, offset + APPLICATION_PROTOCOL_OFFSET);
    }

    /**
     * Eg: MEI1.0 (right padded with spaces)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long applicationProtocolRaw() {
        return Codec.getLongBE(buffer, offset + APPLICATION_PROTOCOL_OFFSET);
    }

    /**
     * Specifies the session the client would like to log into, or zero to log into the currently active session
     *
     * @return the value
     */
    public short requestedSession() {
        return (short) (buffer.getByte(offset + REQUESTED_SESSION_OFFSET) & 0xFF);
    }

    /**
     * Specifies client requested sequence number: next sequence number the client wants to receive upon connection, or 0 to start receiving only new messages without any replay of old messages
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long requestedSequenceNumber() {
        return Codec.getLongLE(buffer, offset + REQUESTED_SEQUENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sesmVersion=").append(sesmVersion());
        builder.append(", username=").append(username());
        builder.append(", computerId=").append(computerId());
        builder.append(", applicationProtocol=").append(applicationProtocol());
        builder.append(", requestedSession=").append(requestedSession());
        builder.append(", requestedSequenceNumber=").append(Long.toUnsignedString(requestedSequenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
