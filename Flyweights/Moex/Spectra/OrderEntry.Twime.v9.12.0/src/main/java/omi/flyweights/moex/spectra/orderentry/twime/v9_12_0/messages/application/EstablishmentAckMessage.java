package omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.types.Message;

/**
 * Represents the EstablishmentAckMessage message from the OrderEntry protocol.
 *
 * <p>
 * EstablishmentAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EstablishmentAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Establishment Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #requestTimestamp()} starts, from the message's start.
     */
    public static final int REQUEST_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #keepaliveInterval()} starts, from the message's start.
     */
    public static final int KEEPALIVE_INTERVAL_OFFSET = 8;

    /**
     * Where {@link #nextSeqNo()} starts, from the message's start.
     */
    public static final int NEXT_SEQ_NO_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EstablishmentAckMessage() {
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
     * RequestTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTimestamp() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIMESTAMP_OFFSET);
    }

    /**
     * KeepaliveInterval
     *
     * @return the value
     */
    public long keepaliveInterval() {
        return Codec.getIntLE(buffer, offset + KEEPALIVE_INTERVAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * NextSeqNo
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long nextSeqNo() {
        return Codec.getLongLE(buffer, offset + NEXT_SEQ_NO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTimestamp=").append(requestTimestamp());
        builder.append(", keepaliveInterval=").append(keepaliveInterval());
        builder.append(", nextSeqNo=").append(Long.toUnsignedString(nextSeqNo()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
