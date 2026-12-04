package omi.flyweights.omi.sbe.example.sbe.v1.messages.application;

import omi.flyweights.omi.sbe.example.sbe.v1.enums.BoostType;
import omi.flyweights.omi.sbe.example.sbe.v1.types.Codec;
import omi.flyweights.omi.sbe.example.sbe.v1.types.Flyweight;
import omi.flyweights.omi.sbe.example.sbe.v1.types.Message;

/**
 * Represents the Sleigh2Message message from the Example protocol.
 *
 * <p>
 * Sleigh2Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Sleigh2Message extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Sleigh 2 Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #serialNumber()} starts, from the message's start.
     */
    public static final int SERIAL_NUMBER_OFFSET = 0;

    /**
     * Where {@link #boostType()} starts, from the message's start.
     */
    public static final int BOOST_TYPE_OFFSET = 8;

    /**
     * Where {@link #horsePower()} starts, from the message's start.
     */
    public static final int HORSE_POWER_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Sleigh2Message() {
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
     * serialNumber3
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long serialNumber() {
        return Codec.getLongLE(buffer, offset + SERIAL_NUMBER_OFFSET);
    }

    /**
     * BoostType
     *
     * @return the value, or null when the protocol declares none for {@link #boostTypeRaw()}
     */
    public BoostType boostType() {
        return BoostType.get(boostTypeRaw());
    }

    /**
     * BoostType
     *
     * @return the value as it was sent
     */
    public char boostTypeRaw() {
        return (char) (buffer.getByte(offset + BOOST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * horsePower
     *
     * @return the value
     */
    public short horsePower() {
        return (short) (buffer.getByte(offset + HORSE_POWER_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("serialNumber=").append(Long.toUnsignedString(serialNumber()));
        BoostType boostType = boostType();
        if (boostType == null) {
            builder.append(", boostType=").append(boostTypeRaw());
        }
        else {
            builder.append(", boostType=").append(boostType.name());
        }
        builder.append(", horsePower=").append(horsePower());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
