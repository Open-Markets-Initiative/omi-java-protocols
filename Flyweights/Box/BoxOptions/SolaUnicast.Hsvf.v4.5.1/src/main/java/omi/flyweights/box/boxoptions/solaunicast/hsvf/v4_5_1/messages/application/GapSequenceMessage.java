package omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.messages.application;

import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Codec;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Flyweight;
import omi.flyweights.box.boxoptions.solaunicast.hsvf.v4_5_1.types.Message;

/**
 * Represents the GapSequenceMessage message from the SolaUnicast protocol.
 *
 * <p>
 * The Gap message signals the beginning and ending sequence numbers of messages relating to classes different from those subscribed to during the connection message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GapSequenceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Gap Sequence Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #sequenceNumbersSkipped()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBERS_SKIPPED_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GapSequenceMessage() {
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
     * Sequence numbers skipped.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sequenceNumbersSkipped() {
        return Codec.getDigits(buffer, offset + SEQUENCE_NUMBERS_SKIPPED_OFFSET, 9);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumbersSkipped=");
        Codec.appendText(builder, buffer, offset + SEQUENCE_NUMBERS_SKIPPED_OFFSET, 9);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
