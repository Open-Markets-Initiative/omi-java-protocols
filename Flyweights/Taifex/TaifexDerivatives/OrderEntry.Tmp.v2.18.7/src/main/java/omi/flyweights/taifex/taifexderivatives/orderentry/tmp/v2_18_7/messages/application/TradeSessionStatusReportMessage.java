package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application;

import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.StatusCode;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.TradeStatus;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Codec;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;

/**
 * Represents the TradeSessionStatusReportMessage message from the OrderEntry protocol.
 *
 * <p>
 * Trade session status report, with which Taifex answers a trade session status request and reports each subsequent change of status.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeSessionStatusReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Session Status Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #statusCode()} starts, from the message's start.
     */
    public static final int STATUS_CODE_OFFSET = 0;

    /**
     * Where {@link #tradeReqId()} starts, from the message's start.
     */
    public static final int TRADE_REQ_ID_OFFSET = 1;

    /**
     * Where {@link #flowGroupNo()} starts, from the message's start.
     */
    public static final int FLOW_GROUP_NO_OFFSET = 3;

    /**
     * Where {@link #tradeStatus()} starts, from the message's start.
     */
    public static final int TRADE_STATUS_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeSessionStatusReportMessage() {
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
     * Status code, referring to the Error Message Tables.
     *
     * @return the value, or null when the protocol declares none for {@link #statusCodeRaw()}
     */
    public StatusCode statusCode() {
        return StatusCode.get(statusCodeRaw());
    }

    /**
     * Status code, referring to the Error Message Tables.
     *
     * @return the value as it was sent
     */
    public short statusCodeRaw() {
        return (short) (buffer.getByte(offset + STATUS_CODE_OFFSET) & 0xFF);
    }

    /**
     * Status request No, corresponding to the TradeReqID of R12.
     *
     * @return the value
     */
    public int tradeReqId() {
        return Codec.getShortBE(buffer, offset + TRADE_REQ_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Flow group No, which the futures commission merchant obtains from the Product and Flow Group Definition File P08/PA8.
     *
     * @return the value
     */
    public short flowGroupNo() {
        return (short) (buffer.getByte(offset + FLOW_GROUP_NO_OFFSET) & 0xFF);
    }

    /**
     * Trade status, referring to Trade Session Status.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeStatusRaw()}
     */
    public TradeStatus tradeStatus() {
        return TradeStatus.get(tradeStatusRaw());
    }

    /**
     * Trade status, referring to Trade Session Status.
     *
     * @return the value as it was sent
     */
    public short tradeStatusRaw() {
        return (short) (buffer.getByte(offset + TRADE_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        StatusCode statusCode = statusCode();
        if (statusCode == null) {
            builder.append("statusCode=").append(statusCodeRaw());
        }
        else {
            builder.append("statusCode=").append(statusCode.name());
        }
        builder.append(", tradeReqId=").append(tradeReqId());
        builder.append(", flowGroupNo=").append(flowGroupNo());
        TradeStatus tradeStatus = tradeStatus();
        if (tradeStatus == null) {
            builder.append(", tradeStatus=").append(tradeStatusRaw());
        }
        else {
            builder.append(", tradeStatus=").append(tradeStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
