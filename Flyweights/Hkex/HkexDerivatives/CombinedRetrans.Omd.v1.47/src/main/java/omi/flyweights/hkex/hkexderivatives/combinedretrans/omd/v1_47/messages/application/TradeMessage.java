package omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.messages.application;

import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.enums.TradeSide;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.Codec;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.combinedretrans.omd.v1_47.types.Message;

/**
 * Represents the TradeMessage message from the CombinedRetrans protocol.
 *
 * <p>
 * The trade message is generated each time a trade has been performed
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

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
    public static final int TRADE_ID_OFFSET = 16;

    /**
     * Where {@link #comboGroupId()} starts, from the message's start.
     */
    public static final int COMBO_GROUP_ID_OFFSET = 24;

    /**
     * Where {@link #tradeSide()} starts, from the message's start.
     */
    public static final int TRADE_SIDE_OFFSET = 28;

    /**
     * Where {@link #dealType()} starts, from the message's start.
     */
    public static final int DEAL_TYPE_OFFSET = 29;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 30;

    /**
     * Where {@link #dealInfo()} starts, from the message's start.
     */
    public static final int DEAL_INFO_OFFSET = 32;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 36;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 44;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Uniquely identifies a series
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier per series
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
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Unique trade identification
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Used to group combo and
     *
     * @return the value
     */
    public long comboGroupId() {
        return Codec.getIntLE(buffer, offset + COMBO_GROUP_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of Orderbook ID
     *
     * @return the value, or null when the protocol declares none for {@link #tradeSideRaw()}
     */
    public TradeSide tradeSide() {
        return TradeSide.get(tradeSideRaw());
    }

    /**
     * Side of Orderbook ID
     *
     * @return the value as it was sent
     */
    public short tradeSideRaw() {
        return (short) (buffer.getByte(offset + TRADE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Deal type bitmap
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte dealType() {
        return buffer.getByte(offset + DEAL_TYPE_OFFSET);
    }

    /**
     * Printable
     *
     * @return bit 0 of {@link #dealType()}
     */
    public boolean dealTypePrintable() {
        return (dealType() & 1L) != 0L;
    }

    /**
     * Occurred at Cross
     *
     * @return bit 1 of {@link #dealType()}
     */
    public boolean dealTypeOccurredAtCross() {
        return ((dealType() >>> 1) & 1L) != 0L;
    }

    /**
     * Reported Trade
     *
     * @return bit 2 of {@link #dealType()}
     */
    public boolean dealTypeReportedTrade() {
        return ((dealType() >>> 2) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 3 through 7 of {@link #dealType()}
     */
    public int dealTypeUnused() {
        return (int) ((dealType() >>> 3) & 0x1FL);
    }

    /**
     * Trade condition bitmap
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short tradeCondition() {
        return Codec.getShortLE(buffer, offset + TRADE_CONDITION_OFFSET);
    }

    /**
     * Late Trade
     *
     * @return bit 0 of {@link #tradeCondition()}
     */
    public boolean tradeConditionLateTrade() {
        return (tradeCondition() & 1L) != 0L;
    }

    /**
     * Internal Trade / Crossing
     *
     * @return bit 1 of {@link #tradeCondition()}
     */
    public boolean tradeConditionInternalTradeOrCross() {
        return ((tradeCondition() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bit 2 of {@link #tradeCondition()}
     */
    public boolean tradeConditionUnused1() {
        return ((tradeCondition() >>> 2) & 1L) != 0L;
    }

    /**
     * Buy Write
     *
     * @return bit 3 of {@link #tradeCondition()}
     */
    public boolean tradeConditionBuyWrite() {
        return ((tradeCondition() >>> 3) & 1L) != 0L;
    }

    /**
     * Off Market
     *
     * @return bit 4 of {@link #tradeCondition()}
     */
    public boolean tradeConditionOffMarket() {
        return ((tradeCondition() >>> 4) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 5 through 15 of {@link #tradeCondition()}
     */
    public int tradeConditionUnused11() {
        return (int) ((tradeCondition() >>> 5) & 0x7FFL);
    }

    /**
     * Trade condition bitmap
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short dealInfo() {
        return Codec.getShortLE(buffer, offset + DEAL_INFO_OFFSET);
    }

    /**
     * Reported Trade
     *
     * @return bit 0 of {@link #dealInfo()}
     */
    public boolean dealInfoReportedTrade() {
        return (dealInfo() & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 1 through 15 of {@link #dealInfo()}
     */
    public int dealInfoUnused() {
        return (int) ((dealInfo() >>> 1) & 0x7FFFL);
    }

    /**
     * Shows the quantity available at Calculated Opening Price
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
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
        builder.append(", comboGroupId=").append(comboGroupId());
        TradeSide tradeSide = tradeSide();
        if (tradeSide == null) {
            builder.append(", tradeSide=").append(tradeSideRaw());
        }
        else {
            builder.append(", tradeSide=").append(tradeSide.name());
        }
        builder.append(", dealType=").append(dealType());
        builder.append(", tradeCondition=").append(tradeCondition());
        builder.append(", dealInfo=").append(dealInfo());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", tradeTime=").append(tradeTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
