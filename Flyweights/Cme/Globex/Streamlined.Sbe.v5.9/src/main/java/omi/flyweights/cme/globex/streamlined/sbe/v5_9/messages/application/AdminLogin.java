package omi.flyweights.cme.globex.streamlined.sbe.v5_9.messages.application;

import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.Flyweight;
import omi.flyweights.cme.globex.streamlined.sbe.v5_9.types.Message;

/**
 * Represents the AdminLogin message from the Streamlined protocol.
 *
 * <p>
 * AdminLogin
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AdminLogin extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Admin Login";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #heartBtInt()} starts, from the message's start.
     */
    public static final int HEART_BT_INT_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AdminLogin() {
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
     * Heartbeat interval (seconds)
     *
     * @return the value
     */
    public byte heartBtInt() {
        return buffer.getByte(offset + HEART_BT_INT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("heartBtInt=").append(heartBtInt());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
