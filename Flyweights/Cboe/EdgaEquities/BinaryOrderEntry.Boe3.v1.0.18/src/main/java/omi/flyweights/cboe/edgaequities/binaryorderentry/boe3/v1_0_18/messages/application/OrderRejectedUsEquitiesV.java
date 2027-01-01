package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.application;

import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.enums.OrderRejectReason;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.Codec;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.Flyweight;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.Message;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.TextView;

/**
 * Represents the OrderRejectedUsEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * Order Rejected messages are sent in response to a New Order message which must be rejected
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderRejectedUsEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Rejected Us Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 95;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 2;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 10;

    /**
     * Where {@link #clearingFirm()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 30;

    /**
     * Where {@link #orderRejectReason()} starts, from the message's start.
     */
    public static final int ORDER_REJECT_REASON_OFFSET = 34;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 35;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderRejectedUsEquitiesV() {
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
     * Transaction Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * ID chosen by the client
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * MPID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * MPID that will clear the trade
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
     * Single character code for an order rejection reason
     *
     * @return the value, or null when the protocol declares none for {@link #orderRejectReasonRaw()}
     */
    public OrderRejectReason orderRejectReason() {
        return OrderRejectReason.get(orderRejectReasonRaw());
    }

    /**
     * Single character code for an order rejection reason
     *
     * @return the value as it was sent
     */
    public char orderRejectReasonRaw() {
        return (char) (buffer.getByte(offset + ORDER_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Human readable text with more information about the reject reason
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", clearingFirm=").append(clearingFirm());
        OrderRejectReason orderRejectReason = orderRejectReason();
        if (orderRejectReason == null) {
            builder.append(", orderRejectReason=").append(orderRejectReasonRaw());
        }
        else {
            builder.append(", orderRejectReason=").append(orderRejectReason.name());
        }
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
