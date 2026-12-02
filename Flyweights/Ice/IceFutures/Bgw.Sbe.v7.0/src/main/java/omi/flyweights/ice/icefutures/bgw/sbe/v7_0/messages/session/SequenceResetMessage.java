package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.session;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.GapFillFlag;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;

/**
 * Represents the SequenceResetMessage message from the Bgw protocol.
 *
 * <p>
 * SequenceResetMessage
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
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #newSeqNo()} starts, from the message's start.
     */
    public static final int NEW_SEQ_NO_OFFSET = 0;

    /**
     * Where {@link #gapFillFlag()} starts, from the message's start.
     */
    public static final int GAP_FILL_FLAG_OFFSET = 4;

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
     * newSeqNo
     *
     * @return the value
     */
    public long newSeqNo() {
        return Codec.getIntLE(buffer, offset + NEW_SEQ_NO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * gapFillFlag
     *
     * @return the value, or null when the protocol declares none for {@link #gapFillFlagRaw()}
     */
    public GapFillFlag gapFillFlag() {
        return GapFillFlag.get(gapFillFlagRaw());
    }

    /**
     * gapFillFlag
     *
     * @return the value as it was sent
     */
    public short gapFillFlagRaw() {
        return (short) (buffer.getByte(offset + GAP_FILL_FLAG_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("newSeqNo=").append(newSeqNo());
        GapFillFlag gapFillFlag = gapFillFlag();
        if (gapFillFlag == null) {
            builder.append(", gapFillFlag=").append(gapFillFlagRaw());
        }
        else {
            builder.append(", gapFillFlag=").append(gapFillFlag.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
