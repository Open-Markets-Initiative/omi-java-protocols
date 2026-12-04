package omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.messages.application;

import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.Codec;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.Flyweight;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.Message;
import omi.flyweights.cboe.edgaequities.binaryorderentry.boe3.v1_0_18.types.TextView;

/**
 * Represents the PurgeAcknowledgementUsEquitiesV message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A Purge Acknowledgment message is an unsequenced message sent when a Purge Orders message requesting an order purge has completed canceling all individual orders
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PurgeAcknowledgementUsEquitiesV extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Purge Acknowledgement Us Equities V";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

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

    private final TextView massCancelIdView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PurgeAcknowledgementUsEquitiesV() {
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
     * Copied from the MassCancelID passed on the original Purge Orders message
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView massCancelId() {
        return massCancelIdView.wrap(buffer, offset + MASS_CANCEL_ID_OFFSET);
    }

    /**
     * Number of orders cancelled
     *
     * @return the value
     */
    public long cancelledOrderCount() {
        return Codec.getIntLE(buffer, offset + CANCELLED_ORDER_COUNT_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", massCancelId=").append(massCancelId());
        builder.append(", cancelledOrderCount=").append(cancelledOrderCount());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
