package omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.messages.application;

import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.types.Codec;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.types.Flyweight;
import omi.flyweights.cboe.cxaequities.multicasttopofbook.pitch.v1_0_10.types.Message;

/**
 * Represents the EndOfSessionMessage message from the MulticastTopOfBook protocol.
 *
 * <p>
 * Sent for each unit when the unit shuts down. No more sequenced messages will be delivered for this unit, but heartbeats from the unit may be received.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfSessionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Session Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfSessionMessage() {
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
     * Reserved (undefined).
     *
     * @return the value
     */
    public long reserved() {
        return Codec.getIntLE(buffer, offset + RESERVED_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("reserved=").append(reserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
