package omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_47.messages.application;

import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_47.types.Codec;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_47.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.standardretrans.omd.v1_47.types.Message;

/**
 * Represents the SequenceResetMessage message from the StandardRetrans protocol.
 *
 * <p>
 * The Sequence Reset message is sent on each multicast channel at start of day. It may also be sent when there is a need for the rectification of stock reference data before market open.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SequenceResetMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Sequence Reset Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #newSeqNo()} starts, from the message's start.
     */
    public static final int NEW_SEQ_NO_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SequenceResetMessage() {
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
     * New sequence number. Always set to 1.
     *
     * @return the value
     */
    public long newSeqNo() {
        return Codec.getIntLE(buffer, offset + NEW_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("newSeqNo=").append(newSeqNo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
