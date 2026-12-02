package omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.messages.application;

import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.enums.Side;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.Codec;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.realtime.amd.v1_3.types.Message;

/**
 * Represents the OrderAddMessage message from the RealTime protocol.
 *
 * <p>
 * The Order Add message is published when order quantity is posted to the order book for a particular security.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAddMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Add Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 4;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 5;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 5;

    /**
     * Where {@link #orderRef()} starts, from the message's start.
     */
    public static final int ORDER_REF_OFFSET = 21;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 29;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAddMessage() {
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
    public long securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * 1 = Buy Order, 2 = Sell Order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * 1 = Buy Order, 2 = Sell Order
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Number of contracts being added to the book
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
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
     * Unique order reference number for the session
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderRef() {
        return Codec.getLongLE(buffer, offset + ORDER_REF_OFFSET);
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
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", orderRef=").append(Long.toUnsignedString(orderRef()));
        builder.append(", timestamp=").append(timestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
