package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application;

import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.enums.Side;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.Codec;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.Message;

/**
 * Represents the AddOrderMessage message from the CombinedRetrans protocol.
 *
 * <p>
 * The Add Order message is generated when a new order is inserted into the order book
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 12;

    /**
     * Where {@link #orderQuantity()} starts, from the message's start.
     */
    public static final int ORDER_QUANTITY_OFFSET = 16;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 20;

    /**
     * Where {@link #lotType()} starts, from the message's start.
     */
    public static final int LOT_TYPE_OFFSET = 21;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 22;

    /**
     * Where {@link #orderBookPosition()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_POSITION_OFFSET = 24;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderMessage() {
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
     * Uniquely identifies a series
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier per series
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Price
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of contracts
     *
     * @return the value
     */
    public long orderQuantity() {
        return Codec.getIntLE(buffer, offset + ORDER_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Lot Type
     *
     * @return the value
     */
    public short lotType() {
        return (short) (buffer.getByte(offset + LOT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Order type bitmap
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short orderType() {
        return Codec.getShortLE(buffer, offset + ORDER_TYPE_OFFSET);
    }

    /**
     * Force
     *
     * @return bit 0 of {@link #orderType()}
     */
    public boolean orderTypeForce() {
        return (orderType() & 1L) != 0L;
    }

    /**
     * Short Sell
     *
     * @return bit 1 of {@link #orderType()}
     */
    public boolean orderTypeShortSell() {
        return ((orderType() >>> 1) & 1L) != 0L;
    }

    /**
     * Market Bid
     *
     * @return bit 2 of {@link #orderType()}
     */
    public boolean orderTypeMarketBid() {
        return ((orderType() >>> 2) & 1L) != 0L;
    }

    /**
     * Price Stabilization
     *
     * @return bit 3 of {@link #orderType()}
     */
    public boolean orderTypePriceStabilization() {
        return ((orderType() >>> 3) & 1L) != 0L;
    }

    /**
     * Override Crossing
     *
     * @return bit 4 of {@link #orderType()}
     */
    public boolean orderTypeOverrideCrossing() {
        return ((orderType() >>> 4) & 1L) != 0L;
    }

    /**
     * Undisclosed
     *
     * @return bit 5 of {@link #orderType()}
     */
    public boolean orderTypeUndisclosed() {
        return ((orderType() >>> 5) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 6 of {@link #orderType()}
     */
    public boolean orderTypeUnusedOrderTypeBit7() {
        return ((orderType() >>> 6) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 7 of {@link #orderType()}
     */
    public boolean orderTypeUnusedOrderTypeBit8() {
        return ((orderType() >>> 7) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 8 of {@link #orderType()}
     */
    public boolean orderTypeUnusedOrderTypeBit9() {
        return ((orderType() >>> 8) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 9 of {@link #orderType()}
     */
    public boolean orderTypeUnusedOrderTypeBit10() {
        return ((orderType() >>> 9) & 1L) != 0L;
    }

    /**
     * Fill-and-kill immediately
     *
     * @return bit 10 of {@link #orderType()}
     */
    public boolean orderTypeFillAndKillImmediately() {
        return ((orderType() >>> 10) & 1L) != 0L;
    }

    /**
     * Firm color disabled
     *
     * @return bit 11 of {@link #orderType()}
     */
    public boolean orderTypeFirmColorDisabled() {
        return ((orderType() >>> 11) & 1L) != 0L;
    }

    /**
     * Convert to aggressive
     *
     * @return bit 12 of {@link #orderType()}
     */
    public boolean orderTypeConvertToAggressive() {
        return ((orderType() >>> 12) & 1L) != 0L;
    }

    /**
     * Bait or implied order
     *
     * @return bit 13 of {@link #orderType()}
     */
    public boolean orderTypeBaitOrImpliedOrder() {
        return ((orderType() >>> 13) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 14 of {@link #orderType()}
     */
    public boolean orderTypeUnusedOrderTypeBit15() {
        return ((orderType() >>> 14) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 15 of {@link #orderType()}
     */
    public boolean orderTypeUnusedOrderTypeBit16() {
        return ((orderType() >>> 15) & 1L) != 0L;
    }

    /**
     * Order rank information for the
     *
     * @return the value
     */
    public long orderBookPosition() {
        return Codec.getIntLE(buffer, offset + ORDER_BOOK_POSITION_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", price=").append(price());
        builder.append(", orderQuantity=").append(orderQuantity());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", lotType=").append(lotType());
        builder.append(", orderType=").append(orderType());
        builder.append(", orderBookPosition=").append(orderBookPosition());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
