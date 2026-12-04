package omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.session;

import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.enums.MsgType;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.types.Codec;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.types.Flyweight;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.types.Message;

/**
 * Represents the LoginResponse message from the QuantumFeedLevel2Recovery protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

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
     * Where {@link #hbInterval()} starts, from the message's start.
     */
    public static final int HB_INTERVAL_OFFSET = 4;

    /**
     * Where {@link #replayWinSize()} starts, from the message's start.
     */
    public static final int REPLAY_WIN_SIZE_OFFSET = 6;

    /**
     * Where {@link #replayWinNum()} starts, from the message's start.
     */
    public static final int REPLAY_WIN_NUM_OFFSET = 8;

    /**
     * Where {@link #replayWin()} starts, from the message's start.
     */
    public static final int REPLAY_WIN_OFFSET = 10;

    /**
     * Where {@link #credits()} starts, from the message's start.
     */
    public static final int CREDITS_OFFSET = 11;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginResponse() {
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

    /**
     * Heartbeat interval in milliseconds (1 to 65536).
     *
     * @return the value
     */
    public int hbInterval() {
        return Codec.getShortLE(buffer, offset + HB_INTERVAL_OFFSET) & 0xFFFF;
    }

    /**
     * Maximum number of messages, in thousands, allowed in the replay window.
     *
     * @return the value
     */
    public int replayWinSize() {
        return Codec.getShortLE(buffer, offset + REPLAY_WIN_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * Maximum number of replay requests allowed in the window.
     *
     * @return the value
     */
    public int replayWinNum() {
        return Codec.getShortLE(buffer, offset + REPLAY_WIN_NUM_OFFSET) & 0xFFFF;
    }

    /**
     * Replay window in seconds.
     *
     * @return the value
     */
    public short replayWin() {
        return (short) (buffer.getByte(offset + REPLAY_WIN_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use. Value is 0.
     *
     * @return the value
     */
    public int credits() {
        return Codec.getShortLE(buffer, offset + CREDITS_OFFSET) & 0xFFFF;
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
        builder.append(", hbInterval=").append(hbInterval());
        builder.append(", replayWinSize=").append(replayWinSize());
        builder.append(", replayWinNum=").append(replayWinNum());
        builder.append(", replayWin=").append(replayWin());
        builder.append(", credits=").append(credits());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
