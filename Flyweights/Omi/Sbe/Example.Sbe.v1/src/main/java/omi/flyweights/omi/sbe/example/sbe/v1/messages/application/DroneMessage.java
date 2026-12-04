package omi.flyweights.omi.sbe.example.sbe.v1.messages.application;

import omi.flyweights.omi.sbe.example.sbe.v1.types.Codec;
import omi.flyweights.omi.sbe.example.sbe.v1.types.Flyweight;
import omi.flyweights.omi.sbe.example.sbe.v1.types.Message;

/**
 * Represents the DroneMessage message from the Example protocol.
 *
 * <p>
 * DroneMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DroneMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Drone Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #field1()} starts, from the message's start.
     */
    public static final int FIELD_1_OFFSET = 0;

    /**
     * Where {@link #field2()} starts, from the message's start.
     */
    public static final int FIELD_2_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DroneMessage() {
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
     * field1
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long field1() {
        return Codec.getLongLE(buffer, offset + FIELD_1_OFFSET);
    }

    /**
     * field2
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long field2() {
        return Codec.getLongLE(buffer, offset + FIELD_2_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("field1=").append(Long.toUnsignedString(field1()));
        builder.append(", field2=").append(Long.toUnsignedString(field2()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
