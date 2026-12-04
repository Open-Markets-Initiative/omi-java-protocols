package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.session;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.MsgType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;

/**
 * Represents the Open message from the BinaryGateway protocol.
 *
 * <p>
 * Request open a stream for reading or writing
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Open extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Open";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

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
     * Where {@link #startSeq()} starts, from the message's start.
     */
    public static final int START_SEQ_OFFSET = 12;

    /**
     * Where {@link #endSeq()} starts, from the message's start.
     */
    public static final int END_SEQ_OFFSET = 20;

    /**
     * Where {@link #access()} starts, from the message's start.
     */
    public static final int ACCESS_OFFSET = 28;

    /**
     * Where {@link #mode()} starts, from the message's start.
     */
    public static final int MODE_OFFSET = 29;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Open() {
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
     * Start sequence number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long startSeq() {
        return Codec.getLongLE(buffer, offset + START_SEQ_OFFSET);
    }

    /**
     * End sequence (ignored for write request)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long endSeq() {
        return Codec.getLongLE(buffer, offset + END_SEQ_OFFSET);
    }

    /**
     * Available access on the stream
     *
     * @return the value
     */
    public short access() {
        return (short) (buffer.getByte(offset + ACCESS_OFFSET) & 0xFF);
    }

    /**
     * Mode requested
     *
     * @return the value
     */
    public short mode() {
        return (short) (buffer.getByte(offset + MODE_OFFSET) & 0xFF);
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
        builder.append(", startSeq=").append(Long.toUnsignedString(startSeq()));
        builder.append(", endSeq=").append(Long.toUnsignedString(endSeq()));
        builder.append(", access=").append(access());
        builder.append(", mode=").append(mode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
