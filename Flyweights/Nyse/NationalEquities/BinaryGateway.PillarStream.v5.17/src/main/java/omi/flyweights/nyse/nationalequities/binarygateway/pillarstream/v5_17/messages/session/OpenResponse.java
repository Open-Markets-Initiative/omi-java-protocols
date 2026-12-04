package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.session;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.MsgType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.Status;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;

/**
 * Represents the OpenResponse message from the BinaryGateway protocol.
 *
 * <p>
 * Response to Open
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpenResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Open Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #msgType()} starts, from the message's start.
     */
    public static final int MSG_TYPE_OFFSET = 0;

    /**
     * Where {@link #msgLength()} starts, from the message's start.
     */
    public static final int MSG_LENGTH_OFFSET = 2;

    /**
     * Where {@link #sess()} starts, from the message's start.
     */
    public static final int SESS_OFFSET = 4;

    /**
     * Where {@link #value()} starts, from the message's start.
     */
    public static final int VALUE_OFFSET = 8;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 12;

    /**
     * Where {@link #access()} starts, from the message's start.
     */
    public static final int ACCESS_OFFSET = 13;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpenResponse() {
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

    /**
     * 32 bit session id (env_id[31:24], sess_num[23:0])
     *
     * @return the value
     */
    public long sess() {
        return Codec.getIntLE(buffer, offset + SESS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Stream identifier value (stream_type[31:24], user_id[23:8], sub_id[7:0])
     *
     * @return the value
     */
    public long value() {
        return Codec.getIntLE(buffer, offset + VALUE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Pillar Status Code
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * Pillar Status Code
     *
     * @return the value as it was sent
     */
    public short statusRaw() {
        return (short) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    /**
     * Available access on the stream
     *
     * @return the value
     */
    public short access() {
        return (short) (buffer.getByte(offset + ACCESS_OFFSET) & 0xFF);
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
        builder.append(", sess=").append(sess());
        builder.append(", value=").append(value());
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        builder.append(", access=").append(access());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
