package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_6.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_6.enums.ResendRejectReason;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_6.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_6.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_6.types.Message;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_6.types.TextView;

/**
 * Represents the EventResendRejectMessage message from the OrdersApi protocol.
 *
 * <p>
 * EventResendRejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EventResendRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Event Resend Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 0;

    /**
     * Where {@link #resendRejectReason()} starts, from the message's start.
     */
    public static final int RESEND_REJECT_REASON_OFFSET = 8;

    /**
     * Where {@link #eventResendRejectDetails()} starts, from the message's start.
     */
    public static final int EVENT_RESEND_REJECT_DETAILS_OFFSET = 9;

    private final TextView eventResendRejectDetailsView = new TextView(55, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EventResendRejectMessage() {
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
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * rejectReason
     *
     * @return the value, or null when the protocol declares none for {@link #resendRejectReasonRaw()}
     */
    public ResendRejectReason resendRejectReason() {
        return ResendRejectReason.get(resendRejectReasonRaw());
    }

    /**
     * rejectReason
     *
     * @return the value as it was sent
     */
    public byte resendRejectReasonRaw() {
        return buffer.getByte(offset + RESEND_REJECT_REASON_OFFSET);
    }

    /**
     * details
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView eventResendRejectDetails() {
        return eventResendRejectDetailsView.wrap(buffer, offset + EVENT_RESEND_REJECT_DETAILS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("correlationId=").append(correlationId());
        ResendRejectReason resendRejectReason = resendRejectReason();
        if (resendRejectReason == null) {
            builder.append(", resendRejectReason=").append(resendRejectReasonRaw());
        }
        else {
            builder.append(", resendRejectReason=").append(resendRejectReason.name());
        }
        builder.append(", eventResendRejectDetails=").append(eventResendRejectDetails());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
