package omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.messages.application;

import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.enums.AppId;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.types.Codec;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.types.Flyweight;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.types.Message;
import omi.flyweights.lseg.millennium.nativetradinggateway.ntgi.v21_2.types.TextView;

/**
 * Represents the OrderCancelRejectMessage message from the NativeTradingGateway protocol.
 *
 * <p>
 * Indicates that an order cancel request or order cancel/replace request has been rejected.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancel Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 59;

    /**
     * Where {@link #appId()} starts, from the message's start.
     */
    public static final int APP_ID_OFFSET = 0;

    /**
     * Where {@link #sequenceNo()} starts, from the message's start.
     */
    public static final int SEQUENCE_NO_OFFSET = 1;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 5;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 25;

    /**
     * Where {@link #cancelRejectReason()} starts, from the message's start.
     */
    public static final int CANCEL_REJECT_REASON_OFFSET = 37;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 41;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 45;

    /**
     * Where {@link #rfqId()} starts, from the message's start.
     */
    public static final int RFQ_ID_OFFSET = 49;

    private final TextView clientOrderIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView orderIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView rfqIdView = new TextView(10, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelRejectMessage() {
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
     * Partition ID
     *
     * @return the value, or null when the protocol declares none for {@link #appIdRaw()}
     */
    public AppId appId() {
        return AppId.get(appIdRaw());
    }

    /**
     * Partition ID
     *
     * @return the value as it was sent
     */
    public short appIdRaw() {
        return (short) (buffer.getByte(offset + APP_ID_OFFSET) & 0xFF);
    }

    /**
     * Sequence number of the message.
     *
     * @return the value
     */
    public int sequenceNo() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NO_OFFSET);
    }

    /**
     * Client specified identifier of the rejected message if it is available.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * Unique identifier of the order assigned by the matching system.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderId() {
        return orderIdView.wrap(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Code specifying the reason for the reject.
     *
     * @return the value
     */
    public int cancelRejectReason() {
        return Codec.getIntLE(buffer, offset + CANCEL_REJECT_REASON_OFFSET);
    }

    /**
     * Seconds elapsed since midnight 1 January 1970 UTC, not counting leap seconds
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntLE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanosecond portion of the Transact Time
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier of the initial RFQ by the Requester.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rfqId() {
        return rfqIdView.wrap(buffer, offset + RFQ_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        AppId appId = appId();
        if (appId == null) {
            builder.append("appId=").append(appIdRaw());
        }
        else {
            builder.append("appId=").append(appId.name());
        }
        builder.append(", sequenceNo=").append(sequenceNo());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", orderId=").append(orderId());
        builder.append(", cancelRejectReason=").append(cancelRejectReason());
        builder.append(", seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", rfqId=").append(rfqId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
