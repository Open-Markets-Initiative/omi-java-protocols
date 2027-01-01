package omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.messages.application;

import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.types.Codec;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.totalview.asciiitch.v1_0.types.Message;

/**
 * Represents the BrokenTradeMessage message from the TotalView protocol.
 *
 * <p>
 * The Broken Trade message is sent whenever an execution on NASDAQ is broken.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BrokenTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Broken Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BrokenTradeMessage() {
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
     * Indicates the NASDAQ generated session-unique Match Number of this execution. The match number is also referenced in the Trade Break Message.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long matchNumber() {
        return Codec.getDigits(buffer, offset + MATCH_NUMBER_OFFSET, 9);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("matchNumber=");
        Codec.appendText(builder, buffer, offset + MATCH_NUMBER_OFFSET, 9);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
