package omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.messages.application;

import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.enums.Printable;
import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.enums.TradeIndicator;
import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.types.Codec;
import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.types.Flyweight;
import omi.flyweights.tadawul.saudiexchange.totalview.itch.v1_9_composite.types.Message;

/**
 * Represents the OrderExecutedWithPriceMessage message from the TotalView protocol.
 *
 * <p>
 * An order in the book has been traded at the specified Price.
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
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 4;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 12;

    /**
     * The decimal places of {@link #executedQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTED_QUANTITY_DECIMALS = 0;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 20;

    /**
     * Where {@link #tradeIndicator()} starts, from the message's start.
     */
    public static final int TRADE_INDICATOR_OFFSET = 28;

    /**
     * Where {@link #printable()} starts, from the message's start.
     */
    public static final int PRINTABLE_OFFSET = 29;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 2;

    /**
     * Where {@link #executionYield()} starts, from the message's start.
     */
    public static final int EXECUTION_YIELD_OFFSET = 34;

    /**
     * The decimal places of {@link #executionYield()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_YIELD_DECIMALS = 0;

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
     * Nanoseconds since last Time Stamp seconds message (see section 5.1).
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique reference number assigned to the new order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET);
    }

    /**
     * The number of shares executed.
     *
     * @return the raw integer, the value times ten to the power of EXECUTED_QUANTITY_DECIMALS
     */
    public long executedQuantity() {
        return Codec.getLongBE(buffer, offset + EXECUTED_QUANTITY_OFFSET);
    }

    /**
     * The unique match identifier.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchNumber() {
        return Codec.getLongBE(buffer, offset + MATCH_NUMBER_OFFSET);
    }

    /**
     * Trade Indicators
     *
     * @return the value, or null when the protocol declares none for {@link #tradeIndicatorRaw()}
     */
    public TradeIndicator tradeIndicator() {
        return TradeIndicator.get(tradeIndicatorRaw());
    }

    /**
     * Trade Indicators
     *
     * @return the value as it was sent
     */
    public char tradeIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates if the execution should be reflected in volume calculations. 'N' = Non Printable. 'Y' = Printable.
     *
     * @return the value, or null when the protocol declares none for {@link #printableRaw()}
     */
    public Printable printable() {
        return Printable.get(printableRaw());
    }

    /**
     * Indicates if the execution should be reflected in volume calculations. 'N' = Non Printable. 'Y' = Printable.
     *
     * @return the value as it was sent
     */
    public char printableRaw() {
        return (char) (buffer.getByte(offset + PRINTABLE_OFFSET) & 0xFF);
    }

    /**
     * The price at which the execution occurred.
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_PRICE_DECIMALS
     */
    public long executionPrice() {
        return Codec.getIntBE(buffer, offset + EXECUTION_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The yield at which the execution occurred.
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_YIELD_DECIMALS
     */
    public long executionYield() {
        return Codec.getIntBE(buffer, offset + EXECUTION_YIELD_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderNumber=").append(Long.toUnsignedString(orderNumber()));
        builder.append(", executedQuantity=").append(Long.toUnsignedString(executedQuantity()));
        builder.append(", matchNumber=").append(Long.toUnsignedString(matchNumber()));
        TradeIndicator tradeIndicator = tradeIndicator();
        if (tradeIndicator == null) {
            builder.append(", tradeIndicator=").append(tradeIndicatorRaw());
        }
        else {
            builder.append(", tradeIndicator=").append(tradeIndicator.name());
        }
        Printable printable = printable();
        if (printable == null) {
            builder.append(", printable=").append(printableRaw());
        }
        else {
            builder.append(", printable=").append(printable.name());
        }
        builder.append(", executionPrice=").append(executionPrice());
        builder.append(", executionYield=").append(executionYield());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
