package omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.messages.application;

import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Codec;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Flyweight;
import omi.flyweights.box.boxoptions.solatradereporting.atr.v4_5.types.Message;

/**
 * Represents the ClientSignonAcknowledgment message from the SolaTradeReporting protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ClientSignonAcknowledgment extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Client Signon Acknowledgment";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #lastUserSequenceNumber()} starts, from the message's start.
     */
    public static final int LAST_USER_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ClientSignonAcknowledgment() {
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
     * This will be the last user sequence number which was sent by the Participant to the ATR Server.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long lastUserSequenceNumber() {
        return Codec.getDigits(buffer, offset + LAST_USER_SEQUENCE_NUMBER_OFFSET, 8);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastUserSequenceNumber=");
        Codec.appendText(builder, buffer, offset + LAST_USER_SEQUENCE_NUMBER_OFFSET, 8);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
