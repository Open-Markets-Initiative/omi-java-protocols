package omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.messages.application;

import omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.types.Codec;
import omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.types.Flyweight;
import omi.flyweights.cboe.cfefutures.oofmulticastdepthofbook.pitch.v1_0_8.types.Message;

/**
 * Represents the TradeBreakMessage message from the OofMulticastDepthOfBook protocol.
 *
 * <p>
 * The Trade Break message is sent whenever an execution on CFE is broken. Trade breaks are rare and only affect applications that rely upon CFE execution-based data. A Trade Break message followed immediately be a new Trade message with the same Execution Id indicates that a trade correction has occurred. Applications that simply build a CFE book can ignore Trade Break messages.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeBreakMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Break Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeBreakMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * CFE generated day-unique execution identifier of this execution. Execution Id is also referenced in the Trade Break message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
