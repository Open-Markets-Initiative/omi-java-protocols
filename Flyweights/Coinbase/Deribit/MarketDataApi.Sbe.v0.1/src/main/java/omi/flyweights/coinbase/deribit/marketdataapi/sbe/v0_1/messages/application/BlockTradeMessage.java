package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.messages.application;

import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.types.Codec;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.types.Flyweight;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.types.Message;

/**
 * Represents the BlockTradeMessage message from the MarketDataApi protocol.
 *
 * <p>
 * BlockTradeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BlockTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Block Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 78;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #blockTradeId()} starts, from the message's start.
     */
    public static final int BLOCK_TRADE_ID_OFFSET = 16;

    /**
     * Where {@link #blockRfqId()} starts, from the message's start.
     */
    public static final int BLOCK_RFQ_ID_OFFSET = 24;

    /**
     * Where {@link #fillQtyMantissa()} starts, from the message's start.
     */
    public static final int FILL_QTY_MANTISSA_OFFSET = 32;

    /**
     * Where {@link #fillPrice()} starts, from the message's start.
     */
    public static final int FILL_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #fillPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_PRICE_DECIMALS = 9;

    /**
     * Where {@link #markPrice()} starts, from the message's start.
     */
    public static final int MARK_PRICE_OFFSET = 48;

    /**
     * The decimal places of {@link #markPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARK_PRICE_DECIMALS = 9;

    /**
     * Where {@link #indexPrice()} starts, from the message's start.
     */
    public static final int INDEX_PRICE_OFFSET = 56;

    /**
     * The decimal places of {@link #indexPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEX_PRICE_DECIMALS = 9;

    /**
     * Where {@link #impliedVolatility()} starts, from the message's start.
     */
    public static final int IMPLIED_VOLATILITY_OFFSET = 64;

    /**
     * Where {@link #takerFlags()} starts, from the message's start.
     */
    public static final int TAKER_FLAGS_OFFSET = 72;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 76;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BlockTradeMessage() {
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
     * matchId
     *
     * @return the value
     */
    public long matchId() {
        return Codec.getLongLE(buffer, offset + MATCH_ID_OFFSET);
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
     * blockTradeId
     *
     * @return the value
     */
    public long blockTradeId() {
        return Codec.getLongLE(buffer, offset + BLOCK_TRADE_ID_OFFSET);
    }

    /**
     * blockRfqId
     *
     * @return the value
     */
    public long blockRfqId() {
        return Codec.getLongLE(buffer, offset + BLOCK_RFQ_ID_OFFSET);
    }

    /**
     * fillQtyMantissa
     *
     * @return the value
     */
    public long fillQtyMantissa() {
        return Codec.getLongLE(buffer, offset + FILL_QTY_MANTISSA_OFFSET);
    }

    /**
     * fillPrice
     *
     * @return the raw integer, the value times ten to the power of FILL_PRICE_DECIMALS
     */
    public long fillPrice() {
        return Codec.getLongLE(buffer, offset + FILL_PRICE_OFFSET);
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
     * impliedVolatility
     *
     * @return the value
     */
    public double impliedVolatility() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + IMPLIED_VOLATILITY_OFFSET));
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
     * 30 reserved bits
     *
     * @return bits 2 through 31 of {@link #takerFlags()}
     */
    public int takerFlagsReserved3To() {
        return (int) ((takerFlags() >>> 2) & 0x3FFFFFFFL);
    }

    /**
     * numberOfLegs
     *
     * @return the value
     */
    public int numberOfLegs() {
        return Codec.getShortLE(buffer, offset + NUMBER_OF_LEGS_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("matchId=").append(matchId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", blockTradeId=").append(blockTradeId());
        builder.append(", blockRfqId=").append(blockRfqId());
        builder.append(", fillQtyMantissa=").append(fillQtyMantissa());
        builder.append(", fillPrice=").append(fillPrice());
        builder.append(", markPrice=").append(markPrice());
        builder.append(", indexPrice=").append(indexPrice());
        builder.append(", impliedVolatility=").append(impliedVolatility());
        builder.append(", takerFlags=").append(takerFlags());
        builder.append(", numberOfLegs=").append(numberOfLegs());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
