package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_66.messages.application;

import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_66.types.Codec;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_66.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_66.types.Message;

/**
 * Represents the TransactionBeginMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Options Only. The Transaction Begin message indicates any subsequent messages, up to the accompanying Transaction End message, are all part of the same transaction block. All PITCH messages corresponding to such an event would be included between a Transaction Begin message and Transaction End message. It is important to note that transaction blocks are currently used in US Options for symbol state transitions only, but may be expanded to other use cases with notice. Transaction Begin messages do not alter the book and can be ignored if messages are being used solely to build a book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TransactionBeginMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Transaction Begin Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TransactionBeginMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
