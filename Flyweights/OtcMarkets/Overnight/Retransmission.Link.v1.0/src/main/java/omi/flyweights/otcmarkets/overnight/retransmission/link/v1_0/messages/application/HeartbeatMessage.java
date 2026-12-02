package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application;

import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Codec;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Flyweight;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Message;

/**
 * Represents the HeartbeatMessage message from the Retransmission protocol.
 *
 * <p>
 * "h". After login successful, FI will send a client a heartbeat once every 60 seconds. If there is no heartbeat from client for more than 5 minutes, system will disconnect.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class HeartbeatMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Heartbeat Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #clientIdentifier()} starts, from the message's start.
     */
    public static final int CLIENT_IDENTIFIER_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public HeartbeatMessage() {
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
     * Optional client identifier.
     *
     * @return the value
     */
    public long clientIdentifier() {
        return Codec.getIntBE(buffer, offset + CLIENT_IDENTIFIER_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientIdentifier=").append(clientIdentifier());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
