package omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application;

import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.enums.Reason;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Codec;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Message;

/**
 * Represents the RejectMessage message from the RiskControl protocol.
 *
 * <p>
 * Indicates that an inbound message has been rejected
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #userRefNum()} starts, from the message's start.
     */
    public static final int USER_REF_NUM_OFFSET = 0;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RejectMessage() {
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
     * A unique sequential number starting from 1 at start of day
     *
     * @return the value
     */
    public long userRefNum() {
        return Codec.getIntBE(buffer, offset + USER_REF_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The reason the PRM change request was rejected
     *
     * @return the value, or null when the protocol declares none for {@link #reasonRaw()}
     */
    public Reason reason() {
        return Reason.get(reasonRaw());
    }

    /**
     * The reason the PRM change request was rejected
     *
     * @return the value as it was sent
     */
    public char reasonRaw() {
        return (char) (buffer.getByte(offset + REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userRefNum=").append(userRefNum());
        Reason reason = reason();
        if (reason == null) {
            builder.append(", reason=").append(reasonRaw());
        }
        else {
            builder.append(", reason=").append(reason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
