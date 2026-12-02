package omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.messages.application;

import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Codec;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Flyweight;
import omi.flyweights.aquis.aquisstockexchange.realtime.amd.v1_2_3.types.Message;

/**
 * Represents the OrderModifyMessage message from the RealTime protocol.
 *
 * <p>
 * The Order Modify message is published when a visible order is modified by the client (change of price and/or quantity). The order reference number remains the same on order modification. This message is only applicable to continuous trading.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modify Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #remainingQuantity()} starts, from the message's start.
     */
    public static final int REMAINING_QUANTITY_OFFSET = 2;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 6;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #orderRef()} starts, from the message's start.
     */
    public static final int ORDER_REF_OFFSET = 14;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 18;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifyMessage() {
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
     * Numeric identifier of the relevant security
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Number of shares remaining in the book
     *
     * @return the value
     */
    public long remainingQuantity() {
        return Codec.getIntLE(buffer, offset + REMAINING_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Unique order reference number for the day
     *
     * @return the value
     */
    public long orderRef() {
        return Codec.getIntLE(buffer, offset + ORDER_REF_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Timestamp of this market data event
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", remainingQuantity=").append(remainingQuantity());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", orderRef=").append(orderRef());
        builder.append(", timestamp=").append(timestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
