package omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.CrossOrderSupported;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.FlexAllowed;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.GtAllowed;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.GuaranteedCrossSupported;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.IsBlockOnly;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.IsTradable;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.MarketTypeId;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.MifidRegulatedMarket;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.OptionType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.OptionsExpirationType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.OptionsStyle;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.SettlementType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.enums.TradingStatus;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.Message;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_43.types.TextView;

/**
 * Represents the NewOptionsMarketDefinitionMessage message from the Mdf protocol.
 *
 * <p>
 * New Options Market Definition messages will be sent out when new options markets are created.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOptionsMarketDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Options Market Definition Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 337;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #underlyingMarketId()} starts, from the message's start.
     */
    public static final int UNDERLYING_MARKET_ID_OFFSET = 4;

    /**
     * Where {@link #futuresContractSymbol()} starts, from the message's start.
     */
    public static final int FUTURES_CONTRACT_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 78;

    /**
     * Where {@link #orderPriceDenominator()} starts, from the message's start.
     */
    public static final int ORDER_PRICE_DENOMINATOR_OFFSET = 79;

    /**
     * Where {@link #incrementQty()} starts, from the message's start.
     */
    public static final int INCREMENT_QTY_OFFSET = 80;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 84;

    /**
     * Where {@link #marketDesc()} starts, from the message's start.
     */
    public static final int MARKET_DESC_OFFSET = 88;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 208;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 209;

    /**
     * Where {@link #dealPriceDenominator()} starts, from the message's start.
     */
    public static final int DEAL_PRICE_DENOMINATOR_OFFSET = 217;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 218;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 222;

    /**
     * Where {@link #numDecimalsStrikePrice()} starts, from the message's start.
     */
    public static final int NUM_DECIMALS_STRIKE_PRICE_OFFSET = 242;

    /**
     * Where {@link #minOptionsPrice()} starts, from the message's start.
     */
    public static final int MIN_OPTIONS_PRICE_OFFSET = 243;

    /**
     * Where {@link #maxOptionsPrice()} starts, from the message's start.
     */
    public static final int MAX_OPTIONS_PRICE_OFFSET = 251;

    /**
     * Where {@link #incrementPremiumPrice()} starts, from the message's start.
     */
    public static final int INCREMENT_PREMIUM_PRICE_OFFSET = 259;

    /**
     * Where {@link #optionsExpirationYear()} starts, from the message's start.
     */
    public static final int OPTIONS_EXPIRATION_YEAR_OFFSET = 263;

    /**
     * Where {@link #optionsExpirationMonth()} starts, from the message's start.
     */
    public static final int OPTIONS_EXPIRATION_MONTH_OFFSET = 265;

    /**
     * Where {@link #optionsExpirationDay()} starts, from the message's start.
     */
    public static final int OPTIONS_EXPIRATION_DAY_OFFSET = 267;

    /**
     * Where {@link #optionsStyle()} starts, from the message's start.
     */
    public static final int OPTIONS_STYLE_OFFSET = 269;

    /**
     * Where {@link #optionsExpirationType()} starts, from the message's start.
     */
    public static final int OPTIONS_EXPIRATION_TYPE_OFFSET = 270;

    /**
     * Where {@link #hedgeMarketId()} starts, from the message's start.
     */
    public static final int HEDGE_MARKET_ID_OFFSET = 271;

    /**
     * Where {@link #settlePriceDenominator()} starts, from the message's start.
     */
    public static final int SETTLE_PRICE_DENOMINATOR_OFFSET = 275;

    /**
     * Where {@link #unitQtyDenominator()} starts, from the message's start.
     */
    public static final int UNIT_QTY_DENOMINATOR_OFFSET = 276;

    /**
     * Where {@link #tickValue()} starts, from the message's start.
     */
    public static final int TICK_VALUE_OFFSET = 277;

    /**
     * Where {@link #flexAllowed()} starts, from the message's start.
     */
    public static final int FLEX_ALLOWED_OFFSET = 285;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 286;

    /**
     * Where {@link #isBlockOnly()} starts, from the message's start.
     */
    public static final int IS_BLOCK_ONLY_OFFSET = 287;

    /**
     * Where {@link #gtAllowed()} starts, from the message's start.
     */
    public static final int GT_ALLOWED_OFFSET = 288;

    /**
     * Where {@link #crossOrderSupported()} starts, from the message's start.
     */
    public static final int CROSS_ORDER_SUPPORTED_OFFSET = 289;

    /**
     * Where {@link #guaranteedCrossSupported()} starts, from the message's start.
     */
    public static final int GUARANTEED_CROSS_SUPPORTED_OFFSET = 290;

    /**
     * Where {@link #unitOfMeasure()} starts, from the message's start.
     */
    public static final int UNIT_OF_MEASURE_OFFSET = 291;

    /**
     * Where {@link #mifidRegulatedMarket()} starts, from the message's start.
     */
    public static final int MIFID_REGULATED_MARKET_OFFSET = 321;

    /**
     * Where {@link #screenLastTradeYear()} starts, from the message's start.
     */
    public static final int SCREEN_LAST_TRADE_YEAR_OFFSET = 322;

    /**
     * Where {@link #screenLastTradeMonth()} starts, from the message's start.
     */
    public static final int SCREEN_LAST_TRADE_MONTH_OFFSET = 324;

    /**
     * Where {@link #screenLastTradeDay()} starts, from the message's start.
     */
    public static final int SCREEN_LAST_TRADE_DAY_OFFSET = 326;

    /**
     * Where {@link #isTradable()} starts, from the message's start.
     */
    public static final int IS_TRADABLE_OFFSET = 328;

    /**
     * Where {@link #oldNumOfCycles()} starts, from the message's start.
     */
    public static final int OLD_NUM_OF_CYCLES_OFFSET = 329;

    /**
     * Where {@link #marketTypeId()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_ID_OFFSET = 331;

    /**
     * Where {@link #numOfCycles()} starts, from the message's start.
     */
    public static final int NUM_OF_CYCLES_OFFSET = 333;

    private final TextView futuresContractSymbolView = new TextView(70, (byte) '\u0000', false, true);

    private final TextView marketDescView = new TextView(120, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView unitOfMeasureView = new TextView(30, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOptionsMarketDefinitionMessage() {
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
     * Unique identifier of the underlying market
     *
     * @return the value
     */
    public int underlyingMarketId() {
        return Codec.getIntBE(buffer, offset + UNDERLYING_MARKET_ID_OFFSET);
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
     * Minimum increment quantity for this market
     *
     * @return the value
     */
    public int incrementQty() {
        return Codec.getIntBE(buffer, offset + INCREMENT_QTY_OFFSET);
    }

    /**
     * The lot size is minimum size of contracts in lots. It is multiplier to determine the total lots.
     *
     * @return the value
     */
    public int lotSize() {
        return Codec.getIntBE(buffer, offset + LOT_SIZE_OFFSET);
    }

    /**
     * Description of the market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketDesc() {
        return marketDescView.wrap(buffer, offset + MARKET_DESC_OFFSET);
    }

    /**
     * “C” – Call, “P” – Put
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * “C” – Call, “P” – Put
     *
     * @return the value as it was sent
     */
    public char optionTypeRaw() {
        return (char) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Strike Price of the option. Used in conjunction with the NumDecimalsStrikePrice. This is often different from the premium price decimals.
     *
     * @return the value
     */
    public long strikePrice() {
        return Codec.getLongBE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Denominator for the deal price fields in the market. For most markets, this is the same as OrderPriceDenominator. However, it could be different for some crack or spread markets.
     *
     * @return the character
     */
    public char dealPriceDenominator() {
        return (char) (buffer.getByte(offset + DEAL_PRICE_DENOMINATOR_OFFSET) & 0xFF);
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
     * The currency that the market is traded on.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Denominator for the strike price field.
     *
     * @return the character
     */
    public char numDecimalsStrikePrice() {
        return (char) (buffer.getByte(offset + NUM_DECIMALS_STRIKE_PRICE_OFFSET) & 0xFF);
    }

    /**
     * Minimum premium price for the option.
     *
     * @return the value
     */
    public long minOptionsPrice() {
        return Codec.getLongBE(buffer, offset + MIN_OPTIONS_PRICE_OFFSET);
    }

    /**
     * Maximum premium price for the option.
     *
     * @return the value
     */
    public long maxOptionsPrice() {
        return Codec.getLongBE(buffer, offset + MAX_OPTIONS_PRICE_OFFSET);
    }

    /**
     * Price increment for the option market.
     *
     * @return the value
     */
    public int incrementPremiumPrice() {
        return Codec.getIntBE(buffer, offset + INCREMENT_PREMIUM_PRICE_OFFSET);
    }

    /**
     * 4 digit year
     *
     * @return the value
     */
    public short optionsExpirationYear() {
        return Codec.getShortBE(buffer, offset + OPTIONS_EXPIRATION_YEAR_OFFSET);
    }

    /**
     * Month Range
     *
     * @return the value
     */
    public short optionsExpirationMonth() {
        return Codec.getShortBE(buffer, offset + OPTIONS_EXPIRATION_MONTH_OFFSET);
    }

    /**
     * Day of the month
     *
     * @return the value
     */
    public short optionsExpirationDay() {
        return Codec.getShortBE(buffer, offset + OPTIONS_EXPIRATION_DAY_OFFSET);
    }

    /**
     * OptionsStyle: ‘A’ – American, ‘E’ – European, ‘0’ – None, ‘3’ – Asian, ‘4’ – One Time
     *
     * @return the value, or null when the protocol declares none for {@link #optionsStyleRaw()}
     */
    public OptionsStyle optionsStyle() {
        return OptionsStyle.get(optionsStyleRaw());
    }

    /**
     * OptionsStyle: ‘A’ – American, ‘E’ – European, ‘0’ – None, ‘3’ – Asian, ‘4’ – One Time
     *
     * @return the value as it was sent
     */
    public char optionsStyleRaw() {
        return (char) (buffer.getByte(offset + OPTIONS_STYLE_OFFSET) & 0xFF);
    }

    /**
     * Options expiration type: ‘M’ – Monthly ‘D’ – Daily
     *
     * @return the value, or null when the protocol declares none for {@link #optionsExpirationTypeRaw()}
     */
    public OptionsExpirationType optionsExpirationType() {
        return OptionsExpirationType.get(optionsExpirationTypeRaw());
    }

    /**
     * Options expiration type: ‘M’ – Monthly ‘D’ – Daily
     *
     * @return the value as it was sent
     */
    public char optionsExpirationTypeRaw() {
        return (char) (buffer.getByte(offset + OPTIONS_EXPIRATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Market ID for the corresponding hedge market.
     *
     * @return the value
     */
    public int hedgeMarketId() {
        return Codec.getIntBE(buffer, offset + HEDGE_MARKET_ID_OFFSET);
    }

    /**
     * Denominator for the settlement price fields in the market. For most markets, this is the same as DealPriceDenominator.
     *
     * @return the character
     */
    public char settlePriceDenominator() {
        return (char) (buffer.getByte(offset + SETTLE_PRICE_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * Denominator for UnitQuantity. This field will be ‘0’ for most of the markets.
     *
     * @return the character
     */
    public char unitQtyDenominator() {
        return (char) (buffer.getByte(offset + UNIT_QTY_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * OrderPriceDenominator should be applied to get the real value.
     *
     * @return the value
     */
    public long tickValue() {
        return Codec.getLongBE(buffer, offset + TICK_VALUE_OFFSET);
    }

    /**
     * Indicates if flexible strikes can be created for the option market. ‘Y’ or ‘N’
     *
     * @return the value, or null when the protocol declares none for {@link #flexAllowedRaw()}
     */
    public FlexAllowed flexAllowed() {
        return FlexAllowed.get(flexAllowedRaw());
    }

    /**
     * Indicates if flexible strikes can be created for the option market. ‘Y’ or ‘N’
     *
     * @return the value as it was sent
     */
    public char flexAllowedRaw() {
        return (char) (buffer.getByte(offset + FLEX_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * Settlement Type: ‘0’ - financial, ‘1’ - physical
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTypeRaw()}
     */
    public SettlementType settlementType() {
        return SettlementType.get(settlementTypeRaw());
    }

    /**
     * Settlement Type: ‘0’ - financial, ‘1’ - physical
     *
     * @return the value as it was sent
     */
    public char settlementTypeRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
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
        return (char) (buffer.getByte(offset + IS_BLOCK_ONLY_OFFSET) & 0xFF);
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
        return (char) (buffer.getByte(offset + GT_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * Indicates if Cross Order is supported in the market. ‘Y’ or ‘N’
     *
     * @return the value, or null when the protocol declares none for {@link #crossOrderSupportedRaw()}
     */
    public CrossOrderSupported crossOrderSupported() {
        return CrossOrderSupported.get(crossOrderSupportedRaw());
    }

    /**
     * Indicates if Cross Order is supported in the market. ‘Y’ or ‘N’
     *
     * @return the value as it was sent
     */
    public char crossOrderSupportedRaw() {
        return (char) (buffer.getByte(offset + CROSS_ORDER_SUPPORTED_OFFSET) & 0xFF);
    }

    /**
     * Indicates if Guarantee Cross is supported in the market. ‘Y’ or ‘N’
     *
     * @return the value, or null when the protocol declares none for {@link #guaranteedCrossSupportedRaw()}
     */
    public GuaranteedCrossSupported guaranteedCrossSupported() {
        return GuaranteedCrossSupported.get(guaranteedCrossSupportedRaw());
    }

    /**
     * Indicates if Guarantee Cross is supported in the market. ‘Y’ or ‘N’
     *
     * @return the value as it was sent
     */
    public char guaranteedCrossSupportedRaw() {
        return (char) (buffer.getByte(offset + GUARANTEED_CROSS_SUPPORTED_OFFSET) & 0xFF);
    }

    /**
     * Unit Of Measure
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView unitOfMeasure() {
        return unitOfMeasureView.wrap(buffer, offset + UNIT_OF_MEASURE_OFFSET);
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
        return (char) (buffer.getByte(offset + MIFID_REGULATED_MARKET_OFFSET) & 0xFF);
    }

    /**
     * Screen last trade year, 4 digits
     *
     * @return the value
     */
    public short screenLastTradeYear() {
        return Codec.getShortBE(buffer, offset + SCREEN_LAST_TRADE_YEAR_OFFSET);
    }

    /**
     * Screen last trade month, range 1-12
     *
     * @return the value
     */
    public short screenLastTradeMonth() {
        return Codec.getShortBE(buffer, offset + SCREEN_LAST_TRADE_MONTH_OFFSET);
    }

    /**
     * Screen last trade day of the month
     *
     * @return the value
     */
    public short screenLastTradeDay() {
        return Codec.getShortBE(buffer, offset + SCREEN_LAST_TRADE_DAY_OFFSET);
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
        return (char) (buffer.getByte(offset + IS_TRADABLE_OFFSET) & 0xFF);
    }

    /**
     * Number of cycles for a contract.
     *
     * @return the value
     */
    public short oldNumOfCycles() {
        return Codec.getShortBE(buffer, offset + OLD_NUM_OF_CYCLES_OFFSET);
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
        return Codec.getShortBE(buffer, offset + MARKET_TYPE_ID_OFFSET);
    }

    /**
     * Numeric Number of cycles for a contract
     *
     * @return the value
     */
    public int numOfCycles() {
        return Codec.getIntBE(buffer, offset + NUM_OF_CYCLES_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        builder.append(", underlyingMarketId=").append(underlyingMarketId());
        builder.append(", futuresContractSymbol=").append(futuresContractSymbol());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", orderPriceDenominator=").append(orderPriceDenominator());
        builder.append(", incrementQty=").append(incrementQty());
        builder.append(", lotSize=").append(lotSize());
        builder.append(", marketDesc=").append(marketDesc());
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", dealPriceDenominator=").append(dealPriceDenominator());
        builder.append(", minQty=").append(minQty());
        builder.append(", currency=").append(currency());
        builder.append(", numDecimalsStrikePrice=").append(numDecimalsStrikePrice());
        builder.append(", minOptionsPrice=").append(minOptionsPrice());
        builder.append(", maxOptionsPrice=").append(maxOptionsPrice());
        builder.append(", incrementPremiumPrice=").append(incrementPremiumPrice());
        builder.append(", optionsExpirationYear=").append(optionsExpirationYear());
        builder.append(", optionsExpirationMonth=").append(optionsExpirationMonth());
        builder.append(", optionsExpirationDay=").append(optionsExpirationDay());
        OptionsStyle optionsStyle = optionsStyle();
        if (optionsStyle == null) {
            builder.append(", optionsStyle=").append(optionsStyleRaw());
        }
        else {
            builder.append(", optionsStyle=").append(optionsStyle.name());
        }
        OptionsExpirationType optionsExpirationType = optionsExpirationType();
        if (optionsExpirationType == null) {
            builder.append(", optionsExpirationType=").append(optionsExpirationTypeRaw());
        }
        else {
            builder.append(", optionsExpirationType=").append(optionsExpirationType.name());
        }
        builder.append(", hedgeMarketId=").append(hedgeMarketId());
        builder.append(", settlePriceDenominator=").append(settlePriceDenominator());
        builder.append(", unitQtyDenominator=").append(unitQtyDenominator());
        builder.append(", tickValue=").append(tickValue());
        FlexAllowed flexAllowed = flexAllowed();
        if (flexAllowed == null) {
            builder.append(", flexAllowed=").append(flexAllowedRaw());
        }
        else {
            builder.append(", flexAllowed=").append(flexAllowed.name());
        }
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
        }
        IsBlockOnly isBlockOnly = isBlockOnly();
        if (isBlockOnly == null) {
            builder.append(", isBlockOnly=").append(isBlockOnlyRaw());
        }
        else {
            builder.append(", isBlockOnly=").append(isBlockOnly.name());
        }
        GtAllowed gtAllowed = gtAllowed();
        if (gtAllowed == null) {
            builder.append(", gtAllowed=").append(gtAllowedRaw());
        }
        else {
            builder.append(", gtAllowed=").append(gtAllowed.name());
        }
        CrossOrderSupported crossOrderSupported = crossOrderSupported();
        if (crossOrderSupported == null) {
            builder.append(", crossOrderSupported=").append(crossOrderSupportedRaw());
        }
        else {
            builder.append(", crossOrderSupported=").append(crossOrderSupported.name());
        }
        GuaranteedCrossSupported guaranteedCrossSupported = guaranteedCrossSupported();
        if (guaranteedCrossSupported == null) {
            builder.append(", guaranteedCrossSupported=").append(guaranteedCrossSupportedRaw());
        }
        else {
            builder.append(", guaranteedCrossSupported=").append(guaranteedCrossSupported.name());
        }
        builder.append(", unitOfMeasure=").append(unitOfMeasure());
        MifidRegulatedMarket mifidRegulatedMarket = mifidRegulatedMarket();
        if (mifidRegulatedMarket == null) {
            builder.append(", mifidRegulatedMarket=").append(mifidRegulatedMarketRaw());
        }
        else {
            builder.append(", mifidRegulatedMarket=").append(mifidRegulatedMarket.name());
        }
        builder.append(", screenLastTradeYear=").append(screenLastTradeYear());
        builder.append(", screenLastTradeMonth=").append(screenLastTradeMonth());
        builder.append(", screenLastTradeDay=").append(screenLastTradeDay());
        IsTradable isTradable = isTradable();
        if (isTradable == null) {
            builder.append(", isTradable=").append(isTradableRaw());
        }
        else {
            builder.append(", isTradable=").append(isTradable.name());
        }
        builder.append(", oldNumOfCycles=").append(oldNumOfCycles());
        MarketTypeId marketTypeId = marketTypeId();
        if (marketTypeId == null) {
            builder.append(", marketTypeId=").append(marketTypeIdRaw());
        }
        else {
            builder.append(", marketTypeId=").append(marketTypeId.name());
        }
        builder.append(", numOfCycles=").append(numOfCycles());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
