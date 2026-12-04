package omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application;

import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.enums.Side;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Codec;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Flyweight;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Message;

/**
 * Represents the OrderModifyMessage message from the Eobi protocol.
 *
 * <p>
 * Published if an existing order in the book is modified, whereby the new parameters might cause a change in time priority.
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
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #trdRegTsTimeIn()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_IN_OFFSET = 0;

    /**
     * Where {@link #trdRegTsPrevTimePriority()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_PREV_TIME_PRIORITY_OFFSET = 8;

    /**
     * Where {@link #prevPrice()} starts, from the message's start.
     */
    public static final int PREV_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #prevPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PREV_PRICE_DECIMALS = 6;

    /**
     * Where {@link #prevDisplayQty()} starts, from the message's start.
     */
    public static final int PREV_DISPLAY_QTY_OFFSET = 24;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 32;

    /**
     * Where {@link #trdRegTsTimePriority()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_PRIORITY_OFFSET = 40;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 48;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 56;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 64;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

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
     * Matching engine In timestamp.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeIn() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_IN_OFFSET);
    }

    /**
     * Previous order priority timestamp.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsPrevTimePriority() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_PREV_TIME_PRIORITY_OFFSET);
    }

    /**
     * Previous order price.
     *
     * @return the raw integer, the value times ten to the power of PREV_PRICE_DECIMALS
     */
    public long prevPrice() {
        return Codec.getLongLE(buffer, offset + PREV_PRICE_OFFSET);
    }

    /**
     * Previous display quantity
     *
     * @return the value
     */
    public long prevDisplayQty() {
        return Codec.getLongLE(buffer, offset + PREV_DISPLAY_QTY_OFFSET);
    }

    /**
     * Unique instrument identifier.
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Priority timestamp.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimePriority() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_PRIORITY_OFFSET);
    }

    /**
     * Quantity.
     *
     * @return the value
     */
    public long displayQty() {
        return Codec.getLongLE(buffer, offset + DISPLAY_QTY_OFFSET);
    }

    /**
     * Side of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order.
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Reserved for future use.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trdRegTsTimeIn=").append(trdRegTsTimeIn());
        builder.append(", trdRegTsPrevTimePriority=").append(trdRegTsPrevTimePriority());
        builder.append(", prevPrice=").append(prevPrice());
        builder.append(", prevDisplayQty=").append(prevDisplayQty());
        builder.append(", securityId=").append(securityId());
        builder.append(", trdRegTsTimePriority=").append(trdRegTsTimePriority());
        builder.append(", displayQty=").append(displayQty());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
