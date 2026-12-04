package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.messages.application;

import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums.TypeOfPrice;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Codec;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Flyweight;
import omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.types.Message;

/**
 * Represents the PriceUpdateMessage message from the MarketData protocol.
 *
 * <p>
 * A Price Update message updates the statistics of an instrument without carrying a new trade.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PriceUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Price Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 4;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 12;

    /**
     * Where {@link #highestPrice()} starts, from the message's start.
     */
    public static final int HIGHEST_PRICE_OFFSET = 16;

    /**
     * Where {@link #lowestPrice()} starts, from the message's start.
     */
    public static final int LOWEST_PRICE_OFFSET = 20;

    /**
     * Where {@link #variationLastPrice()} starts, from the message's start.
     */
    public static final int VARIATION_LAST_PRICE_OFFSET = 24;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 28;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 32;

    /**
     * Where {@link #typeOfPrice()} starts, from the message's start.
     */
    public static final int TYPE_OF_PRICE_OFFSET = 34;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 38;

    /**
     * Where {@link #variationScaleCode()} starts, from the message's start.
     */
    public static final int VARIATION_SCALE_CODE_OFFSET = 39;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PriceUpdateMessage() {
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
     * UTP-MD proprietary identification of the instrument
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntBE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the message generation time
     *
     * @return the value
     */
    public long sourceTime() {
        return Codec.getIntBE(buffer, offset + SOURCE_TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price of the trade (To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Highest Price traded during the day(To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long highestPrice() {
        return Codec.getIntBE(buffer, offset + HIGHEST_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Lowest Price traded during the day(To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long lowestPrice() {
        return Codec.getIntBE(buffer, offset + LOWEST_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Percentage variation of today’s price/last reference price(To be calculated with the VariationScaleCode)
     *
     * @return the value
     */
    public int variationLastPrice() {
        return Codec.getIntBE(buffer, offset + VARIATION_LAST_PRICE_OFFSET);
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value
     */
    public long systemId() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds to be combined with SourceTime
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
    }

    /**
     * Market- Code identifying the type of price that is updated
     *
     * @return the value, or null when the protocol declares none for {@link #typeOfPriceRaw()}
     */
    public TypeOfPrice typeOfPrice() {
        return TypeOfPrice.get(typeOfPriceRaw());
    }

    /**
     * Market- Code identifying the type of price that is updated
     *
     * @return the value as it was sent
     */
    public int typeOfPriceRaw() {
        return Codec.getShortBE(buffer, offset + TYPE_OF_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * To be combined with IMPrice
     *
     * @return the value
     */
    public short priceScaleCode() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * To be combined with Variation
     *
     * @return the value
     */
    public short variationScaleCode() {
        return (short) (buffer.getByte(offset + VARIATION_SCALE_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", price=").append(price());
        builder.append(", highestPrice=").append(highestPrice());
        builder.append(", lowestPrice=").append(lowestPrice());
        builder.append(", variationLastPrice=").append(variationLastPrice());
        builder.append(", systemId=").append(systemId());
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        TypeOfPrice typeOfPrice = typeOfPrice();
        if (typeOfPrice == null) {
            builder.append(", typeOfPrice=").append(typeOfPriceRaw());
        }
        else {
            builder.append(", typeOfPrice=").append(typeOfPrice.name());
        }
        builder.append(", priceScaleCode=").append(priceScaleCode());
        builder.append(", variationScaleCode=").append(variationScaleCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
