package omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.level2retransmission.lmesource.v4_18.types.TextView;

/**
 * Represents the RetransmissionRequestMessage message from the Level2Retransmission protocol.
 *
 * <p>
 * Requests the retransmission of a range of messages on a multicast channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmissionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmission Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #channelId()} starts, from the message's start.
     */
    public static final int CHANNEL_ID_OFFSET = 0;

    /**
     * Where {@link #fillerString()} starts, from the message's start.
     */
    public static final int FILLER_STRING_OFFSET = 2;

    /**
     * Where {@link #beginSeqNum()} starts, from the message's start.
     */
    public static final int BEGIN_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #endSeqNum()} starts, from the message's start.
     */
    public static final int END_SEQ_NUM_OFFSET = 8;

    private final TextView fillerStringView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmissionRequestMessage() {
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
     * Multicast Channel ID to which the retransmission relates.
     *
     * @return the value
     */
    public int channelId() {
        return Codec.getShortLE(buffer, offset + CHANNEL_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Filler.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fillerString() {
        return fillerStringView.wrap(buffer, offset + FILLER_STRING_OFFSET);
    }

    /**
     * Filler.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long fillerStringRaw() {
        return (Codec.getShortBE(buffer, offset + FILLER_STRING_OFFSET) & 0xFFFFL);
    }

    /**
     * Beginning of sequence.
     *
     * @return the value
     */
    public long beginSeqNum() {
        return Codec.getIntLE(buffer, offset + BEGIN_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Message sequence number of the last message in the range to be resent.
     *
     * @return the value
     */
    public long endSeqNum() {
        return Codec.getIntLE(buffer, offset + END_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("channelId=").append(channelId());
        builder.append(", fillerString=").append(fillerString());
        builder.append(", beginSeqNum=").append(beginSeqNum());
        builder.append(", endSeqNum=").append(endSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
