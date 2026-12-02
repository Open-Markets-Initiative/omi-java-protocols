package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.QuoteAckStatus;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.QuoteRejectReason;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SideOptional;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the QuoteReportMessage message from the Bgw protocol.
 *
 * <p>
 * QuoteReportMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 60;

    /**
     * Where {@link #originatorUserId()} starts, from the message's start.
     */
    public static final int ORIGINATOR_USER_ID_OFFSET = 0;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 21;

    /**
     * Where {@link #rfqReqId()} starts, from the message's start.
     */
    public static final int RFQ_REQ_ID_OFFSET = 25;

    /**
     * Where {@link #rfqSystemId()} starts, from the message's start.
     */
    public static final int RFQ_SYSTEM_ID_OFFSET = 33;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 41;

    /**
     * Where {@link #orderQtyOptional()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OPTIONAL_OFFSET = 49;

    /**
     * The decimal places of {@link #orderQtyOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_QTY_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #quoteAckStatus()} starts, from the message's start.
     */
    public static final int QUOTE_ACK_STATUS_OFFSET = 57;

    /**
     * Where {@link #quoteRejectReason()} starts, from the message's start.
     */
    public static final int QUOTE_REJECT_REASON_OFFSET = 59;

    private final TextView originatorUserIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteReportMessage() {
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
     * originatorUserID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originatorUserId() {
        return originatorUserIdView.wrap(buffer, offset + ORIGINATOR_USER_ID_OFFSET);
    }

    /**
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideOptionalRaw()}
     */
    public SideOptional sideOptional() {
        return SideOptional.get(sideOptionalRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideOptionalRaw() {
        return (short) (buffer.getByte(offset + SIDE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * symbol
     *
     * @return the value
     */
    public int symbol() {
        return Codec.getIntLE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * rfqReqID
     *
     * @return the value
     */
    public long rfqReqId() {
        return Codec.getLongLE(buffer, offset + RFQ_REQ_ID_OFFSET);
    }

    /**
     * rfqSystemID
     *
     * @return the value
     */
    public long rfqSystemId() {
        return Codec.getLongLE(buffer, offset + RFQ_SYSTEM_ID_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * orderQty
     *
     * @return the raw integer, the value times ten to the power of ORDER_QTY_OPTIONAL_DECIMALS
     */
    public long orderQtyOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OPTIONAL_OFFSET);
    }

    /**
     * quoteAckStatus
     *
     * @return the value, or null when the protocol declares none for {@link #quoteAckStatusRaw()}
     */
    public QuoteAckStatus quoteAckStatus() {
        return QuoteAckStatus.get(quoteAckStatusRaw());
    }

    /**
     * quoteAckStatus
     *
     * @return the value as it was sent
     */
    public int quoteAckStatusRaw() {
        return Codec.getShortLE(buffer, offset + QUOTE_ACK_STATUS_OFFSET) & 0xFFFF;
    }

    /**
     * quoteRejectReason
     *
     * @return the value, or null when the protocol declares none for {@link #quoteRejectReasonRaw()}
     */
    public QuoteRejectReason quoteRejectReason() {
        return QuoteRejectReason.get(quoteRejectReasonRaw());
    }

    /**
     * quoteRejectReason
     *
     * @return the value as it was sent
     */
    public short quoteRejectReasonRaw() {
        return (short) (buffer.getByte(offset + QUOTE_REJECT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("originatorUserId=").append(originatorUserId());
        SideOptional sideOptional = sideOptional();
        if (sideOptional == null) {
            builder.append(", sideOptional=").append(sideOptionalRaw());
        }
        else {
            builder.append(", sideOptional=").append(sideOptional.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", rfqReqId=").append(rfqReqId());
        builder.append(", rfqSystemId=").append(rfqSystemId());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", orderQtyOptional=").append(orderQtyOptional());
        QuoteAckStatus quoteAckStatus = quoteAckStatus();
        if (quoteAckStatus == null) {
            builder.append(", quoteAckStatus=").append(quoteAckStatusRaw());
        }
        else {
            builder.append(", quoteAckStatus=").append(quoteAckStatus.name());
        }
        QuoteRejectReason quoteRejectReason = quoteRejectReason();
        if (quoteRejectReason == null) {
            builder.append(", quoteRejectReason=").append(quoteRejectReasonRaw());
        }
        else {
            builder.append(", quoteRejectReason=").append(quoteRejectReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
