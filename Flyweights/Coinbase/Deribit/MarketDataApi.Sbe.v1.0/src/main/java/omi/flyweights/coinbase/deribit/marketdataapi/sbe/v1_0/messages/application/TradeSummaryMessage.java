package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application;

import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Codec;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Flyweight;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Message;

/**
 * Represents the TradeSummaryMessage message from the MarketDataApi protocol.
 *
 * <p>
 * TradeSummaryMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #takerOrderId()} starts, from the message's start.
     */
    public static final int TAKER_ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #totalFilledMantissa()} starts, from the message's start.
     */
    public static final int TOTAL_FILLED_MANTISSA_OFFSET = 16;

    /**
     * Where {@link #deepestPrice()} starts, from the message's start.
     */
    public static final int DEEPEST_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #deepestPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DEEPEST_PRICE_DECIMALS = 9;

    /**
     * Where {@link #markPrice()} starts, from the message's start.
     */
    public static final int MARK_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #markPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARK_PRICE_DECIMALS = 9;

    /**
     * Where {@link #indexPrice()} starts, from the message's start.
     */
    public static final int INDEX_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #indexPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEX_PRICE_DECIMALS = 9;

    /**
     * Where {@link #tradeCount()} starts, from the message's start.
     */
    public static final int TRADE_COUNT_OFFSET = 48;

    /**
     * Where {@link #takerFlags()} starts, from the message's start.
     */
    public static final int TAKER_FLAGS_OFFSET = 52;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeSummaryMessage() {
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
     * instrumentId
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * takerOrderId
     *
     * @return the value
     */
    public long takerOrderId() {
        return Codec.getLongLE(buffer, offset + TAKER_ORDER_ID_OFFSET);
    }

    /**
     * totalFilledMantissa
     *
     * @return the value
     */
    public long totalFilledMantissa() {
        return Codec.getLongLE(buffer, offset + TOTAL_FILLED_MANTISSA_OFFSET);
    }

    /**
     * deepestPrice
     *
     * @return the raw integer, the value times ten to the power of DEEPEST_PRICE_DECIMALS
     */
    public long deepestPrice() {
        return Codec.getLongLE(buffer, offset + DEEPEST_PRICE_OFFSET);
    }

    /**
     * markPrice
     *
     * @return the raw integer, the value times ten to the power of MARK_PRICE_DECIMALS
     */
    public long markPrice() {
        return Codec.getLongLE(buffer, offset + MARK_PRICE_OFFSET);
    }

    /**
     * indexPrice
     *
     * @return the raw integer, the value times ten to the power of INDEX_PRICE_DECIMALS
     */
    public long indexPrice() {
        return Codec.getLongLE(buffer, offset + INDEX_PRICE_OFFSET);
    }

    /**
     * tradeCount
     *
     * @return the value
     */
    public int tradeCount() {
        return Codec.getIntLE(buffer, offset + TRADE_COUNT_OFFSET);
    }

    /**
     * TradeFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public int takerFlags() {
        return Codec.getIntLE(buffer, offset + TAKER_FLAGS_OFFSET);
    }

    /**
     * isSell
     *
     * @return bit 0 of {@link #takerFlags()}
     */
    public boolean takerFlagsIsSell() {
        return (takerFlags() & 1L) != 0L;
    }

    /**
     * isLiquidation
     *
     * @return bit 1 of {@link #takerFlags()}
     */
    public boolean takerFlagsIsLiquidation() {
        return ((takerFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * wasDelayed
     *
     * @return bit 2 of {@link #takerFlags()}
     */
    public boolean takerFlagsWasDelayed() {
        return ((takerFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * 29 reserved bits
     *
     * @return bits 3 through 31 of {@link #takerFlags()}
     */
    public int takerFlagsReserved4To() {
        return (int) ((takerFlags() >>> 3) & 0x1FFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", takerOrderId=").append(takerOrderId());
        builder.append(", totalFilledMantissa=").append(totalFilledMantissa());
        builder.append(", deepestPrice=").append(deepestPrice());
        builder.append(", markPrice=").append(markPrice());
        builder.append(", indexPrice=").append(indexPrice());
        builder.append(", tradeCount=").append(tradeCount());
        builder.append(", takerFlags=").append(takerFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
