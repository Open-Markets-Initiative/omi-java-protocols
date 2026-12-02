package omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.messages.application;

import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.enums.AdoptedPricingMethod;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.enums.Side;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.types.Codec;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.types.Flyweight;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.types.Message;

/**
 * Represents the OrderExecutedWithPriceMessage message from the MarketByOrder protocol.
 *
 * <p>
 * Provides information about registered orders in case of Itayose execution. Delivered when an execution occurs by the Itayose method or while an SQ or STQ is displayed.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedWithPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed With Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #timeMicroseconds()} starts, from the message's start.
     */
    public static final int TIME_MICROSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 8;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 9;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 15;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 19;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 4;

    /**
     * Where {@link #adoptedPricingMethod()} starts, from the message's start.
     */
    public static final int ADOPTED_PRICING_METHOD_OFFSET = 27;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedWithPriceMessage() {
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
     * Time to the nearest microsecond
     *
     * @return the value
     */
    public long timeMicroseconds() {
        return Codec.getIntBE(buffer, offset + TIME_MICROSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifier assigned per issue on an order basis, unique and sequential each business day
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntBE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates buy or sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Indicates buy or sell
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Executed volume in number of shares
     *
     * @return the value
     */
    public long volume() {
        return Codec.getUnsignedBE(buffer, offset + VOLUME_OFFSET, 6);
    }

    /**
     * Identifier assigned per issue on an execution basis, unique and sequential each business day
     *
     * @return the value
     */
    public long matchId() {
        return Codec.getIntBE(buffer, offset + MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Execution price
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_PRICE_DECIMALS
     */
    public long executionPrice() {
        return Codec.getLongBE(buffer, offset + EXECUTION_PRICE_OFFSET);
    }

    /**
     * Indicates the pricing method in place when the execution occurred
     *
     * @return the value, or null when the protocol declares none for {@link #adoptedPricingMethodRaw()}
     */
    public AdoptedPricingMethod adoptedPricingMethod() {
        return AdoptedPricingMethod.get(adoptedPricingMethodRaw());
    }

    /**
     * Indicates the pricing method in place when the execution occurred
     *
     * @return the value as it was sent
     */
    public short adoptedPricingMethodRaw() {
        return (short) (buffer.getByte(offset + ADOPTED_PRICING_METHOD_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeMicroseconds=").append(timeMicroseconds());
        builder.append(", orderId=").append(orderId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", volume=").append(volume());
        builder.append(", matchId=").append(matchId());
        builder.append(", executionPrice=").append(Long.toUnsignedString(executionPrice()));
        AdoptedPricingMethod adoptedPricingMethod = adoptedPricingMethod();
        if (adoptedPricingMethod == null) {
            builder.append(", adoptedPricingMethod=").append(adoptedPricingMethodRaw());
        }
        else {
            builder.append(", adoptedPricingMethod=").append(adoptedPricingMethod.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
