package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.messages.application;

import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Codec;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Flyweight;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v1_0.types.Message;

/**
 * Represents the TradeMessage message from the MarketDataApi protocol.
 *
 * <p>
 * TradeMessage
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
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #matchId()} starts, from the message's start.
     */
    public static final int MATCH_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #makerOrderId()} starts, from the message's start.
     */
    public static final int MAKER_ORDER_ID_OFFSET = 16;

    /**
     * Where {@link #fillQtyMantissa()} starts, from the message's start.
     */
    public static final int FILL_QTY_MANTISSA_OFFSET = 24;

    /**
     * Where {@link #fillPrice()} starts, from the message's start.
     */
    public static final int FILL_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #fillPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_PRICE_DECIMALS = 9;

    /**
     * Where {@link #makerFlags()} starts, from the message's start.
     */
    public static final int MAKER_FLAGS_OFFSET = 40;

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
     * makerOrderId
     *
     * @return the value
     */
    public long makerOrderId() {
        return Codec.getLongLE(buffer, offset + MAKER_ORDER_ID_OFFSET);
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
     * TradeFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public int makerFlags() {
        return Codec.getIntLE(buffer, offset + MAKER_FLAGS_OFFSET);
    }

    /**
     * isSell
     *
     * @return bit 0 of {@link #makerFlags()}
     */
    public boolean makerFlagsIsSell() {
        return (makerFlags() & 1L) != 0L;
    }

    /**
     * isLiquidation
     *
     * @return bit 1 of {@link #makerFlags()}
     */
    public boolean makerFlagsIsLiquidation() {
        return ((makerFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * wasDelayed
     *
     * @return bit 2 of {@link #makerFlags()}
     */
    public boolean makerFlagsWasDelayed() {
        return ((makerFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * 29 reserved bits
     *
     * @return bits 3 through 31 of {@link #makerFlags()}
     */
    public int makerFlagsReserved4To() {
        return (int) ((makerFlags() >>> 3) & 0x1FFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("matchId=").append(matchId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", makerOrderId=").append(makerOrderId());
        builder.append(", fillQtyMantissa=").append(fillQtyMantissa());
        builder.append(", fillPrice=").append(fillPrice());
        builder.append(", makerFlags=").append(makerFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
