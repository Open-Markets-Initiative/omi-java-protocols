package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.messages.application;

import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.enums.SpinStatus;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Codec;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Flyweight;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Message;

/**
 * Represents the SpinResponseMessage message from the Retransmission protocol.
 *
 * <p>
 * Brackets a book snapshot. The exchange acknowledges the spin request with "S", retransmits the book over the same socket, then sends a second response with "E" to mark the end.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SpinResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Spin Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #clientIdentifier()} starts, from the message's start.
     */
    public static final int CLIENT_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #spinStatus()} starts, from the message's start.
     */
    public static final int SPIN_STATUS_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SpinResponseMessage() {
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
     * Optional client identifier.
     *
     * @return the value
     */
    public long clientIdentifier() {
        return Codec.getIntBE(buffer, offset + CLIENT_IDENTIFIER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Status.
     *
     * @return the value, or null when the protocol declares none for {@link #spinStatusRaw()}
     */
    public SpinStatus spinStatus() {
        return SpinStatus.get(spinStatusRaw());
    }

    /**
     * Status.
     *
     * @return the value as it was sent
     */
    public char spinStatusRaw() {
        return (char) (buffer.getByte(offset + SPIN_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientIdentifier=").append(clientIdentifier());
        SpinStatus spinStatus = spinStatus();
        if (spinStatus == null) {
            builder.append(", spinStatus=").append(spinStatusRaw());
        }
        else {
            builder.append(", spinStatus=").append(spinStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
