package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.session;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.MsgType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;

/**
 * Represents the Heartbeat message from the BinaryGateway protocol.
 *
 * <p>
 * Heartbeat must be sent once a second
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
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #msgType()} starts, from the message's start.
     */
    public static final int MSG_TYPE_OFFSET = 0;

    /**
     * Where {@link #msgLength()} starts, from the message's start.
     */
    public static final int MSG_LENGTH_OFFSET = 2;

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
     * Pillar stream message type
     *
     * @return the value, or null when the protocol declares none for {@link #msgTypeRaw()}
     */
    public MsgType msgType() {
        return MsgType.get(msgTypeRaw());
    }

    /**
     * Pillar stream message type
     *
     * @return the value as it was sent
     */
    public int msgTypeRaw() {
        return Codec.getShortLE(buffer, offset + MSG_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Total message length, including this header
     *
     * @return the value
     */
    public int msgLength() {
        return Codec.getShortLE(buffer, offset + MSG_LENGTH_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MsgType msgType = msgType();
        if (msgType == null) {
            builder.append("msgType=").append(msgTypeRaw());
        }
        else {
            builder.append("msgType=").append(msgType.name());
        }
        builder.append(", msgLength=").append(msgLength());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
