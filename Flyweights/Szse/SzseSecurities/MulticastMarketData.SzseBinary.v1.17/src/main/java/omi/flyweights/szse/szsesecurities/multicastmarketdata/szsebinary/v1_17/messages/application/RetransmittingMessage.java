package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums.ResendStatus;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums.ResendType;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Codec;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Flyweight;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.TextView;

/**
 * Represents the RetransmittingMessage message from the MulticastMarketData protocol.
 *
 * <p>
 * Vendor Supplied System sends a re-transmission message to Market Data GateWay, which returns the re-transmission data needed followed by a re-transmission message indicating completion, or the failure reason if it fails. Market Data GateWay handles multiple requests in the order in which they arrive, so this message type is transmitted by both sides; ResendStatus and RejectText are only effective on the gateway reply.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmittingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmitting Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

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
    public static final int RESEND_STATUS_OFFSET = 27;

    /**
     * Where {@link #rejectText()} starts, from the message's start.
     */
    public static final int REJECT_TEXT_OFFSET = 28;

    private final TextView newsIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView rejectTextView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmittingMessage() {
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
     * Category of Re-transmission
     *
     * @return the value, or null when the protocol declares none for {@link #resendTypeRaw()}
     */
    public ResendType resendType() {
        return ResendType.get(resendTypeRaw());
    }

    /**
     * Category of Re-transmission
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
     * The starting sequence number, effective when ResendType=1, indicating the area of record number
     *
     * @return the value
     */
    public long applBegSeqNum() {
        return Codec.getLongBE(buffer, offset + APPL_BEG_SEQ_NUM_OFFSET);
    }

    /**
     * The ending sequence number. When ResendType=1 it indicates the area of record number. When ApplEndSeqNum=0 the Market Data GateWay sets it to the max value of this channel data record in memory on receiving the request
     *
     * @return the value
     */
    public long applEndSeqNum() {
        return Codec.getLongBE(buffer, offset + APPL_END_SEQ_NUM_OFFSET);
    }

    /**
     * Unique mark of the announcement. Empty strings indicate announcement summary, which will be sent repeatedly
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newsId() {
        return newsIdView.wrap(buffer, offset + NEWS_ID_OFFSET);
    }

    /**
     * Unique mark of the announcement. Empty strings indicate announcement summary, which will be sent repeatedly
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long newsIdRaw() {
        return Codec.getLongBE(buffer, offset + NEWS_ID_OFFSET);
    }

    /**
     * Re-transmitting status, only effective when the Market Data GateWay front-end processor returns to the Vendor Supplied System server
     *
     * @return the value, or null when the protocol declares none for {@link #resendStatusRaw()}
     */
    public ResendStatus resendStatus() {
        return ResendStatus.get(resendStatusRaw());
    }

    /**
     * Re-transmitting status, only effective when the Market Data GateWay front-end processor returns to the Vendor Supplied System server
     *
     * @return the value as it was sent
     */
    public short resendStatusRaw() {
        return (short) (buffer.getByte(offset + RESEND_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Only effective when the Market Data GateWay front-end processor returns to the Vendor Supplied System server. If the request is rejected the failure code is returned in this field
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
