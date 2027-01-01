package omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.messages.application;

import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.enums.CancelReason;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.types.Codec;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.types.Flyweight;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.types.Message;
import omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_4.types.TextView;

/**
 * Represents the OrderCancelledEuEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Confirms that an order has been cancelled, solicited or unsolicited
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancelledEuEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancelled Eu Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 2;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 10;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 14;

    /**
     * Where {@link #cancelReason()} starts, from the message's start.
     */
    public static final int CANCEL_REASON_OFFSET = 34;

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancelledEuEquitiesV() {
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
     * Total number of messages received by the order handler which have not yet been acknowledged by the matching engine
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * The time the event occurred in the Cboe matching engine
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Firm that will clear the trade; if empty (all binary zero), a default is used
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * Firm that will clear the trade; if empty (all binary zero), a default is used
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_FIRM_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Day-unique ID chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Reason for the order cancellation
     *
     * @return the value, or null when the protocol declares none for {@link #cancelReasonRaw()}
     */
    public CancelReason cancelReason() {
        return CancelReason.get(cancelReasonRaw());
    }

    /**
     * Reason for the order cancellation
     *
     * @return the value as it was sent
     */
    public char cancelReasonRaw() {
        return (char) (buffer.getByte(offset + CANCEL_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", clearingFirm=").append(clearingFirm());
        builder.append(", clOrdId=").append(clOrdId());
        CancelReason cancelReason = cancelReason();
        if (cancelReason == null) {
            builder.append(", cancelReason=").append(cancelReasonRaw());
        }
        else {
            builder.append(", cancelReason=").append(cancelReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
