package omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application;

import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Codec;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Flyweight;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Message;

/**
 * Represents the InstrumentInfoAckMessage message from the Now protocol.
 *
 * <p>
 * Acknowledge receipt of InstrumentInfo
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentInfoAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Info Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentIndex()} starts, from the message's start.
     */
    public static final int INSTRUMENT_INDEX_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentInfoAckMessage() {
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
     * Unique session ID
     *
     * @return the value
     */
    public int sessionId() {
        return Codec.getIntBE(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * Instrument numeric index
     *
     * @return the value
     */
    public short instrumentIndex() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_INDEX_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", instrumentIndex=").append(instrumentIndex());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
