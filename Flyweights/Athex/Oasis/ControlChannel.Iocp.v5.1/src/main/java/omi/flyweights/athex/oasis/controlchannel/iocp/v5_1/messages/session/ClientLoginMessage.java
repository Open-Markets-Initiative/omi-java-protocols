package omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.messages.session;

import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Codec;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Flyweight;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the ClientLoginMessage message from the ControlChannel protocol.
 *
 * <p>
 * Sent by a client to authenticate itself immediately after establishing its control channel and receiving the 'AC' message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClientLoginMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Client Login Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #snum()} starts, from the message's start.
     */
    public static final int SNUM_OFFSET = 0;

    /**
     * Where {@link #usernamehash()} starts, from the message's start.
     */
    public static final int USERNAMEHASH_OFFSET = 4;

    /**
     * Where {@link #userpasswordhash()} starts, from the message's start.
     */
    public static final int USERPASSWORDHASH_OFFSET = 25;

    /**
     * Where {@link #randomnum()} starts, from the message's start.
     */
    public static final int RANDOMNUM_OFFSET = 46;

    private final UnsafeBuffer usernamehashView = new UnsafeBuffer(new byte[0]);

    private final UnsafeBuffer userpasswordhashView = new UnsafeBuffer(new byte[0]);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClientLoginMessage() {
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
     * Packet's Serial number, for future use
     *
     * @return the value
     */
    public int snum() {
        return Codec.getIntLE(buffer, offset + SNUM_OFFSET);
    }

    /**
     * User name + IP address SHA1 hash
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer usernamehash() {
        usernamehashView.wrap(buffer, offset + USERNAMEHASH_OFFSET, 21);
        return usernamehashView;
    }

    /**
     * User password + random number + user name + IP address SHA1 hash
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer userpasswordhash() {
        userpasswordhashView.wrap(buffer, offset + USERPASSWORDHASH_OFFSET, 21);
        return userpasswordhashView;
    }

    /**
     * The random number sent by the Iocp in the authentication challenge 'AC' message
     *
     * @return the value
     */
    public long randomnum() {
        return Codec.getIntLE(buffer, offset + RANDOMNUM_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("snum=").append(snum());
        builder.append(", usernamehash=");
        Codec.appendHex(builder, buffer, offset + USERNAMEHASH_OFFSET, 21);
        builder.append(", userpasswordhash=");
        Codec.appendHex(builder, buffer, offset + USERPASSWORDHASH_OFFSET, 21);
        builder.append(", randomnum=").append(randomnum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
