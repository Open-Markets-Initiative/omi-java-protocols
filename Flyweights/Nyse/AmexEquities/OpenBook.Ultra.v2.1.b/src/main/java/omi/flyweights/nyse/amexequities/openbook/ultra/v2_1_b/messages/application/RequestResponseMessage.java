package omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.messages.application;

import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.enums.RejectReason;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.enums.Status;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.types.Codec;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.types.Flyweight;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.types.Message;
import omi.flyweights.nyse.amexequities.openbook.ultra.v2_1_b.types.TextView;

/**
 * Represents the RequestResponseMessage message from the OpenBook protocol.
 *
 * <p>
 * This message will be sent immediately via TCP/IP in response to the client's request for a retransmission, refresh, or Symbol Index information. The requested information will follow in the appropriate retransmission or refresh channel.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RequestResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Request Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #sourceId()} starts, from the message's start.
     */
    public static final int SOURCE_ID_OFFSET = 4;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 24;

    /**
     * Where {@link #rejectReason()} starts, from the message's start.
     */
    public static final int REJECT_REASON_OFFSET = 25;

    private final TextView sourceIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RequestResponseMessage() {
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
     * The sequence number assigned by the client to the original request. It is returned by NYSE in this message for the client's identification purposes.
     *
     * @return the value
     */
    public int sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET);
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

    /**
     * Status of the request.
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * Status of the request.
     *
     * @return the value as it was sent
     */
    public char statusRaw() {
        return (char) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    /**
     * The reason why the request was rejected.
     *
     * @return the value, or null when the protocol declares none for {@link #rejectReasonRaw()}
     */
    public RejectReason rejectReason() {
        return RejectReason.get(rejectReasonRaw());
    }

    /**
     * The reason why the request was rejected.
     *
     * @return the value as it was sent
     */
    public char rejectReasonRaw() {
        return (char) (buffer.getByte(offset + REJECT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceSeqNum=").append(sourceSeqNum());
        builder.append(", sourceId=").append(sourceId());
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        RejectReason rejectReason = rejectReason();
        if (rejectReason == null) {
            builder.append(", rejectReason=").append(rejectReasonRaw());
        }
        else {
            builder.append(", rejectReason=").append(rejectReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
