package omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Message;

/**
 * Represents the MarketStatisticsMessage message from the Mdf protocol.
 *
 * <p>
 * This is usually sent after a trade or cancelled trade message.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStatisticsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Statistics Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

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
     * Where {@link #high()} starts, from the message's start.
     */
    public static final int HIGH_OFFSET = 20;

    /**
     * Where {@link #low()} starts, from the message's start.
     */
    public static final int LOW_OFFSET = 28;

    /**
     * Where {@link #vwap()} starts, from the message's start.
     */
    public static final int VWAP_OFFSET = 36;

    /**
     * Where {@link #messageDateTime()} starts, from the message's start.
     */
    public static final int MESSAGE_DATE_TIME_OFFSET = 44;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStatisticsMessage() {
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
     * Date time the trade was investigated
     *
     * @return the value
     */
    public long messageDateTime() {
        return Codec.getLongBE(buffer, offset + MESSAGE_DATE_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", volume=").append(volume());
        builder.append(", blockVolume=").append(blockVolume());
        builder.append(", efsVolume=").append(efsVolume());
        builder.append(", efpVolume=").append(efpVolume());
        builder.append(", high=").append(high());
        builder.append(", low=").append(low());
        builder.append(", vwap=").append(vwap());
        builder.append(", messageDateTime=").append(messageDateTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
