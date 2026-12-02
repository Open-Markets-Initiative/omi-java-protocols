package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.messages.session;

import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.types.Flyweight;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.types.Message;

/**
 * Represents the SynchronizationComplete message from the DepthOfMarket protocol.
 *
 * <p>
 * The ESesM server sends a Synchronization complete packet when it is done replaying all the old packets and is ready to start sending new packets from the Matching Engine
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SynchronizationComplete extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Synchronization Complete";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #matchingEngineId()} starts, from the message's start.
     */
    public static final int MATCHING_ENGINE_ID_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SynchronizationComplete() {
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
     * Matching Engine that originated the packet
     *
     * @return the value
     */
    public short matchingEngineId() {
        return (short) (buffer.getByte(offset + MATCHING_ENGINE_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("matchingEngineId=").append(matchingEngineId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
