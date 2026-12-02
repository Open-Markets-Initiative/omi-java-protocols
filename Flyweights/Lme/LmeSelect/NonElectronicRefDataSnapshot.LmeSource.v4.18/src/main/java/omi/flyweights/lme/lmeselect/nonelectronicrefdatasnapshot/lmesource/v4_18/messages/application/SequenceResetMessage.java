package omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.nonelectronicrefdatasnapshot.lmesource.v4_18.types.Message;

/**
 * Represents the SequenceResetMessage message from the NonElectronicRefDataSnapshot protocol.
 *
 * <p>
 * Sent on each multicast channel at start of day, and intraday in case of a disaster recovery. The client must ignore the sequence number of the Sequence Reset message itself and set the next expected sequence number to NewSeqNo, clear all cached data for all instruments and subscribe to the refresh channels to receive the current state of the market.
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
