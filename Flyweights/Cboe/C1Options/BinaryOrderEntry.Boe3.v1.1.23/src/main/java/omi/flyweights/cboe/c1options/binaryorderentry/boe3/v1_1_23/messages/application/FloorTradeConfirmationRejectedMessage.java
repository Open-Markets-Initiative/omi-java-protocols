package omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.messages.application;

import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.types.Codec;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.types.Flyweight;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.types.Message;
import omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.types.TextView;

/**
 * Represents the FloorTradeConfirmationRejectedMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * The Add Floor Trade Rejected message is used to indicate that a requested Add Floor Trade message has been rejected
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FloorTradeConfirmationRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Floor Trade Confirmation Rejected Message";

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
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 30;

    /**
     * Where {@link #orderRejectReason()} starts, from the message's start.
     */
    public static final int ORDER_REJECT_REASON_OFFSET = 38;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 39;

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(60, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FloorTradeConfirmationRejectedMessage() {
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
     * Execution ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Single character code for the rejection of an order
     *
     * @return the character
     */
    public char orderRejectReason() {
        return (char) (buffer.getByte(offset + ORDER_REJECT_REASON_OFFSET) & 0xFF);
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
        builder.append(", execId=").append(Long.toUnsignedString(execId()));
        builder.append(", orderRejectReason=").append(orderRejectReason());
        builder.append(", text=").append(text());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
