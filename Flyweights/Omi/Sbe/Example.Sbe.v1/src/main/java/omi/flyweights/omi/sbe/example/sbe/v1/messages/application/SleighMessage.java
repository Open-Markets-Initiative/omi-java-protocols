package omi.flyweights.omi.sbe.example.sbe.v1.messages.application;

import omi.flyweights.omi.sbe.example.sbe.v1.types.Codec;
import omi.flyweights.omi.sbe.example.sbe.v1.types.Flyweight;
import omi.flyweights.omi.sbe.example.sbe.v1.types.Message;

/**
 * Represents the SleighMessage message from the Example protocol.
 *
 * <p>
 * SleighMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SleighMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Sleigh Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #serialNumber()} starts, from the message's start.
     */
    public static final int SERIAL_NUMBER_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SleighMessage() {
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
     * serialNumber
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long serialNumber() {
        return Codec.getLongLE(buffer, offset + SERIAL_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("serialNumber=").append(Long.toUnsignedString(serialNumber()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
