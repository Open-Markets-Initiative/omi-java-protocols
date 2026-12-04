package omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.messages.application;

import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Codec;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Flyweight;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.Message;
import omi.flyweights.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.types.TextView;

/**
 * Represents the BusinessRejectMessage message from the MulticastMarketData protocol.
 *
 * <p>
 * Rejects an application layer message that satisfies the session layer rules but does not satisfy the rules of the business layer. It reports on an incorrect re-transmitted message or client user information reporting message declared by the user.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BusinessRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Business Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 74;

    /**
     * Where {@link #refSeqNum()} starts, from the message's start.
     */
    public static final int REF_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #refMsgType()} starts, from the message's start.
     */
    public static final int REF_MSG_TYPE_OFFSET = 8;

    /**
     * Where {@link #businessRejectRefId()} starts, from the message's start.
     */
    public static final int BUSINESS_REJECT_REF_ID_OFFSET = 12;

    /**
     * Where {@link #businessRejectReason()} starts, from the message's start.
     */
    public static final int BUSINESS_REJECT_REASON_OFFSET = 22;

    /**
     * Where {@link #businessRejectText()} starts, from the message's start.
     */
    public static final int BUSINESS_REJECT_TEXT_OFFSET = 24;

    private final TextView businessRejectRefIdView = new TextView(10, (byte) ' ', false, true);

    private final TextView businessRejectTextView = new TextView(50, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BusinessRejectMessage() {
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
     * Sequence number of the rejected message
     *
     * @return the value
     */
    public long refSeqNum() {
        return Codec.getLongBE(buffer, offset + REF_SEQ_NUM_OFFSET);
    }

    /**
     * Message type of the rejected message
     *
     * @return the value
     */
    public long refMsgType() {
        return Codec.getIntBE(buffer, offset + REF_MSG_TYPE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Business Layer ID of the rejected message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView businessRejectRefId() {
        return businessRejectRefIdView.wrap(buffer, offset + BUSINESS_REJECT_REF_ID_OFFSET);
    }

    /**
     * Reasons of rejection
     *
     * @return the value
     */
    public int businessRejectReason() {
        return Codec.getShortBE(buffer, offset + BUSINESS_REJECT_REASON_OFFSET) & 0xFFFF;
    }

    /**
     * Explanation of rejection reasons, may include Chinese characters
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView businessRejectText() {
        return businessRejectTextView.wrap(buffer, offset + BUSINESS_REJECT_TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("refSeqNum=").append(refSeqNum());
        builder.append(", refMsgType=").append(refMsgType());
        builder.append(", businessRejectRefId=").append(businessRejectRefId());
        builder.append(", businessRejectReason=").append(businessRejectReason());
        builder.append(", businessRejectText=").append(businessRejectText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
