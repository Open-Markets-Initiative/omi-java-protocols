package omi.flyweights.moex.asts.orderentry.twime.v1_2.messages.application;

import omi.flyweights.moex.asts.orderentry.twime.v1_2.enums.TerminationCode;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Codec;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Flyweight;
import omi.flyweights.moex.asts.orderentry.twime.v1_2.types.Message;

/**
 * Represents the TerminateMessage message from the OrderEntry protocol.
 *
 * <p>
 * TerminateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TerminateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Terminate Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 0;

    /**
     * Where {@link #terminationCode()} starts, from the message's start.
     */
    public static final int TERMINATION_CODE_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TerminateMessage() {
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
     * SendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * TerminationCode
     *
     * @return the value, or null when the protocol declares none for {@link #terminationCodeRaw()}
     */
    public TerminationCode terminationCode() {
        return TerminationCode.get(terminationCodeRaw());
    }

    /**
     * TerminationCode
     *
     * @return the value as it was sent
     */
    public short terminationCodeRaw() {
        return (short) (buffer.getByte(offset + TERMINATION_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        TerminationCode terminationCode = terminationCode();
        if (terminationCode == null) {
            builder.append(", terminationCode=").append(terminationCodeRaw());
        }
        else {
            builder.append(", terminationCode=").append(terminationCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
