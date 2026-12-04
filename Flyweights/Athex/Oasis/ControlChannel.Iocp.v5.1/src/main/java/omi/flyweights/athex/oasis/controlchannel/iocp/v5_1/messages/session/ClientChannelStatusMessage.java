package omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.messages.session;

import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums.Channel;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Codec;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Flyweight;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Message;

/**
 * Represents the ClientChannelStatusMessage message from the ControlChannel protocol.
 *
 * <p>
 * Sent by a client to query the status of its control or data connection, also usable as a session keep alive
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClientChannelStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Client Channel Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #snum()} starts, from the message's start.
     */
    public static final int SNUM_OFFSET = 0;

    /**
     * Where {@link #channel()} starts, from the message's start.
     */
    public static final int CHANNEL_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClientChannelStatusMessage() {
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
     * The channel to close or to check
     *
     * @return the value, or null when the protocol declares none for {@link #channelRaw()}
     */
    public Channel channel() {
        return Channel.get(channelRaw());
    }

    /**
     * The channel to close or to check
     *
     * @return the value as it was sent
     */
    public char channelRaw() {
        return (char) (buffer.getByte(offset + CHANNEL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("snum=").append(snum());
        Channel channel = channel();
        if (channel == null) {
            builder.append(", channel=").append(channelRaw());
        }
        else {
            builder.append(", channel=").append(channel.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
