package omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.messages.application;

import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.types.Codec;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.types.Flyweight;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.types.Message;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.types.TextView;

/**
 * Represents the RetransmissionRequestMessage message from the OpenBook protocol.
 *
 * <p>
 * This message is sent by clients to request a retransmission of missed packets. In response, a Request Response message (type 10) will be sent back over the Request TCP connection, and the retransmitted packets will be delivered over the Retransmission channels.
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
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #beginSeqNum()} starts, from the message's start.
     */
    public static final int BEGIN_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #endSeqNum()} starts, from the message's start.
     */
    public static final int END_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #sourceId()} starts, from the message's start.
     */
    public static final int SOURCE_ID_OFFSET = 8;

    private final TextView sourceIdView = new TextView(20, (byte) '\u0000', false, true);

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
     * The beginning sequence number of the requested range of packets to be retransmitted.
     *
     * @return the value
     */
    public int beginSeqNum() {
        return Codec.getIntBE(buffer, offset + BEGIN_SEQ_NUM_OFFSET);
    }

    /**
     * The ending sequence number of the requested range of packets to be retransmitted.
     *
     * @return the value
     */
    public int endSeqNum() {
        return Codec.getIntBE(buffer, offset + END_SEQ_NUM_OFFSET);
    }

    /**
     * The ID of the client that sent the request, left justified and null padded.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sourceId() {
        return sourceIdView.wrap(buffer, offset + SOURCE_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("beginSeqNum=").append(beginSeqNum());
        builder.append(", endSeqNum=").append(endSeqNum());
        builder.append(", sourceId=").append(sourceId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
