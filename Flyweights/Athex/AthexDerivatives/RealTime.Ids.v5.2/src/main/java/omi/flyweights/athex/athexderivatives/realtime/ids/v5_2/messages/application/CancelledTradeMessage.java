package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.BoardId;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.BuyAlgoFlag;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.BuyOrderType;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.DuplFlag;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.SdivFlag;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.SellAlgoFlag;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.SellOrderType;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.TradeSource;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.TradeType;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Codec;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Flyweight;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.TextView;

/**
 * Represents the CancelledTradeMessage message from the RealTime protocol.
 *
 * <p>
 * Transmitted when an instrument trade cancellation occurs in the trading platform or clearing system
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelledTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancelled Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 147;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #boardId()} starts, from the message's start.
     */
    public static final int BOARD_ID_OFFSET = 15;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 16;

    /**
     * Where {@link #buyOrderNumber()} starts, from the message's start.
     */
    public static final int BUY_ORDER_NUMBER_OFFSET = 22;

    /**
     * Where {@link #buyOrderDate()} starts, from the message's start.
     */
    public static final int BUY_ORDER_DATE_OFFSET = 30;

    /**
     * Where {@link #sellOrderNumber()} starts, from the message's start.
     */
    public static final int SELL_ORDER_NUMBER_OFFSET = 38;

    /**
     * Where {@link #sellOrderDate()} starts, from the message's start.
     */
    public static final int SELL_ORDER_DATE_OFFSET = 46;

    /**
     * Where {@link #cancelledTradePrice()} starts, from the message's start.
     */
    public static final int CANCELLED_TRADE_PRICE_OFFSET = 54;

    /**
     * The decimal places of {@link #cancelledTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CANCELLED_TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #cancelledVolume()} starts, from the message's start.
     */
    public static final int CANCELLED_VOLUME_OFFSET = 63;

    /**
     * The decimal places of {@link #cancelledVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int CANCELLED_VOLUME_DECIMALS = 2;

    /**
     * Where {@link #totalVolume()} starts, from the message's start.
     */
    public static final int TOTAL_VOLUME_OFFSET = 80;

    /**
     * The decimal places of {@link #totalVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int TOTAL_VOLUME_DECIMALS = 2;

    /**
     * Where {@link #tradeType()} starts, from the message's start.
     */
    public static final int TRADE_TYPE_OFFSET = 97;

    /**
     * Where {@link #tradeSource()} starts, from the message's start.
     */
    public static final int TRADE_SOURCE_OFFSET = 98;

    /**
     * Where {@link #buyOrderType()} starts, from the message's start.
     */
    public static final int BUY_ORDER_TYPE_OFFSET = 99;

    /**
     * Where {@link #sellOrderType()} starts, from the message's start.
     */
    public static final int SELL_ORDER_TYPE_OFFSET = 100;

    /**
     * Where {@link #buyWaiverIndicator()} starts, from the message's start.
     */
    public static final int BUY_WAIVER_INDICATOR_OFFSET = 101;

    /**
     * Where {@link #sellWaiverIndicator()} starts, from the message's start.
     */
    public static final int SELL_WAIVER_INDICATOR_OFFSET = 105;

    /**
     * Where {@link #notionalAmount()} starts, from the message's start.
     */
    public static final int NOTIONAL_AMOUNT_OFFSET = 109;

    /**
     * The decimal places of {@link #notionalAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int NOTIONAL_AMOUNT_DECIMALS = 2;

    /**
     * Where {@link #buyAlgoFlag()} starts, from the message's start.
     */
    public static final int BUY_ALGO_FLAG_OFFSET = 123;

    /**
     * Where {@link #sellAlgoFlag()} starts, from the message's start.
     */
    public static final int SELL_ALGO_FLAG_OFFSET = 124;

    /**
     * Where {@link #sdivFlag()} starts, from the message's start.
     */
    public static final int SDIV_FLAG_OFFSET = 125;

    /**
     * Where {@link #duplFlag()} starts, from the message's start.
     */
    public static final int DUPL_FLAG_OFFSET = 126;

    /**
     * Where {@link #timeStamp()} starts, from the message's start.
     */
    public static final int TIME_STAMP_OFFSET = 127;

    private final TextView symbolView = new TextView(15, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelledTradeMessage() {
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
     * The Instrument's fifteen character symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The trading board under which the instrument is being traded
     *
     * @return the value, or null when the protocol declares none for {@link #boardIdRaw()}
     */
    public BoardId boardId() {
        return BoardId.get(boardIdRaw());
    }

    /**
     * The trading board under which the instrument is being traded
     *
     * @return the value as it was sent
     */
    public char boardIdRaw() {
        return (char) (buffer.getByte(offset + BOARD_ID_OFFSET) & 0xFF);
    }

    /**
     * Unique for the trading day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long tradeNumber() {
        return Codec.getDigits(buffer, offset + TRADE_NUMBER_OFFSET, 6);
    }

    /**
     * The sequence number of the buy side order being matched
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long buyOrderNumber() {
        return Codec.getDigits(buffer, offset + BUY_ORDER_NUMBER_OFFSET, 8);
    }

    /**
     * The date the buy side order was entered into the trading system
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long buyOrderDate() {
        return Codec.getClock(buffer, offset + BUY_ORDER_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * The sequence number of the sell side order being matched
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long sellOrderNumber() {
        return Codec.getDigits(buffer, offset + SELL_ORDER_NUMBER_OFFSET, 8);
    }

    /**
     * The date the sell side order was entered into the trading system
     *
     * @return days since 1970-01-01, as {@code LocalDate.ofEpochDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid date
     */
    public long sellOrderDate() {
        return Codec.getClock(buffer, offset + SELL_ORDER_DATE_OFFSET, 8, "yyyyoodd");
    }

    /**
     * The price of the cancelled trade
     *
     * @return the raw integer, the value times ten to the power of CANCELLED_TRADE_PRICE_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long cancelledTradePrice() {
        return Codec.getTextDecimal(buffer, offset + CANCELLED_TRADE_PRICE_OFFSET, 9, 4, false);
    }

    /**
     * The volume of the cancelled trade
     *
     * @return the raw integer, the value times ten to the power of CANCELLED_VOLUME_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long cancelledVolume() {
        return Codec.getTextDecimal(buffer, offset + CANCELLED_VOLUME_OFFSET, 17, 2, false);
    }

    /**
     * The total number of stocks or contracts traded up to that point
     *
     * @return the raw integer, the value times ten to the power of TOTAL_VOLUME_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long totalVolume() {
        return Codec.getTextDecimal(buffer, offset + TOTAL_VOLUME_OFFSET, 17, 2, false);
    }

    /**
     * Whether the trade is new or an edit of one already reported
     *
     * @return the value, or null when the protocol declares none for {@link #tradeTypeRaw()}
     */
    public TradeType tradeType() {
        return TradeType.get(tradeTypeRaw());
    }

    /**
     * Whether the trade is new or an edit of one already reported
     *
     * @return the value as it was sent
     */
    public char tradeTypeRaw() {
        return (char) (buffer.getByte(offset + TRADE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The system the trade came from
     *
     * @return the value, or null when the protocol declares none for {@link #tradeSourceRaw()}
     */
    public TradeSource tradeSource() {
        return TradeSource.get(tradeSourceRaw());
    }

    /**
     * The system the trade came from
     *
     * @return the value as it was sent
     */
    public char tradeSourceRaw() {
        return (char) (buffer.getByte(offset + TRADE_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * The type of the buy side order
     *
     * @return the value, or null when the protocol declares none for {@link #buyOrderTypeRaw()}
     */
    public BuyOrderType buyOrderType() {
        return BuyOrderType.get(buyOrderTypeRaw());
    }

    /**
     * The type of the buy side order
     *
     * @return the value as it was sent
     */
    public char buyOrderTypeRaw() {
        return (char) (buffer.getByte(offset + BUY_ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The type of the sell side order
     *
     * @return the value, or null when the protocol declares none for {@link #sellOrderTypeRaw()}
     */
    public SellOrderType sellOrderType() {
        return SellOrderType.get(sellOrderTypeRaw());
    }

    /**
     * The type of the sell side order
     *
     * @return the value as it was sent
     */
    public char sellOrderTypeRaw() {
        return (char) (buffer.getByte(offset + SELL_ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Waiver flags for the buy side, a bit mask spelled as four numeric characters
     *
     * @return the whole container; prefer the named bit accessors
     */
    public int buyWaiverIndicator() {
        return Codec.getIntLE(buffer, offset + BUY_WAIVER_INDICATOR_OFFSET);
    }

    /**
     * Reference price waiver
     *
     * @return bit 0 of {@link #buyWaiverIndicator()}
     */
    public boolean buyWaiverIndicatorRfpt() {
        return (buyWaiverIndicator() & 1L) != 0L;
    }

    /**
     * Negotiated transaction in liquid instruments waiver
     *
     * @return bit 1 of {@link #buyWaiverIndicator()}
     */
    public boolean buyWaiverIndicatorNliq() {
        return ((buyWaiverIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * Negotiated transaction in illiquid instruments waiver
     *
     * @return bit 2 of {@link #buyWaiverIndicator()}
     */
    public boolean buyWaiverIndicatorOilq() {
        return ((buyWaiverIndicator() >>> 2) & 1L) != 0L;
    }

    /**
     * Negotiated transaction subject to conditions other than the current market price waiver
     *
     * @return bit 3 of {@link #buyWaiverIndicator()}
     */
    public boolean buyWaiverIndicatorPric() {
        return ((buyWaiverIndicator() >>> 3) & 1L) != 0L;
    }

    /**
     * Above specified size waiver
     *
     * @return bit 4 of {@link #buyWaiverIndicator()}
     */
    public boolean buyWaiverIndicatorSize() {
        return ((buyWaiverIndicator() >>> 4) & 1L) != 0L;
    }

    /**
     * Illiquid instrument waiver
     *
     * @return bit 5 of {@link #buyWaiverIndicator()}
     */
    public boolean buyWaiverIndicatorIlqd() {
        return ((buyWaiverIndicator() >>> 5) & 1L) != 0L;
    }

    /**
     * Waiver flags for the sell side, a bit mask spelled as four numeric characters
     *
     * @return the whole container; prefer the named bit accessors
     */
    public int sellWaiverIndicator() {
        return Codec.getIntLE(buffer, offset + SELL_WAIVER_INDICATOR_OFFSET);
    }

    /**
     * Reference price waiver
     *
     * @return bit 0 of {@link #sellWaiverIndicator()}
     */
    public boolean sellWaiverIndicatorRfpt() {
        return (sellWaiverIndicator() & 1L) != 0L;
    }

    /**
     * Negotiated transaction in liquid instruments waiver
     *
     * @return bit 1 of {@link #sellWaiverIndicator()}
     */
    public boolean sellWaiverIndicatorNliq() {
        return ((sellWaiverIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * Negotiated transaction in illiquid instruments waiver
     *
     * @return bit 2 of {@link #sellWaiverIndicator()}
     */
    public boolean sellWaiverIndicatorOilq() {
        return ((sellWaiverIndicator() >>> 2) & 1L) != 0L;
    }

    /**
     * Negotiated transaction subject to conditions other than the current market price waiver
     *
     * @return bit 3 of {@link #sellWaiverIndicator()}
     */
    public boolean sellWaiverIndicatorPric() {
        return ((sellWaiverIndicator() >>> 3) & 1L) != 0L;
    }

    /**
     * Above specified size waiver
     *
     * @return bit 4 of {@link #sellWaiverIndicator()}
     */
    public boolean sellWaiverIndicatorSize() {
        return ((sellWaiverIndicator() >>> 4) & 1L) != 0L;
    }

    /**
     * Illiquid instrument waiver
     *
     * @return bit 5 of {@link #sellWaiverIndicator()}
     */
    public boolean sellWaiverIndicatorIlqd() {
        return ((sellWaiverIndicator() >>> 5) & 1L) != 0L;
    }

    /**
     * Trade value
     *
     * @return the raw integer, the value times ten to the power of NOTIONAL_AMOUNT_DECIMALS, or {@link Codec#NOT_SPELLED} when the characters are not a number, or one a long does not hold
     */
    public long notionalAmount() {
        return Codec.getTextDecimal(buffer, offset + NOTIONAL_AMOUNT_OFFSET, 14, 2, false);
    }

    /**
     * Algorithmic transaction flag of the buy side. Y is flag on and any other value is flag off
     *
     * @return the value, or null when the protocol declares none for {@link #buyAlgoFlagRaw()}
     */
    public BuyAlgoFlag buyAlgoFlag() {
        return BuyAlgoFlag.get(buyAlgoFlagRaw());
    }

    /**
     * Algorithmic transaction flag of the buy side. Y is flag on and any other value is flag off
     *
     * @return the value as it was sent
     */
    public char buyAlgoFlagRaw() {
        return (char) (buffer.getByte(offset + BUY_ALGO_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Algorithmic transaction flag of the sell side. Y is flag on and any other value is flag off
     *
     * @return the value, or null when the protocol declares none for {@link #sellAlgoFlagRaw()}
     */
    public SellAlgoFlag sellAlgoFlag() {
        return SellAlgoFlag.get(sellAlgoFlagRaw());
    }

    /**
     * Algorithmic transaction flag of the sell side. Y is flag on and any other value is flag off
     *
     * @return the value as it was sent
     */
    public char sellAlgoFlagRaw() {
        return (char) (buffer.getByte(offset + SELL_ALGO_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Special Dividend transaction flag. Y is flag on and any other value is flag off
     *
     * @return the value, or null when the protocol declares none for {@link #sdivFlagRaw()}
     */
    public SdivFlag sdivFlag() {
        return SdivFlag.get(sdivFlagRaw());
    }

    /**
     * Special Dividend transaction flag. Y is flag on and any other value is flag off
     *
     * @return the value as it was sent
     */
    public char sdivFlagRaw() {
        return (char) (buffer.getByte(offset + SDIV_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Duplicative Trade reports flag. Y is flag on and any other value is flag off
     *
     * @return the value, or null when the protocol declares none for {@link #duplFlagRaw()}
     */
    public DuplFlag duplFlag() {
        return DuplFlag.get(duplFlagRaw());
    }

    /**
     * Duplicative Trade reports flag. Y is flag on and any other value is flag off
     *
     * @return the value as it was sent
     */
    public char duplFlagRaw() {
        return (char) (buffer.getByte(offset + DUPL_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Time the message was created in the Trading System, as local time to the microsecond
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long timeStamp() {
        return Codec.getClock(buffer, offset + TIME_STAMP_OFFSET, 20, "yyyyooddhhiissffffff");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        BoardId boardId = boardId();
        if (boardId == null) {
            builder.append(", boardId=").append(boardIdRaw());
        }
        else {
            builder.append(", boardId=").append(boardId.name());
        }
        builder.append(", tradeNumber=");
        Codec.appendText(builder, buffer, offset + TRADE_NUMBER_OFFSET, 6);
        builder.append(", buyOrderNumber=");
        Codec.appendText(builder, buffer, offset + BUY_ORDER_NUMBER_OFFSET, 8);
        builder.append(", buyOrderDate=");
        Codec.appendText(builder, buffer, offset + BUY_ORDER_DATE_OFFSET, 8);
        builder.append(", sellOrderNumber=");
        Codec.appendText(builder, buffer, offset + SELL_ORDER_NUMBER_OFFSET, 8);
        builder.append(", sellOrderDate=");
        Codec.appendText(builder, buffer, offset + SELL_ORDER_DATE_OFFSET, 8);
        builder.append(", cancelledTradePrice=");
        Codec.appendText(builder, buffer, offset + CANCELLED_TRADE_PRICE_OFFSET, 9);
        builder.append(", cancelledVolume=");
        Codec.appendText(builder, buffer, offset + CANCELLED_VOLUME_OFFSET, 17);
        builder.append(", totalVolume=");
        Codec.appendText(builder, buffer, offset + TOTAL_VOLUME_OFFSET, 17);
        TradeType tradeType = tradeType();
        if (tradeType == null) {
            builder.append(", tradeType=").append(tradeTypeRaw());
        }
        else {
            builder.append(", tradeType=").append(tradeType.name());
        }
        TradeSource tradeSource = tradeSource();
        if (tradeSource == null) {
            builder.append(", tradeSource=").append(tradeSourceRaw());
        }
        else {
            builder.append(", tradeSource=").append(tradeSource.name());
        }
        BuyOrderType buyOrderType = buyOrderType();
        if (buyOrderType == null) {
            builder.append(", buyOrderType=").append(buyOrderTypeRaw());
        }
        else {
            builder.append(", buyOrderType=").append(buyOrderType.name());
        }
        SellOrderType sellOrderType = sellOrderType();
        if (sellOrderType == null) {
            builder.append(", sellOrderType=").append(sellOrderTypeRaw());
        }
        else {
            builder.append(", sellOrderType=").append(sellOrderType.name());
        }
        builder.append(", buyWaiverIndicator=").append(buyWaiverIndicator());
        builder.append(", sellWaiverIndicator=").append(sellWaiverIndicator());
        builder.append(", notionalAmount=");
        Codec.appendText(builder, buffer, offset + NOTIONAL_AMOUNT_OFFSET, 14);
        BuyAlgoFlag buyAlgoFlag = buyAlgoFlag();
        if (buyAlgoFlag == null) {
            builder.append(", buyAlgoFlag=").append(buyAlgoFlagRaw());
        }
        else {
            builder.append(", buyAlgoFlag=").append(buyAlgoFlag.name());
        }
        SellAlgoFlag sellAlgoFlag = sellAlgoFlag();
        if (sellAlgoFlag == null) {
            builder.append(", sellAlgoFlag=").append(sellAlgoFlagRaw());
        }
        else {
            builder.append(", sellAlgoFlag=").append(sellAlgoFlag.name());
        }
        SdivFlag sdivFlag = sdivFlag();
        if (sdivFlag == null) {
            builder.append(", sdivFlag=").append(sdivFlagRaw());
        }
        else {
            builder.append(", sdivFlag=").append(sdivFlag.name());
        }
        DuplFlag duplFlag = duplFlag();
        if (duplFlag == null) {
            builder.append(", duplFlag=").append(duplFlagRaw());
        }
        else {
            builder.append(", duplFlag=").append(duplFlag.name());
        }
        builder.append(", timeStamp=");
        Codec.appendText(builder, buffer, offset + TIME_STAMP_OFFSET, 20);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
