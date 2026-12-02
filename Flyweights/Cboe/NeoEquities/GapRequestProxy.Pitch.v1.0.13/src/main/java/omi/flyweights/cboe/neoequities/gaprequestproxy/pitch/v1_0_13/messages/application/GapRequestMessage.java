package omi.flyweights.cboe.neoequities.gaprequestproxy.pitch.v1_0_13.messages.application;

import omi.flyweights.cboe.neoequities.gaprequestproxy.pitch.v1_0_13.types.Codec;
import omi.flyweights.cboe.neoequities.gaprequestproxy.pitch.v1_0_13.types.Flyweight;
import omi.flyweights.cboe.neoequities.gaprequestproxy.pitch.v1_0_13.types.Message;

/**
 * Represents the GapRequestMessage message from the GapRequestProxy protocol.
 *
 * <p>
 * Used by a Member's process to request retransmission of a sequenced message (or messages) by one of Cboe Canada's gap servers.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GapRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Gap Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 7;

    /**
     * Where {@link #gapUnit()} starts, from the message's start.
     */
    public static final int GAP_UNIT_OFFSET = 0;

    /**
     * Where {@link #gapSequence()} starts, from the message's start.
     */
    public static final int GAP_SEQUENCE_OFFSET = 1;

    /**
     * Where {@link #count()} starts, from the message's start.
     */
    public static final int COUNT_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GapRequestMessage() {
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
     * Unit that the gap is requested for.
     *
     * @return the value
     */
    public short gapUnit() {
        return (short) (buffer.getByte(offset + GAP_UNIT_OFFSET) & 0xFF);
    }

    /**
     * Sequence of first message (lowest sequence in range).
     *
     * @return the value
     */
    public long gapSequence() {
        return Codec.getIntLE(buffer, offset + GAP_SEQUENCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Count of messages requested.
     *
     * @return the value
     */
    public int count() {
        return Codec.getShortLE(buffer, offset + COUNT_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("gapUnit=").append(gapUnit());
        builder.append(", gapSequence=").append(gapSequence());
        builder.append(", count=").append(count());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
