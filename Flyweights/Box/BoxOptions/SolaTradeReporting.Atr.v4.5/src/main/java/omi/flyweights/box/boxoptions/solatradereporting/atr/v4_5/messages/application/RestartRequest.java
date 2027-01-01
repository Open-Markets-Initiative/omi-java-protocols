package omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.messages.application;

import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Codec;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Flyweight;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Message;

/**
 * Represents the RestartRequest message from the SolaTradeReporting protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RestartRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Restart Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RestartRequest() {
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
     * If the sequence number is higher than any message number known to the ATR Server, the Participant will receive the next message from the last sequence number which was sent by the ATR Server. In the [1,99999999] range, right justified, zero padded
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sequenceNumber() {
        return Codec.getDigits(buffer, offset + SEQUENCE_NUMBER_OFFSET, 8);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=");
        Codec.appendText(builder, buffer, offset + SEQUENCE_NUMBER_OFFSET, 8);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
