package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application;

import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums.OppositeSide;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums.Side;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.enums.TradeType;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Codec;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Flyweight;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Message;

/**
 * Represents the CombinationOrderExecutedMessage message from the Ntp protocol.
 *
 * <p>
 * This message is sent whenever a resting order is matched with an open leg of a resting combination order in whole or in part
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CombinationOrderExecutedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Combination Order Executed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 65;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #tradeableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADEABLE_INSTRUMENT_ID_OFFSET = 6;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 10;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 11;

    /**
     * Where {@link #quantityRemaining()} starts, from the message's start.
     */
    public static final int QUANTITY_REMAINING_OFFSET = 19;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 23;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 24;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 32;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 36;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 2;

    /**
     * Where {@link #oppositeTradeableInstrumentId()} starts, from the message's start.
     */
    public static final int OPPOSITE_TRADEABLE_INSTRUMENT_ID_OFFSET = 44;

    /**
     * Where {@link #oppositeSide()} starts, from the message's start.
     */
    public static final int OPPOSITE_SIDE_OFFSET = 48;

    /**
     * Where {@link #oppositeOrderId()} starts, from the message's start.
     */
    public static final int OPPOSITE_ORDER_ID_OFFSET = 49;

    /**
     * Where {@link #combinationTradeId()} starts, from the message's start.
     */
    public static final int COMBINATION_TRADE_ID_OFFSET = 57;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CombinationOrderExecutedMessage() {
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
     * Nanoseconds portion of the Nanoseconds, accurate to 1,000 nanoseconds.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date. Represented as number of days since 1 January 1970.
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Identifier of the Order Book.
     *
     * @return the value
     */
    public long tradeableInstrumentId() {
        return Codec.getIntBE(buffer, offset + TRADEABLE_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Type of order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Public order id of the order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongBE(buffer, offset + ORDER_ID_OFFSET);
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
     * Nature of the match
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Nature of the match
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Public trade id of the trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongBE(buffer, offset + TRADE_ID_OFFSET);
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
     * Price of trade (may be negative for combination trades).
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public long tradePrice() {
        return Codec.getLongBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Identifier of the opposite Tradeable Instrument Id (references the combination Tradeable Instrument Id party to this trade).
     *
     * @return the value
     */
    public long oppositeTradeableInstrumentId() {
        return Codec.getIntBE(buffer, offset + OPPOSITE_TRADEABLE_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Type of order
     *
     * @return the value, or null when the protocol declares none for {@link #oppositeSideRaw()}
     */
    public OppositeSide oppositeSide() {
        return OppositeSide.get(oppositeSideRaw());
    }

    /**
     * Type of order
     *
     * @return the value as it was sent
     */
    public char oppositeSideRaw() {
        return (char) (buffer.getByte(offset + OPPOSITE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Public Order Id of the order to be removed from the opposite side of the same Order Book id, as order has traded out.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oppositeOrderId() {
        return Codec.getLongBE(buffer, offset + OPPOSITE_ORDER_ID_OFFSET);
    }

    /**
     * A non-zero value indicates that this trade is part of an execution cycle for a combination trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long combinationTradeId() {
        return Codec.getLongBE(buffer, offset + COMBINATION_TRADE_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", tradeableInstrumentId=").append(tradeableInstrumentId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", quantityRemaining=").append(quantityRemaining());
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", oppositeTradeableInstrumentId=").append(oppositeTradeableInstrumentId());
        OppositeSide oppositeSide = oppositeSide();
        if (oppositeSide == null) {
            builder.append(", oppositeSide=").append(oppositeSideRaw());
        }
        else {
            builder.append(", oppositeSide=").append(oppositeSide.name());
        }
        builder.append(", oppositeOrderId=").append(Long.toUnsignedString(oppositeOrderId()));
        builder.append(", combinationTradeId=").append(Long.toUnsignedString(combinationTradeId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
