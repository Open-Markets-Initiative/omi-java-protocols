package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.messages.application;

import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.enums.ComboTrade;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.enums.MatchType;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.enums.StatisticsUpdate;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.enums.TradeSubtype;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.enums.TradeType;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.types.Codec;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.types.Message;

/**
 * Represents the Trade message from the FullTickRetrans protocol.
 *
 * <p>
 * The trade message is generated each time a trade has been performed.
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
    public static final int TRADE_ID_OFFSET = 20;

    /**
     * Where {@link #comboTrade()} starts, from the message's start.
     */
    public static final int COMBO_TRADE_OFFSET = 28;

    /**
     * Where {@link #statisticsUpdate()} starts, from the message's start.
     */
    public static final int STATISTICS_UPDATE_OFFSET = 29;

    /**
     * Where {@link #matchType()} starts, from the message's start.
     */
    public static final int MATCH_TYPE_OFFSET = 30;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 31;

    /**
     * Where {@link #tradeSubtype()} starts, from the message's start.
     */
    public static final int TRADE_SUBTYPE_OFFSET = 32;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 40;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 44;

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
     * Price. Decimal places determined from Class Definition field DecimalInPrice. Null means N/A.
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
     * Indicates whether the trade is involved in a combo trade execution.
     *
     * @return the value, or null when the protocol declares none for {@link #comboTradeRaw()}
     */
    public ComboTrade comboTrade() {
        return ComboTrade.get(comboTradeRaw());
    }

    /**
     * Indicates whether the trade is involved in a combo trade execution.
     *
     * @return the value as it was sent
     */
    public short comboTradeRaw() {
        return (short) (buffer.getByte(offset + COMBO_TRADE_OFFSET) & 0xFF);
    }

    /**
     * Statistics update indicator.
     *
     * @return the value, or null when the protocol declares none for {@link #statisticsUpdateRaw()}
     */
    public StatisticsUpdate statisticsUpdate() {
        return StatisticsUpdate.get(statisticsUpdateRaw());
    }

    /**
     * Statistics update indicator.
     *
     * @return the value as it was sent
     */
    public short statisticsUpdateRaw() {
        return (short) (buffer.getByte(offset + STATISTICS_UPDATE_OFFSET) & 0xFF);
    }

    /**
     * Match Type
     *
     * @return the value, or null when the protocol declares none for {@link #matchTypeRaw()}
     */
    public MatchType matchType() {
        return MatchType.get(matchTypeRaw());
    }

    /**
     * Match Type
     *
     * @return the value as it was sent
     */
    public short matchTypeRaw() {
        return (short) (buffer.getByte(offset + MATCH_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trade Type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Trade Type
     *
     * @return the value as it was sent
     */
    public short tradeTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The condition in which a trade was executed.
     *
     * @return the value, or null when the protocol declares none for {@link #tradeSubtypeRaw()}
     */
    public TradeSubtype tradeSubtype() {
        return TradeSubtype.get(tradeSubtypeRaw());
    }

    /**
     * The condition in which a trade was executed.
     *
     * @return the value as it was sent
     */
    public short tradeSubtypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_SUBTYPE_OFFSET) & 0xFF);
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
     * Date and time of the trade. UTC nanoseconds since 1970-01-01 00:00:00 GMT, precision to nearest microsecond.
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
        ComboTrade comboTrade = comboTrade();
        if (comboTrade == null) {
            builder.append(", comboTrade=").append(comboTradeRaw());
        }
        else {
            builder.append(", comboTrade=").append(comboTrade.name());
        }
        StatisticsUpdate statisticsUpdate = statisticsUpdate();
        if (statisticsUpdate == null) {
            builder.append(", statisticsUpdate=").append(statisticsUpdateRaw());
        }
        else {
            builder.append(", statisticsUpdate=").append(statisticsUpdate.name());
        }
        MatchType matchType = matchType();
        if (matchType == null) {
            builder.append(", matchType=").append(matchTypeRaw());
        }
        else {
            builder.append(", matchType=").append(matchType.name());
        }
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        TradeSubtype tradeSubtype = tradeSubtype();
        if (tradeSubtype == null) {
            builder.append(", tradeSubtype=").append(tradeSubtypeRaw());
        }
        else {
            builder.append(", tradeSubtype=").append(tradeSubtype.name());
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
