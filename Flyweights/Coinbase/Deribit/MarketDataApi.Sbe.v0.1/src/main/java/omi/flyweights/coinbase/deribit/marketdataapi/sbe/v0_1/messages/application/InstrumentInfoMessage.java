package omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.messages.application;

import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.types.Codec;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.types.Flyweight;
import omi.flyweights.coinbase.deribit.marketdataapi.sbe.v0_1.types.Message;

/**
 * Represents the InstrumentInfoMessage message from the MarketDataApi protocol.
 *
 * <p>
 * InstrumentInfoMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentInfoMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Info Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #minSellPrice()} starts, from the message's start.
     */
    public static final int MIN_SELL_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #minSellPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_SELL_PRICE_DECIMALS = 9;

    /**
     * Where {@link #maxBuyPrice()} starts, from the message's start.
     */
    public static final int MAX_BUY_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #maxBuyPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_BUY_PRICE_DECIMALS = 9;

    /**
     * Where {@link #indexPrice()} starts, from the message's start.
     */
    public static final int INDEX_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #indexPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDEX_PRICE_DECIMALS = 9;

    /**
     * Where {@link #markPrice()} starts, from the message's start.
     */
    public static final int MARK_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #markPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MARK_PRICE_DECIMALS = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentInfoMessage() {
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
     * minSellPrice
     *
     * @return the raw integer, the value times ten to the power of MIN_SELL_PRICE_DECIMALS
     */
    public long minSellPrice() {
        return Codec.getLongLE(buffer, offset + MIN_SELL_PRICE_OFFSET);
    }

    /**
     * maxBuyPrice
     *
     * @return the raw integer, the value times ten to the power of MAX_BUY_PRICE_DECIMALS
     */
    public long maxBuyPrice() {
        return Codec.getLongLE(buffer, offset + MAX_BUY_PRICE_OFFSET);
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
     * markPrice
     *
     * @return the raw integer, the value times ten to the power of MARK_PRICE_DECIMALS
     */
    public long markPrice() {
        return Codec.getLongLE(buffer, offset + MARK_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", minSellPrice=").append(minSellPrice());
        builder.append(", maxBuyPrice=").append(maxBuyPrice());
        builder.append(", indexPrice=").append(indexPrice());
        builder.append(", markPrice=").append(markPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
