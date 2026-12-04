package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_0.messages.application;

import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_0.enums.Side;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_0.enums.TradeCondition;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_0.enums.TradeSubType;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_0.types.Codec;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_0.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_0.types.Message;

/**
 * Represents the Trade message from the FullTickRetrans protocol.
 *
 * <p>
 * The trade message is generated each time a trade has been performed
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Trade extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 54;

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
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 20;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 28;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 36;

    /**
     * Where {@link #tradeSubType()} starts, from the message's start.
     */
    public static final int TRADE_SUB_TYPE_OFFSET = 37;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 38;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 42;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 46;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Trade() {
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
     * Uniquely identifies an instrument available for trading
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier per instrument and side for each order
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
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Unique trade identification.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * An identifier that links all trade which are executed as part of a single execution operation involving an aggressing order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchId() {
        return Codec.getLongLE(buffer, offset + MATCH_ID_OFFSET);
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
     * Trade Sub Type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeSubTypeRaw()}
     */
    public TradeSubType tradeSubType() {
        return TradeSubType.get(tradeSubTypeRaw());
    }

    /**
     * Trade Sub Type
     *
     * @return the value as it was sent
     */
    public short tradeSubTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_SUB_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The condition in which a trade was executed
     *
     * @return the value, or null when the protocol declares none for {@link #tradeConditionRaw()}
     */
    public TradeCondition tradeCondition() {
        return TradeCondition.get(tradeConditionRaw());
    }

    /**
     * The condition in which a trade was executed
     *
     * @return the value as it was sent
     */
    public short tradeConditionRaw() {
        return (short) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Number of contracts
     *
     * @return the value
     */
    public long quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Date and time of the last
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeTime() {
        return Codec.getLongLE(buffer, offset + TRADE_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", price=").append(price());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", matchId=").append(Long.toUnsignedString(matchId()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        TradeSubType tradeSubType = tradeSubType();
        if (tradeSubType == null) {
            builder.append(", tradeSubType=").append(tradeSubTypeRaw());
        }
        else {
            builder.append(", tradeSubType=").append(tradeSubType.name());
        }
        TradeCondition tradeCondition = tradeCondition();
        if (tradeCondition == null) {
            builder.append(", tradeCondition=").append(tradeConditionRaw());
        }
        else {
            builder.append(", tradeCondition=").append(tradeCondition.name());
        }
        builder.append(", quantity=").append(quantity());
        builder.append(", tradeTime=").append(tradeTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
