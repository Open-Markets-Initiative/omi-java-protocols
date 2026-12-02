package omi.flyweights.asx.asxderivatives.t24.itch.v1_13.messages.application;

import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Codec;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Flyweight;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Message;

/**
 * Represents the EquilibriumPriceAuctionInfoMessage message from the T24 protocol.
 *
 * <p>
 * ASX Trade24 disseminates equilibrium prices during a price discovery period. As orders are added, modified, cancelled or deleted a message will be reported informing the market the potential opening price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquilibriumPriceAuctionInfoMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equilibrium Price Auction Info Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #contractNumber()} starts, from the message's start.
     */
    public static final int CONTRACT_NUMBER_OFFSET = 6;

    /**
     * Where {@link #equilibriumPrice()} starts, from the message's start.
     */
    public static final int EQUILIBRIUM_PRICE_OFFSET = 10;

    /**
     * The decimal places of {@link #equilibriumPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EQUILIBRIUM_PRICE_DECIMALS = 2;

    /**
     * Where {@link #bestBidPrice()} starts, from the message's start.
     */
    public static final int BEST_BID_PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #bestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_PRICE_DECIMALS = 2;

    /**
     * Where {@link #bestAskPrice()} starts, from the message's start.
     */
    public static final int BEST_ASK_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #bestAskPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_ASK_PRICE_DECIMALS = 2;

    /**
     * Where {@link #bestBidQuantity()} starts, from the message's start.
     */
    public static final int BEST_BID_QUANTITY_OFFSET = 22;

    /**
     * Where {@link #bestAskQuantity()} starts, from the message's start.
     */
    public static final int BEST_ASK_QUANTITY_OFFSET = 26;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EquilibriumPriceAuctionInfoMessage() {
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
     * Trade Date of event as applicable, if Event Code is “P” or “R”, applies to all active trade dates.
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Contract Number Field Element Identifier
     *
     * @return the value
     */
    public long contractNumber() {
        return Codec.getIntBE(buffer, offset + CONTRACT_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price at which matching will occur.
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
     * Best Bid Volume.
     *
     * @return the value
     */
    public long bestBidQuantity() {
        return Codec.getIntBE(buffer, offset + BEST_BID_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best Ask Volume.
     *
     * @return the value
     */
    public long bestAskQuantity() {
        return Codec.getIntBE(buffer, offset + BEST_ASK_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", contractNumber=").append(contractNumber());
        builder.append(", equilibriumPrice=").append(equilibriumPrice());
        builder.append(", bestBidPrice=").append(bestBidPrice());
        builder.append(", bestAskPrice=").append(bestAskPrice());
        builder.append(", bestBidQuantity=").append(bestBidQuantity());
        builder.append(", bestAskQuantity=").append(bestAskQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
