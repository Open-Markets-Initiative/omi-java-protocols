package omi.flyweights.asx.asxderivatives.t24.itch.v1_13.messages.application;

import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.enums.Printable;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.enums.TradeType;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Codec;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Flyweight;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Message;

/**
 * Represents the TradeSpreadExecutionChainMessage message from the T24 protocol.
 *
 * <p>
 * This message is sent whenever two resting orders of different contracts are executed in whole or in part at a price different from the initial display price(s) such as sweeping or spreading orders. Since the execution price is different than the display price of the original Add Order, a trade price field is included within the execution message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeSpreadExecutionChainMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Spread Execution Chain Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 62;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #buyer()} starts, from the message's start.
     */
    public static final int BUYER_OFFSET = 6;

    /**
     * Where {@link #sideOfBuyer()} starts, from the message's start.
     */
    public static final int SIDE_OF_BUYER_OFFSET = 10;

    /**
     * Where {@link #buyerOrderNumber()} starts, from the message's start.
     */
    public static final int BUYER_ORDER_NUMBER_OFFSET = 11;

    /**
     * Where {@link #buyerQuantityRemaining()} starts, from the message's start.
     */
    public static final int BUYER_QUANTITY_REMAINING_OFFSET = 19;

    /**
     * Where {@link #sellerContractNumber()} starts, from the message's start.
     */
    public static final int SELLER_CONTRACT_NUMBER_OFFSET = 23;

    /**
     * Where {@link #sideOfSeller()} starts, from the message's start.
     */
    public static final int SIDE_OF_SELLER_OFFSET = 27;

    /**
     * Where {@link #sellingOrderNumber()} starts, from the message's start.
     */
    public static final int SELLING_ORDER_NUMBER_OFFSET = 28;

    /**
     * Where {@link #sellerQuantityRemaining()} starts, from the message's start.
     */
    public static final int SELLER_QUANTITY_REMAINING_OFFSET = 36;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 40;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 41;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 45;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 49;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 2;

    /**
     * Where {@link #tradedContractNumber()} starts, from the message's start.
     */
    public static final int TRADED_CONTRACT_NUMBER_OFFSET = 53;

    /**
     * Where {@link #spreadTradePrice()} starts, from the message's start.
     */
    public static final int SPREAD_TRADE_PRICE_OFFSET = 57;

    /**
     * The decimal places of {@link #spreadTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SPREAD_TRADE_PRICE_DECIMALS = 2;

    /**
     * Where {@link #printable()} starts, from the message's start.
     */
    public static final int PRINTABLE_OFFSET = 61;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeSpreadExecutionChainMessage() {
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
     * Buyer Contract Number Field Element Identifier.
     *
     * @return the value
     */
    public long buyer() {
        return Codec.getIntBE(buffer, offset + BUYER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of order: “B” – Buy Order, “S” – Sell Order.
     *
     * @return the character
     */
    public char sideOfBuyer() {
        return (char) (buffer.getByte(offset + SIDE_OF_BUYER_OFFSET) & 0xFF);
    }

    /**
     * Buyer’s Reference number of order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long buyerOrderNumber() {
        return Codec.getLongBE(buffer, offset + BUYER_ORDER_NUMBER_OFFSET);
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
     * Seller’s Contract Number Field Element Identifier.
     *
     * @return the value
     */
    public long sellerContractNumber() {
        return Codec.getIntBE(buffer, offset + SELLER_CONTRACT_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of order: “B” – Buy Order, “S” – Sell Order.
     *
     * @return the character
     */
    public char sideOfSeller() {
        return (char) (buffer.getByte(offset + SIDE_OF_SELLER_OFFSET) & 0xFF);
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

    /**
     * Contract Number Field Element Identifier of the underlying Order Book Traded.
     *
     * @return the value
     */
    public long tradedContractNumber() {
        return Codec.getIntBE(buffer, offset + TRADED_CONTRACT_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * If a spread-to-spread trade, this will be set to the spread price.
     *
     * @return the raw integer, the value times ten to the power of SPREAD_TRADE_PRICE_DECIMALS
     */
    public int spreadTradePrice() {
        return Codec.getIntBE(buffer, offset + SPREAD_TRADE_PRICE_OFFSET);
    }

    /**
     * Indicates if the execution should be reflected on time and sale displays: “N” = non-printable or “Y” = printable.
     *
     * @return the value, or null when the protocol declares none for {@link #printableRaw()}
     */
    public Printable printable() {
        return Printable.get(printableRaw());
    }

    /**
     * Indicates if the execution should be reflected on time and sale displays: “N” = non-printable or “Y” = printable.
     *
     * @return the value as it was sent
     */
    public char printableRaw() {
        return (char) (buffer.getByte(offset + PRINTABLE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", buyer=").append(buyer());
        builder.append(", sideOfBuyer=").append(sideOfBuyer());
        builder.append(", buyerOrderNumber=").append(Long.toUnsignedString(buyerOrderNumber()));
        builder.append(", buyerQuantityRemaining=").append(buyerQuantityRemaining());
        builder.append(", sellerContractNumber=").append(sellerContractNumber());
        builder.append(", sideOfSeller=").append(sideOfSeller());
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
        builder.append(", tradedContractNumber=").append(tradedContractNumber());
        builder.append(", spreadTradePrice=").append(spreadTradePrice());
        Printable printable = printable();
        if (printable == null) {
            builder.append(", printable=").append(printableRaw());
        }
        else {
            builder.append(", printable=").append(printable.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
