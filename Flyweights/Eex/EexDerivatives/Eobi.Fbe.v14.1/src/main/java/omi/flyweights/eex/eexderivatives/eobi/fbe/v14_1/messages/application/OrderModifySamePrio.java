package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.messages.application;

import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.HhiIndicator;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.OrdType;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.Side;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Codec;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Flyweight;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Message;

/**
 * Represents the OrderModifySamePrio message from the Eobi protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderModifySamePrio extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Modify Same Prio";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 8;

    /**
     * Where {@link #prevDisplayQty()} starts, from the message's start.
     */
    public static final int PREV_DISPLAY_QTY_OFFSET = 16;

    /**
     * The decimal places of {@link #prevDisplayQty()}: its raw integer is the value times ten to this power.
     */
    public static final int PREV_DISPLAY_QTY_DECIMALS = 4;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 24;

    /**
     * Where {@link #trdRegTsTimePriority()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_PRIORITY_OFFSET = 32;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 40;

    /**
     * The decimal places of {@link #displayQty()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_QTY_DECIMALS = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 48;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 49;

    /**
     * Where {@link #hhiIndicator()} starts, from the message's start.
     */
    public static final int HHI_INDICATOR_OFFSET = 50;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 56;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderModifySamePrio() {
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
     * Matching-engine transaction time in nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", transactTime=").append(transactTime());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
