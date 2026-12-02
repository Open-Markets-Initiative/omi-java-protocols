package omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application;

import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.types.Codec;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.types.Flyweight;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.types.Message;

/**
 * Represents the TimeMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * A Time message is immediately generated and sent when there is a PITCH event for a given clock second.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TimeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Time Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #timeReference()} starts, from the message's start.
     */
    public static final int TIME_REFERENCE_OFFSET = 0;

    /**
     * Where {@link #epochTime()} starts, from the message's start.
     */
    public static final int EPOCH_TIME_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TimeMessage() {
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
     * Number of whole seconds from midnight Central Time.
     *
     * @return the value
     */
    public long timeReference() {
        return Codec.getIntLE(buffer, offset + TIME_REFERENCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of whole seconds since the Epoch (Midnight January 1, 1970 UTC).
     *
     * @return the value
     */
    public long epochTime() {
        return Codec.getIntLE(buffer, offset + EPOCH_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeReference=").append(timeReference());
        builder.append(", epochTime=").append(epochTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
