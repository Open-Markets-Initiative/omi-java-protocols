package omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.messages.application;

import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums.ExchangeCode;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums.MarketId;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums.PriceResolution;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums.RoundLot;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.enums.SecurityType;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.types.Codec;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.types.Flyweight;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.types.Message;
import omi.flyweights.nyse.arcaequities.arcabook.xdp.v1_9_a.types.TextView;

/**
 * Represents the SymbolIndexMappingMessage message from the ArcaBook protocol.
 *
 * <p>
 * This message is sent to Subscribers via TCP/IP or Multicast upon request of the Symbol index mapping. A Binary zero in any field (including ASCII) unless specified represents that the information is not currently available.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolIndexMappingMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Index Mapping Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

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
     * Where {@link #uot()} starts, from the message's start.
     */
    public static final int UOT_OFFSET = 22;

    /**
     * Where {@link #prevClosePrice()} starts, from the message's start.
     */
    public static final int PREV_CLOSE_PRICE_OFFSET = 24;

    /**
     * Where {@link #prevCloseVolume()} starts, from the message's start.
     */
    public static final int PREV_CLOSE_VOLUME_OFFSET = 28;

    /**
     * Where {@link #priceResolution()} starts, from the message's start.
     */
    public static final int PRICE_RESOLUTION_OFFSET = 32;

    /**
     * Where {@link #roundLot()} starts, from the message's start.
     */
    public static final int ROUND_LOT_OFFSET = 33;

    private final TextView symbolView = new TextView(11, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolIndexMappingMessage() {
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
     * This field identifies the numerical representation of the symbol.
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the full symbol in NYSE Symbology. A sequence of characters representing the symbol, padded with NULLs.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * ID of the Originating Market
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdRaw()}
     */
    public MarketId marketId() {
        return MarketId.get(marketIdRaw());
    }

    /**
     * ID of the Originating Market
     *
     * @return the value as it was sent
     */
    public int marketIdRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFF;
    }

    /**
     * ID of the Originating System. This field is not yet applicable to the NYSE &amp; NYSE MKT equities market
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
     * Price scale for price conversion of the symbol.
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
     * Lot Size requirement.
     *
     * @return the value
     */
    public int uot() {
        return Codec.getShortLE(buffer, offset + UOT_OFFSET) & 0xFFFF;
    }

    /**
     * This field contains the previous day's closing price for the security.
     *
     * @return the value
     */
    public long prevClosePrice() {
        return Codec.getIntLE(buffer, offset + PREV_CLOSE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * This field contains the previous day's closing volume for the security.
     *
     * @return the value
     */
    public long prevCloseVolume() {
        return Codec.getIntLE(buffer, offset + PREV_CLOSE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * All Penny, Penny/Nickel, Nickel/Dime
     *
     * @return the value, or null when the protocol declares none for {@link #priceResolutionRaw()}
     */
    public PriceResolution priceResolution() {
        return PriceResolution.get(priceResolutionRaw());
    }

    /**
     * All Penny, Penny/Nickel, Nickel/Dime
     *
     * @return the value as it was sent
     */
    public short priceResolutionRaw() {
        return (short) (buffer.getByte(offset + PRICE_RESOLUTION_OFFSET) & 0xFF);
    }

    /**
     * Round Lot Accepted
     *
     * @return the value, or null when the protocol declares none for {@link #roundLotRaw()}
     */
    public RoundLot roundLot() {
        return RoundLot.get(roundLotRaw());
    }

    /**
     * Round Lot Accepted
     *
     * @return the value as it was sent
     */
    public char roundLotRaw() {
        return (char) (buffer.getByte(offset + ROUND_LOT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolIndex=").append(symbolIndex());
        builder.append(", symbol=").append(symbol());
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
        builder.append(", uot=").append(uot());
        builder.append(", prevClosePrice=").append(prevClosePrice());
        builder.append(", prevCloseVolume=").append(prevCloseVolume());
        PriceResolution priceResolution = priceResolution();
        if (priceResolution == null) {
            builder.append(", priceResolution=").append(priceResolutionRaw());
        }
        else {
            builder.append(", priceResolution=").append(priceResolution.name());
        }
        RoundLot roundLot = roundLot();
        if (roundLot == null) {
            builder.append(", roundLot=").append(roundLotRaw());
        }
        else {
            builder.append(", roundLot=").append(roundLot.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
