package omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.messages.application;

import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.enums.SpinType;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Codec;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Flyweight;
import omi.flyweights.otcmarkets.overnight.retransmission.link.v1_0.types.Message;

/**
 * Represents the StartOfSpinMessage message from the Retransmission protocol.
 *
 * <p>
 * Appears within the TCP spin response cycle (between Spin Response 'S' and 'E') and also on the UDP multicast feeds at the daily spin-out. Indicates the beginning of a spin message cycle.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StartOfSpinMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Start Of Spin Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #spinType()} starts, from the message's start.
     */
    public static final int SPIN_TYPE_OFFSET = 0;

    /**
     * Where {@link #spinStartTimeMilli()} starts, from the message's start.
     */
    public static final int SPIN_START_TIME_MILLI_OFFSET = 1;

    /**
     * Where {@link #spinLastSeqNum()} starts, from the message's start.
     */
    public static final int SPIN_LAST_SEQ_NUM_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StartOfSpinMessage() {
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
     * Spin type.
     *
     * @return the value, or null when the protocol declares none for {@link #spinTypeRaw()}
     */
    public SpinType spinType() {
        return SpinType.get(spinTypeRaw());
    }

    /**
     * Spin type.
     *
     * @return the value as it was sent
     */
    public short spinTypeRaw() {
        return (short) (buffer.getByte(offset + SPIN_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Milliseconds since UTC epoch.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long spinStartTimeMilli() {
        return Codec.getLongBE(buffer, offset + SPIN_START_TIME_MILLI_OFFSET);
    }

    /**
     * Ignore, not used.
     *
     * @return the value
     */
    public long spinLastSeqNum() {
        return Codec.getIntBE(buffer, offset + SPIN_LAST_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        SpinType spinType = spinType();
        if (spinType == null) {
            builder.append("spinType=").append(spinTypeRaw());
        }
        else {
            builder.append("spinType=").append(spinType.name());
        }
        builder.append(", spinStartTimeMilli=").append(Long.toUnsignedString(spinStartTimeMilli()));
        builder.append(", spinLastSeqNum=").append(spinLastSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
