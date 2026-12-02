package omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.messages.application;

import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.enums.SpinResponseStatus;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.types.Codec;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.types.Flyweight;
import omi.flyweights.cboe.edgxequities.multicastdepthofbook.spin.v2_41_81.types.Message;

/**
 * Represents the SpinResponseMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * The Spin Response message is sent in response to a user's Spin Request message indicating whether a spin will be sent.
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
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #sequence()} starts, from the message's start.
     */
    public static final int SEQUENCE_OFFSET = 0;

    /**
     * Where {@link #orderCount()} starts, from the message's start.
     */
    public static final int ORDER_COUNT_OFFSET = 4;

    /**
     * Where {@link #spinResponseStatus()} starts, from the message's start.
     */
    public static final int SPIN_RESPONSE_STATUS_OFFSET = 8;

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
     * Spin is available which is current through this sequence number.
     *
     * @return the value
     */
    public long sequence() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of Add Order messages which will be contained in this spin.
     *
     * @return the value
     */
    public long orderCount() {
        return Codec.getIntLE(buffer, offset + ORDER_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Accepted or reason for reject. All non-A status codes should be interpreted as a reject. A = Accepted, O = Out of range, S = Spin already in process.
     *
     * @return the value, or null when the protocol declares none for {@link #spinResponseStatusRaw()}
     */
    public SpinResponseStatus spinResponseStatus() {
        return SpinResponseStatus.get(spinResponseStatusRaw());
    }

    /**
     * Accepted or reason for reject. All non-A status codes should be interpreted as a reject. A = Accepted, O = Out of range, S = Spin already in process.
     *
     * @return the value as it was sent
     */
    public char spinResponseStatusRaw() {
        return (char) (buffer.getByte(offset + SPIN_RESPONSE_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequence=").append(sequence());
        builder.append(", orderCount=").append(orderCount());
        SpinResponseStatus spinResponseStatus = spinResponseStatus();
        if (spinResponseStatus == null) {
            builder.append(", spinResponseStatus=").append(spinResponseStatusRaw());
        }
        else {
            builder.append(", spinResponseStatus=").append(spinResponseStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
