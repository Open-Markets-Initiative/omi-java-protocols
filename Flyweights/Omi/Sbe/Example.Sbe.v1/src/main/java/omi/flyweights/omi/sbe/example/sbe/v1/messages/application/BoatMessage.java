package omi.flyweights.omi.sbe.example.sbe.v1.messages.application;

import omi.flyweights.omi.sbe.example.sbe.v1.enums.Available;
import omi.flyweights.omi.sbe.example.sbe.v1.enums.Code;
import omi.flyweights.omi.sbe.example.sbe.v1.types.Codec;
import omi.flyweights.omi.sbe.example.sbe.v1.types.Flyweight;
import omi.flyweights.omi.sbe.example.sbe.v1.types.Message;

/**
 * Represents the BoatMessage message from the Example protocol.
 *
 * <p>
 * BoatMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BoatMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Boat Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #serialNumber()} starts, from the message's start.
     */
    public static final int SERIAL_NUMBER_OFFSET = 0;

    /**
     * Where {@link #modelYear()} starts, from the message's start.
     */
    public static final int MODEL_YEAR_OFFSET = 8;

    /**
     * Where {@link #available()} starts, from the message's start.
     */
    public static final int AVAILABLE_OFFSET = 10;

    /**
     * Where {@link #code()} starts, from the message's start.
     */
    public static final int CODE_OFFSET = 11;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BoatMessage() {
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

    /**
     * modelYear
     *
     * @return the value
     */
    public int modelYear() {
        return Codec.getShortLE(buffer, offset + MODEL_YEAR_OFFSET) & 0xFFFF;
    }

    /**
     * available
     *
     * @return the value, or null when the protocol declares none for {@link #availableRaw()}
     */
    public Available available() {
        return Available.get(availableRaw());
    }

    /**
     * available
     *
     * @return the value as it was sent
     */
    public short availableRaw() {
        return (short) (buffer.getByte(offset + AVAILABLE_OFFSET) & 0xFF);
    }

    /**
     * code
     *
     * @return the value, or null when the protocol declares none for {@link #codeRaw()}
     */
    public Code code() {
        return Code.get(codeRaw());
    }

    /**
     * code
     *
     * @return the value as it was sent
     */
    public char codeRaw() {
        return (char) (buffer.getByte(offset + CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("serialNumber=").append(Long.toUnsignedString(serialNumber()));
        builder.append(", modelYear=").append(modelYear());
        Available available = available();
        if (available == null) {
            builder.append(", available=").append(availableRaw());
        }
        else {
            builder.append(", available=").append(available.name());
        }
        Code code = code();
        if (code == null) {
            builder.append(", code=").append(codeRaw());
        }
        else {
            builder.append(", code=").append(code.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
