package omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.messages.application;

import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Codec;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Flyweight;
import omi.flyweights.nseindia.nsefo.dropcopy.nnfdc.v3_0.types.Message;

/**
 * Represents the DcOntSubscriptionRequestMessage message from the DropCopy protocol.
 *
 * <p>
 * Subscribes to the order and trade drop copy on this partition from the named sequence number
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcOntSubscriptionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Ont Subscription Request Message";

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
    public DcOntSubscriptionRequestMessage() {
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
     * Last sequence number received by the user, zero to retrieve from the beginning of the trading day
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getLongBE(buffer, offset + SEQUENCE_NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
