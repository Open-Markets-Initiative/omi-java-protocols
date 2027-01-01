package omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.messages.application;

import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.types.Codec;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.types.Message;
import omi.flyweights.nasdaq.nordicequities.totalview.itch.v3_04_6.types.TextView;

/**
 * Represents the OrderExecutedMessage message from the TotalView protocol.
 *
 * <p>
 * Sent whenever an order on the book is executed in whole or in part
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 8;

    /**
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 10;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 18;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 22;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 26;

    /**
     * Where {@link #mpidCounterparty()} starts, from the message's start.
     */
    public static final int MPID_COUNTERPARTY_OFFSET = 30;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView mpidCounterpartyView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedMessage() {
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
     * Nanoseconds since midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Nasdaq Nordic internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Unique reference number assigned to the new order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * The number of shares executed
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntBE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day unique match number of this execution
     *
     * @return the value
     */
    public long matchNumber() {
        return Codec.getIntBE(buffer, offset + MATCH_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Mpid of the order, if public
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * The Mpid of the order, if public
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * The Mpid of the counterparty, if public
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpidCounterparty() {
        return mpidCounterpartyView.wrap(buffer, offset + MPID_COUNTERPARTY_OFFSET);
    }

    /**
     * The Mpid of the counterparty, if public
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidCounterpartyRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_COUNTERPARTY_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", orderReferenceNumber=").append(Long.toUnsignedString(orderReferenceNumber()));
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", matchNumber=").append(matchNumber());
        builder.append(", mpid=").append(mpid());
        builder.append(", mpidCounterparty=").append(mpidCounterparty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
