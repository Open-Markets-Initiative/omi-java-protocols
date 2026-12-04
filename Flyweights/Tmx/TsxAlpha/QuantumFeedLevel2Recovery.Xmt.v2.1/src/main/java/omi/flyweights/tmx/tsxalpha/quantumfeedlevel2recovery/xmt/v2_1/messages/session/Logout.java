package omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.session;

import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.enums.MsgType;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.types.Codec;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.types.Flyweight;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.types.Message;

/**
 * Represents the Logout message from the QuantumFeedLevel2Recovery protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Logout extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logout";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #msgLength()} starts, from the message's start.
     */
    public static final int MSG_LENGTH_OFFSET = 0;

    /**
     * Where {@link #msgType()} starts, from the message's start.
     */
    public static final int MSG_TYPE_OFFSET = 2;

    /**
     * Where {@link #adminId()} starts, from the message's start.
     */
    public static final int ADMIN_ID_OFFSET = 3;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Logout() {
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
     * Length of this message
     *
     * @return the value
     */
    public int msgLength() {
        return Codec.getShortLE(buffer, offset + MSG_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Msg Type
     *
     * @return the value, or null when the protocol declares none for {@link #msgTypeRaw()}
     */
    public MsgType msgType() {
        return MsgType.get(msgTypeRaw());
    }

    /**
     * Msg Type
     *
     * @return the value as it was sent
     */
    public char msgTypeRaw() {
        return (char) (buffer.getByte(offset + MSG_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Admin ID for short window (1 to 255). Note: 0 is not allowed as a value.
     *
     * @return the value
     */
    public short adminId() {
        return (short) (buffer.getByte(offset + ADMIN_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgLength=").append(msgLength());
        MsgType msgType = msgType();
        if (msgType == null) {
            builder.append(", msgType=").append(msgTypeRaw());
        }
        else {
            builder.append(", msgType=").append(msgType.name());
        }
        builder.append(", adminId=").append(adminId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
