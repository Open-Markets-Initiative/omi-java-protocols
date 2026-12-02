package omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.messages.application;

import omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.enums.EthEligible;
import omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.enums.ExchangeCode;
import omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.enums.LateCloseEligible;
import omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.enums.MarketId;
import omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.enums.PriceResolution;
import omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.enums.PriceScaleCode;
import omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.enums.RoundLot;
import omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.enums.SecurityType;
import omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.types.Codec;
import omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.types.Flyweight;
import omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.types.Message;
import omi.flyweights.nyse.texasequities.imbalancesfeed.pillar.v2_2_o.types.TextView;

/**
 * Represents the SymbolIndexMappingMessage message from the ImbalancesFeed protocol.
 *
 * <p>
 * This message is published over the real-time data channels at system startup or in the context of a refresh sequence after a Matching Engine or Pillar Publisher failover. It provides referential data for a single specified symbol.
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
    public static final int BYTE_LENGTH = 40;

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
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 22;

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

    /**
     * Where {@link #mpv()} starts, from the message's start.
     */
    public static final int MPV_OFFSET = 34;

    /**
     * Where {@link #unitOfTrade()} starts, from the message's start.
     */
    public static final int UNIT_OF_TRADE_OFFSET = 36;

    /**
     * Where {@link #lateCloseEligible()} starts, from the message's start.
     */
    public static final int LATE_CLOSE_ELIGIBLE_OFFSET = 38;

    /**
     * Where {@link #ethEligible()} starts, from the message's start.
     */
    public static final int ETH_ELIGIBLE_OFFSET = 39;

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
     * The ID of the symbol in the Symbol Index msg
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Null-terminated ASCII symbol in NYSE Symbology.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * ID of the Originating Market.
     *
     * @return the value, or null when the protocol declares none for {@link #marketIdRaw()}
     */
    public MarketId marketId() {
        return MarketId.get(marketIdRaw());
    }

    /**
     * ID of the Originating Market.
     *
     * @return the value as it was sent
     */
    public int marketIdRaw() {
        return Codec.getShortLE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFF;
    }

    /**
     * ID of the TXN for the symbol.
     *
     * @return the value
     */
    public short systemId() {
        return (short) (buffer.getByte(offset + SYSTEM_ID_OFFSET) & 0xFF);
    }

    /**
     * For listed equity markets, the market where this symbol is listed.
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeCodeRaw()}
     */
    public ExchangeCode exchangeCode() {
        return ExchangeCode.get(exchangeCodeRaw());
    }

    /**
     * For listed equity markets, the market where this symbol is listed.
     *
     * @return the value as it was sent
     */
    public char exchangeCodeRaw() {
        return (char) (buffer.getByte(offset + EXCHANGE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Specifies placement of the decimal point in price fields for this security on the Pillar equity markets. See Prices: 6 - low priced securities, 4 - medium priced securities, 3 - high priced securities.
     *
     * @return the value, or null when the protocol declares none for {@link #priceScaleCodeRaw()}
     */
    public PriceScaleCode priceScaleCode() {
        return PriceScaleCode.get(priceScaleCodeRaw());
    }

    /**
     * Specifies placement of the decimal point in price fields for this security on the Pillar equity markets. See Prices: 6 - low priced securities, 4 - medium priced securities, 3 - high priced securities.
     *
     * @return the value as it was sent
     */
    public short priceScaleCodeRaw() {
        return (short) (buffer.getByte(offset + PRICE_SCALE_CODE_OFFSET) & 0xFF);
    }

    /**
     * Type of Security used by Pillar markets.
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * Type of Security used by Pillar markets.
     *
     * @return the value as it was sent
     */
    public char securityTypeRaw() {
        return (char) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Round lot size in shares for this security on the Pillar equity markets.
     *
     * @return the value
     */
    public int lotSize() {
        return Codec.getShortLE(buffer, offset + LOT_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * The previous day's closing price for this security.
     *
     * @return the value
     */
    public long prevClosePrice() {
        return Codec.getIntLE(buffer, offset + PREV_CLOSE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The previous day's closing volume for the security.
     *
     * @return the value
     */
    public long prevCloseVolume() {
        return Codec.getIntLE(buffer, offset + PREV_CLOSE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price increment for the Outright series for the underlying symbol: 0 - All Penny, 1 - Penny/Nickel, 5 - Nickel/Dime.
     *
     * @return the value, or null when the protocol declares none for {@link #priceResolutionRaw()}
     */
    public PriceResolution priceResolution() {
        return PriceResolution.get(priceResolutionRaw());
    }

    /**
     * The price increment for the Outright series for the underlying symbol: 0 - All Penny, 1 - Penny/Nickel, 5 - Nickel/Dime.
     *
     * @return the value as it was sent
     */
    public short priceResolutionRaw() {
        return (short) (buffer.getByte(offset + PRICE_RESOLUTION_OFFSET) & 0xFF);
    }

    /**
     * Round Lots Accepted for this security on the Pillar equity markets: Y - Yes, N - No.
     *
     * @return the value, or null when the protocol declares none for {@link #roundLotRaw()}
     */
    public RoundLot roundLot() {
        return RoundLot.get(roundLotRaw());
    }

    /**
     * Round Lots Accepted for this security on the Pillar equity markets: Y - Yes, N - No.
     *
     * @return the value as it was sent
     */
    public char roundLotRaw() {
        return (char) (buffer.getByte(offset + ROUND_LOT_OFFSET) & 0xFF);
    }

    /**
     * The minimum trade price increment for this security on the Pillar equity markets, in 100ths of a cent. Typically 1, or $0.0001, but for some Tick Pilot stocks, can be 500, or $0.05.
     *
     * @return the value
     */
    public int mpv() {
        return Codec.getShortLE(buffer, offset + MPV_OFFSET) & 0xFFFF;
    }

    /**
     * The Unit of Trade in shares for this security on the Pillar equity markets. Valid values are 1, 10, 50 and 100.
     *
     * @return the value
     */
    public int unitOfTrade() {
        return Codec.getShortLE(buffer, offset + UNIT_OF_TRADE_OFFSET) & 0xFFFF;
    }

    /**
     * The Outright series for the underlying symbol is eligible for a later Core session close: 0 - Not eligible, 1 - Eligible.
     *
     * @return the value, or null when the protocol declares none for {@link #lateCloseEligibleRaw()}
     */
    public LateCloseEligible lateCloseEligible() {
        return LateCloseEligible.get(lateCloseEligibleRaw());
    }

    /**
     * The Outright series for the underlying symbol is eligible for a later Core session close: 0 - Not eligible, 1 - Eligible.
     *
     * @return the value as it was sent
     */
    public short lateCloseEligibleRaw() {
        return (short) (buffer.getByte(offset + LATE_CLOSE_ELIGIBLE_OFFSET) & 0xFF);
    }

    /**
     * The Outright series for the underlying symbol is eligible for Extended Trading Sessions: 0 - Not eligible, 1 - Eligible.
     *
     * @return the value, or null when the protocol declares none for {@link #ethEligibleRaw()}
     */
    public EthEligible ethEligible() {
        return EthEligible.get(ethEligibleRaw());
    }

    /**
     * The Outright series for the underlying symbol is eligible for Extended Trading Sessions: 0 - Not eligible, 1 - Eligible.
     *
     * @return the value as it was sent
     */
    public short ethEligibleRaw() {
        return (short) (buffer.getByte(offset + ETH_ELIGIBLE_OFFSET) & 0xFF);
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
        PriceScaleCode priceScaleCode = priceScaleCode();
        if (priceScaleCode == null) {
            builder.append(", priceScaleCode=").append(priceScaleCodeRaw());
        }
        else {
            builder.append(", priceScaleCode=").append(priceScaleCode.name());
        }
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        builder.append(", lotSize=").append(lotSize());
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
        builder.append(", mpv=").append(mpv());
        builder.append(", unitOfTrade=").append(unitOfTrade());
        LateCloseEligible lateCloseEligible = lateCloseEligible();
        if (lateCloseEligible == null) {
            builder.append(", lateCloseEligible=").append(lateCloseEligibleRaw());
        }
        else {
            builder.append(", lateCloseEligible=").append(lateCloseEligible.name());
        }
        EthEligible ethEligible = ethEligible();
        if (ethEligible == null) {
            builder.append(", ethEligible=").append(ethEligibleRaw());
        }
        else {
            builder.append(", ethEligible=").append(ethEligible.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
