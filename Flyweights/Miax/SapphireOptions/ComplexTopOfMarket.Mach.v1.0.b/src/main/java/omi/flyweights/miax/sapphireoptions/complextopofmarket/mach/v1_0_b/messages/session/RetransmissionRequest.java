package omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.messages.session;

import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Codec;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Flyweight;
import omi.flyweights.miax.sapphireoptions.complextopofmarket.mach.v1_0_b.types.Message;

/**
 * Represents the RetransmissionRequest message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * The SesM client uses this packet to request the server to retransmit a range of packets
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmissionRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmission Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #startSequenceNumber()} starts, from the message's start.
     */
    public static final int START_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #endSequenceNumber()} starts, from the message's start.
     */
    public static final int END_SEQUENCE_NUMBER_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmissionRequest() {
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
     * Sequence number of the first packet to be retransmitted
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long startSequenceNumber() {
        return Codec.getLongLE(buffer, offset + START_SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Sequence number of the last packet to be retransmitted
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long endSequenceNumber() {
        return Codec.getLongLE(buffer, offset + END_SEQUENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("startSequenceNumber=").append(Long.toUnsignedString(startSequenceNumber()));
        builder.append(", endSequenceNumber=").append(Long.toUnsignedString(endSequenceNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
