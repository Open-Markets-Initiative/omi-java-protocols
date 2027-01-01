package omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.messages.application;

import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.enums.BusinessRejectReason;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Codec;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Flyweight;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.Message;
import omi.flyweights.bjse.bjsesecurities.orderentry.bjsebinary.v1_1.types.TextView;

/**
 * Represents the BusinessRejectMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent by the trading gateway when a submission fails a basic validity check, such as an unknown security code or a submission outside its time window.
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
    public static final int BYTE_LENGTH = 103;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 3;

    /**
     * Where {@link #submittingPbuid()} starts, from the message's start.
     */
    public static final int SUBMITTING_PBUID_OFFSET = 11;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 17;

    /**
     * Where {@link #securityIdSource()} starts, from the message's start.
     */
    public static final int SECURITY_ID_SOURCE_OFFSET = 25;

    /**
     * Where {@link #refSeqNum()} starts, from the message's start.
     */
    public static final int REF_SEQ_NUM_OFFSET = 29;

    /**
     * Where {@link #refMsgType()} starts, from the message's start.
     */
    public static final int REF_MSG_TYPE_OFFSET = 37;

    /**
     * Where {@link #businessRejectRefId()} starts, from the message's start.
     */
    public static final int BUSINESS_REJECT_REF_ID_OFFSET = 41;

    /**
     * Where {@link #businessRejectReason()} starts, from the message's start.
     */
    public static final int BUSINESS_REJECT_REASON_OFFSET = 51;

    /**
     * Where {@link #businessRejectText()} starts, from the message's start.
     */
    public static final int BUSINESS_REJECT_TEXT_OFFSET = 53;

    private final TextView applIdView = new TextView(3, (byte) ' ', false, true);

    private final TextView submittingPbuidView = new TextView(6, (byte) ' ', true, true);

    private final TextView securityIdView = new TextView(8, (byte) ' ', true, true);

    private final TextView securityIdSourceView = new TextView(4, (byte) ' ', true, true);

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
     * Application identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applId() {
        return applIdView.wrap(buffer, offset + APPL_ID_OFFSET);
    }

    /**
     * Application identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long applIdRaw() {
        return Codec.getUnsigned3BE(buffer, offset + APPL_ID_OFFSET);
    }

    /**
     * Report time
     *
     * @return the value
     */
    public long transactTime() {
        return Codec.getLongBE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Submitting trading unit
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView submittingPbuid() {
        return submittingPbuidView.wrap(buffer, offset + SUBMITTING_PBUID_OFFSET);
    }

    /**
     * Submitting trading unit
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long submittingPbuidRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SUBMITTING_PBUID_OFFSET);
    }

    /**
     * Security code, 6 digits behind 2 leading spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityId() {
        return securityIdView.wrap(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Security code, 6 digits behind 2 leading spaces
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityIdRaw() {
        return Codec.getLongBE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Security code source, 3 digits behind a leading space
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityIdSource() {
        return securityIdSourceView.wrap(buffer, offset + SECURITY_ID_SOURCE_OFFSET);
    }

    /**
     * Security code source, 3 digits behind a leading space
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityIdSourceRaw() {
        return (Codec.getIntBE(buffer, offset + SECURITY_ID_SOURCE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Message sequence number of the rejected message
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
     * Business layer ID of the rejected message: ClOrdID for a new order, an order cancel request or a quote response, QuoteMsgID for a quote, TradeReportID for a trade capture report
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView businessRejectRefId() {
        return businessRejectRefIdView.wrap(buffer, offset + BUSINESS_REJECT_REF_ID_OFFSET);
    }

    /**
     * Reject reason
     *
     * @return the value, or null when the protocol declares none for {@link #businessRejectReasonRaw()}
     */
    public BusinessRejectReason businessRejectReason() {
        return BusinessRejectReason.get(businessRejectReasonRaw());
    }

    /**
     * Reject reason
     *
     * @return the value as it was sent
     */
    public int businessRejectReasonRaw() {
        return Codec.getShortBE(buffer, offset + BUSINESS_REJECT_REASON_OFFSET) & 0xFFFF;
    }

    /**
     * Reject reason text, up to 50 bytes that may include Chinese characters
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
        builder.append("applId=").append(applId());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", submittingPbuid=").append(submittingPbuid());
        builder.append(", securityId=").append(securityId());
        builder.append(", securityIdSource=").append(securityIdSource());
        builder.append(", refSeqNum=").append(refSeqNum());
        builder.append(", refMsgType=").append(refMsgType());
        builder.append(", businessRejectRefId=").append(businessRejectRefId());
        BusinessRejectReason businessRejectReason = businessRejectReason();
        if (businessRejectReason == null) {
            builder.append(", businessRejectReason=").append(businessRejectReasonRaw());
        }
        else {
            builder.append(", businessRejectReason=").append(businessRejectReason.name());
        }
        builder.append(", businessRejectText=").append(businessRejectText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
