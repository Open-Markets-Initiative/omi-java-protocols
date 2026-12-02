package omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.enums.Side;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.types.Message;

/**
 * Represents the AddPriceLevelMessage message from the Mdf protocol.
 *
 * <p>
 * Upon receipt of this message, client should add/insert a price level at the specified position in the book for the given market, and push down the price levels that were previously at or below that position.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddPriceLevelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Price Level Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 4;

    /**
     * Where {@link #priceLevelPosition()} starts, from the message's start.
     */
    public static final int PRICE_LEVEL_POSITION_OFFSET = 5;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 6;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 14;

    /**
     * Where {@link #orderCount()} starts, from the message's start.
     */
    public static final int ORDER_COUNT_OFFSET = 18;

    /**
     * Where {@link #impliedQuantity()} starts, from the message's start.
     */
    public static final int IMPLIED_QUANTITY_OFFSET = 20;

    /**
     * Where {@link #impliedOrderCount()} starts, from the message's start.
     */
    public static final int IMPLIED_ORDER_COUNT_OFFSET = 24;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 26;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddPriceLevelMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * 1 = Bid, 2 = Offer
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * 1 = Bid, 2 = Offer
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Position of the price level
     *
     * @return the value
     */
    public byte priceLevelPosition() {
        return buffer.getByte(offset + PRICE_LEVEL_POSITION_OFFSET);
    }

    /**
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Quantity
     *
     * @return the value
     */
    public int quantity() {
        return Codec.getIntBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Number of all orders at the price level
     *
     * @return the value
     */
    public short orderCount() {
        return Codec.getShortBE(buffer, offset + ORDER_COUNT_OFFSET);
    }

    /**
     * Quantity that were implied
     *
     * @return the value
     */
    public int impliedQuantity() {
        return Codec.getIntBE(buffer, offset + IMPLIED_QUANTITY_OFFSET);
    }

    /**
     * Number of implied orders at the price level
     *
     * @return the value
     */
    public short impliedOrderCount() {
        return Codec.getShortBE(buffer, offset + IMPLIED_ORDER_COUNT_OFFSET);
    }

    /**
     * Timestamp of last update used to derive the price level message
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", priceLevelPosition=").append(priceLevelPosition());
        builder.append(", price=").append(price());
        builder.append(", quantity=").append(quantity());
        builder.append(", orderCount=").append(orderCount());
        builder.append(", impliedQuantity=").append(impliedQuantity());
        builder.append(", impliedOrderCount=").append(impliedOrderCount());
        builder.append(", timestamp=").append(timestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
