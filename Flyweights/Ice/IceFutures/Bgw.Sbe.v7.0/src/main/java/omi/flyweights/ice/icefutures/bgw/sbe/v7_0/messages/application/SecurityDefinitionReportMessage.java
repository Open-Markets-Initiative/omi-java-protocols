package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.AonAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.BlockOnly;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.Clearable;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.ExchangeSilo;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.FlexAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.FlexStrikeAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.GtAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.HedgeOnly;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.IsDividendAdjusted;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.MarketTransparencyType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.MifidRegulatedMarketOptional;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.NonCommoditizedMarket;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OverrideBlockMin;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.PutOrCall;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SecurityResponseType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SecurityTradingStatus;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SettlMethod;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.StrikeExerciseStyle;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.TestMarketIndicatorOptional;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.BlockDetailsGroupEntry;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.BlockDetailsGroupList;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.SecurityAltIdGroupEntry;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.SecurityAltIdGroupList;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.DecodeException;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the SecurityDefinitionReportMessage message from the Bgw protocol.
 *
 * <p>
 * SecurityDefinitionReportMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Report Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 269;

    /**
     * Where {@link #securityReqId()} starts, from the message's start.
     */
    public static final int SECURITY_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #securityResponseType()} starts, from the message's start.
     */
    public static final int SECURITY_RESPONSE_TYPE_OFFSET = 4;

    /**
     * Where {@link #securityResponseId()} starts, from the message's start.
     */
    public static final int SECURITY_RESPONSE_ID_OFFSET = 5;

    /**
     * Where {@link #marketTypeId()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_ID_OFFSET = 9;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 13;

    /**
     * Where {@link #exchangeSilo()} starts, from the message's start.
     */
    public static final int EXCHANGE_SILO_OFFSET = 17;

    /**
     * Where {@link #noRpts()} starts, from the message's start.
     */
    public static final int NO_RPTS_OFFSET = 18;

    /**
     * Where {@link #listSeqNo()} starts, from the message's start.
     */
    public static final int LIST_SEQ_NO_OFFSET = 22;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 26;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 30;

    /**
     * Where {@link #securitySubTypeOptional()} starts, from the message's start.
     */
    public static final int SECURITY_SUB_TYPE_OPTIONAL_OFFSET = 42;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 44;

    /**
     * Where {@link #screenLastTradeDate()} starts, from the message's start.
     */
    public static final int SCREEN_LAST_TRADE_DATE_OFFSET = 46;

    /**
     * Where {@link #contractMultiplier()} starts, from the message's start.
     */
    public static final int CONTRACT_MULTIPLIER_OFFSET = 48;

    /**
     * Where {@link #startDate()} starts, from the message's start.
     */
    public static final int START_DATE_OFFSET = 52;

    /**
     * Where {@link #endDate()} starts, from the message's start.
     */
    public static final int END_DATE_OFFSET = 54;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 56;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 57;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 9;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 65;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 66;

    /**
     * Where {@link #settlMethod()} starts, from the message's start.
     */
    public static final int SETTL_METHOD_OFFSET = 78;

    /**
     * Where {@link #strikeExerciseStyle()} starts, from the message's start.
     */
    public static final int STRIKE_EXERCISE_STYLE_OFFSET = 79;

    /**
     * Where {@link #incrementQty()} starts, from the message's start.
     */
    public static final int INCREMENT_QTY_OFFSET = 80;

    /**
     * The decimal places of {@link #incrementQty()}: its raw integer is the value times ten to this power.
     */
    public static final int INCREMENT_QTY_DECIMALS = 9;

    /**
     * Where {@link #incrementPrice()} starts, from the message's start.
     */
    public static final int INCREMENT_PRICE_OFFSET = 88;

    /**
     * The decimal places of {@link #incrementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INCREMENT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #minPrice()} starts, from the message's start.
     */
    public static final int MIN_PRICE_OFFSET = 96;

    /**
     * The decimal places of {@link #minPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_DECIMALS = 9;

    /**
     * Where {@link #maxPrice()} starts, from the message's start.
     */
    public static final int MAX_PRICE_OFFSET = 104;

    /**
     * The decimal places of {@link #maxPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_DECIMALS = 9;

    /**
     * Where {@link #offExchangeIncrementPrice()} starts, from the message's start.
     */
    public static final int OFF_EXCHANGE_INCREMENT_PRICE_OFFSET = 112;

    /**
     * The decimal places of {@link #offExchangeIncrementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OFF_EXCHANGE_INCREMENT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #offExchangeIncrementQty()} starts, from the message's start.
     */
    public static final int OFF_EXCHANGE_INCREMENT_QTY_OFFSET = 120;

    /**
     * The decimal places of {@link #offExchangeIncrementQty()}: its raw integer is the value times ten to this power.
     */
    public static final int OFF_EXCHANGE_INCREMENT_QTY_DECIMALS = 9;

    /**
     * Where {@link #screenTickValue()} starts, from the message's start.
     */
    public static final int SCREEN_TICK_VALUE_OFFSET = 128;

    /**
     * The decimal places of {@link #screenTickValue()}: its raw integer is the value times ten to this power.
     */
    public static final int SCREEN_TICK_VALUE_DECIMALS = 9;

    /**
     * Where {@link #blockTickValue()} starts, from the message's start.
     */
    public static final int BLOCK_TICK_VALUE_OFFSET = 136;

    /**
     * The decimal places of {@link #blockTickValue()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_TICK_VALUE_DECIMALS = 9;

    /**
     * Where {@link #lotSize()} starts, from the message's start.
     */
    public static final int LOT_SIZE_OFFSET = 144;

    /**
     * Where {@link #contractSize()} starts, from the message's start.
     */
    public static final int CONTRACT_SIZE_OFFSET = 148;

    /**
     * Where {@link #numOfDecimalPrice()} starts, from the message's start.
     */
    public static final int NUM_OF_DECIMAL_PRICE_OFFSET = 152;

    /**
     * Where {@link #numOfDecimalQty()} starts, from the message's start.
     */
    public static final int NUM_OF_DECIMAL_QTY_OFFSET = 153;

    /**
     * Where {@link #granularity()} starts, from the message's start.
     */
    public static final int GRANULARITY_OFFSET = 154;

    /**
     * Where {@link #baseNumLots()} starts, from the message's start.
     */
    public static final int BASE_NUM_LOTS_OFFSET = 166;

    /**
     * Where {@link #tickValue()} starts, from the message's start.
     */
    public static final int TICK_VALUE_OFFSET = 170;

    /**
     * The decimal places of {@link #tickValue()}: its raw integer is the value times ten to this power.
     */
    public static final int TICK_VALUE_DECIMALS = 9;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 178;

    /**
     * Where {@link #clearable()} starts, from the message's start.
     */
    public static final int CLEARABLE_OFFSET = 182;

    /**
     * Where {@link #hedgeProductId()} starts, from the message's start.
     */
    public static final int HEDGE_PRODUCT_ID_OFFSET = 183;

    /**
     * Where {@link #hedgeMarketId()} starts, from the message's start.
     */
    public static final int HEDGE_MARKET_ID_OFFSET = 187;

    /**
     * Where {@link #hedgeOnly()} starts, from the message's start.
     */
    public static final int HEDGE_ONLY_OFFSET = 191;

    /**
     * Where {@link #isDividendAdjusted()} starts, from the message's start.
     */
    public static final int IS_DIVIDEND_ADJUSTED_OFFSET = 192;

    /**
     * Where {@link #denominator()} starts, from the message's start.
     */
    public static final int DENOMINATOR_OFFSET = 193;

    /**
     * Where {@link #initialMargin()} starts, from the message's start.
     */
    public static final int INITIAL_MARGIN_OFFSET = 197;

    /**
     * Where {@link #impliedType()} starts, from the message's start.
     */
    public static final int IMPLIED_TYPE_OFFSET = 201;

    /**
     * Where {@link #numOfDecimalStrikePrice()} starts, from the message's start.
     */
    public static final int NUM_OF_DECIMAL_STRIKE_PRICE_OFFSET = 202;

    /**
     * Where {@link #numOfCycles()} starts, from the message's start.
     */
    public static final int NUM_OF_CYCLES_OFFSET = 203;

    /**
     * Where {@link #lotSizeMultiplier()} starts, from the message's start.
     */
    public static final int LOT_SIZE_MULTIPLIER_OFFSET = 205;

    /**
     * The decimal places of {@link #lotSizeMultiplier()}: its raw integer is the value times ten to this power.
     */
    public static final int LOT_SIZE_MULTIPLIER_DECIMALS = 9;

    /**
     * Where {@link #stripType()} starts, from the message's start.
     */
    public static final int STRIP_TYPE_OFFSET = 213;

    /**
     * Where {@link #stripId()} starts, from the message's start.
     */
    public static final int STRIP_ID_OFFSET = 215;

    /**
     * Where {@link #blockOnly()} starts, from the message's start.
     */
    public static final int BLOCK_ONLY_OFFSET = 219;

    /**
     * Where {@link #flexAllowed()} starts, from the message's start.
     */
    public static final int FLEX_ALLOWED_OFFSET = 220;

    /**
     * Where {@link #gtAllowed()} starts, from the message's start.
     */
    public static final int GT_ALLOWED_OFFSET = 221;

    /**
     * Where {@link #aonAllowed()} starts, from the message's start.
     */
    public static final int AON_ALLOWED_OFFSET = 222;

    /**
     * Where {@link #mifidRegulatedMarketOptional()} starts, from the message's start.
     */
    public static final int MIFID_REGULATED_MARKET_OPTIONAL_OFFSET = 223;

    /**
     * Where {@link #flexStrikeAllowed()} starts, from the message's start.
     */
    public static final int FLEX_STRIKE_ALLOWED_OFFSET = 224;

    /**
     * Where {@link #hubId()} starts, from the message's start.
     */
    public static final int HUB_ID_OFFSET = 225;

    /**
     * Where {@link #overrideBlockMin()} starts, from the message's start.
     */
    public static final int OVERRIDE_BLOCK_MIN_OFFSET = 229;

    /**
     * Where {@link #testMarketIndicatorOptional()} starts, from the message's start.
     */
    public static final int TEST_MARKET_INDICATOR_OPTIONAL_OFFSET = 230;

    /**
     * Where {@link #refSprdProductId()} starts, from the message's start.
     */
    public static final int REF_SPRD_PRODUCT_ID_OFFSET = 231;

    /**
     * Where {@link #marketTransparencyType()} starts, from the message's start.
     */
    public static final int MARKET_TRANSPARENCY_TYPE_OFFSET = 235;

    /**
     * Where {@link #nonCommoditizedMarket()} starts, from the message's start.
     */
    public static final int NON_COMMODITIZED_MARKET_OFFSET = 236;

    /**
     * Where {@link #blockDetailsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int BLOCK_DETAILS_GROUPS_BLOCK_LENGTH_OFFSET = 237;

    /**
     * Where {@link #blockDetailsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int BLOCK_DETAILS_GROUPS_NUM_IN_GROUP_OFFSET = 239;

    /**
     * Where {@link #blockDetailsGroup()} starts, from the message's start.
     */
    public static final int BLOCK_DETAILS_GROUP_OFFSET = 241;

    private final TextView cfiCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView granularityView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView securityIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView unitOfMeasureDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView priceDenominationDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView clearedAliasDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView securityDescDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView priceUnitDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView stripNameDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView hubNameDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView hubAliasDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView securityExchangeDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView physicalCodeDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView homeExchangeDataView = new TextView(0, (byte) ' ', false, false);

    private final BlockDetailsGroupList blockDetailsGroupList = new BlockDetailsGroupList();

    private final SecurityAltIdGroupList securityAltIdGroupList = new SecurityAltIdGroupList();

    private int blockDetailsGroupStart;

    private int blockDetailsGroupCount;

    private int blockDetailsGroupStride;

    private int blockDetailsGroupEnd;

    private int securityAltIdGroupStart;

    private int securityAltIdGroupCount;

    private int securityAltIdGroupStride;

    private int securityAltIdGroupEnd;

    private int securityIdDataStart;

    private int securityIdDataEnd;

    private int unitOfMeasureDataStart;

    private int unitOfMeasureDataEnd;

    private int priceDenominationDataStart;

    private int priceDenominationDataEnd;

    private int clearedAliasDataStart;

    private int clearedAliasDataEnd;

    private int securityDescDataStart;

    private int securityDescDataEnd;

    private int priceUnitDataStart;

    private int priceUnitDataEnd;

    private int stripNameDataStart;

    private int stripNameDataEnd;

    private int hubNameDataStart;

    private int hubNameDataEnd;

    private int hubAliasDataStart;

    private int hubAliasDataEnd;

    private int securityExchangeDataStart;

    private int securityExchangeDataEnd;

    private int physicalCodeDataStart;

    private int physicalCodeDataEnd;

    private int homeExchangeDataStart;

    private int homeExchangeDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionReportMessage() {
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

        at = BLOCK_DETAILS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = blockDetailsGroupsNumInGroup();
        stride = blockDetailsGroupsBlockLength();
        if (stride < BlockDetailsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Report Message states its Block Details Group entries are " + stride + " bytes, fewer than the " + BlockDetailsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        blockDetailsGroupStart = (int) at;
        blockDetailsGroupCount = (int) count;
        blockDetailsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        blockDetailsGroupEnd = (int) at;

        at = blockDetailsGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = securityAltIdGroupsNumInGroup();
        stride = securityAltIdGroupsBlockLength();
        if (stride < SecurityAltIdGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Report Message states its Security Alt Id Group entries are " + stride + " bytes, fewer than the " + SecurityAltIdGroupEntry.BYTE_LENGTH + " this library reads");
        }
        securityAltIdGroupStart = (int) at;
        securityAltIdGroupCount = (int) count;
        securityAltIdGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        securityAltIdGroupEnd = (int) at;

        at = securityAltIdGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = securityIdSecurityIdLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Message states a Security Id Data of " + count + " bytes");
        }
        securityIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        securityIdDataEnd = (int) at;

        at = securityIdDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = unitOfMeasureUnitOfMeasureLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Message states a Unit Of Measure Data of " + count + " bytes");
        }
        unitOfMeasureDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        unitOfMeasureDataEnd = (int) at;

        at = unitOfMeasureDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = priceDenominationPriceDenominationLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Message states a Price Denomination Data of " + count + " bytes");
        }
        priceDenominationDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        priceDenominationDataEnd = (int) at;

        at = priceDenominationDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = clearedAliasClearedAliasLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Message states a Cleared Alias Data of " + count + " bytes");
        }
        clearedAliasDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        clearedAliasDataEnd = (int) at;

        at = clearedAliasDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = securityDescSecurityDescLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Message states a Security Desc Data of " + count + " bytes");
        }
        securityDescDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        securityDescDataEnd = (int) at;

        at = securityDescDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = priceUnitPriceUnitLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Message states a Price Unit Data of " + count + " bytes");
        }
        priceUnitDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        priceUnitDataEnd = (int) at;

        at = priceUnitDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = stripNameStripNameLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Message states a Strip Name Data of " + count + " bytes");
        }
        stripNameDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        stripNameDataEnd = (int) at;

        at = stripNameDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = hubNameHubNameLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Message states a Hub Name Data of " + count + " bytes");
        }
        hubNameDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        hubNameDataEnd = (int) at;

        at = hubNameDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = hubAliasHubAliasLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Message states a Hub Alias Data of " + count + " bytes");
        }
        hubAliasDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        hubAliasDataEnd = (int) at;

        at = hubAliasDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = securityExchangeSecurityExchangeLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Message states a Security Exchange Data of " + count + " bytes");
        }
        securityExchangeDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        securityExchangeDataEnd = (int) at;

        at = securityExchangeDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = physicalCodePhysicalCodeLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Message states a Physical Code Data of " + count + " bytes");
        }
        physicalCodeDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        physicalCodeDataEnd = (int) at;

        at = physicalCodeDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = homeExchangeHomeExchangeLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Message states a Home Exchange Data of " + count + " bytes");
        }
        homeExchangeDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        homeExchangeDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * securityReqID
     *
     * @return the value
     */
    public int securityReqId() {
        return Codec.getIntLE(buffer, offset + SECURITY_REQ_ID_OFFSET);
    }

    /**
     * securityResponseType
     *
     * @return the value, or null when the protocol declares none for {@link #securityResponseTypeRaw()}
     */
    public SecurityResponseType securityResponseType() {
        return SecurityResponseType.get(securityResponseTypeRaw());
    }

    /**
     * securityResponseType
     *
     * @return the value as it was sent
     */
    public short securityResponseTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_RESPONSE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * securityResponseID
     *
     * @return the value
     */
    public int securityResponseId() {
        return Codec.getIntLE(buffer, offset + SECURITY_RESPONSE_ID_OFFSET);
    }

    /**
     * marketTypeID
     *
     * @return the value
     */
    public int marketTypeId() {
        return Codec.getIntLE(buffer, offset + MARKET_TYPE_ID_OFFSET);
    }

    /**
     * symbol
     *
     * @return the value
     */
    public int symbol() {
        return Codec.getIntLE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * exchangeSilo
     *
     * @return the value, or null when the protocol declares none for {@link #exchangeSiloRaw()}
     */
    public ExchangeSilo exchangeSilo() {
        return ExchangeSilo.get(exchangeSiloRaw());
    }

    /**
     * exchangeSilo
     *
     * @return the value as it was sent
     */
    public short exchangeSiloRaw() {
        return (short) (buffer.getByte(offset + EXCHANGE_SILO_OFFSET) & 0xFF);
    }

    /**
     * noRpts
     *
     * @return the value
     */
    public int noRpts() {
        return Codec.getIntLE(buffer, offset + NO_RPTS_OFFSET);
    }

    /**
     * listSeqNo
     *
     * @return the value
     */
    public int listSeqNo() {
        return Codec.getIntLE(buffer, offset + LIST_SEQ_NO_OFFSET);
    }

    /**
     * underlyingSymbol
     *
     * @return the value
     */
    public int underlyingSymbol() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * cfiCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * securitySubType
     *
     * @return the value
     */
    public short securitySubTypeOptional() {
        return Codec.getShortLE(buffer, offset + SECURITY_SUB_TYPE_OPTIONAL_OFFSET);
    }

    /**
     * maturityDate
     *
     * @return the value
     */
    public int maturityDate() {
        return Codec.getShortLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * screenLastTradeDate
     *
     * @return the value
     */
    public int screenLastTradeDate() {
        return Codec.getShortLE(buffer, offset + SCREEN_LAST_TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * contractMultiplier
     *
     * @return the value
     */
    public int contractMultiplier() {
        return Codec.getIntLE(buffer, offset + CONTRACT_MULTIPLIER_OFFSET);
    }

    /**
     * startDate
     *
     * @return the value
     */
    public int startDate() {
        return Codec.getShortLE(buffer, offset + START_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * endDate
     *
     * @return the value
     */
    public int endDate() {
        return Codec.getShortLE(buffer, offset + END_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * putOrCall
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * putOrCall
     *
     * @return the value as it was sent
     */
    public short putOrCallRaw() {
        return (short) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * strikePrice
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * securityTradingStatus
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * securityTradingStatus
     *
     * @return the value as it was sent
     */
    public short securityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * settlMethod
     *
     * @return the value, or null when the protocol declares none for {@link #settlMethodRaw()}
     */
    public SettlMethod settlMethod() {
        return SettlMethod.get(settlMethodRaw());
    }

    /**
     * settlMethod
     *
     * @return the value as it was sent
     */
    public char settlMethodRaw() {
        return (char) (buffer.getByte(offset + SETTL_METHOD_OFFSET) & 0xFF);
    }

    /**
     * strikeExerciseStyle
     *
     * @return the value, or null when the protocol declares none for {@link #strikeExerciseStyleRaw()}
     */
    public StrikeExerciseStyle strikeExerciseStyle() {
        return StrikeExerciseStyle.get(strikeExerciseStyleRaw());
    }

    /**
     * strikeExerciseStyle
     *
     * @return the value as it was sent
     */
    public short strikeExerciseStyleRaw() {
        return (short) (buffer.getByte(offset + STRIKE_EXERCISE_STYLE_OFFSET) & 0xFF);
    }

    /**
     * incrementQty
     *
     * @return the raw integer, the value times ten to the power of INCREMENT_QTY_DECIMALS
     */
    public long incrementQty() {
        return Codec.getLongLE(buffer, offset + INCREMENT_QTY_OFFSET);
    }

    /**
     * incrementPrice
     *
     * @return the raw integer, the value times ten to the power of INCREMENT_PRICE_DECIMALS
     */
    public long incrementPrice() {
        return Codec.getLongLE(buffer, offset + INCREMENT_PRICE_OFFSET);
    }

    /**
     * minPrice
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_DECIMALS
     */
    public long minPrice() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_OFFSET);
    }

    /**
     * maxPrice
     *
     * @return the raw integer, the value times ten to the power of MAX_PRICE_DECIMALS
     */
    public long maxPrice() {
        return Codec.getLongLE(buffer, offset + MAX_PRICE_OFFSET);
    }

    /**
     * offExchangeIncrementPrice
     *
     * @return the raw integer, the value times ten to the power of OFF_EXCHANGE_INCREMENT_PRICE_DECIMALS
     */
    public long offExchangeIncrementPrice() {
        return Codec.getLongLE(buffer, offset + OFF_EXCHANGE_INCREMENT_PRICE_OFFSET);
    }

    /**
     * offExchangeIncrementQty
     *
     * @return the raw integer, the value times ten to the power of OFF_EXCHANGE_INCREMENT_QTY_DECIMALS
     */
    public long offExchangeIncrementQty() {
        return Codec.getLongLE(buffer, offset + OFF_EXCHANGE_INCREMENT_QTY_OFFSET);
    }

    /**
     * screenTickValue
     *
     * @return the raw integer, the value times ten to the power of SCREEN_TICK_VALUE_DECIMALS
     */
    public long screenTickValue() {
        return Codec.getLongLE(buffer, offset + SCREEN_TICK_VALUE_OFFSET);
    }

    /**
     * blockTickValue
     *
     * @return the raw integer, the value times ten to the power of BLOCK_TICK_VALUE_DECIMALS
     */
    public long blockTickValue() {
        return Codec.getLongLE(buffer, offset + BLOCK_TICK_VALUE_OFFSET);
    }

    /**
     * lotSize
     *
     * @return the value
     */
    public int lotSize() {
        return Codec.getIntLE(buffer, offset + LOT_SIZE_OFFSET);
    }

    /**
     * contractSize
     *
     * @return the value
     */
    public int contractSize() {
        return Codec.getIntLE(buffer, offset + CONTRACT_SIZE_OFFSET);
    }

    /**
     * numOfDecimalPrice
     *
     * @return the value
     */
    public byte numOfDecimalPrice() {
        return buffer.getByte(offset + NUM_OF_DECIMAL_PRICE_OFFSET);
    }

    /**
     * numOfDecimalQty
     *
     * @return the value
     */
    public byte numOfDecimalQty() {
        return buffer.getByte(offset + NUM_OF_DECIMAL_QTY_OFFSET);
    }

    /**
     * granularity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView granularity() {
        return granularityView.wrap(buffer, offset + GRANULARITY_OFFSET);
    }

    /**
     * baseNumLots
     *
     * @return the value
     */
    public int baseNumLots() {
        return Codec.getIntLE(buffer, offset + BASE_NUM_LOTS_OFFSET);
    }

    /**
     * tickValue
     *
     * @return the raw integer, the value times ten to the power of TICK_VALUE_DECIMALS
     */
    public long tickValue() {
        return Codec.getLongLE(buffer, offset + TICK_VALUE_OFFSET);
    }

    /**
     * productID
     *
     * @return the value
     */
    public int productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET);
    }

    /**
     * clearable
     *
     * @return the value, or null when the protocol declares none for {@link #clearableRaw()}
     */
    public Clearable clearable() {
        return Clearable.get(clearableRaw());
    }

    /**
     * clearable
     *
     * @return the value as it was sent
     */
    public short clearableRaw() {
        return (short) (buffer.getByte(offset + CLEARABLE_OFFSET) & 0xFF);
    }

    /**
     * hedgeProductID
     *
     * @return the value
     */
    public int hedgeProductId() {
        return Codec.getIntLE(buffer, offset + HEDGE_PRODUCT_ID_OFFSET);
    }

    /**
     * hedgeMarketID
     *
     * @return the value
     */
    public int hedgeMarketId() {
        return Codec.getIntLE(buffer, offset + HEDGE_MARKET_ID_OFFSET);
    }

    /**
     * hedgeOnly
     *
     * @return the value, or null when the protocol declares none for {@link #hedgeOnlyRaw()}
     */
    public HedgeOnly hedgeOnly() {
        return HedgeOnly.get(hedgeOnlyRaw());
    }

    /**
     * hedgeOnly
     *
     * @return the value as it was sent
     */
    public short hedgeOnlyRaw() {
        return (short) (buffer.getByte(offset + HEDGE_ONLY_OFFSET) & 0xFF);
    }

    /**
     * isDividendAdjusted
     *
     * @return the value, or null when the protocol declares none for {@link #isDividendAdjustedRaw()}
     */
    public IsDividendAdjusted isDividendAdjusted() {
        return IsDividendAdjusted.get(isDividendAdjustedRaw());
    }

    /**
     * isDividendAdjusted
     *
     * @return the value as it was sent
     */
    public short isDividendAdjustedRaw() {
        return (short) (buffer.getByte(offset + IS_DIVIDEND_ADJUSTED_OFFSET) & 0xFF);
    }

    /**
     * denominator
     *
     * @return the value
     */
    public int denominator() {
        return Codec.getIntLE(buffer, offset + DENOMINATOR_OFFSET);
    }

    /**
     * initialMargin
     *
     * @return the value
     */
    public int initialMargin() {
        return Codec.getIntLE(buffer, offset + INITIAL_MARGIN_OFFSET);
    }

    /**
     * impliedType
     *
     * @return the character
     */
    public char impliedType() {
        return (char) (buffer.getByte(offset + IMPLIED_TYPE_OFFSET) & 0xFF);
    }

    /**
     * numOfDecimalStrikePrice
     *
     * @return the value
     */
    public byte numOfDecimalStrikePrice() {
        return buffer.getByte(offset + NUM_OF_DECIMAL_STRIKE_PRICE_OFFSET);
    }

    /**
     * numOfCycles
     *
     * @return the value
     */
    public short numOfCycles() {
        return Codec.getShortLE(buffer, offset + NUM_OF_CYCLES_OFFSET);
    }

    /**
     * lotSizeMultiplier
     *
     * @return the raw integer, the value times ten to the power of LOT_SIZE_MULTIPLIER_DECIMALS
     */
    public long lotSizeMultiplier() {
        return Codec.getLongLE(buffer, offset + LOT_SIZE_MULTIPLIER_OFFSET);
    }

    /**
     * stripType
     *
     * @return the value
     */
    public short stripType() {
        return Codec.getShortLE(buffer, offset + STRIP_TYPE_OFFSET);
    }

    /**
     * stripID
     *
     * @return the value
     */
    public int stripId() {
        return Codec.getIntLE(buffer, offset + STRIP_ID_OFFSET);
    }

    /**
     * blockOnly
     *
     * @return the value, or null when the protocol declares none for {@link #blockOnlyRaw()}
     */
    public BlockOnly blockOnly() {
        return BlockOnly.get(blockOnlyRaw());
    }

    /**
     * blockOnly
     *
     * @return the value as it was sent
     */
    public short blockOnlyRaw() {
        return (short) (buffer.getByte(offset + BLOCK_ONLY_OFFSET) & 0xFF);
    }

    /**
     * flexAllowed
     *
     * @return the value, or null when the protocol declares none for {@link #flexAllowedRaw()}
     */
    public FlexAllowed flexAllowed() {
        return FlexAllowed.get(flexAllowedRaw());
    }

    /**
     * flexAllowed
     *
     * @return the value as it was sent
     */
    public short flexAllowedRaw() {
        return (short) (buffer.getByte(offset + FLEX_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * gtAllowed
     *
     * @return the value, or null when the protocol declares none for {@link #gtAllowedRaw()}
     */
    public GtAllowed gtAllowed() {
        return GtAllowed.get(gtAllowedRaw());
    }

    /**
     * gtAllowed
     *
     * @return the value as it was sent
     */
    public short gtAllowedRaw() {
        return (short) (buffer.getByte(offset + GT_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * aonAllowed
     *
     * @return the value, or null when the protocol declares none for {@link #aonAllowedRaw()}
     */
    public AonAllowed aonAllowed() {
        return AonAllowed.get(aonAllowedRaw());
    }

    /**
     * aonAllowed
     *
     * @return the value as it was sent
     */
    public short aonAllowedRaw() {
        return (short) (buffer.getByte(offset + AON_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * mifidRegulatedMarket
     *
     * @return the value, or null when the protocol declares none for {@link #mifidRegulatedMarketOptionalRaw()}
     */
    public MifidRegulatedMarketOptional mifidRegulatedMarketOptional() {
        return MifidRegulatedMarketOptional.get(mifidRegulatedMarketOptionalRaw());
    }

    /**
     * mifidRegulatedMarket
     *
     * @return the value as it was sent
     */
    public short mifidRegulatedMarketOptionalRaw() {
        return (short) (buffer.getByte(offset + MIFID_REGULATED_MARKET_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * flexStrikeAllowed
     *
     * @return the value, or null when the protocol declares none for {@link #flexStrikeAllowedRaw()}
     */
    public FlexStrikeAllowed flexStrikeAllowed() {
        return FlexStrikeAllowed.get(flexStrikeAllowedRaw());
    }

    /**
     * flexStrikeAllowed
     *
     * @return the value as it was sent
     */
    public short flexStrikeAllowedRaw() {
        return (short) (buffer.getByte(offset + FLEX_STRIKE_ALLOWED_OFFSET) & 0xFF);
    }

    /**
     * hubID
     *
     * @return the value
     */
    public int hubId() {
        return Codec.getIntLE(buffer, offset + HUB_ID_OFFSET);
    }

    /**
     * overrideBlockMin
     *
     * @return the value, or null when the protocol declares none for {@link #overrideBlockMinRaw()}
     */
    public OverrideBlockMin overrideBlockMin() {
        return OverrideBlockMin.get(overrideBlockMinRaw());
    }

    /**
     * overrideBlockMin
     *
     * @return the value as it was sent
     */
    public short overrideBlockMinRaw() {
        return (short) (buffer.getByte(offset + OVERRIDE_BLOCK_MIN_OFFSET) & 0xFF);
    }

    /**
     * testMarketIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #testMarketIndicatorOptionalRaw()}
     */
    public TestMarketIndicatorOptional testMarketIndicatorOptional() {
        return TestMarketIndicatorOptional.get(testMarketIndicatorOptionalRaw());
    }

    /**
     * testMarketIndicator
     *
     * @return the value as it was sent
     */
    public short testMarketIndicatorOptionalRaw() {
        return (short) (buffer.getByte(offset + TEST_MARKET_INDICATOR_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * refSprdProductID
     *
     * @return the value
     */
    public int refSprdProductId() {
        return Codec.getIntLE(buffer, offset + REF_SPRD_PRODUCT_ID_OFFSET);
    }

    /**
     * marketTransparencyType
     *
     * @return the value, or null when the protocol declares none for {@link #marketTransparencyTypeRaw()}
     */
    public MarketTransparencyType marketTransparencyType() {
        return MarketTransparencyType.get(marketTransparencyTypeRaw());
    }

    /**
     * marketTransparencyType
     *
     * @return the value as it was sent
     */
    public short marketTransparencyTypeRaw() {
        return (short) (buffer.getByte(offset + MARKET_TRANSPARENCY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * nonCommoditizedMarket
     *
     * @return the value, or null when the protocol declares none for {@link #nonCommoditizedMarketRaw()}
     */
    public NonCommoditizedMarket nonCommoditizedMarket() {
        return NonCommoditizedMarket.get(nonCommoditizedMarketRaw());
    }

    /**
     * nonCommoditizedMarket
     *
     * @return the value as it was sent
     */
    public short nonCommoditizedMarketRaw() {
        return (short) (buffer.getByte(offset + NON_COMMODITIZED_MARKET_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int blockDetailsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + BLOCK_DETAILS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int blockDetailsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + BLOCK_DETAILS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int securityAltIdGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfSecurityAltIdGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfSecurityAltIdGroupsBlockLength() {
        return blockDetailsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int securityAltIdGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + offsetOfSecurityAltIdGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfSecurityAltIdGroupsNumInGroup() {
        return blockDetailsGroupEnd + 2;
    }

    /**
     * Security Id Length
     *
     * @return the value
     */
    public int securityIdSecurityIdLength() {
        return Codec.getShortLE(buffer, offset + offsetOfSecurityIdSecurityIdLength()) & 0xFFFF;
    }

    private int offsetOfSecurityIdSecurityIdLength() {
        return securityAltIdGroupEnd;
    }

    /**
     * Security Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView securityIdData() {
        return securityIdDataView.wrap(buffer, offset + offsetOfSecurityIdData(), securityIdDataEnd - securityIdDataStart);
    }

    private int offsetOfSecurityIdData() {
        return securityAltIdGroupEnd + 2;
    }

    /**
     * Unit Of Measure Length
     *
     * @return the value
     */
    public int unitOfMeasureUnitOfMeasureLength() {
        return Codec.getShortLE(buffer, offset + offsetOfUnitOfMeasureUnitOfMeasureLength()) & 0xFFFF;
    }

    private int offsetOfUnitOfMeasureUnitOfMeasureLength() {
        return securityIdDataEnd;
    }

    /**
     * Unit Of Measure Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView unitOfMeasureData() {
        return unitOfMeasureDataView.wrap(buffer, offset + offsetOfUnitOfMeasureData(), unitOfMeasureDataEnd - unitOfMeasureDataStart);
    }

    private int offsetOfUnitOfMeasureData() {
        return securityIdDataEnd + 2;
    }

    /**
     * Price Denomination Length
     *
     * @return the value
     */
    public int priceDenominationPriceDenominationLength() {
        return Codec.getShortLE(buffer, offset + offsetOfPriceDenominationPriceDenominationLength()) & 0xFFFF;
    }

    private int offsetOfPriceDenominationPriceDenominationLength() {
        return unitOfMeasureDataEnd;
    }

    /**
     * Price Denomination Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView priceDenominationData() {
        return priceDenominationDataView.wrap(buffer, offset + offsetOfPriceDenominationData(), priceDenominationDataEnd - priceDenominationDataStart);
    }

    private int offsetOfPriceDenominationData() {
        return unitOfMeasureDataEnd + 2;
    }

    /**
     * Cleared Alias Length
     *
     * @return the value
     */
    public int clearedAliasClearedAliasLength() {
        return Codec.getShortLE(buffer, offset + offsetOfClearedAliasClearedAliasLength()) & 0xFFFF;
    }

    private int offsetOfClearedAliasClearedAliasLength() {
        return priceDenominationDataEnd;
    }

    /**
     * Cleared Alias Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView clearedAliasData() {
        return clearedAliasDataView.wrap(buffer, offset + offsetOfClearedAliasData(), clearedAliasDataEnd - clearedAliasDataStart);
    }

    private int offsetOfClearedAliasData() {
        return priceDenominationDataEnd + 2;
    }

    /**
     * Security Desc Length
     *
     * @return the value
     */
    public int securityDescSecurityDescLength() {
        return Codec.getShortLE(buffer, offset + offsetOfSecurityDescSecurityDescLength()) & 0xFFFF;
    }

    private int offsetOfSecurityDescSecurityDescLength() {
        return clearedAliasDataEnd;
    }

    /**
     * Security Desc Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView securityDescData() {
        return securityDescDataView.wrap(buffer, offset + offsetOfSecurityDescData(), securityDescDataEnd - securityDescDataStart);
    }

    private int offsetOfSecurityDescData() {
        return clearedAliasDataEnd + 2;
    }

    /**
     * Price Unit Length
     *
     * @return the value
     */
    public int priceUnitPriceUnitLength() {
        return Codec.getShortLE(buffer, offset + offsetOfPriceUnitPriceUnitLength()) & 0xFFFF;
    }

    private int offsetOfPriceUnitPriceUnitLength() {
        return securityDescDataEnd;
    }

    /**
     * Price Unit Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView priceUnitData() {
        return priceUnitDataView.wrap(buffer, offset + offsetOfPriceUnitData(), priceUnitDataEnd - priceUnitDataStart);
    }

    private int offsetOfPriceUnitData() {
        return securityDescDataEnd + 2;
    }

    /**
     * Strip Name Length
     *
     * @return the value
     */
    public int stripNameStripNameLength() {
        return Codec.getShortLE(buffer, offset + offsetOfStripNameStripNameLength()) & 0xFFFF;
    }

    private int offsetOfStripNameStripNameLength() {
        return priceUnitDataEnd;
    }

    /**
     * Strip Name Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView stripNameData() {
        return stripNameDataView.wrap(buffer, offset + offsetOfStripNameData(), stripNameDataEnd - stripNameDataStart);
    }

    private int offsetOfStripNameData() {
        return priceUnitDataEnd + 2;
    }

    /**
     * Hub Name Length
     *
     * @return the value
     */
    public int hubNameHubNameLength() {
        return Codec.getShortLE(buffer, offset + offsetOfHubNameHubNameLength()) & 0xFFFF;
    }

    private int offsetOfHubNameHubNameLength() {
        return stripNameDataEnd;
    }

    /**
     * Hub Name Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView hubNameData() {
        return hubNameDataView.wrap(buffer, offset + offsetOfHubNameData(), hubNameDataEnd - hubNameDataStart);
    }

    private int offsetOfHubNameData() {
        return stripNameDataEnd + 2;
    }

    /**
     * Hub Alias Length
     *
     * @return the value
     */
    public int hubAliasHubAliasLength() {
        return Codec.getShortLE(buffer, offset + offsetOfHubAliasHubAliasLength()) & 0xFFFF;
    }

    private int offsetOfHubAliasHubAliasLength() {
        return hubNameDataEnd;
    }

    /**
     * Hub Alias Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView hubAliasData() {
        return hubAliasDataView.wrap(buffer, offset + offsetOfHubAliasData(), hubAliasDataEnd - hubAliasDataStart);
    }

    private int offsetOfHubAliasData() {
        return hubNameDataEnd + 2;
    }

    /**
     * Security Exchange Length
     *
     * @return the value
     */
    public int securityExchangeSecurityExchangeLength() {
        return Codec.getShortLE(buffer, offset + offsetOfSecurityExchangeSecurityExchangeLength()) & 0xFFFF;
    }

    private int offsetOfSecurityExchangeSecurityExchangeLength() {
        return hubAliasDataEnd;
    }

    /**
     * Security Exchange Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView securityExchangeData() {
        return securityExchangeDataView.wrap(buffer, offset + offsetOfSecurityExchangeData(), securityExchangeDataEnd - securityExchangeDataStart);
    }

    private int offsetOfSecurityExchangeData() {
        return hubAliasDataEnd + 2;
    }

    /**
     * Physical Code Length
     *
     * @return the value
     */
    public int physicalCodePhysicalCodeLength() {
        return Codec.getShortLE(buffer, offset + offsetOfPhysicalCodePhysicalCodeLength()) & 0xFFFF;
    }

    private int offsetOfPhysicalCodePhysicalCodeLength() {
        return securityExchangeDataEnd;
    }

    /**
     * Physical Code Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView physicalCodeData() {
        return physicalCodeDataView.wrap(buffer, offset + offsetOfPhysicalCodeData(), physicalCodeDataEnd - physicalCodeDataStart);
    }

    private int offsetOfPhysicalCodeData() {
        return securityExchangeDataEnd + 2;
    }

    /**
     * Home Exchange Length
     *
     * @return the value
     */
    public int homeExchangeHomeExchangeLength() {
        return Codec.getShortLE(buffer, offset + offsetOfHomeExchangeHomeExchangeLength()) & 0xFFFF;
    }

    private int offsetOfHomeExchangeHomeExchangeLength() {
        return physicalCodeDataEnd;
    }

    /**
     * Home Exchange Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView homeExchangeData() {
        return homeExchangeDataView.wrap(buffer, offset + offsetOfHomeExchangeData(), homeExchangeDataEnd - homeExchangeDataStart);
    }

    private int offsetOfHomeExchangeData() {
        return physicalCodeDataEnd + 2;
    }

    /**
     * noBlockDetails
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #blockDetailsGroupsNumInGroup()} counts
     */
    public BlockDetailsGroupList blockDetailsGroup() {
        return blockDetailsGroupList.wrap(buffer, offset + blockDetailsGroupStart, blockDetailsGroupCount, blockDetailsGroupStride);
    }

    /**
     * noSecurityAltID
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #securityAltIdGroupsNumInGroup()} counts
     */
    public SecurityAltIdGroupList securityAltIdGroup() {
        return securityAltIdGroupList.wrap(buffer, offset + securityAltIdGroupStart, securityAltIdGroupCount, securityAltIdGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityReqId=").append(securityReqId());
        SecurityResponseType securityResponseType = securityResponseType();
        if (securityResponseType == null) {
            builder.append(", securityResponseType=").append(securityResponseTypeRaw());
        }
        else {
            builder.append(", securityResponseType=").append(securityResponseType.name());
        }
        builder.append(", securityResponseId=").append(securityResponseId());
        builder.append(", marketTypeId=").append(marketTypeId());
        builder.append(", symbol=").append(symbol());
        ExchangeSilo exchangeSilo = exchangeSilo();
        if (exchangeSilo == null) {
            builder.append(", exchangeSilo=").append(exchangeSiloRaw());
        }
        else {
            builder.append(", exchangeSilo=").append(exchangeSilo.name());
        }
        builder.append(", noRpts=").append(noRpts());
        builder.append(", listSeqNo=").append(listSeqNo());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", securitySubTypeOptional=").append(securitySubTypeOptional());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", screenLastTradeDate=").append(screenLastTradeDate());
        builder.append(", contractMultiplier=").append(contractMultiplier());
        builder.append(", startDate=").append(startDate());
        builder.append(", endDate=").append(endDate());
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        builder.append(", currency=").append(currency());
        SettlMethod settlMethod = settlMethod();
        if (settlMethod == null) {
            builder.append(", settlMethod=").append(settlMethodRaw());
        }
        else {
            builder.append(", settlMethod=").append(settlMethod.name());
        }
        StrikeExerciseStyle strikeExerciseStyle = strikeExerciseStyle();
        if (strikeExerciseStyle == null) {
            builder.append(", strikeExerciseStyle=").append(strikeExerciseStyleRaw());
        }
        else {
            builder.append(", strikeExerciseStyle=").append(strikeExerciseStyle.name());
        }
        builder.append(", incrementQty=").append(incrementQty());
        builder.append(", incrementPrice=").append(incrementPrice());
        builder.append(", minPrice=").append(minPrice());
        builder.append(", maxPrice=").append(maxPrice());
        builder.append(", offExchangeIncrementPrice=").append(offExchangeIncrementPrice());
        builder.append(", offExchangeIncrementQty=").append(offExchangeIncrementQty());
        builder.append(", screenTickValue=").append(screenTickValue());
        builder.append(", blockTickValue=").append(blockTickValue());
        builder.append(", lotSize=").append(lotSize());
        builder.append(", contractSize=").append(contractSize());
        builder.append(", numOfDecimalPrice=").append(numOfDecimalPrice());
        builder.append(", numOfDecimalQty=").append(numOfDecimalQty());
        builder.append(", granularity=").append(granularity());
        builder.append(", baseNumLots=").append(baseNumLots());
        builder.append(", tickValue=").append(tickValue());
        builder.append(", productId=").append(productId());
        Clearable clearable = clearable();
        if (clearable == null) {
            builder.append(", clearable=").append(clearableRaw());
        }
        else {
            builder.append(", clearable=").append(clearable.name());
        }
        builder.append(", hedgeProductId=").append(hedgeProductId());
        builder.append(", hedgeMarketId=").append(hedgeMarketId());
        HedgeOnly hedgeOnly = hedgeOnly();
        if (hedgeOnly == null) {
            builder.append(", hedgeOnly=").append(hedgeOnlyRaw());
        }
        else {
            builder.append(", hedgeOnly=").append(hedgeOnly.name());
        }
        IsDividendAdjusted isDividendAdjusted = isDividendAdjusted();
        if (isDividendAdjusted == null) {
            builder.append(", isDividendAdjusted=").append(isDividendAdjustedRaw());
        }
        else {
            builder.append(", isDividendAdjusted=").append(isDividendAdjusted.name());
        }
        builder.append(", denominator=").append(denominator());
        builder.append(", initialMargin=").append(initialMargin());
        builder.append(", impliedType=").append(impliedType());
        builder.append(", numOfDecimalStrikePrice=").append(numOfDecimalStrikePrice());
        builder.append(", numOfCycles=").append(numOfCycles());
        builder.append(", lotSizeMultiplier=").append(lotSizeMultiplier());
        builder.append(", stripType=").append(stripType());
        builder.append(", stripId=").append(stripId());
        BlockOnly blockOnly = blockOnly();
        if (blockOnly == null) {
            builder.append(", blockOnly=").append(blockOnlyRaw());
        }
        else {
            builder.append(", blockOnly=").append(blockOnly.name());
        }
        FlexAllowed flexAllowed = flexAllowed();
        if (flexAllowed == null) {
            builder.append(", flexAllowed=").append(flexAllowedRaw());
        }
        else {
            builder.append(", flexAllowed=").append(flexAllowed.name());
        }
        GtAllowed gtAllowed = gtAllowed();
        if (gtAllowed == null) {
            builder.append(", gtAllowed=").append(gtAllowedRaw());
        }
        else {
            builder.append(", gtAllowed=").append(gtAllowed.name());
        }
        AonAllowed aonAllowed = aonAllowed();
        if (aonAllowed == null) {
            builder.append(", aonAllowed=").append(aonAllowedRaw());
        }
        else {
            builder.append(", aonAllowed=").append(aonAllowed.name());
        }
        MifidRegulatedMarketOptional mifidRegulatedMarketOptional = mifidRegulatedMarketOptional();
        if (mifidRegulatedMarketOptional == null) {
            builder.append(", mifidRegulatedMarketOptional=").append(mifidRegulatedMarketOptionalRaw());
        }
        else {
            builder.append(", mifidRegulatedMarketOptional=").append(mifidRegulatedMarketOptional.name());
        }
        FlexStrikeAllowed flexStrikeAllowed = flexStrikeAllowed();
        if (flexStrikeAllowed == null) {
            builder.append(", flexStrikeAllowed=").append(flexStrikeAllowedRaw());
        }
        else {
            builder.append(", flexStrikeAllowed=").append(flexStrikeAllowed.name());
        }
        builder.append(", hubId=").append(hubId());
        OverrideBlockMin overrideBlockMin = overrideBlockMin();
        if (overrideBlockMin == null) {
            builder.append(", overrideBlockMin=").append(overrideBlockMinRaw());
        }
        else {
            builder.append(", overrideBlockMin=").append(overrideBlockMin.name());
        }
        TestMarketIndicatorOptional testMarketIndicatorOptional = testMarketIndicatorOptional();
        if (testMarketIndicatorOptional == null) {
            builder.append(", testMarketIndicatorOptional=").append(testMarketIndicatorOptionalRaw());
        }
        else {
            builder.append(", testMarketIndicatorOptional=").append(testMarketIndicatorOptional.name());
        }
        builder.append(", refSprdProductId=").append(refSprdProductId());
        MarketTransparencyType marketTransparencyType = marketTransparencyType();
        if (marketTransparencyType == null) {
            builder.append(", marketTransparencyType=").append(marketTransparencyTypeRaw());
        }
        else {
            builder.append(", marketTransparencyType=").append(marketTransparencyType.name());
        }
        NonCommoditizedMarket nonCommoditizedMarket = nonCommoditizedMarket();
        if (nonCommoditizedMarket == null) {
            builder.append(", nonCommoditizedMarket=").append(nonCommoditizedMarketRaw());
        }
        else {
            builder.append(", nonCommoditizedMarket=").append(nonCommoditizedMarket.name());
        }
        builder.append(", blockDetailsGroupsBlockLength=").append(blockDetailsGroupsBlockLength());
        builder.append(", blockDetailsGroupsNumInGroup=").append(blockDetailsGroupsNumInGroup());
        builder.append(", securityAltIdGroupsBlockLength=").append(securityAltIdGroupsBlockLength());
        builder.append(", securityAltIdGroupsNumInGroup=").append(securityAltIdGroupsNumInGroup());
        builder.append(", securityIdSecurityIdLength=").append(securityIdSecurityIdLength());
        builder.append(", securityIdData=").append(securityIdData());
        builder.append(", unitOfMeasureUnitOfMeasureLength=").append(unitOfMeasureUnitOfMeasureLength());
        builder.append(", unitOfMeasureData=").append(unitOfMeasureData());
        builder.append(", priceDenominationPriceDenominationLength=").append(priceDenominationPriceDenominationLength());
        builder.append(", priceDenominationData=").append(priceDenominationData());
        builder.append(", clearedAliasClearedAliasLength=").append(clearedAliasClearedAliasLength());
        builder.append(", clearedAliasData=").append(clearedAliasData());
        builder.append(", securityDescSecurityDescLength=").append(securityDescSecurityDescLength());
        builder.append(", securityDescData=").append(securityDescData());
        builder.append(", priceUnitPriceUnitLength=").append(priceUnitPriceUnitLength());
        builder.append(", priceUnitData=").append(priceUnitData());
        builder.append(", stripNameStripNameLength=").append(stripNameStripNameLength());
        builder.append(", stripNameData=").append(stripNameData());
        builder.append(", hubNameHubNameLength=").append(hubNameHubNameLength());
        builder.append(", hubNameData=").append(hubNameData());
        builder.append(", hubAliasHubAliasLength=").append(hubAliasHubAliasLength());
        builder.append(", hubAliasData=").append(hubAliasData());
        builder.append(", securityExchangeSecurityExchangeLength=").append(securityExchangeSecurityExchangeLength());
        builder.append(", securityExchangeData=").append(securityExchangeData());
        builder.append(", physicalCodePhysicalCodeLength=").append(physicalCodePhysicalCodeLength());
        builder.append(", physicalCodeData=").append(physicalCodeData());
        builder.append(", homeExchangeHomeExchangeLength=").append(homeExchangeHomeExchangeLength());
        builder.append(", homeExchangeData=").append(homeExchangeData());
        builder.append(", blockDetailsGroup=[");
        BlockDetailsGroupList entries = blockDetailsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", securityAltIdGroup=[");
        SecurityAltIdGroupList entries1 = securityAltIdGroup();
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
