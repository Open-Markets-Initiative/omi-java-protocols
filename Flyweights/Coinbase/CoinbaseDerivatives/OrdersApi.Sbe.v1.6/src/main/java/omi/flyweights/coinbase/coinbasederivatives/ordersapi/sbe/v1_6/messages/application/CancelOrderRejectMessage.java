package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_6.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_6.enums.CancelOrderRejectReason;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_6.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_6.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_6.types.Message;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_6.types.TextView;

/**
 * Represents the CancelOrderRejectMessage message from the OrdersApi protocol.
 *
 * <p>
 * CancelOrderRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelOrderRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Order Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 16;

    /**
     * Where {@link #orderIdOptional()} starts, from the message's start.
     */
    public static final int ORDER_ID_OPTIONAL_OFFSET = 24;

    /**
     * Where {@link #cancelOrderRejectReason()} starts, from the message's start.
     */
    public static final int CANCEL_ORDER_REJECT_REASON_OFFSET = 32;

    /**
     * Where {@link #cancelOrderRejectDetails()} starts, from the message's start.
     */
    public static final int CANCEL_ORDER_REJECT_DETAILS_OFFSET = 33;

    private final TextView cancelOrderRejectDetailsView = new TextView(31, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelOrderRejectMessage() {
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
     * Nanoseconds since epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * clientOrderId
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * orderId
     *
     * @return the value
     */
    public long orderIdOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OPTIONAL_OFFSET);
    }

    /**
     * rejectReason
     *
     * @return the value, or null when the protocol declares none for {@link #cancelOrderRejectReasonRaw()}
     */
    public CancelOrderRejectReason cancelOrderRejectReason() {
        return CancelOrderRejectReason.get(cancelOrderRejectReasonRaw());
    }

    /**
     * rejectReason
     *
     * @return the value as it was sent
     */
    public short cancelOrderRejectReasonRaw() {
        return (short) (buffer.getByte(offset + CANCEL_ORDER_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * details
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cancelOrderRejectDetails() {
        return cancelOrderRejectDetailsView.wrap(buffer, offset + CANCEL_ORDER_REJECT_DETAILS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", correlationId=").append(correlationId());
        builder.append(", orderIdOptional=").append(orderIdOptional());
        CancelOrderRejectReason cancelOrderRejectReason = cancelOrderRejectReason();
        if (cancelOrderRejectReason == null) {
            builder.append(", cancelOrderRejectReason=").append(cancelOrderRejectReasonRaw());
        }
        else {
            builder.append(", cancelOrderRejectReason=").append(cancelOrderRejectReason.name());
        }
        builder.append(", cancelOrderRejectDetails=").append(cancelOrderRejectDetails());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
