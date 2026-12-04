package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.messages.session;

import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.types.Flyweight;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.types.Message;

/**
 * Represents the TradingSessionUpdate message from the DepthOfMarket protocol.
 *
 * <p>
 * The ESesM server sends a Trading Session Update packet to inform the client that a new trading session is starting on the specified Matching Engine
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingSessionUpdate extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Session Update";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #matchingEngineId()} starts, from the message's start.
     */
    public static final int MATCHING_ENGINE_ID_OFFSET = 0;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 1;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingSessionUpdate() {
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

    /**
     * The current trading session ID of the corresponding Matching Engine
     *
     * @return the value
     */
    public short tradingSessionId() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("matchingEngineId=").append(matchingEngineId());
        builder.append(", tradingSessionId=").append(tradingSessionId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
