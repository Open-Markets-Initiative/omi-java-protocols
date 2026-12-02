package omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Message;

/**
 * Represents the PreOpenPriceIndicatorMessage message from the Mdf protocol.
 *
 * <p>
 * This message contains the estimate of what the opening price could be, based on the orders in the market or previous settlement price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PreOpenPriceIndicatorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Pre Open Price Indicator Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #preOpenPrice()} starts, from the message's start.
     */
    public static final int PRE_OPEN_PRICE_OFFSET = 4;

    /**
     * Where {@link #messageDateTime()} starts, from the message's start.
     */
    public static final int MESSAGE_DATE_TIME_OFFSET = 12;

    /**
     * Where {@link #hasPreOpenVolume()} starts, from the message's start.
     */
    public static final int HAS_PRE_OPEN_VOLUME_OFFSET = 20;

    /**
     * Where {@link #preOpenVolume()} starts, from the message's start.
     */
    public static final int PRE_OPEN_VOLUME_OFFSET = 21;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PreOpenPriceIndicatorMessage() {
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
     * DealPriceDenominator for the market should be applied to get the real price.
     *
     * @return the value
     */
    public long preOpenPrice() {
        return Codec.getLongBE(buffer, offset + PRE_OPEN_PRICE_OFFSET);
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
     * Indicates message contains PreOpenVolume. ‘Y’ or ‘N’
     *
     * @return the character
     */
    public char hasPreOpenVolume() {
        return (char) (buffer.getByte(offset + HAS_PRE_OPEN_VOLUME_OFFSET) & 0xFF);
    }

    /**
     * Indicative volume that would trade at the preOpenPrice
     *
     * @return the value
     */
    public int preOpenVolume() {
        return Codec.getIntBE(buffer, offset + PRE_OPEN_VOLUME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", preOpenPrice=").append(preOpenPrice());
        builder.append(", messageDateTime=").append(messageDateTime());
        builder.append(", hasPreOpenVolume=").append(hasPreOpenVolume());
        builder.append(", preOpenVolume=").append(preOpenVolume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
