package omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.messages.application;

import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Codec;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Flyweight;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.Message;
import omi.flyweights.cnsx.cse2.retransmission.mmd.v1_6.types.TextView;

/**
 * Represents the OrderReplaceMessage message from the Retransmission protocol.
 *
 * <p>
 * An order on the book replaced with a new quantity and price, keeping its order number.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderReplaceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Replace Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 4;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 22;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #exchangeTimestamp()} starts, from the message's start.
     */
    public static final int EXCHANGE_TIMESTAMP_OFFSET = 30;

    private final TextView orderNumberView = new TextView(18, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderReplaceMessage() {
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
     * Nanoseconds since last Timestamp-Seconds message.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique reference number assigned to the new order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderNumber() {
        return orderNumberView.wrap(buffer, offset + ORDER_NUMBER_OFFSET);
    }

    /**
     * Total quantity of the order being added to the book.
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of the new order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Official exchange time. Milliseconds since EPOCH (Jan 1, 0:0:0, 1970).
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long exchangeTimestamp() {
        return Codec.getLongBE(buffer, offset + EXCHANGE_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", orderNumber=").append(orderNumber());
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(price());
        builder.append(", exchangeTimestamp=").append(Long.toUnsignedString(exchangeTimestamp()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
