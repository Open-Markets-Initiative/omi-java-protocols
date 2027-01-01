package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.messages.application;

import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.CrossOrderSupported;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.GtAllowed;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.MarketTypeId;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.MifidRegulatedMarket;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums.SettlementType;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Codec;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Flyweight;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.Message;
import omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.types.TextView;

/**
 * Represents the NewExpiryMessage message from the Mdf protocol.
 *
 * <p>
 * New Expiry message will be sent out when a new equity market is created during the day.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewExpiryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Expiry Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 515;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #marketTypeId()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_ID_OFFSET = 4;

    /**
     * Where {@link #orderPriceDenominator()} starts, from the message's start.
     */
    public static final int ORDER_PRICE_DENOMINATOR_OFFSET = 6;

    /**
     * Where {@link #incrementPrice()} starts, from the message's start.
     */
    public static final int INCREMENT_PRICE_OFFSET = 7;

    /**
     * Where {@link #incrementQty()} starts, from the message's start.
     */
    public static final int INCREMENT_QTY_OFFSET = 11;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 15;

    /**
     * Where {@link #marketDesc()} starts, from the message's start.
     */
    public static final int MARKET_DESC_OFFSET = 19;

    /**
     * Where {@link #maturityYear()} starts, from the message's start.
     */
    public static final int MATURITY_YEAR_OFFSET = 139;

    /**
     * Where {@link #maturityMonth()} starts, from the message's start.
     */
    public static final int MATURITY_MONTH_OFFSET = 141;

    /**
     * Where {@link #maturityDay()} starts, from the message's start.
     */
    public static final int MATURITY_DAY_OFFSET = 143;

    /**
     * Where {@link #dealPriceDenominator()} starts, from the message's start.
     */
    public static final int DEAL_PRICE_DENOMINATOR_OFFSET = 145;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 146;

    /**
     * Where {@link #unitQuantity()} starts, from the message's start.
     */
    public static final int UNIT_QUANTITY_OFFSET = 150;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 154;

    /**
     * Where {@link #clearedAlias()} starts, from the message's start.
     */
    public static final int CLEARED_ALIAS_OFFSET = 174;

    /**
     * Where {@link #minPrice()} starts, from the message's start.
     */
    public static final int MIN_PRICE_OFFSET = 189;

    /**
     * Where {@link #maxPrice()} starts, from the message's start.
     */
    public static final int MAX_PRICE_OFFSET = 197;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 205;

    /**
     * Where {@link #productName()} starts, from the message's start.
     */
    public static final int PRODUCT_NAME_OFFSET = 209;

    /**
     * Where {@link #hubId()} starts, from the message's start.
     */
    public static final int HUB_ID_OFFSET = 271;

    /**
     * Where {@link #hubAlias()} starts, from the message's start.
     */
    public static final int HUB_ALIAS_OFFSET = 275;

    /**
     * Where {@link #stripId()} starts, from the message's start.
     */
    public static final int STRIP_ID_OFFSET = 355;

    /**
     * Where {@link #stripName()} starts, from the message's start.
     */
    public static final int STRIP_NAME_OFFSET = 359;

    /**
     * Where {@link #settlePriceDenominator()} starts, from the message's start.
     */
    public static final int SETTLE_PRICE_DENOMINATOR_OFFSET = 398;

    /**
     * Where {@link #micCode()} starts, from the message's start.
     */
    public static final int MIC_CODE_OFFSET = 399;

    /**
     * Where {@link #unitQtyDenominator()} starts, from the message's start.
     */
    public static final int UNIT_QTY_DENOMINATOR_OFFSET = 403;

    /**
     * Where {@link #offExchangeIncrementQtyDenominator()} starts, from the message's start.
     */
    public static final int OFF_EXCHANGE_INCREMENT_QTY_DENOMINATOR_OFFSET = 404;

    /**
     * Where {@link #offExchangeIncrementQty()} starts, from the message's start.
     */
    public static final int OFF_EXCHANGE_INCREMENT_QTY_OFFSET = 405;

    /**
     * Where {@link #offExchangeIncrementPrice()} starts, from the message's start.
     */
    public static final int OFF_EXCHANGE_INCREMENT_PRICE_OFFSET = 409;

    /**
     * Where {@link #offExchangeIncrementOptionPrice()} starts, from the message's start.
     */
    public static final int OFF_EXCHANGE_INCREMENT_OPTION_PRICE_OFFSET = 413;

    /**
     * Where {@link #contractSymbol()} starts, from the message's start.
     */
    public static final int CONTRACT_SYMBOL_OFFSET = 417;

    /**
     * Where {@link #underlyingIsin()} starts, from the message's start.
     */
    public static final int UNDERLYING_ISIN_OFFSET = 452;

    /**
     * Where {@link #numDecimalsOptionsPrice()} starts, from the message's start.
     */
    public static final int NUM_DECIMALS_OPTIONS_PRICE_OFFSET = 464;

    /**
     * Where {@link #hedgeMarketId()} starts, from the message's start.
     */
    public static final int HEDGE_MARKET_ID_OFFSET = 465;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 469;

    /**
     * Where {@link #gtAllowed()} starts, from the message's start.
     */
    public static final int GT_ALLOWED_OFFSET = 470;

    /**
     * Where {@link #crossOrderSupported()} starts, from the message's start.
     */
    public static final int CROSS_ORDER_SUPPORTED_OFFSET = 471;

    /**
     * Where {@link #unitOfMeasure()} starts, from the message's start.
     */
    public static final int UNIT_OF_MEASURE_OFFSET = 472;

    /**
     * Where {@link #mifidRegulatedMarket()} starts, from the message's start.
     */
    public static final int MIFID_REGULATED_MARKET_OFFSET = 502;

    /**
     * Where {@link #screenLastTradeYear()} starts, from the message's start.
     */
    public static final int SCREEN_LAST_TRADE_YEAR_OFFSET = 503;

    /**
     * Where {@link #screenLastTradeMonth()} starts, from the message's start.
     */
    public static final int SCREEN_LAST_TRADE_MONTH_OFFSET = 505;

    /**
     * Where {@link #screenLastTradeDay()} starts, from the message's start.
     */
    public static final int SCREEN_LAST_TRADE_DAY_OFFSET = 507;

    /**
     * Where {@link #oldNumOfCycles()} starts, from the message's start.
     */
    public static final int OLD_NUM_OF_CYCLES_OFFSET = 509;

    /**
     * Where {@link #numOfCycles()} starts, from the message's start.
     */
    public static final int NUM_OF_CYCLES_OFFSET = 511;

    private final TextView marketDescView = new TextView(120, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearedAliasView = new TextView(15, (byte) '\u0000', false, true);

    private final TextView productNameView = new TextView(62, (byte) '\u0000', false, true);

    private final TextView hubAliasView = new TextView(80, (byte) '\u0000', false, true);

    private final TextView stripNameView = new TextView(39, (byte) '\u0000', false, true);

    private final TextView micCodeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView contractSymbolView = new TextView(35, (byte) '\u0000', false, true);

    private final TextView underlyingIsinView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView unitOfMeasureView = new TextView(30, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewExpiryMessage() {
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
     * 4 digit year
     *
     * @return the value
     */
    public short maturityYear() {
        return Codec.getShortBE(buffer, offset + MATURITY_YEAR_OFFSET);
    }

    /**
     * Month range 1-12
     *
     * @return the value
     */
    public short maturityMonth() {
        return Codec.getShortBE(buffer, offset + MATURITY_MONTH_OFFSET);
    }

    /**
     * Maturity Day
     *
     * @return the value
     */
    public short maturityDay() {
        return Codec.getShortBE(buffer, offset + MATURITY_DAY_OFFSET);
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
     * The quantity in unit of measurement per lot. For example, it is 1000 barrels per lot for Brent.
     *
     * @return the value
     */
    public int unitQuantity() {
        return Codec.getIntBE(buffer, offset + UNIT_QUANTITY_OFFSET);
    }

    /**
     * Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Clearing limit admin related
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearedAlias() {
        return clearedAliasView.wrap(buffer, offset + CLEARED_ALIAS_OFFSET);
    }

    /**
     * Minimum Price, OrderPriceDenominator should be applied to this field
     *
     * @return the value
     */
    public long minPrice() {
        return Codec.getLongBE(buffer, offset + MIN_PRICE_OFFSET);
    }

    /**
     * Maximum Price, OrderPriceDenominator should be applied to this field
     *
     * @return the value
     */
    public long maxPrice() {
        return Codec.getLongBE(buffer, offset + MAX_PRICE_OFFSET);
    }

    /**
     * ID of the product that the contract/market is under.
     *
     * @return the value
     */
    public int productId() {
        return Codec.getIntBE(buffer, offset + PRODUCT_ID_OFFSET);
    }

    /**
     * Name of the product that the contract/market is under
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productName() {
        return productNameView.wrap(buffer, offset + PRODUCT_NAME_OFFSET);
    }

    /**
     * ID of the hub for the contract/market
     *
     * @return the value
     */
    public int hubId() {
        return Codec.getIntBE(buffer, offset + HUB_ID_OFFSET);
    }

    /**
     * Alias of the hub for the contract/market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView hubAlias() {
        return hubAliasView.wrap(buffer, offset + HUB_ALIAS_OFFSET);
    }

    /**
     * StripID
     *
     * @return the value
     */
    public int stripId() {
        return Codec.getIntBE(buffer, offset + STRIP_ID_OFFSET);
    }

    /**
     * Name of the strip for the contract/market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stripName() {
        return stripNameView.wrap(buffer, offset + STRIP_NAME_OFFSET);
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
     * Market Identifier Code for the market.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView micCode() {
        return micCodeView.wrap(buffer, offset + MIC_CODE_OFFSET);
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
        return (Codec.getIntBE(buffer, offset + MIC_CODE_OFFSET) & 0xFFFFFFFFL);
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
     * Denominator for OffExchangeIncrementQty.
     *
     * @return the character
     */
    public char offExchangeIncrementQtyDenominator() {
        return (char) (buffer.getByte(offset + OFF_EXCHANGE_INCREMENT_QTY_DENOMINATOR_OFFSET) & 0xFF);
    }

    /**
     * Off exchange increment qty. OffExchangeIncrementQtyDenominator should be applied to this field.
     *
     * @return the value
     */
    public int offExchangeIncrementQty() {
        return Codec.getIntBE(buffer, offset + OFF_EXCHANGE_INCREMENT_QTY_OFFSET);
    }

    /**
     * Off exchange increment price.
     *
     * @return the value
     */
    public int offExchangeIncrementPrice() {
        return Codec.getIntBE(buffer, offset + OFF_EXCHANGE_INCREMENT_PRICE_OFFSET);
    }

    /**
     * Off exchange options increment price. NumDecimalsOptionsPrice should be applied to this field
     *
     * @return the value
     */
    public int offExchangeIncrementOptionPrice() {
        return Codec.getIntBE(buffer, offset + OFF_EXCHANGE_INCREMENT_OPTION_PRICE_OFFSET);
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
     * The ISIN of the security this market is associated with. This is currently only populated for Liffe Equity markets.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIsin() {
        return underlyingIsinView.wrap(buffer, offset + UNDERLYING_ISIN_OFFSET);
    }

    /**
     * Only used for OffExchangeIncrementOptionPrice.
     *
     * @return the character
     */
    public char numDecimalsOptionsPrice() {
        return (char) (buffer.getByte(offset + NUM_DECIMALS_OPTIONS_PRICE_OFFSET) & 0xFF);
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
     * Number of cycles for a contract.
     *
     * @return the value
     */
    public short oldNumOfCycles() {
        return Codec.getShortBE(buffer, offset + OLD_NUM_OF_CYCLES_OFFSET);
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
        MarketTypeId marketTypeId = marketTypeId();
        if (marketTypeId == null) {
            builder.append(", marketTypeId=").append(marketTypeIdRaw());
        }
        else {
            builder.append(", marketTypeId=").append(marketTypeId.name());
        }
        builder.append(", orderPriceDenominator=").append(orderPriceDenominator());
        builder.append(", incrementPrice=").append(incrementPrice());
        builder.append(", incrementQty=").append(incrementQty());
        builder.append(", lotSize=").append(lotSize());
        builder.append(", marketDesc=").append(marketDesc());
        builder.append(", maturityYear=").append(maturityYear());
        builder.append(", maturityMonth=").append(maturityMonth());
        builder.append(", maturityDay=").append(maturityDay());
        builder.append(", dealPriceDenominator=").append(dealPriceDenominator());
        builder.append(", minQty=").append(minQty());
        builder.append(", unitQuantity=").append(unitQuantity());
        builder.append(", currency=").append(currency());
        builder.append(", clearedAlias=").append(clearedAlias());
        builder.append(", minPrice=").append(minPrice());
        builder.append(", maxPrice=").append(maxPrice());
        builder.append(", productId=").append(productId());
        builder.append(", productName=").append(productName());
        builder.append(", hubId=").append(hubId());
        builder.append(", hubAlias=").append(hubAlias());
        builder.append(", stripId=").append(stripId());
        builder.append(", stripName=").append(stripName());
        builder.append(", settlePriceDenominator=").append(settlePriceDenominator());
        builder.append(", micCode=").append(micCode());
        builder.append(", unitQtyDenominator=").append(unitQtyDenominator());
        builder.append(", offExchangeIncrementQtyDenominator=").append(offExchangeIncrementQtyDenominator());
        builder.append(", offExchangeIncrementQty=").append(offExchangeIncrementQty());
        builder.append(", offExchangeIncrementPrice=").append(offExchangeIncrementPrice());
        builder.append(", offExchangeIncrementOptionPrice=").append(offExchangeIncrementOptionPrice());
        builder.append(", contractSymbol=").append(contractSymbol());
        builder.append(", underlyingIsin=").append(underlyingIsin());
        builder.append(", numDecimalsOptionsPrice=").append(numDecimalsOptionsPrice());
        builder.append(", hedgeMarketId=").append(hedgeMarketId());
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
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
        builder.append(", oldNumOfCycles=").append(oldNumOfCycles());
        builder.append(", numOfCycles=").append(numOfCycles());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
