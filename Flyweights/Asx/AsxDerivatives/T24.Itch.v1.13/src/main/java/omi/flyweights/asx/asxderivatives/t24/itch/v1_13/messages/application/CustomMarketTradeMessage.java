package omi.flyweights.asx.asxderivatives.t24.itch.v1_13.messages.application;

import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.enums.Printable;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.enums.Side;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.enums.TradeType;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Codec;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Flyweight;
import omi.flyweights.asx.asxderivatives.t24.itch.v1_13.types.Message;

/**
 * Represents the CustomMarketTradeMessage message from the T24 protocol.
 *
 * <p>
 * This message is sent whenever a resting custom market order is matched with a resting non-custom market order executed in whole or in part at a price that could be different from the initial display price(s) such as spreading orders. Since the execution price could be different than the display price of the original Order Added, a trade price field is included within the execution message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CustomMarketTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Custom Market Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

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
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 10;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 11;

    /**
     * Where {@link #quantityRemaining()} starts, from the message's start.
     */
    public static final int QUANTITY_REMAINING_OFFSET = 19;

    /**
     * Where {@link #customMarketOrderNumber()} starts, from the message's start.
     */
    public static final int CUSTOM_MARKET_ORDER_NUMBER_OFFSET = 23;

    /**
     * Where {@link #customMarketQuantityRemaining()} starts, from the message's start.
     */
    public static final int CUSTOM_MARKET_QUANTITY_REMAINING_OFFSET = 31;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 35;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 36;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 40;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 44;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 2;

    /**
     * Where {@link #tradedContractNumber()} starts, from the message's start.
     */
    public static final int TRADED_CONTRACT_NUMBER_OFFSET = 48;

    /**
     * Where {@link #tradeSideOfNonCustomOrder()} starts, from the message's start.
     */
    public static final int TRADE_SIDE_OF_NON_CUSTOM_ORDER_OFFSET = 52;

    /**
     * Where {@link #printable()} starts, from the message's start.
     */
    public static final int PRINTABLE_OFFSET = 53;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CustomMarketTradeMessage() {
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
     * Type of order: “B” – Buy Order, “S” – Sell Order.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Type of order: “B” – Buy Order, “S” – Sell Order.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Order number assigned by Matching Engine.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET);
    }

    /**
     * Volume remaining on Order after matching, if 0, order has traded out and should be deleted.
     *
     * @return the value
     */
    public long quantityRemaining() {
        return Codec.getIntBE(buffer, offset + QUANTITY_REMAINING_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Custom Market Order Reference number of order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long customMarketOrderNumber() {
        return Codec.getLongBE(buffer, offset + CUSTOM_MARKET_ORDER_NUMBER_OFFSET);
    }

    /**
     * Volume remaining on custom market order after matching. If zero, custom market order has traded out and should be deleted.
     *
     * @return the value
     */
    public long customMarketQuantityRemaining() {
        return Codec.getIntBE(buffer, offset + CUSTOM_MARKET_QUANTITY_REMAINING_OFFSET) & 0xFFFFFFFFL;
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
     * Side of non-custom order: “B” – is the Buyer, “S” – is the Seller.
     *
     * @return the character
     */
    public char tradeSideOfNonCustomOrder() {
        return (char) (buffer.getByte(offset + TRADE_SIDE_OF_NON_CUSTOM_ORDER_OFFSET) & 0xFF);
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
        builder.append(", contractNumber=").append(contractNumber());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderNumber=").append(Long.toUnsignedString(orderNumber()));
        builder.append(", quantityRemaining=").append(quantityRemaining());
        builder.append(", customMarketOrderNumber=").append(Long.toUnsignedString(customMarketOrderNumber()));
        builder.append(", customMarketQuantityRemaining=").append(customMarketQuantityRemaining());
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
        builder.append(", tradeSideOfNonCustomOrder=").append(tradeSideOfNonCustomOrder());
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
