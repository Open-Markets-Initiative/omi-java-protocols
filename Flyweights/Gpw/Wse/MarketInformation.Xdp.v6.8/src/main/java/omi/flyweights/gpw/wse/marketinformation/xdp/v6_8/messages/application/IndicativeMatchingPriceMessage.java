package omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.messages.application;

import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums.SystemId;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.types.Codec;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.types.Flyweight;
import omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.types.Message;

/**
 * Represents the IndicativeMatchingPriceMessage message from the MarketInformation protocol.
 *
 * <p>
 * The Indicative matching price message indicates an instrument's theoretical opening price (also known as an indicative opening price):  An IMP-message is sent if the indicative matching price or – volume varies
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IndicativeMatchingPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Indicative Matching Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #sourceSeqNum()} starts, from the message's start.
     */
    public static final int SOURCE_SEQ_NUM_OFFSET = 4;

    /**
     * Where {@link #sourceTime()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_OFFSET = 8;

    /**
     * Where {@link #imPrice()} starts, from the message's start.
     */
    public static final int IM_PRICE_OFFSET = 12;

    /**
     * Where {@link #variation()} starts, from the message's start.
     */
    public static final int VARIATION_OFFSET = 16;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 20;

    /**
     * Where {@link #sourceTimeMicroSecs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_MICRO_SECS_OFFSET = 24;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 26;

    /**
     * Where {@link #variationScaleCode()} starts, from the message's start.
     */
    public static final int VARIATION_SCALE_CODE_OFFSET = 27;

    /**
     * Where {@link #imVolume()} starts, from the message's start.
     */
    public static final int IM_VOLUME_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IndicativeMatchingPriceMessage() {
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
     * This field specifies the sequence number assigned by the source system to this message
     *
     * @return the value
     */
    public long sourceSeqNum() {
        return Codec.getIntBE(buffer, offset + SOURCE_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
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
     * Indicative Matching Price: Price at which transaction on a security would occur if Opening occurred at this moment (To be calculated with the PriceScaleCode)
     *
     * @return the value
     */
    public long imPrice() {
        return Codec.getIntBE(buffer, offset + IM_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Percentage variation of the last IMP against the previous day's reference price for the stock concerned, ie the last known (signed) price can be the last adjusted closing price or the last price indication (valuation trade).(To be calculated with the VariationScaleCode)
     *
     * @return the value
     */
    public int variation() {
        return Codec.getIntBE(buffer, offset + VARIATION_OFFSET);
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value, or null when the protocol declares none for {@link #systemIdRaw()}
     */
    public SystemId systemId() {
        return SystemId.get(systemIdRaw());
    }

    /**
     * The ID of the originating Exchange/System of the message
     *
     * @return the value as it was sent
     */
    public long systemIdRaw() {
        return Codec.getIntBE(buffer, offset + SYSTEM_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of micro seconds
     *
     * @return the value
     */
    public int sourceTimeMicroSecs() {
        return Codec.getShortBE(buffer, offset + SOURCE_TIME_MICRO_SECS_OFFSET) & 0xFFFF;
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

    /**
     * Indicative Matching Volume: Volume that would be exchanged if Auction occurred at this moment
     *
     * @return the value
     */
    public long imVolume() {
        return Codec.getIntBE(buffer, offset + IM_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", sourceSeqNum=").append(sourceSeqNum());
        builder.append(", sourceTime=").append(sourceTime());
        builder.append(", imPrice=").append(imPrice());
        builder.append(", variation=").append(variation());
        SystemId systemId = systemId();
        if (systemId == null) {
            builder.append(", systemId=").append(systemIdRaw());
        }
        else {
            builder.append(", systemId=").append(systemId.name());
        }
        builder.append(", sourceTimeMicroSecs=").append(sourceTimeMicroSecs());
        builder.append(", priceScaleCode=").append(priceScaleCode());
        builder.append(", variationScaleCode=").append(variationScaleCode());
        builder.append(", imVolume=").append(imVolume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
