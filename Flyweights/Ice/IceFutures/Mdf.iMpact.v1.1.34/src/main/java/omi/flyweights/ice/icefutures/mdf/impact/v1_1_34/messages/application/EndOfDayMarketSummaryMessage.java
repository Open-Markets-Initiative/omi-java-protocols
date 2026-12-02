package omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_34.types.Message;

/**
 * Represents the EndOfDayMarketSummaryMessage message from the Mdf protocol.
 *
 * <p>
 * The message is streamed to client when market is closed and settlement price is available for the current trading day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfDayMarketSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Day Market Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 80;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 4;

    /**
     * Where {@link #blockVolume()} starts, from the message's start.
     */
    public static final int BLOCK_VOLUME_OFFSET = 8;

    /**
     * Where {@link #efsVolume()} starts, from the message's start.
     */
    public static final int EFS_VOLUME_OFFSET = 12;

    /**
     * Where {@link #efpVolume()} starts, from the message's start.
     */
    public static final int EFP_VOLUME_OFFSET = 16;

    /**
     * Where {@link #openingPrice()} starts, from the message's start.
     */
    public static final int OPENING_PRICE_OFFSET = 20;

    /**
     * Where {@link #high()} starts, from the message's start.
     */
    public static final int HIGH_OFFSET = 28;

    /**
     * Where {@link #low()} starts, from the message's start.
     */
    public static final int LOW_OFFSET = 36;

    /**
     * Where {@link #vwap()} starts, from the message's start.
     */
    public static final int VWAP_OFFSET = 44;

    /**
     * Where {@link #settlementPriceWithDealPricePrecision()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_WITH_DEAL_PRICE_PRECISION_OFFSET = 52;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 60;

    /**
     * Where {@link #messageDateTime()} starts, from the message's start.
     */
    public static final int MESSAGE_DATE_TIME_OFFSET = 64;

    /**
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 72;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfDayMarketSummaryMessage() {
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
     * Market Id
     *
     * @return the value
     */
    public int marketId() {
        return Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Electronic trade volume only, excluding block and other volumes.
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Block Volume
     *
     * @return the value
     */
    public int blockVolume() {
        return Codec.getIntBE(buffer, offset + BLOCK_VOLUME_OFFSET);
    }

    /**
     * Efs Volume
     *
     * @return the value
     */
    public int efsVolume() {
        return Codec.getIntBE(buffer, offset + EFS_VOLUME_OFFSET);
    }

    /**
     * Efp Volume
     *
     * @return the value
     */
    public int efpVolume() {
        return Codec.getIntBE(buffer, offset + EFP_VOLUME_OFFSET);
    }

    /**
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long openingPrice() {
        return Codec.getLongBE(buffer, offset + OPENING_PRICE_OFFSET);
    }

    /**
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long high() {
        return Codec.getLongBE(buffer, offset + HIGH_OFFSET);
    }

    /**
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long low() {
        return Codec.getLongBE(buffer, offset + LOW_OFFSET);
    }

    /**
     * Weighted Average Price. DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long vwap() {
        return Codec.getLongBE(buffer, offset + VWAP_OFFSET);
    }

    /**
     * DealPriceDenominator for the market should be applied to get this price.
     *
     * @return the value
     */
    public long settlementPriceWithDealPricePrecision() {
        return Codec.getLongBE(buffer, offset + SETTLEMENT_PRICE_WITH_DEAL_PRICE_PRECISION_OFFSET);
    }

    /**
     * Open Interest
     *
     * @return the value
     */
    public int openInterest() {
        return Codec.getIntBE(buffer, offset + OPEN_INTEREST_OFFSET);
    }

    /**
     * Date time the trade was investigated
     *
     * @return the value
     */
    public long messageDateTime() {
        return Codec.getLongBE(buffer, offset + MESSAGE_DATE_TIME_OFFSET);
    }

    /**
     * SettlePriceDenominator for the market should be applied to get the real settlement price.
     *
     * @return the value
     */
    public long settlementPrice() {
        return Codec.getLongBE(buffer, offset + SETTLEMENT_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", volume=").append(volume());
        builder.append(", blockVolume=").append(blockVolume());
        builder.append(", efsVolume=").append(efsVolume());
        builder.append(", efpVolume=").append(efpVolume());
        builder.append(", openingPrice=").append(openingPrice());
        builder.append(", high=").append(high());
        builder.append(", low=").append(low());
        builder.append(", vwap=").append(vwap());
        builder.append(", settlementPriceWithDealPricePrecision=").append(settlementPriceWithDealPricePrecision());
        builder.append(", openInterest=").append(openInterest());
        builder.append(", messageDateTime=").append(messageDateTime());
        builder.append(", settlementPrice=").append(settlementPrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
