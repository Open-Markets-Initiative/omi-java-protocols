package omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.messages.application;

import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.types.Flyweight;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_1.types.Message;

/**
 * Represents the BeginningOfComplexOrderSummaryMessage message from the SolaMulticast protocol.
 *
 * <p>
 * This message indicates that the beginning and the end of day Complex Order summaries
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BeginningOfComplexOrderSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Beginning Of Complex Order Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BeginningOfComplexOrderSummaryMessage() {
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
     * Q by default
     *
     * @return the character
     */
    public char exchangeId() {
        return (char) (buffer.getByte(offset + EXCHANGE_ID_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
