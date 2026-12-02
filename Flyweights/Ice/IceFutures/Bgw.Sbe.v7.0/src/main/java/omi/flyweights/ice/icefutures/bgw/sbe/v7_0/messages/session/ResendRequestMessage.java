package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;

/**
 * Represents the ResendRequestMessage message from the Bgw protocol.
 *
 * <p>
 * ResendRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ResendRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Resend Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #beginSeqNo()} starts, from the message's start.
     */
    public static final int BEGIN_SEQ_NO_OFFSET = 0;

    /**
     * Where {@link #endSeqNo()} starts, from the message's start.
     */
    public static final int END_SEQ_NO_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ResendRequestMessage() {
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
     * beginSeqNo
     *
     * @return the value
     */
    public long beginSeqNo() {
        return Codec.getIntLE(buffer, offset + BEGIN_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * endSeqNo
     *
     * @return the value
     */
    public long endSeqNo() {
        return Codec.getIntLE(buffer, offset + END_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("beginSeqNo=").append(beginSeqNo());
        builder.append(", endSeqNo=").append(endSeqNo());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
