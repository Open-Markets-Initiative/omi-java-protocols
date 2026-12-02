package omi.flyweights.asx.asxderivatives.t24.itch.v1_13.messages.application;

import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.enums.TradeType;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Codec;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Flyweight;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Message;

/**
 * Represents the OrderExecutedWithPriceMessage message from the T24 protocol.
 *
 * <p>
 * This message is sent whenever two resting orders of the same contract are executed. This can occur in two circumstances: During levelling in whole or in part at a price that could be different from one or both resting order prices.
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
    public static final int BYTE_LENGTH = 47;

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
     * Where {@link #buyingOrderNumber()} starts, from the message's start.
     */
    public static final int BUYING_ORDER_NUMBER_OFFSET = 10;

    /**
     * Where {@link #buyerQuantityRemaining()} starts, from the message's start.
     */
    public static final int BUYER_QUANTITY_REMAINING_OFFSET = 18;

    /**
     * Where {@link #sellingOrderNumber()} starts, from the message's start.
     */
    public static final int SELLING_ORDER_NUMBER_OFFSET = 22;

    /**
     * Where {@link #sellerQuantityRemaining()} starts, from the message's start.
     */
    public static final int SELLER_QUANTITY_REMAINING_OFFSET = 30;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 34;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 35;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 39;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 43;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 2;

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
     * Buyer’s Reference number of order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long buyingOrderNumber() {
        return Codec.getLongBE(buffer, offset + BUYING_ORDER_NUMBER_OFFSET);
    }

    /**
     * Volume remaining on Order after matching, if 0 order has traded out and should be deleted.
     *
     * @return the value
     */
    public long buyerQuantityRemaining() {
        return Codec.getIntBE(buffer, offset + BUYER_QUANTITY_REMAINING_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Seller's Reference number of order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sellingOrderNumber() {
        return Codec.getLongBE(buffer, offset + SELLING_ORDER_NUMBER_OFFSET);
    }

    /**
     * Volume remaining on Order after matching, if 0 order has traded out and should be deleted.
     *
     * @return the value
     */
    public long sellerQuantityRemaining() {
        return Codec.getIntBE(buffer, offset + SELLER_QUANTITY_REMAINING_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Type Explanation.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Trade Type Explanation.
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Deal Number.
     *
     * @return the value
     */
    public long matchNumber() {
        return Codec.getIntBE(buffer, offset + MATCH_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Volume traded.
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntBE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of Trade.
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public int tradePrice() {
        return Codec.getIntBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", contractNumber=").append(contractNumber());
        builder.append(", buyingOrderNumber=").append(Long.toUnsignedString(buyingOrderNumber()));
        builder.append(", buyerQuantityRemaining=").append(buyerQuantityRemaining());
        builder.append(", sellingOrderNumber=").append(Long.toUnsignedString(sellingOrderNumber()));
        builder.append(", sellerQuantityRemaining=").append(sellerQuantityRemaining());
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", matchNumber=").append(matchNumber());
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", tradePrice=").append(tradePrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
