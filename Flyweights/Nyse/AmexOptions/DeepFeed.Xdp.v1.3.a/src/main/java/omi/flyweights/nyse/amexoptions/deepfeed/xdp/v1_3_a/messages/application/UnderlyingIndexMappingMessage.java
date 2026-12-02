package omi.flyweights.nyse.amexoptions.deepfeed.xdp.v1_3_a.messages.application;

import omi.flyweights.nyse.amexoptions.deepfeed.xdp.v1_3_a.enums.ExchangeCode;
import omi.flyweights.nyse.amexoptions.deepfeed.xdp.v1_3_a.enums.MarketId;
import omi.flyweights.nyse.amexoptions.deepfeed.xdp.v1_3_a.enums.PriceResolution;
import omi.flyweights.nyse.amexoptions.deepfeed.xdp.v1_3_a.enums.SecurityType;
import omi.flyweights.nyse.amexoptions.deepfeed.xdp.v1_3_a.types.Codec;
import omi.flyweights.nyse.amexoptions.deepfeed.xdp.v1_3_a.types.Flyweight;
import omi.flyweights.nyse.amexoptions.deepfeed.xdp.v1_3_a.types.Message;
import omi.flyweights.nyse.amexoptions.deepfeed.xdp.v1_3_a.types.TextView;

/**
 * Represents the UnderlyingIndexMappingMessage message from the DeepFeed protocol.
 *
 * <p>
 * On system startup, each multicast channel sends all the symbols on its channel. Underlying Index Mapping messages are published first, followed by all Series Index Mapping messages, and for the Complex feed, Complex Symbol Definitions last of all.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnderlyingIndexMappingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Underlying Index Mapping Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #underlyingIndex()} starts, from the message's start.
     */
    public static final int UNDERLYING_INDEX_OFFSET = 0;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #channelId()} starts, from the message's start.
     */
    public static final int CHANNEL_ID_OFFSET = 15;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 16;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 18;

    /**
     * Where {@link #exchangeCode()} starts, from the message's start.
     */
    public static final int EXCHANGE_CODE_OFFSET = 19;

    /**
     * Where {@link #priceScaleCode()} starts, from the message's start.
     */
    public static final int PRICE_SCALE_CODE_OFFSET = 20;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 21;

    /**
     * Where {@link #priceResolution()} starts, from the message's start.
     */
    public static final int PRICE_RESOLUTION_OFFSET = 22;

    private final TextView underlyingSymbolView = new TextView(11, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnderlyingIndexMappingMessage() {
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
     * The unique ID of the symbol in the Series Index message
     *
     * @return the value
     */
    public long underlyingIndex() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Full symbol in NYSE Symbology.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Multicast channel ID of the symbols being provided.
     *
     * @return the value
     */
    public short channelId() {
        return (short) (buffer.getByte(offset + CHANNEL_ID_OFFSET) & 0xFF);
    }

    /**
     * Identifies originating market
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdRaw()}
     */
    public MarketId marketId() {
        return MarketId.get(marketIdRaw());
    }

    /**
     * Identifies originating market
     *
     * @return the value as it was sent
     */
    public int marketIdRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFF;
    }

    /**
     * ID of the Originating System
     *
     * @return the value
     */
    public short systemId() {
        return (short) (buffer.getByte(offset + SYSTEM_ID_OFFSET) & 0xFF);
    }

    /**
     * Exchanges where it is listed
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeCodeRaw()}
     */
    public ExchangeCode exchangeCode() {
        return ExchangeCode.get(exchangeCodeRaw());
    }

    /**
     * Exchanges where it is listed
     *
     * @return the value as it was sent
     */
    public char exchangeCodeRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Price Scale Code for price conversion of the symbol. See Price Formats.
     *
     * @return the value
     */
    public short priceScaleCode() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Type of Security
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * Type of Security
     *
     * @return the value as it was sent
     */
    public char securityTypeRaw() {
        return (char) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price Resolution value
     *
     * @return the value, or null when the protocol declares none for {@link #priceResolutionRaw()}
     */
    public PriceResolution priceResolution() {
        return PriceResolution.get(priceResolutionRaw());
    }

    /**
     * Price Resolution value
     *
     * @return the value as it was sent
     */
    public short priceResolutionRaw() {
        return (short) (buffer.getByte(offset + PRICE_RESOLUTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("underlyingIndex=").append(underlyingIndex());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", channelId=").append(channelId());
        MarketId marketId = marketId();
        if (marketId == null) {
            builder.append(", marketId=").append(marketIdRaw());
        }
        else {
            builder.append(", marketId=").append(marketId.name());
        }
        builder.append(", systemId=").append(systemId());
        ExchangeCode exchangeCode = exchangeCode();
        if (exchangeCode == null) {
            builder.append(", exchangeCode=").append(exchangeCodeRaw());
        }
        else {
            builder.append(", exchangeCode=").append(exchangeCode.name());
        }
        builder.append(", priceScaleCode=").append(priceScaleCode());
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        PriceResolution priceResolution = priceResolution();
        if (priceResolution == null) {
            builder.append(", priceResolution=").append(priceResolutionRaw());
        }
        else {
            builder.append(", priceResolution=").append(priceResolution.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
