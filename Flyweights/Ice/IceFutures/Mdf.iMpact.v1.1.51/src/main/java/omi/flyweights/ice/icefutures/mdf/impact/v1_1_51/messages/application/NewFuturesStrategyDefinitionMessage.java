package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.AllowOptions;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.AllowsImplied;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.ExchangeSilo;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.GtAllowed;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.HedgeOnly;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.IsBlockOnly;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.IsTradable;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.LegDealSuppressed;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.MarketTypeId;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.MifidRegulatedMarket;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.SecuritySubType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.TestMarketIndicator;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.TradingStatus;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.groups.ExtraLegDefinitionEntry;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.groups.ExtraLegDefinitionList;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.groups.LegDefinitionEntry;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.groups.LegDefinitionList;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.DecodeException;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Message;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.TextView;

/**
 * Represents the NewFuturesStrategyDefinitionMessage message from the Mdf protocol.
 *
 * <p>
 * New Futures Strategy Definition messages will be sent out when new UDS markets for futures are created.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewFuturesStrategyDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Futures Strategy Definition Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 570;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #futuresContractSymbol()} starts, from the message's start.
     */
    public static final int FUTURES_CONTRACT_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 74;

    /**
     * Where {@link #orderPriceDenominator()} starts, from the message's start.
     */
    public static final int ORDER_PRICE_DENOMINATOR_OFFSET = 75;

    /**
     * Where {@link #incrementPrice()} starts, from the message's start.
     */
    public static final int INCREMENT_PRICE_OFFSET = 76;

    /**
     * Where {@link #incrementQty()} starts, from the message's start.
     */
    public static final int INCREMENT_QTY_OFFSET = 80;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 84;

    /**
     * Where {@link #numberOfLegDefinitions()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEG_DEFINITIONS_OFFSET = 88;

    /**
     * Where {@link #legDefinition()} starts, from the message's start.
     */
    public static final int LEG_DEFINITION_OFFSET = 89;

    private final TextView futuresContractSymbolView = new TextView(70, (byte) '\u0000', false, true);

    private final TextView strategySymbolView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView marketDescView = new TextView(120, (byte) '\u0000', false, true);

    private final TextView clearedAliasView = new TextView(15, (byte) '\u0000', false, true);

    private final TextView productNameView = new TextView(62, (byte) '\u0000', false, true);

    private final TextView hubAliasView = new TextView(80, (byte) '\u0000', false, true);

    private final TextView stripNameView = new TextView(39, (byte) '\u0000', false, true);

    private final TextView micCodeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView underlyingIsinView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView unitOfMeasureView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(20, (byte) '\u0000', false, true);

    private final LegDefinitionList legDefinitionList = new LegDefinitionList();

    private final ExtraLegDefinitionList extraLegDefinitionList = new ExtraLegDefinitionList();

    private int legDefinitionStart;

    private int legDefinitionCount;

    private int legDefinitionStride;

    private int legDefinitionEnd;

    private int extraLegDefinitionStart;

    private int extraLegDefinitionCount;

    private int extraLegDefinitionStride;

    private int extraLegDefinitionEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewFuturesStrategyDefinitionMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = LEG_DEFINITION_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = numberOfLegDefinitions();
        if (count < 0) {
            throw new DecodeException("New Futures Strategy Definition Message counts " + count + " Leg Definition entries");
        }
        stride = LegDefinitionEntry.BYTE_LENGTH;
        legDefinitionStart = (int) at;
        legDefinitionCount = (int) count;
        legDefinitionStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        legDefinitionEnd = (int) at;

        at = legDefinitionEnd + 427;
        if (end - offset < at) {
            return (int) at;
        }
        count = numberOfExtraLegDefinitions();
        if (count < 0) {
            throw new DecodeException("New Futures Strategy Definition Message counts " + count + " Extra Leg Definition entries");
        }
        stride = ExtraLegDefinitionEntry.BYTE_LENGTH;
        extraLegDefinitionStart = (int) at;
        extraLegDefinitionCount = (int) count;
        extraLegDefinitionStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        extraLegDefinitionEnd = (int) at;

        return (int) Math.min(at + 54, Integer.MAX_VALUE);
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Futures Contract Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView futuresContractSymbol() {
        return futuresContractSymbolView.wrap(buffer, offset + FUTURES_CONTRACT_SYMBOL_OFFSET);
    }

    /**
     * See Appendix A on the trading status codes
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * See Appendix A on the trading status codes
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Denominator for the order price fields in this market.
     *
     * @return the character
     */
    public char orderPriceDenominator() {
        return (char) (buffer.getByte(offset + ORDER_PRICE_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * Minimum increment premium price for this market. OrderPriceDenominator should be applied to this field.
     *
     * @return the value
     */
    public int incrementPrice() {
        return Codec.getIntBE(buffer, offset + INCREMENT_PRICE_OFFSET);
    }

    /**
     * Minimum increment quantity for this market
     *
     * @return the value
     */
    public int incrementQty() {
        return Codec.getIntBE(buffer, offset + INCREMENT_QTY_OFFSET);
    }

    /**
     * Minimum quantity for this market
     *
     * @return the value
     */
    public int minQty() {
        return Codec.getIntBE(buffer, offset + MIN_QTY_OFFSET);
    }

    /**
     * Number of strategy leg definitions. The leg info
     *
     * @return the value
     */
    public byte numberOfLegDefinitions() {
        return buffer.getByte(offset + NUMBER_OF_LEG_DEFINITIONS_OFFSET);
    }

    /**
     * Contains the Strategy Code for defined market where applicable. See Appendix E for list of codes.
     *
     * @return the value, or null when the protocol declares none for {@link #securitySubTypeRaw()}
     */
    public SecuritySubType securitySubType() {
        return SecuritySubType.get(securitySubTypeRaw());
    }

    /**
     * Contains the Strategy Code for defined market where applicable. See Appendix E for list of codes.
     *
     * @return the value as it was sent
     */
    public short securitySubTypeRaw() {
        return Codec.getShortBE(buffer, offset + offsetOfSecuritySubType());
    }

    private int offsetOfSecuritySubType() {
        return legDefinitionEnd;
    }

    /**
     * Indicates if Market is only tradable via ICE Block Trade. This also means the screen trading is not allowed for the market. ‘Y’ or ‘N’
     *
     * @return the value, or null when the protocol declares none for {@link #isBlockOnlyRaw()}
     */
    public IsBlockOnly isBlockOnly() {
        return IsBlockOnly.get(isBlockOnlyRaw());
    }

    /**
     * Indicates if Market is only tradable via ICE Block Trade. This also means the screen trading is not allowed for the market. ‘Y’ or ‘N’
     *
     * @return the value as it was sent
     */
    public char isBlockOnlyRaw() {
        return (char) (buffer.getByte(offset + offsetOfIsBlockOnly()) & 0xFF);
    }

    private int offsetOfIsBlockOnly() {
        return legDefinitionEnd + 2;
    }

    /**
     * Strategy Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView strategySymbol() {
        return strategySymbolView.wrap(buffer, offset + offsetOfStrategySymbol());
    }

    private int offsetOfStrategySymbol() {
        return legDefinitionEnd + 3;
    }

    /**
     * Indicates if GTC is allowed in the market. ‘Y’ or ‘N’
     *
     * @return the value, or null when the protocol declares none for {@link #gtAllowedRaw()}
     */
    public GtAllowed gtAllowed() {
        return GtAllowed.get(gtAllowedRaw());
    }

    /**
     * Indicates if GTC is allowed in the market. ‘Y’ or ‘N’
     *
     * @return the value as it was sent
     */
    public char gtAllowedRaw() {
        return (char) (buffer.getByte(offset + offsetOfGtAllowed()) & 0xFF);
    }

    private int offsetOfGtAllowed() {
        return legDefinitionEnd + 21;
    }

    /**
     * Indicates MIFID-II market. ‘Y’ or ‘N’
     *
     * @return the value, or null when the protocol declares none for {@link #mifidRegulatedMarketRaw()}
     */
    public MifidRegulatedMarket mifidRegulatedMarket() {
        return MifidRegulatedMarket.get(mifidRegulatedMarketRaw());
    }

    /**
     * Indicates MIFID-II market. ‘Y’ or ‘N’
     *
     * @return the value as it was sent
     */
    public char mifidRegulatedMarketRaw() {
        return (char) (buffer.getByte(offset + offsetOfMifidRegulatedMarket()) & 0xFF);
    }

    private int offsetOfMifidRegulatedMarket() {
        return legDefinitionEnd + 26;
    }

    /**
     * Description of the market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketDesc() {
        return marketDescView.wrap(buffer, offset + offsetOfMarketDesc());
    }

    private int offsetOfMarketDesc() {
        return legDefinitionEnd + 27;
    }

    /**
     * 4 digit year
     *
     * @return the value
     */
    public short maturityYear() {
        return Codec.getShortBE(buffer, offset + offsetOfMaturityYear());
    }

    private int offsetOfMaturityYear() {
        return legDefinitionEnd + 147;
    }

    /**
     * Month range 1-12
     *
     * @return the value
     */
    public short maturityMonth() {
        return Codec.getShortBE(buffer, offset + offsetOfMaturityMonth());
    }

    private int offsetOfMaturityMonth() {
        return legDefinitionEnd + 149;
    }

    /**
     * Maturity Day
     *
     * @return the value
     */
    public short maturityDay() {
        return Codec.getShortBE(buffer, offset + offsetOfMaturityDay());
    }

    private int offsetOfMaturityDay() {
        return legDefinitionEnd + 151;
    }

    /**
     * Denominator for the deal price fields in the market. For most markets, this is the same as OrderPriceDenominator. However, it could be different for some crack or spread markets.
     *
     * @return the character
     */
    public char dealPriceDenominator() {
        return (char) (buffer.getByte(offset + offsetOfDealPriceDenominator()) & 0xFF);
    }

    private int offsetOfDealPriceDenominator() {
        return legDefinitionEnd + 153;
    }

    /**
     * The quantity in unit of measurement per lot. For example, it is 1000 barrels per lot for Brent.
     *
     * @return the value
     */
    public int unitQuantity() {
        return Codec.getIntBE(buffer, offset + offsetOfUnitQuantity());
    }

    private int offsetOfUnitQuantity() {
        return legDefinitionEnd + 154;
    }

    /**
     * Only used for OffExchangeIncrementOptionPrice.
     *
     * @return the character
     */
    public char numDecimalsOptionsPrice() {
        return (char) (buffer.getByte(offset + offsetOfNumDecimalsOptionsPrice()) & 0xFF);
    }

    private int offsetOfNumDecimalsOptionsPrice() {
        return legDefinitionEnd + 158;
    }

    /**
     * Indicate if the market supports option markets, ‘Y’ or ‘N’
     *
     * @return the value, or null when the protocol declares none for {@link #allowOptionsRaw()}
     */
    public AllowOptions allowOptions() {
        return AllowOptions.get(allowOptionsRaw());
    }

    /**
     * Indicate if the market supports option markets, ‘Y’ or ‘N’
     *
     * @return the value as it was sent
     */
    public char allowOptionsRaw() {
        return (char) (buffer.getByte(offset + offsetOfAllowOptions()) & 0xFF);
    }

    private int offsetOfAllowOptions() {
        return legDefinitionEnd + 159;
    }

    /**
     * Clearing limit admin related
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearedAlias() {
        return clearedAliasView.wrap(buffer, offset + offsetOfClearedAlias());
    }

    private int offsetOfClearedAlias() {
        return legDefinitionEnd + 160;
    }

    /**
     * Allows Implied
     *
     * @return the value, or null when the protocol declares none for {@link #allowsImpliedRaw()}
     */
    public AllowsImplied allowsImplied() {
        return AllowsImplied.get(allowsImpliedRaw());
    }

    /**
     * Allows Implied
     *
     * @return the value as it was sent
     */
    public char allowsImpliedRaw() {
        return (char) (buffer.getByte(offset + offsetOfAllowsImplied()) & 0xFF);
    }

    private int offsetOfAllowsImplied() {
        return legDefinitionEnd + 175;
    }

    /**
     * Minimum Price, OrderPriceDenominator should be applied to this field
     *
     * @return the value
     */
    public long minPrice() {
        return Codec.getLongBE(buffer, offset + offsetOfMinPrice());
    }

    private int offsetOfMinPrice() {
        return legDefinitionEnd + 176;
    }

    /**
     * Maximum Price, OrderPriceDenominator should be applied to this field
     *
     * @return the value
     */
    public long maxPrice() {
        return Codec.getLongBE(buffer, offset + offsetOfMaxPrice());
    }

    private int offsetOfMaxPrice() {
        return legDefinitionEnd + 184;
    }

    /**
     * Name of the product that the contract/market is under
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productName() {
        return productNameView.wrap(buffer, offset + offsetOfProductName());
    }

    private int offsetOfProductName() {
        return legDefinitionEnd + 192;
    }

    /**
     * Alias of the hub for the contract/market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView hubAlias() {
        return hubAliasView.wrap(buffer, offset + offsetOfHubAlias());
    }

    private int offsetOfHubAlias() {
        return legDefinitionEnd + 254;
    }

    /**
     * Name of the strip for the contract/market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stripName() {
        return stripNameView.wrap(buffer, offset + offsetOfStripName());
    }

    private int offsetOfStripName() {
        return legDefinitionEnd + 334;
    }

    /**
     * Indicate if the contract is tradable. ‘Y’ or ‘N’.
     *
     * @return the value, or null when the protocol declares none for {@link #isTradableRaw()}
     */
    public IsTradable isTradable() {
        return IsTradable.get(isTradableRaw());
    }

    /**
     * Indicate if the contract is tradable. ‘Y’ or ‘N’.
     *
     * @return the value as it was sent
     */
    public char isTradableRaw() {
        return (char) (buffer.getByte(offset + offsetOfIsTradable()) & 0xFF);
    }

    private int offsetOfIsTradable() {
        return legDefinitionEnd + 373;
    }

    /**
     * Denominator for the settlement price fields in the market. For most markets, this is the same as DealPriceDenominator.
     *
     * @return the character
     */
    public char settlePriceDenominator() {
        return (char) (buffer.getByte(offset + offsetOfSettlePriceDenominator()) & 0xFF);
    }

    private int offsetOfSettlePriceDenominator() {
        return legDefinitionEnd + 374;
    }

    /**
     * Market Identifier Code for the market.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView micCode() {
        return micCodeView.wrap(buffer, offset + offsetOfMicCode());
    }

    /**
     * Market Identifier Code for the market.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micCodeRaw() {
        return (Codec.getIntBE(buffer, offset + offsetOfMicCode()) & 0xFFFFFFFFL);
    }

    private int offsetOfMicCode() {
        return legDefinitionEnd + 375;
    }

    /**
     * Denominator for UnitQuantity. This field will be ‘0’ for most of the markets.
     *
     * @return the character
     */
    public char unitQtyDenominator() {
        return (char) (buffer.getByte(offset + offsetOfUnitQtyDenominator()) & 0xFF);
    }

    private int offsetOfUnitQtyDenominator() {
        return legDefinitionEnd + 379;
    }

    /**
     * Indicate if the contract is for hedge only. ‘Y’ or ‘N’.
     *
     * @return the value, or null when the protocol declares none for {@link #hedgeOnlyRaw()}
     */
    public HedgeOnly hedgeOnly() {
        return HedgeOnly.get(hedgeOnlyRaw());
    }

    /**
     * Indicate if the contract is for hedge only. ‘Y’ or ‘N’.
     *
     * @return the value as it was sent
     */
    public char hedgeOnlyRaw() {
        return (char) (buffer.getByte(offset + offsetOfHedgeOnly()) & 0xFF);
    }

    private int offsetOfHedgeOnly() {
        return legDefinitionEnd + 380;
    }

    /**
     * Exchange silo code for the market.
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeSiloRaw()}
     */
    public ExchangeSilo exchangeSilo() {
        return ExchangeSilo.get(exchangeSiloRaw());
    }

    /**
     * Exchange silo code for the market.
     *
     * @return the value as it was sent
     */
    public char exchangeSiloRaw() {
        return (char) (buffer.getByte(offset + offsetOfExchangeSilo()) & 0xFF);
    }

    private int offsetOfExchangeSilo() {
        return legDefinitionEnd + 381;
    }

    /**
     * Denominator for OffExchangeIncrementQty.
     *
     * @return the character
     */
    public char offExchangeIncrementQtyDenominator() {
        return (char) (buffer.getByte(offset + offsetOfOffExchangeIncrementQtyDenominator()) & 0xFF);
    }

    private int offsetOfOffExchangeIncrementQtyDenominator() {
        return legDefinitionEnd + 382;
    }

    /**
     * Off exchange increment qty. OffExchangeIncrementQtyDenominator should be applied to this field.
     *
     * @return the value
     */
    public int offExchangeIncrementQty() {
        return Codec.getIntBE(buffer, offset + offsetOfOffExchangeIncrementQty());
    }

    private int offsetOfOffExchangeIncrementQty() {
        return legDefinitionEnd + 383;
    }

    /**
     * Off exchange increment price.
     *
     * @return the value
     */
    public int offExchangeIncrementPrice() {
        return Codec.getIntBE(buffer, offset + offsetOfOffExchangeIncrementPrice());
    }

    private int offsetOfOffExchangeIncrementPrice() {
        return legDefinitionEnd + 387;
    }

    /**
     * Off exchange options increment price. NumDecimalsOptionsPrice should be applied to this field
     *
     * @return the value
     */
    public int offExchangeIncrementOptionPrice() {
        return Codec.getIntBE(buffer, offset + offsetOfOffExchangeIncrementOptionPrice());
    }

    private int offsetOfOffExchangeIncrementOptionPrice() {
        return legDefinitionEnd + 391;
    }

    /**
     * ID of the product that the contract/market is under.
     *
     * @return the value
     */
    public int productId() {
        return Codec.getIntBE(buffer, offset + offsetOfProductId());
    }

    private int offsetOfProductId() {
        return legDefinitionEnd + 395;
    }

    /**
     * ID of the hub for the contract/market
     *
     * @return the value
     */
    public int hubId() {
        return Codec.getIntBE(buffer, offset + offsetOfHubId());
    }

    private int offsetOfHubId() {
        return legDefinitionEnd + 399;
    }

    /**
     * StripID
     *
     * @return the value
     */
    public int stripId() {
        return Codec.getIntBE(buffer, offset + offsetOfStripId());
    }

    private int offsetOfStripId() {
        return legDefinitionEnd + 403;
    }

    /**
     * The ISIN of the security this market is associated with. This is currently only populated for Liffe Equity markets.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIsin() {
        return underlyingIsinView.wrap(buffer, offset + offsetOfUnderlyingIsin());
    }

    private int offsetOfUnderlyingIsin() {
        return legDefinitionEnd + 407;
    }

    /**
     * Indicates Test Market. ‘Y’ or ‘N’
     *
     * @return the value, or null when the protocol declares none for {@link #testMarketIndicatorRaw()}
     */
    public TestMarketIndicator testMarketIndicator() {
        return TestMarketIndicator.get(testMarketIndicatorRaw());
    }

    /**
     * Indicates Test Market. ‘Y’ or ‘N’
     *
     * @return the value as it was sent
     */
    public char testMarketIndicatorRaw() {
        return (char) (buffer.getByte(offset + offsetOfTestMarketIndicator()) & 0xFF);
    }

    private int offsetOfTestMarketIndicator() {
        return legDefinitionEnd + 419;
    }

    /**
     * Indicates whether leg deals are suppressed. ‘Y’ or ‘N’
     *
     * @return the value, or null when the protocol declares none for {@link #legDealSuppressedRaw()}
     */
    public LegDealSuppressed legDealSuppressed() {
        return LegDealSuppressed.get(legDealSuppressedRaw());
    }

    /**
     * Indicates whether leg deals are suppressed. ‘Y’ or ‘N’
     *
     * @return the value as it was sent
     */
    public char legDealSuppressedRaw() {
        return (char) (buffer.getByte(offset + offsetOfLegDealSuppressed()) & 0xFF);
    }

    private int offsetOfLegDealSuppressed() {
        return legDefinitionEnd + 420;
    }

    /**
     * Number of cycles for a contract.
     *
     * @return the value
     */
    public short oldNumOfCycles() {
        return Codec.getShortBE(buffer, offset + offsetOfOldNumOfCycles());
    }

    private int offsetOfOldNumOfCycles() {
        return legDefinitionEnd + 421;
    }

    /**
     * Number of cycles for a contract.
     *
     * @return the value, or null when the protocol declares none for {@link #marketTypeIdRaw()}
     */
    public MarketTypeId marketTypeId() {
        return MarketTypeId.get(marketTypeIdRaw());
    }

    /**
     * Number of cycles for a contract.
     *
     * @return the value as it was sent
     */
    public short marketTypeIdRaw() {
        return Codec.getShortBE(buffer, offset + offsetOfMarketTypeId());
    }

    private int offsetOfMarketTypeId() {
        return legDefinitionEnd + 423;
    }

    /**
     * Override Block Minimum
     *
     * @return the character
     */
    public char overrideBlockMin() {
        return (char) (buffer.getByte(offset + offsetOfOverrideBlockMin()) & 0xFF);
    }

    private int offsetOfOverrideBlockMin() {
        return legDefinitionEnd + 425;
    }

    /**
     * Number of strategy leg definitions. The leg info
     *
     * @return the value
     */
    public byte numberOfExtraLegDefinitions() {
        return buffer.getByte(offset + offsetOfNumberOfExtraLegDefinitions());
    }

    private int offsetOfNumberOfExtraLegDefinitions() {
        return legDefinitionEnd + 426;
    }

    /**
     * Numeric Number of cycles for a contract
     *
     * @return the value
     */
    public int numOfCycles() {
        return Codec.getIntBE(buffer, offset + offsetOfNumOfCycles());
    }

    private int offsetOfNumOfCycles() {
        return extraLegDefinitionEnd;
    }

    /**
     * Unit Of Measure
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView unitOfMeasure() {
        return unitOfMeasureView.wrap(buffer, offset + offsetOfUnitOfMeasure());
    }

    private int offsetOfUnitOfMeasure() {
        return extraLegDefinitionEnd + 4;
    }

    /**
     * Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + offsetOfCurrency());
    }

    private int offsetOfCurrency() {
        return extraLegDefinitionEnd + 34;
    }

    /**
     * Leg Definition
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLegDefinitions()} counts
     */
    public LegDefinitionList legDefinition() {
        return legDefinitionList.wrap(buffer, offset + legDefinitionStart, legDefinitionCount);
    }

    /**
     * Extra Leg Definition
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfExtraLegDefinitions()} counts
     */
    public ExtraLegDefinitionList extraLegDefinition() {
        return extraLegDefinitionList.wrap(buffer, offset + extraLegDefinitionStart, extraLegDefinitionCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", futuresContractSymbol=").append(futuresContractSymbol());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", orderPriceDenominator=").append(orderPriceDenominator());
        builder.append(", incrementPrice=").append(incrementPrice());
        builder.append(", incrementQty=").append(incrementQty());
        builder.append(", minQty=").append(minQty());
        builder.append(", numberOfLegDefinitions=").append(numberOfLegDefinitions());
        SecuritySubType securitySubType = securitySubType();
        if (securitySubType == null) {
            builder.append(", securitySubType=").append(securitySubTypeRaw());
        }
        else {
            builder.append(", securitySubType=").append(securitySubType.name());
        }
        IsBlockOnly isBlockOnly = isBlockOnly();
        if (isBlockOnly == null) {
            builder.append(", isBlockOnly=").append(isBlockOnlyRaw());
        }
        else {
            builder.append(", isBlockOnly=").append(isBlockOnly.name());
        }
        builder.append(", strategySymbol=").append(strategySymbol());
        GtAllowed gtAllowed = gtAllowed();
        if (gtAllowed == null) {
            builder.append(", gtAllowed=").append(gtAllowedRaw());
        }
        else {
            builder.append(", gtAllowed=").append(gtAllowed.name());
        }
        MifidRegulatedMarket mifidRegulatedMarket = mifidRegulatedMarket();
        if (mifidRegulatedMarket == null) {
            builder.append(", mifidRegulatedMarket=").append(mifidRegulatedMarketRaw());
        }
        else {
            builder.append(", mifidRegulatedMarket=").append(mifidRegulatedMarket.name());
        }
        builder.append(", marketDesc=").append(marketDesc());
        builder.append(", maturityYear=").append(maturityYear());
        builder.append(", maturityMonth=").append(maturityMonth());
        builder.append(", maturityDay=").append(maturityDay());
        builder.append(", dealPriceDenominator=").append(dealPriceDenominator());
        builder.append(", unitQuantity=").append(unitQuantity());
        builder.append(", numDecimalsOptionsPrice=").append(numDecimalsOptionsPrice());
        AllowOptions allowOptions = allowOptions();
        if (allowOptions == null) {
            builder.append(", allowOptions=").append(allowOptionsRaw());
        }
        else {
            builder.append(", allowOptions=").append(allowOptions.name());
        }
        builder.append(", clearedAlias=").append(clearedAlias());
        AllowsImplied allowsImplied = allowsImplied();
        if (allowsImplied == null) {
            builder.append(", allowsImplied=").append(allowsImpliedRaw());
        }
        else {
            builder.append(", allowsImplied=").append(allowsImplied.name());
        }
        builder.append(", minPrice=").append(minPrice());
        builder.append(", maxPrice=").append(maxPrice());
        builder.append(", productName=").append(productName());
        builder.append(", hubAlias=").append(hubAlias());
        builder.append(", stripName=").append(stripName());
        IsTradable isTradable = isTradable();
        if (isTradable == null) {
            builder.append(", isTradable=").append(isTradableRaw());
        }
        else {
            builder.append(", isTradable=").append(isTradable.name());
        }
        builder.append(", settlePriceDenominator=").append(settlePriceDenominator());
        builder.append(", micCode=").append(micCode());
        builder.append(", unitQtyDenominator=").append(unitQtyDenominator());
        HedgeOnly hedgeOnly = hedgeOnly();
        if (hedgeOnly == null) {
            builder.append(", hedgeOnly=").append(hedgeOnlyRaw());
        }
        else {
            builder.append(", hedgeOnly=").append(hedgeOnly.name());
        }
        ExchangeSilo exchangeSilo = exchangeSilo();
        if (exchangeSilo == null) {
            builder.append(", exchangeSilo=").append(exchangeSiloRaw());
        }
        else {
            builder.append(", exchangeSilo=").append(exchangeSilo.name());
        }
        builder.append(", offExchangeIncrementQtyDenominator=").append(offExchangeIncrementQtyDenominator());
        builder.append(", offExchangeIncrementQty=").append(offExchangeIncrementQty());
        builder.append(", offExchangeIncrementPrice=").append(offExchangeIncrementPrice());
        builder.append(", offExchangeIncrementOptionPrice=").append(offExchangeIncrementOptionPrice());
        builder.append(", productId=").append(productId());
        builder.append(", hubId=").append(hubId());
        builder.append(", stripId=").append(stripId());
        builder.append(", underlyingIsin=").append(underlyingIsin());
        TestMarketIndicator testMarketIndicator = testMarketIndicator();
        if (testMarketIndicator == null) {
            builder.append(", testMarketIndicator=").append(testMarketIndicatorRaw());
        }
        else {
            builder.append(", testMarketIndicator=").append(testMarketIndicator.name());
        }
        LegDealSuppressed legDealSuppressed = legDealSuppressed();
        if (legDealSuppressed == null) {
            builder.append(", legDealSuppressed=").append(legDealSuppressedRaw());
        }
        else {
            builder.append(", legDealSuppressed=").append(legDealSuppressed.name());
        }
        builder.append(", oldNumOfCycles=").append(oldNumOfCycles());
        MarketTypeId marketTypeId = marketTypeId();
        if (marketTypeId == null) {
            builder.append(", marketTypeId=").append(marketTypeIdRaw());
        }
        else {
            builder.append(", marketTypeId=").append(marketTypeId.name());
        }
        builder.append(", overrideBlockMin=").append(overrideBlockMin());
        builder.append(", numberOfExtraLegDefinitions=").append(numberOfExtraLegDefinitions());
        builder.append(", numOfCycles=").append(numOfCycles());
        builder.append(", unitOfMeasure=").append(unitOfMeasure());
        builder.append(", currency=").append(currency());
        builder.append(", legDefinition=[");
        LegDefinitionList entries = legDefinition();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", extraLegDefinition=[");
        ExtraLegDefinitionList entries1 = extraLegDefinition();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
