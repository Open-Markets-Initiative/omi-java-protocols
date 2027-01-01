package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.messages.application;

import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.groups.AcknowledgementAllocationEntry;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.groups.AcknowledgementAllocationList;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.types.Codec;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.types.Message;
import omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_1_31.types.TextView;

/**
 * Represents the CrossOrderAcknowledgmentMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * OrderAcknowledgementMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CrossOrderAcknowledgmentMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cross Order Acknowledgment Message";

    /**
     * The least length of the message in bytes, with no Acknowledgement Allocation entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 71;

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
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 30;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 38;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 46;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 54;

    /**
     * Where {@link #routingFirmId()} starts, from the message's start.
     */
    public static final int ROUTING_FIRM_ID_OFFSET = 58;

    /**
     * Where {@link #requestReceivedTime()} starts, from the message's start.
     */
    public static final int REQUEST_RECEIVED_TIME_OFFSET = 62;

    /**
     * Where {@link #allocCnt()} starts, from the message's start.
     */
    public static final int ALLOC_CNT_OFFSET = 70;

    /**
     * Where {@link #acknowledgementAllocation()} starts, from the message's start.
     */
    public static final int ACKNOWLEDGEMENT_ALLOCATION_OFFSET = 71;

    private final TextView crossIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView routingFirmIdView = new TextView(4, (byte) '\u0000', false, true);

    private final AcknowledgementAllocationList acknowledgementAllocationList = new AcknowledgementAllocationList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CrossOrderAcknowledgmentMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Acknowledgement Allocation entries as {@link #allocCnt()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = ACKNOWLEDGEMENT_ALLOCATION_OFFSET + (long) allocCnt() * AcknowledgementAllocationEntry.BYTE_LENGTH;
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
     * Auction order identifier supplied by Cboe
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long auctionId() {
        return Codec.getLongLE(buffer, offset + AUCTION_ID_OFFSET);
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Entire Cboe format symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Entire Cboe format symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Order quantity
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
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
     * A hardware timestamp, populated with nanosecond precision, that
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestReceivedTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_RECEIVED_TIME_OFFSET);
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
     * Acknowledgement Allocation
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #allocCnt()} counts
     */
    public AcknowledgementAllocationList acknowledgementAllocation() {
        return acknowledgementAllocationList.wrap(buffer, offset + ACKNOWLEDGEMENT_ALLOCATION_OFFSET, (int) allocCnt());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("inFlight=").append(inFlight());
        builder.append(", transactionTime=").append(transactionTime());
        builder.append(", crossId=").append(crossId());
        builder.append(", auctionId=").append(Long.toUnsignedString(auctionId()));
        builder.append(", price=").append(price());
        builder.append(", symbol=").append(symbol());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", routingFirmId=").append(routingFirmId());
        builder.append(", requestReceivedTime=").append(requestReceivedTime());
        builder.append(", allocCnt=").append(allocCnt());
        builder.append(", acknowledgementAllocation=[");
        AcknowledgementAllocationList entries = acknowledgementAllocation();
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
