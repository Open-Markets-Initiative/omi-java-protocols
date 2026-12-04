package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.messages.application;

import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Codec;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.types.Message;

/**
 * Represents the EquilibriumPriceMessage message from the Mdf protocol.
 *
 * <p>
 * Used when auctions occur; provides the changes in equilibrium price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquilibriumPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equilibrium Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #timestampNanoseconds()} starts, from the message's start.
     */
    public static final int TIMESTAMP_NANOSECONDS_OFFSET = 0;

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
     * The decimal places of {@link #equilibriumPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EQUILIBRIUM_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bestBidPrice()} starts, from the message's start.
     */
    public static final int BEST_BID_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #bestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bestAskPrice()} starts, from the message's start.
     */
    public static final int BEST_ASK_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #bestAskPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_ASK_PRICE_DECIMALS = 4;

    /**
     * Where {@link #bestBidQuantity()} starts, from the message's start.
     */
    public static final int BEST_BID_QUANTITY_OFFSET = 48;

    /**
     * Where {@link #bestAskQuantity()} starts, from the message's start.
     */
    public static final int BEST_ASK_QUANTITY_OFFSET = 56;

    /**
     * Where {@link #equilibriumQuantity()} starts, from the message's start.
     */
    public static final int EQUILIBRIUM_QUANTITY_OFFSET = 64;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EquilibriumPriceMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long timestampNanoseconds() {
        return Codec.getIntBE(buffer, offset + TIMESTAMP_NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book.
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
     * Equilibrium Price
     *
     * @return the raw integer, the value times ten to the power of EQUILIBRIUM_PRICE_DECIMALS
     */
    public long equilibriumPrice() {
        return Codec.getLongBE(buffer, offset + EQUILIBRIUM_PRICE_OFFSET);
    }

    /**
     * Best Bid Price
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_PRICE_DECIMALS
     */
    public long bestBidPrice() {
        return Codec.getLongBE(buffer, offset + BEST_BID_PRICE_OFFSET);
    }

    /**
     * Best Ask Price
     *
     * @return the raw integer, the value times ten to the power of BEST_ASK_PRICE_DECIMALS
     */
    public long bestAskPrice() {
        return Codec.getLongBE(buffer, offset + BEST_ASK_PRICE_OFFSET);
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

    /**
     * The tradable quantity at equilibrium price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long equilibriumQuantity() {
        return Codec.getLongBE(buffer, offset + EQUILIBRIUM_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestampNanoseconds=").append(timestampNanoseconds());
        builder.append(", orderBookId=").append(orderBookId());
        builder.append(", availableBidQuantityAtEquilibriumPrice=").append(Long.toUnsignedString(availableBidQuantityAtEquilibriumPrice()));
        builder.append(", availableAskQuantityAtEquilibriumPrice=").append(Long.toUnsignedString(availableAskQuantityAtEquilibriumPrice()));
        builder.append(", equilibriumPrice=").append(equilibriumPrice());
        builder.append(", bestBidPrice=").append(bestBidPrice());
        builder.append(", bestAskPrice=").append(bestAskPrice());
        builder.append(", bestBidQuantity=").append(Long.toUnsignedString(bestBidQuantity()));
        builder.append(", bestAskQuantity=").append(Long.toUnsignedString(bestAskQuantity()));
        builder.append(", equilibriumQuantity=").append(Long.toUnsignedString(equilibriumQuantity()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
