package omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.messages.application;

import omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.enums.Side;
import omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.types.Codec;
import omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.types.Flyweight;
import omi.flyweights.blueoceanats.blueequities.memoirdepthsequenced.sbe.v1_3.types.Message;

/**
 * Represents the OrderAddedMessage message from the MemoirDepthSequenced protocol.
 *
 * <p>
 * A visible order has been added to the book; its Order Id is the key tracking the order through the rest of its lifecycle
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAddedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Added Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 10;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 18;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 19;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 23;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAddedMessage() {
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
     * The timestamp when the event occurred, nanoseconds since the unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * An instrument code uniquely identifying the security from the Instrument Directory
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * The trading session unique reference number assigned to the order by the Order Added message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * The side of the order being added
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The side of the order being added
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * The total quantity of the event, added, reduced, executed or traded; a reduction is always greater than zero
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price of the event, a signed mantissa scaled by a constant exponent of -6; an execution price may differ from the displayed order price through price improvement or price sliding
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", securityId=").append(securityId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", quantity=").append(quantity());
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
