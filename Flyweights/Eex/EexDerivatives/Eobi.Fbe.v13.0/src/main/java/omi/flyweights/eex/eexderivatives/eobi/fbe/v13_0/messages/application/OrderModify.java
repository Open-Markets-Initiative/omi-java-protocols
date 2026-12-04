package omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.messages.application;

import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.HhiIndicator;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.OrdType;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.PrevPriceHhiIndicator;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums.Side;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Codec;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Flyweight;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.types.Message;

/**
 * Represents the OrderModify message from the Eobi protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModify extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modify";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 80;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 0;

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
    public static final int PREV_PRICE_DECIMALS = 8;

    /**
     * Where {@link #prevDisplayQty()} starts, from the message's start.
     */
    public static final int PREV_DISPLAY_QTY_OFFSET = 24;

    /**
     * The decimal places of {@link #prevDisplayQty()}: its raw integer is the value times ten to this power.
     */
    public static final int PREV_DISPLAY_QTY_DECIMALS = 4;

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
     * The decimal places of {@link #displayQty()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_QTY_DECIMALS = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 56;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 57;

    /**
     * Where {@link #hhiIndicator()} starts, from the message's start.
     */
    public static final int HHI_INDICATOR_OFFSET = 58;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 64;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #prevPriceHhiIndicator()} starts, from the message's start.
     */
    public static final int PREV_PRICE_HHI_INDICATOR_OFFSET = 72;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModify() {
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
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * Trd Reg Ts Prev Time Priority
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsPrevTimePriority() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_PREV_TIME_PRIORITY_OFFSET);
    }

    /**
     * Prev Price
     *
     * @return the raw integer, the value times ten to the power of PREV_PRICE_DECIMALS
     */
    public long prevPrice() {
        return Codec.getLongLE(buffer, offset + PREV_PRICE_OFFSET);
    }

    /**
     * Prev Display Qty
     *
     * @return the raw integer, the value times ten to the power of PREV_DISPLAY_QTY_DECIMALS
     */
    public long prevDisplayQty() {
        return Codec.getLongLE(buffer, offset + PREV_DISPLAY_QTY_OFFSET);
    }

    /**
     * Unique instrument identifier
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Trd Reg Ts Time Priority
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimePriority() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_PRIORITY_OFFSET);
    }

    /**
     * Display Qty
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_QTY_DECIMALS
     */
    public long displayQty() {
        return Codec.getLongLE(buffer, offset + DISPLAY_QTY_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Ord Type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Ord Type
     *
     * @return the value as it was sent
     */
    public short ordTypeRaw() {
        return (short) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Hhi Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #hhiIndicatorRaw()}
     */
    public HhiIndicator hhiIndicator() {
        return HhiIndicator.get(hhiIndicatorRaw());
    }

    /**
     * Hhi Indicator
     *
     * @return the value as it was sent
     */
    public byte hhiIndicatorRaw() {
        return buffer.getByte(offset + HHI_INDICATOR_OFFSET);
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Prev Price Hhi Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #prevPriceHhiIndicatorRaw()}
     */
    public PrevPriceHhiIndicator prevPriceHhiIndicator() {
        return PrevPriceHhiIndicator.get(prevPriceHhiIndicatorRaw());
    }

    /**
     * Prev Price Hhi Indicator
     *
     * @return the value as it was sent
     */
    public byte prevPriceHhiIndicatorRaw() {
        return buffer.getByte(offset + PREV_PRICE_HHI_INDICATOR_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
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
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        HhiIndicator hhiIndicator = hhiIndicator();
        if (hhiIndicator == null) {
            builder.append(", hhiIndicator=").append(hhiIndicatorRaw());
        }
        else {
            builder.append(", hhiIndicator=").append(hhiIndicator.name());
        }
        builder.append(", price=").append(price());
        PrevPriceHhiIndicator prevPriceHhiIndicator = prevPriceHhiIndicator();
        if (prevPriceHhiIndicator == null) {
            builder.append(", prevPriceHhiIndicator=").append(prevPriceHhiIndicatorRaw());
        }
        else {
            builder.append(", prevPriceHhiIndicator=").append(prevPriceHhiIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
