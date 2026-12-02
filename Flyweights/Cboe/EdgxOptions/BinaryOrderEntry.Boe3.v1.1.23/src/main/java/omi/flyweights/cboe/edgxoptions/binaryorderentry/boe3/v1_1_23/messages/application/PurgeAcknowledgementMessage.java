package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.TextView;

/**
 * Represents the PurgeAcknowledgementMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Purge Acknowledgment message is an unsequenced message sent when a Purge Orders message requesting an order purge has completed canceling all individual orders
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PurgeAcknowledgementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Purge Acknowledgement Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 2;

    /**
     * Where {@link #massCancelId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ID_OFFSET = 10;

    /**
     * Where {@link #cancelledOrderCount()} starts, from the message's start.
     */
    public static final int CANCELLED_ORDER_COUNT_OFFSET = 30;

    /**
     * Where {@link #sourceMatchingUnit()} starts, from the message's start.
     */
    public static final int SOURCE_MATCHING_UNIT_OFFSET = 34;

    /**
     * Where {@link #requestReceivedTime()} starts, from the message's start.
     */
    public static final int REQUEST_RECEIVED_TIME_OFFSET = 35;

    private final TextView massCancelIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PurgeAcknowledgementMessage() {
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
     * If the populated value ends in a space the message will be rejected
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView massCancelId() {
        return massCancelIdView.wrap(buffer, offset + MASS_CANCEL_ID_OFFSET);
    }

    /**
     * Number of orders cancelled by the mass cancel or purge operation
     *
     * @return the value
     */
    public long cancelledOrderCount() {
        return Codec.getIntLE(buffer, offset + CANCELLED_ORDER_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Matching unit originating the message
     *
     * @return the value
     */
    public short sourceMatchingUnit() {
        return (short) (buffer.getByte(offset + SOURCE_MATCHING_UNIT_OFFSET) & 0xFF);
    }

    /**
     * A hardware timestamp, populated with nanosecond precision, that
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestReceivedTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_RECEIVED_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", massCancelId=").append(massCancelId());
        builder.append(", cancelledOrderCount=").append(cancelledOrderCount());
        builder.append(", sourceMatchingUnit=").append(sourceMatchingUnit());
        builder.append(", requestReceivedTime=").append(requestReceivedTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
