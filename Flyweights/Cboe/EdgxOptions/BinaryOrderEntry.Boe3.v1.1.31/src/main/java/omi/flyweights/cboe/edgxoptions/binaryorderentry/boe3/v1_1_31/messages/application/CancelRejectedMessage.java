package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.types.TextView;

/**
 * Represents the CancelRejectedMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Cancel Rejected message is sent in response to a Cancel Order message to indicate that the cancellation cannot occur
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel Rejected Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 99;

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
     * Where {@link #routingFirmId()} starts, from the message's start.
     */
    public static final int ROUTING_FIRM_ID_OFFSET = 34;

    /**
     * Where {@link #cancelRejectReason()} starts, from the message's start.
     */
    public static final int CANCEL_REJECT_REASON_OFFSET = 38;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 39;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingFirmView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelRejectedMessage() {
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
     * Total number of messages "in-flight" from the port
     *
     * @return the value
     */
    public int inFlight() {
        return Codec.getShortLE(buffer, offset + IN_FLIGHT_OFFSET) & 0xFFFF;
    }

    /**
     * The exchange timestamp of the transaction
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
     * EFID that will clear the trade
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirm() {
        return clearingFirmView.wrap(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * EFID that will clear the trade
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
     * Used to optionally convey the routing firm of the order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView routingFirmId() {
        return routingFirmIdView.wrap(buffer, offset + ROUTING_FIRM_ID_OFFSET);
    }

    /**
     * Used to optionally convey the routing firm of the order
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long routingFirmIdRaw() {
        return (Codec.getIntBE(buffer, offset + ROUTING_FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Single character code for the cancel rejection reason
     *
     * @return the character
     */
    public char cancelRejectReason() {
        return (char) (buffer.getByte(offset + CANCEL_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Printable ASCII text, null (0x00) terminated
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
        builder.append(", routingFirmId=").append(routingFirmId());
        builder.append(", cancelRejectReason=").append(cancelRejectReason());
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
