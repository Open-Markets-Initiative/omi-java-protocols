package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.groups.AllocationCancelledEntry;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.groups.AllocationCancelledList;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_23.types.TextView;

/**
 * Represents the CrossOrderCancelledMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * A New Order Cross message has been cancelled
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CrossOrderCancelledMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cross Order Cancelled Message";

    /**
     * The least length of the message in bytes, with no Allocation Cancelled entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 36;

    /**
     * Where {@link #inFlight()} starts, from the message's start.
     */
    public static final int IN_FLIGHT_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 2;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 10;

    /**
     * Where {@link #routingFirmId()} starts, from the message's start.
     */
    public static final int ROUTING_FIRM_ID_OFFSET = 30;

    /**
     * Where {@link #cancelReason()} starts, from the message's start.
     */
    public static final int CANCEL_REASON_OFFSET = 34;

    /**
     * Where {@link #allocCnt()} starts, from the message's start.
     */
    public static final int ALLOC_CNT_OFFSET = 35;

    /**
     * Where {@link #allocationCancelled()} starts, from the message's start.
     */
    public static final int ALLOCATION_CANCELLED_OFFSET = 36;

    private final TextView crossIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final AllocationCancelledList allocationCancelledList = new AllocationCancelledList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CrossOrderCancelledMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Allocation Cancelled entries as {@link #allocCnt()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = ALLOCATION_CANCELLED_OFFSET + (long) allocCnt() * AllocationCancelledEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Day-unique identifier for the cross order chosen by the member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView crossId() {
        return crossIdView.wrap(buffer, offset + CROSS_ID_OFFSET);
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
     * Single character code for the cancellation reason
     *
     * @return the character
     */
    public char cancelReason() {
        return (char) (buffer.getByte(offset + CANCEL_REASON_OFFSET) & 0xFF);
    }

    /**
     * Number of allocation party repeating groups in the message
     *
     * @return the value
     */
    public short allocCnt() {
        return (short) (buffer.getByte(offset + ALLOC_CNT_OFFSET) & 0xFF);
    }

    /**
     * Allocation Cancelled
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #allocCnt()} counts
     */
    public AllocationCancelledList allocationCancelled() {
        return allocationCancelledList.wrap(buffer, offset + ALLOCATION_CANCELLED_OFFSET, (int) allocCnt());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", crossId=").append(crossId());
        builder.append(", routingFirmId=").append(routingFirmId());
        builder.append(", cancelReason=").append(cancelReason());
        builder.append(", allocCnt=").append(allocCnt());
        builder.append(", allocationCancelled=[");
        AllocationCancelledList entries = allocationCancelled();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
