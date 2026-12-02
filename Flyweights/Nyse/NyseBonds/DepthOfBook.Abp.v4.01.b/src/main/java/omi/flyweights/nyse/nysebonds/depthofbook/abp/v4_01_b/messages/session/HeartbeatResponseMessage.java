package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.session;

import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Flyweight;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Message;

/**
 * Represents the HeartbeatResponseMessage message from the DepthOfBook protocol.
 *
 * <p>
 * Answers a Heartbeat Request. The exchange closes the connection if no response
 * arrives within 60 seconds. Table 9 of the specification labels the second field "Username",
 * which is a copy and paste slip - its own description reads "Message Terminating Character"
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class HeartbeatResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Heartbeat Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #etx()} starts, from the message's start.
     */
    public static final int ETX_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public HeartbeatResponseMessage() {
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
     * Message terminating character, 0x03
     *
     * @return the value
     */
    public short etx() {
        return (short) (buffer.getByte(offset + ETX_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("etx=").append(etx());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
