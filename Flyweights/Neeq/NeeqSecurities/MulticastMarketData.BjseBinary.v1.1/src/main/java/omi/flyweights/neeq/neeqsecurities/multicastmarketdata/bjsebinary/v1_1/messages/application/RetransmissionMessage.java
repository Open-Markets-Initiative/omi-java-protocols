package omi.flyweights.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.messages.application;

import omi.flyweights.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.enums.ResendStatus;
import omi.flyweights.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.enums.ResendType;
import omi.flyweights.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.types.Codec;
import omi.flyweights.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.types.Flyweight;
import omi.flyweights.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.types.Message;
import omi.flyweights.neeq.neeqsecurities.multicastmarketdata.bjsebinary.v1_1.types.TextView;

/**
 * Represents the RetransmissionMessage message from the MulticastMarketData protocol.
 *
 * <p>
 * Sent by the Vendor Supplied System to request tick data or announcements again; the gateway returns the data and then the same message type to mark the retransmission complete or report why it failed, so both sides transmit this message type.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmissionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmission Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #resendType()} starts, from the message's start.
     */
    public static final int RESEND_TYPE_OFFSET = 0;

    /**
     * Where {@link #channelNo()} starts, from the message's start.
     */
    public static final int CHANNEL_NO_OFFSET = 1;

    /**
     * Where {@link #applBegSeqNum()} starts, from the message's start.
     */
    public static final int APPL_BEG_SEQ_NUM_OFFSET = 3;

    /**
     * Where {@link #applEndSeqNum()} starts, from the message's start.
     */
    public static final int APPL_END_SEQ_NUM_OFFSET = 11;

    /**
     * Where {@link #newsId()} starts, from the message's start.
     */
    public static final int NEWS_ID_OFFSET = 19;

    /**
     * Where {@link #resendStatus()} starts, from the message's start.
     */
    public static final int RESEND_STATUS_OFFSET = 35;

    /**
     * Where {@link #rejectText()} starts, from the message's start.
     */
    public static final int REJECT_TEXT_OFFSET = 36;

    private final TextView newsIdView = new TextView(16, (byte) ' ', false, true);

    private final TextView rejectTextView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmissionMessage() {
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
     * Retransmission type
     *
     * @return the value, or null when the protocol declares none for {@link #resendTypeRaw()}
     */
    public ResendType resendType() {
        return ResendType.get(resendTypeRaw());
    }

    /**
     * Retransmission type
     *
     * @return the value as it was sent
     */
    public short resendTypeRaw() {
        return (short) (buffer.getByte(offset + RESEND_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Channel code
     *
     * @return the value
     */
    public int channelNo() {
        return Codec.getShortBE(buffer, offset + CHANNEL_NO_OFFSET) & 0xFFFF;
    }

    /**
     * Starting sequence number, effective when ResendType = 1
     *
     * @return the value
     */
    public long applBegSeqNum() {
        return Codec.getLongBE(buffer, offset + APPL_BEG_SEQ_NUM_OFFSET);
    }

    /**
     * Ending sequence number, effective when ResendType = 1; when 0 the gateway sets it to the highest sequence number of the channel it holds in memory
     *
     * @return the value
     */
    public long applEndSeqNum() {
        return Codec.getLongBE(buffer, offset + APPL_END_SEQ_NUM_OFFSET);
    }

    /**
     * Announcement identifier, effective when ResendType = 2; an empty string requests the announcement summary
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newsId() {
        return newsIdView.wrap(buffer, offset + NEWS_ID_OFFSET);
    }

    /**
     * Retransmission status, effective only on the gateway reply
     *
     * @return the value, or null when the protocol declares none for {@link #resendStatusRaw()}
     */
    public ResendStatus resendStatus() {
        return ResendStatus.get(resendStatusRaw());
    }

    /**
     * Retransmission status, effective only on the gateway reply
     *
     * @return the value as it was sent
     */
    public short resendStatusRaw() {
        return (short) (buffer.getByte(offset + RESEND_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Effective only on the gateway reply; when the request is rejected, the error code is returned here
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rejectText() {
        return rejectTextView.wrap(buffer, offset + REJECT_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ResendType resendType = resendType();
        if (resendType == null) {
            builder.append("resendType=").append(resendTypeRaw());
        }
        else {
            builder.append("resendType=").append(resendType.name());
        }
        builder.append(", channelNo=").append(channelNo());
        builder.append(", applBegSeqNum=").append(applBegSeqNum());
        builder.append(", applEndSeqNum=").append(applEndSeqNum());
        builder.append(", newsId=").append(newsId());
        ResendStatus resendStatus = resendStatus();
        if (resendStatus == null) {
            builder.append(", resendStatus=").append(resendStatusRaw());
        }
        else {
            builder.append(", resendStatus=").append(resendStatus.name());
        }
        builder.append(", rejectText=").append(rejectText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
