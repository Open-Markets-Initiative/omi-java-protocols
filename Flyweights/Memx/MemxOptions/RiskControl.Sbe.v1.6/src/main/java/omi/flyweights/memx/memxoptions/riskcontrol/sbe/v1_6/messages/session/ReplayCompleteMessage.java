package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.messages.session;

import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.Codec;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.Flyweight;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_6.types.Message;

/**
 * Represents the ReplayCompleteMessage message from the RiskControl protocol.
 *
 * <p>
 * Memx Tcp Replay Complete Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplayCompleteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replay Complete Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #messageCount()} starts, from the message's start.
     */
    public static final int MESSAGE_COUNT_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplayCompleteMessage() {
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
     * The number of messages which were sent in the replay
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long messageCount() {
        return Codec.getLongBE(buffer, offset + MESSAGE_COUNT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageCount=").append(Long.toUnsignedString(messageCount()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
