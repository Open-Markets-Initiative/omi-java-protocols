package omi.flyweights.asx.asxsecurities.trade.itch.v2_0.messages.application;

import omi.flyweights.asx.asxsecurities.trade.itch.v2_0.types.Codec;
import omi.flyweights.asx.asxsecurities.trade.itch.v2_0.types.Flyweight;
import omi.flyweights.asx.asxsecurities.trade.itch.v2_0.types.Message;

/**
 * Represents the EquilibriumPriceUpdateMessage message from the Trade protocol.
 *
 * <p>
 * This message is used when auctions occur. The message provides the changes in equilibrium (auction) price. Note that subtracting the Ask Quantity from the Bid Quantity will yield the Surplus Volume.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquilibriumPriceUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equilibrium Price Update Message";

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
     * Where {@link #bidQuantity()} starts, from the message's start.
     */
    public static final int BID_QUANTITY_OFFSET = 8;

    /**
     * Where {@link #askQuantity()} starts, from the message's start.
     */
    public static final int ASK_QUANTITY_OFFSET = 16;

    /**
     * Where {@link #equilibriumPrice()} starts, from the message's start.
     */
    public static final int EQUILIBRIUM_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #equilibriumPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EQUILIBRIUM_PRICE_DECIMALS = 2;

    /**
     * Where {@link #bestBidPrice()} starts, from the message's start.
     */
    public static final int BEST_BID_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #bestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_PRICE_DECIMALS = 2;

    /**
     * Where {@link #bestAskPrice()} starts, from the message's start.
     */
    public static final int BEST_ASK_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #bestAskPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_ASK_PRICE_DECIMALS = 2;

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
    public EquilibriumPriceUpdateMessage() {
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
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Denotes the primary identifier of an order book (instrument).
     *
     * @return the value
     */
    public long orderBookId() {
        return Codec.getIntBE(buffer, offset + ORDER_BOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total Bid Quantity available for execution.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidQuantity() {
        return Codec.getLongBE(buffer, offset + BID_QUANTITY_OFFSET);
    }

    /**
     * Total Ask Quantity available for execution.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long askQuantity() {
        return Codec.getLongBE(buffer, offset + ASK_QUANTITY_OFFSET);
    }

    /**
     * The price at which matching will occur.
     *
     * @return the raw integer, the value times ten to the power of EQUILIBRIUM_PRICE_DECIMALS
     */
    public int equilibriumPrice() {
        return Codec.getIntBE(buffer, offset + EQUILIBRIUM_PRICE_OFFSET);
    }

    /**
     * Best Bid Price.
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_PRICE_DECIMALS
     */
    public int bestBidPrice() {
        return Codec.getIntBE(buffer, offset + BEST_BID_PRICE_OFFSET);
    }

    /**
     * Best Ask Price.
     *
     * @return the raw integer, the value times ten to the power of BEST_ASK_PRICE_DECIMALS
     */
    public int bestAskPrice() {
        return Codec.getIntBE(buffer, offset + BEST_ASK_PRICE_OFFSET);
    }

    /**
     * Quantity at Best Bid Price.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bestBidQuantity() {
        return Codec.getLongBE(buffer, offset + BEST_BID_QUANTITY_OFFSET);
    }

    /**
     * Quantity at Best Ask Price.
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
        builder.append(", bidQuantity=").append(Long.toUnsignedString(bidQuantity()));
        builder.append(", askQuantity=").append(Long.toUnsignedString(askQuantity()));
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
