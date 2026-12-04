package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;

/**
 * Represents the SimpleOpenFramingHeaderMessage message from the Bgw protocol.
 *
 * <p>
 * SimpleOpenFramingHeaderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleOpenFramingHeaderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Open Framing Header Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #messageLength()} starts, from the message's start.
     */
    public static final int MESSAGE_LENGTH_OFFSET = 0;

    /**
     * Where {@link #encodingType()} starts, from the message's start.
     */
    public static final int ENCODING_TYPE_OFFSET = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleOpenFramingHeaderMessage() {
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
     * messageLength
     *
     * @return the value
     */
    public int messageLength() {
        return Codec.getShortLE(buffer, offset + MESSAGE_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * encodingType
     *
     * @return the value
     */
    public int encodingType() {
        return Codec.getShortLE(buffer, offset + ENCODING_TYPE_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("messageLength=").append(messageLength());
        builder.append(", encodingType=").append(encodingType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
