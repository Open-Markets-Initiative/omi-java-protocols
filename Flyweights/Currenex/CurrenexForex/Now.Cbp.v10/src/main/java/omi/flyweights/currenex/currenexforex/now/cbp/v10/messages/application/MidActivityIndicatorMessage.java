package omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application;

import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Codec;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Flyweight;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Message;

/**
 * Represents the MidActivityIndicatorMessage message from the Now protocol.
 *
 * <p>
 * Indicator of mid-rate activity windows
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MidActivityIndicatorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mid Activity Indicator Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 3;

    /**
     * Where {@link #instrumentIndex()} starts, from the message's start.
     */
    public static final int INSTRUMENT_INDEX_OFFSET = 0;

    /**
     * Where {@link #activityIndicator()} starts, from the message's start.
     */
    public static final int ACTIVITY_INDICATOR_OFFSET = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MidActivityIndicatorMessage() {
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
     * Instrument numeric index
     *
     * @return the value
     */
    public short instrumentIndex() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_INDEX_OFFSET);
    }

    /**
     * 45s
     *
     * @return the character
     */
    public char activityIndicator() {
        return (char) (buffer.getByte(offset + ACTIVITY_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentIndex=").append(instrumentIndex());
        builder.append(", activityIndicator=").append(activityIndicator());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
