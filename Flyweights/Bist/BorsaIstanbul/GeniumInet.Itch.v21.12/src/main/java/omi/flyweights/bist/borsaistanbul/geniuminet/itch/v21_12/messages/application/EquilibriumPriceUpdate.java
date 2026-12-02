package omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.messages.application;

import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Codec;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Flyweight;
import omi.flyweights.bist.borsaistanbul.geniuminet.itch.v21_12.types.Message;

/**
 * Represents the EquilibriumPriceUpdate message from the GeniumInet protocol.
 *
 * <p>
 * Used when auctions occur. Provides the changes in equilibrium price. Markets by order dissemination may be disabled during auctions by configuration.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquilibriumPriceUpdate extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equilibrium Price Update";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderBookId()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_ID_OFFSET = 4;

    /**
     * Where {@link #availableBidQuantityAtEquilibriumPrice()} starts, from the message's start.
     */
    public static final int AVAILABLE_BID_QUANTITY_AT_EQUILIBRIUM_PRICE_OFFSET = 8;

    /**
     * Where {@link #availableAskQuantityAtEquilibriumPrice()} starts, from the message's start.
     */
    public static final int AVAILABLE_ASK_QUANTITY_AT_EQUILIBRIUM_PRICE_OFFSET = 16;

    /**
     * Where {@link #equilibriumPrice()} starts, from the message's start.
     */
    public static final int EQUILIBRIUM_PRICE_OFFSET = 24;

    /**
     * Where {@link #bestBidPrice()} starts, from the message's start.
     */
    public static final int BEST_BID_PRICE_OFFSET = 28;

    /**
     * Where {@link #bestAskPrice()} starts, from the message's start.
     */
    public static final int BEST_ASK_PRICE_OFFSET = 32;

    /**
     * Where {@link #bestBidQuantity()} starts, from the message's start.
     */
    public static final int BEST_BID_QUANTITY_OFFSET = 36;

    /**
     * Where {@link #bestAskQuantity()} starts, from the message's start.
     */
    public static final int BEST_ASK_QUANTITY_OFFSET = 44;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EquilibriumPriceUpdate() {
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
     * Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book. Expired Order book IDs may be reused for new instruments.
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity at equilibrium price on the bid side
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long availableBidQuantityAtEquilibriumPrice() {
        return Codec.getLongBE(buffer, offset + AVAILABLE_BID_QUANTITY_AT_EQUILIBRIUM_PRICE_OFFSET);
    }

    /**
     * Quantity at equilibrium price on the ask side
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long availableAskQuantityAtEquilibriumPrice() {
        return Codec.getLongBE(buffer, offset + AVAILABLE_ASK_QUANTITY_AT_EQUILIBRIUM_PRICE_OFFSET);
    }

    /**
     * Equilibrium Price. If bit 31 is set (MIN_INT) it means that no price is available
     *
     * @return the value
     */
    public int equilibriumPrice() {
        return Codec.getIntBE(buffer, offset + EQUILIBRIUM_PRICE_OFFSET);
    }

    /**
     * Best Bid Price
     *
     * @return the value
     */
    public int bestBidPrice() {
        return Codec.getIntBE(buffer, offset + BEST_BID_PRICE_OFFSET);
    }

    /**
     * Best Ask Price
     *
     * @return the value
     */
    public int bestAskPrice() {
        return Codec.getIntBE(buffer, offset + BEST_ASK_PRICE_OFFSET);
    }

    /**
     * Best Bid Quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bestBidQuantity() {
        return Codec.getLongBE(buffer, offset + BEST_BID_QUANTITY_OFFSET);
    }

    /**
     * Best Ask Quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bestAskQuantity() {
        return Codec.getLongBE(buffer, offset + BEST_ASK_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", availableBidQuantityAtEquilibriumPrice=").append(Long.toUnsignedString(availableBidQuantityAtEquilibriumPrice()));
        builder.append(", availableAskQuantityAtEquilibriumPrice=").append(Long.toUnsignedString(availableAskQuantityAtEquilibriumPrice()));
        builder.append(", equilibriumPrice=").append(equilibriumPrice());
        builder.append(", bestBidPrice=").append(bestBidPrice());
        builder.append(", bestAskPrice=").append(bestAskPrice());
        builder.append(", bestBidQuantity=").append(Long.toUnsignedString(bestBidQuantity()));
        builder.append(", bestAskQuantity=").append(Long.toUnsignedString(bestAskQuantity()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
