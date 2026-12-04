package omi.flyweights.omi.sbe.example.sbe.v2.messages.application;

import omi.flyweights.omi.sbe.example.sbe.v2.types.Codec;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Flyweight;
import omi.flyweights.omi.sbe.example.sbe.v2.types.Message;

/**
 * Represents the OpraAdministrativeMessage message from the Example protocol.
 *
 * <p>
 * OpraAdministrativeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpraAdministrativeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Opra Administrative Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #messageIndicator()} starts, from the message's start.
     */
    public static final int MESSAGE_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #length()} starts, from the message's start.
     */
    public static final int LENGTH_OFFSET = 9;

    /**
     * Where {@link #varDataUint()} starts, from the message's start.
     */
    public static final int VAR_DATA_UINT_OFFSET = 13;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpraAdministrativeMessage() {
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
     * timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * messageIndicator
     *
     * @return the value
     */
    public short messageIndicator() {
        return (short) (buffer.getByte(offset + MESSAGE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * length
     *
     * @return the value
     */
    public long length() {
        return Codec.getIntLE(buffer, offset + LENGTH_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * varData
     *
     * @return the character
     */
    public char varDataUint() {
        return (char) (buffer.getByte(offset + VAR_DATA_UINT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", messageIndicator=").append(messageIndicator());
        builder.append(", length=").append(length());
        builder.append(", varDataUint=").append(varDataUint());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
