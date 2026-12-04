package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.messages.application;

import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.StatusCode;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums.SubscriptionRequestType;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Codec;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Flyweight;
import omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.types.Message;

/**
 * Represents the TradeSessionStatusRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * Trade session status request, with which a futures commission merchant queries the trade session status and determines whether the trading system is halted.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeSessionStatusRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Session Status Request Message";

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
     * Where {@link #subscriptionRequestType()} starts, from the message's start.
     */
    public static final int SUBSCRIPTION_REQUEST_TYPE_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeSessionStatusRequestMessage() {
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
     * Status subscription type.
     *
     * @return the value, or null when the protocol declares none for {@link #subscriptionRequestTypeRaw()}
     */
    public SubscriptionRequestType subscriptionRequestType() {
        return SubscriptionRequestType.get(subscriptionRequestTypeRaw());
    }

    /**
     * Status subscription type.
     *
     * @return the value as it was sent
     */
    public short subscriptionRequestTypeRaw() {
        return (short) (buffer.getByte(offset + SUBSCRIPTION_REQUEST_TYPE_OFFSET) & 0xFF);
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
        SubscriptionRequestType subscriptionRequestType = subscriptionRequestType();
        if (subscriptionRequestType == null) {
            builder.append(", subscriptionRequestType=").append(subscriptionRequestTypeRaw());
        }
        else {
            builder.append(", subscriptionRequestType=").append(subscriptionRequestType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
