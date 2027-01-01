package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.GtAllowed;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.IsBlockOnly;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.IsTradable;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.LegDealSuppressed;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.MarketTypeId;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.MifidRegulatedMarket;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.SecuritySubType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.TestMarketIndicator;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.TradingStatus;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.groups.ExtraStrategyLegDefinitionEntry;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.groups.ExtraStrategyLegDefinitionList;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.groups.HedgeDefinitionEntry;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.groups.HedgeDefinitionList;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.groups.StrategyLegDefinitionEntry;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.groups.StrategyLegDefinitionList;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.DecodeException;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Message;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.TextView;

/**
 * Represents the NewOptionsStrategyDefinitionMessage message from the Mdf protocol.
 *
 * <p>
 * New Options Strategy Definition messages will be sent out when new UDS markets for options are created.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOptionsStrategyDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Options Strategy Definition Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 155;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #underlyingMarketId()} starts, from the message's start.
     */
    public static final int UNDERLYING_MARKET_ID_OFFSET = 4;

    /**
     * Where {@link #contractSymbol()} starts, from the message's start.
     */
    public static final int CONTRACT_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 43;

    /**
     * Where {@link #orderPriceDenominator()} starts, from the message's start.
     */
    public static final int ORDER_PRICE_DENOMINATOR_OFFSET = 44;

    /**
     * Where {@link #incrementPrice()} starts, from the message's start.
     */
    public static final int INCREMENT_PRICE_OFFSET = 45;

    /**
     * Where {@link #incrementQty()} starts, from the message's start.
     */
    public static final int INCREMENT_QTY_OFFSET = 49;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 53;

    /**
     * Where {@link #numberOfStrategyLegDefinitions()} starts, from the message's start.
     */
    public static final int NUMBER_OF_STRATEGY_LEG_DEFINITIONS_OFFSET = 57;

    /**
     * Where {@link #strategyLegDefinition()} starts, from the message's start.
     */
    public static final int STRATEGY_LEG_DEFINITION_OFFSET = 58;

    private final TextView contractSymbolView = new TextView(35, (byte) '\u0000', false, true);

    private final TextView strategySymbolView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView contractSymbolExtraView = new TextView(35, (byte) '\u0000', false, true);

    private final StrategyLegDefinitionList strategyLegDefinitionList = new StrategyLegDefinitionList();

    private final HedgeDefinitionList hedgeDefinitionList = new HedgeDefinitionList();

    private final ExtraStrategyLegDefinitionList extraStrategyLegDefinitionList = new ExtraStrategyLegDefinitionList();

    private int strategyLegDefinitionStart;

    private int strategyLegDefinitionCount;

    private int strategyLegDefinitionStride;

    private int strategyLegDefinitionEnd;

    private int hedgeDefinitionStart;

    private int hedgeDefinitionCount;

    private int hedgeDefinitionStride;

    private int hedgeDefinitionEnd;

    private int extraStrategyLegDefinitionStart;

    private int extraStrategyLegDefinitionCount;

    private int extraStrategyLegDefinitionStride;

    private int extraStrategyLegDefinitionEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOptionsStrategyDefinitionMessage() {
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

        at = STRATEGY_LEG_DEFINITION_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = numberOfStrategyLegDefinitions();
        if (count < 0) {
            throw new DecodeException("New Options Strategy Definition Message counts " + count + " Strategy Leg Definition entries");
        }
        stride = StrategyLegDefinitionEntry.BYTE_LENGTH;
        strategyLegDefinitionStart = (int) at;
        strategyLegDefinitionCount = (int) count;
        strategyLegDefinitionStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        strategyLegDefinitionEnd = (int) at;

        at = strategyLegDefinitionEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = numberOfHedgeDefinitions();
        if (count < 0) {
            throw new DecodeException("New Options Strategy Definition Message counts " + count + " Hedge Definition entries");
        }
        stride = HedgeDefinitionEntry.BYTE_LENGTH;
        hedgeDefinitionStart = (int) at;
        hedgeDefinitionCount = (int) count;
        hedgeDefinitionStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        hedgeDefinitionEnd = (int) at;

        at = hedgeDefinitionEnd + 76;
        if (end - offset < at) {
            return (int) at;
        }
        count = numberOfExtraStrategyLegDefinitions();
        if (count < 0) {
            throw new DecodeException("New Options Strategy Definition Message counts " + count + " Extra Strategy Leg Definition entries");
        }
        stride = ExtraStrategyLegDefinitionEntry.BYTE_LENGTH;
        extraStrategyLegDefinitionStart = (int) at;
        extraStrategyLegDefinitionCount = (int) count;
        extraStrategyLegDefinitionStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        extraStrategyLegDefinitionEnd = (int) at;

        return (int) Math.min(at + 20, Integer.MAX_VALUE);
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
     * Unique identifier of the underlying market
     *
     * @return the value
     */
    public int underlyingMarketId() {
        return Codec.getIntBE(buffer, offset + UNDERLYING_MARKET_ID_OFFSET);
    }

    /**
     * Contract Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contractSymbol() {
        return contractSymbolView.wrap(buffer, offset + CONTRACT_SYMBOL_OFFSET);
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
     * Number of strategy leg definitions. The leg info are in repeating group followed
     *
     * @return the value
     */
    public byte numberOfStrategyLegDefinitions() {
        return buffer.getByte(offset + NUMBER_OF_STRATEGY_LEG_DEFINITIONS_OFFSET);
    }

    /**
     * Number of hedge definitions
     *
     * @return the value
     */
    public byte numberOfHedgeDefinitions() {
        return buffer.getByte(offset + offsetOfNumberOfHedgeDefinitions());
    }

    private int offsetOfNumberOfHedgeDefinitions() {
        return strategyLegDefinitionEnd;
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
        return hedgeDefinitionEnd;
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
        return hedgeDefinitionEnd + 2;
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
        return hedgeDefinitionEnd + 3;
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
        return hedgeDefinitionEnd + 21;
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
        return hedgeDefinitionEnd + 22;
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
        return hedgeDefinitionEnd + 23;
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
        return hedgeDefinitionEnd + 24;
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
        return hedgeDefinitionEnd + 25;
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
        return hedgeDefinitionEnd + 26;
    }

    /**
     * Extra contract symbol. Some contract symbols might contain more than 35 characters. Clients should append this field to ContractSymbol (Offset 11) to get the complete contract symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contractSymbolExtra() {
        return contractSymbolExtraView.wrap(buffer, offset + offsetOfContractSymbolExtra());
    }

    private int offsetOfContractSymbolExtra() {
        return hedgeDefinitionEnd + 27;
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
        return hedgeDefinitionEnd + 62;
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
        return hedgeDefinitionEnd + 63;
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
        return hedgeDefinitionEnd + 64;
    }

    /**
     * 4 digit year
     *
     * @return the value
     */
    public short optionsExpirationYear() {
        return Codec.getShortBE(buffer, offset + offsetOfOptionsExpirationYear());
    }

    private int offsetOfOptionsExpirationYear() {
        return hedgeDefinitionEnd + 66;
    }

    /**
     * Month Range
     *
     * @return the value
     */
    public short optionsExpirationMonth() {
        return Codec.getShortBE(buffer, offset + offsetOfOptionsExpirationMonth());
    }

    private int offsetOfOptionsExpirationMonth() {
        return hedgeDefinitionEnd + 68;
    }

    /**
     * Day of the month
     *
     * @return the value
     */
    public short optionsExpirationDay() {
        return Codec.getShortBE(buffer, offset + offsetOfOptionsExpirationDay());
    }

    private int offsetOfOptionsExpirationDay() {
        return hedgeDefinitionEnd + 70;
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
        return hedgeDefinitionEnd + 72;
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
        return hedgeDefinitionEnd + 74;
    }

    /**
     * Number of strategy leg definitions. The leg info are in repeating group followed
     *
     * @return the value
     */
    public byte numberOfExtraStrategyLegDefinitions() {
        return buffer.getByte(offset + offsetOfNumberOfExtraStrategyLegDefinitions());
    }

    private int offsetOfNumberOfExtraStrategyLegDefinitions() {
        return hedgeDefinitionEnd + 75;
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
        return extraStrategyLegDefinitionEnd;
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
        return extraStrategyLegDefinitionEnd + 4;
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
        return extraStrategyLegDefinitionEnd + 12;
    }

    /**
     * Strategy Leg Definition
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfStrategyLegDefinitions()} counts
     */
    public StrategyLegDefinitionList strategyLegDefinition() {
        return strategyLegDefinitionList.wrap(buffer, offset + strategyLegDefinitionStart, strategyLegDefinitionCount);
    }

    /**
     * Hedge Definition
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfHedgeDefinitions()} counts
     */
    public HedgeDefinitionList hedgeDefinition() {
        return hedgeDefinitionList.wrap(buffer, offset + hedgeDefinitionStart, hedgeDefinitionCount);
    }

    /**
     * Extra Strategy Leg Definition
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfExtraStrategyLegDefinitions()} counts
     */
    public ExtraStrategyLegDefinitionList extraStrategyLegDefinition() {
        return extraStrategyLegDefinitionList.wrap(buffer, offset + extraStrategyLegDefinitionStart, extraStrategyLegDefinitionCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", underlyingMarketId=").append(underlyingMarketId());
        builder.append(", contractSymbol=").append(contractSymbol());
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
        builder.append(", numberOfStrategyLegDefinitions=").append(numberOfStrategyLegDefinitions());
        builder.append(", numberOfHedgeDefinitions=").append(numberOfHedgeDefinitions());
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
        builder.append(", dealPriceDenominator=").append(dealPriceDenominator());
        builder.append(", settlePriceDenominator=").append(settlePriceDenominator());
        builder.append(", unitQtyDenominator=").append(unitQtyDenominator());
        TestMarketIndicator testMarketIndicator = testMarketIndicator();
        if (testMarketIndicator == null) {
            builder.append(", testMarketIndicator=").append(testMarketIndicatorRaw());
        }
        else {
            builder.append(", testMarketIndicator=").append(testMarketIndicator.name());
        }
        builder.append(", contractSymbolExtra=").append(contractSymbolExtra());
        LegDealSuppressed legDealSuppressed = legDealSuppressed();
        if (legDealSuppressed == null) {
            builder.append(", legDealSuppressed=").append(legDealSuppressedRaw());
        }
        else {
            builder.append(", legDealSuppressed=").append(legDealSuppressed.name());
        }
        IsTradable isTradable = isTradable();
        if (isTradable == null) {
            builder.append(", isTradable=").append(isTradableRaw());
        }
        else {
            builder.append(", isTradable=").append(isTradable.name());
        }
        builder.append(", oldNumOfCycles=").append(oldNumOfCycles());
        builder.append(", optionsExpirationYear=").append(optionsExpirationYear());
        builder.append(", optionsExpirationMonth=").append(optionsExpirationMonth());
        builder.append(", optionsExpirationDay=").append(optionsExpirationDay());
        MarketTypeId marketTypeId = marketTypeId();
        if (marketTypeId == null) {
            builder.append(", marketTypeId=").append(marketTypeIdRaw());
        }
        else {
            builder.append(", marketTypeId=").append(marketTypeId.name());
        }
        builder.append(", overrideBlockMin=").append(overrideBlockMin());
        builder.append(", numberOfExtraStrategyLegDefinitions=").append(numberOfExtraStrategyLegDefinitions());
        builder.append(", numOfCycles=").append(numOfCycles());
        builder.append(", minPrice=").append(minPrice());
        builder.append(", maxPrice=").append(maxPrice());
        builder.append(", strategyLegDefinition=[");
        StrategyLegDefinitionList entries = strategyLegDefinition();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", hedgeDefinition=[");
        HedgeDefinitionList entries1 = hedgeDefinition();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", extraStrategyLegDefinition=[");
        ExtraStrategyLegDefinitionList entries2 = extraStrategyLegDefinition();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
