package omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_1_12.messages.application;

import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_1_12.types.Codec;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_1_12.types.Flyweight;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_1_12.types.Message;

/**
 * Represents the TimeReferenceMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * The Time Reference message is used to provide a midnight reference point for recipients of the feed. It is sent whenever the system starts up and when the system crosses a midnight boundary. All subsequent Time messages for the same unit will the use the last Midnight Reference until another Time Reference message is received for that unit.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TimeReferenceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Time Reference Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #midnightReference()} starts, from the message's start.
     */
    public static final int MIDNIGHT_REFERENCE_OFFSET = 0;

    /**
     * Where {@link #timeReference()} starts, from the message's start.
     */
    public static final int TIME_REFERENCE_OFFSET = 4;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 8;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TimeReferenceMessage() {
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
     * Midnight Central Time reference time for subsequent Time messages, expressed as number of whole seconds since the Epoch (Midnight January 1, 1970 UTC).
     *
     * @return the value
     */
    public long midnightReference() {
        return Codec.getIntLE(buffer, offset + MIDNIGHT_REFERENCE_OFFSET) & 0xFFFFFFFFL;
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Current Trade Date
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getIntLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("midnightReference=").append(midnightReference());
        builder.append(", timeReference=").append(timeReference());
        builder.append(", timeOffset=").append(timeOffset());
        builder.append(", tradeDate=").append(tradeDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
