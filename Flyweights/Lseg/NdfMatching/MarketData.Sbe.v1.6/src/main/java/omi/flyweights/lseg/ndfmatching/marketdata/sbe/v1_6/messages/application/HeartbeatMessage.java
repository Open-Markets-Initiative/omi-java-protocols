package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.messages.application;

import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums.MessageType;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Flyweight;
import omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.types.Message;

/**
 * Represents the HeartbeatMessage message from the MarketData protocol.
 *
 * <p>
 * HeartbeatMessage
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
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #messageType()} starts, from the message's start.
     */
    public static final int MESSAGE_TYPE_OFFSET = 0;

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
     * MessageType
     *
     * @return the value, or null when the protocol declares none for {@link #messageTypeRaw()}
     */
    public MessageType messageType() {
        return MessageType.get(messageTypeRaw());
    }

    /**
     * MessageType
     *
     * @return the value as it was sent
     */
    public char messageTypeRaw() {
        return (char) (buffer.getByte(offset + MESSAGE_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MessageType messageType = messageType();
        if (messageType == null) {
            builder.append("messageType=").append(messageTypeRaw());
        }
        else {
            builder.append("messageType=").append(messageType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
