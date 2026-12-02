package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application;

import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.CancelRejectReason;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Codec;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Flyweight;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Message;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.TextView;

/**
 * Represents the CancelRejectedCaEquitiesV message from the OrderEntry protocol.
 *
 * <p>
 * Cancel Rejected message sent when a Cancel Order cancellation cannot occur
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelRejectedCaEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Rejected Ca Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 91;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 8;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 28;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 30;

    /**
     * Where {@link #cancelRejectReason()} starts, from the message's start.
     */
    public static final int CANCEL_REJECT_REASON_OFFSET = 90;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelRejectedCaEquitiesV() {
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
     * Time of the transaction
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Client order identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Identifies the broker
     *
     * @return the value
     */
    public int brokerId() {
        return Codec.getShortLE(buffer, offset + BROKER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Free format text string
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    /**
     * Reason for the cancel rejection
     *
     * @return the value, or null when the protocol declares none for {@link #cancelRejectReasonRaw()}
     */
    public CancelRejectReason cancelRejectReason() {
        return CancelRejectReason.get(cancelRejectReasonRaw());
    }

    /**
     * Reason for the cancel rejection
     *
     * @return the value as it was sent
     */
    public char cancelRejectReasonRaw() {
        return (char) (buffer.getByte(offset + CANCEL_REJECT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", brokerId=").append(brokerId());
        builder.append(", text=").append(text());
        CancelRejectReason cancelRejectReason = cancelRejectReason();
        if (cancelRejectReason == null) {
            builder.append(", cancelRejectReason=").append(cancelRejectReasonRaw());
        }
        else {
            builder.append(", cancelRejectReason=").append(cancelRejectReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
