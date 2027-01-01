package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.BlockOnly;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.ExchangeSilo;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.FlexAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.GtAllowed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.LegDealsSuppressed;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.MifidRegulatedMarket;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OverrideBlockMin;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SecurityResponseType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SecurityTradingStatus;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.TestMarketIndicator;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.BlockDetailsGroupEntry;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.BlockDetailsGroupList;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.ReportStrategyLegsGroupEntry;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.ReportStrategyLegsGroupList;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.SecurityAltIdGroupEntry;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.SecurityAltIdGroupList;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.DecodeException;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the SecurityDefinitionReportStrategyMessage message from the Bgw protocol.
 *
 * <p>
 * SecurityDefinitionReport_StrategyMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionReportStrategyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Report Strategy Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 182;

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
     * Where {@link #noRpts()} starts, from the message's start.
     */
    public static final int NO_RPTS_OFFSET = 13;

    /**
     * Where {@link #listSeqNo()} starts, from the message's start.
     */
    public static final int LIST_SEQ_NO_OFFSET = 17;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 21;

    /**
     * Where {@link #underlyingStrategySymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_STRATEGY_SYMBOL_OFFSET = 25;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 29;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 31;

    /**
     * Where {@link #securitySubType()} starts, from the message's start.
     */
    public static final int SECURITY_SUB_TYPE_OFFSET = 32;

    /**
     * Where {@link #exchangeSilo()} starts, from the message's start.
     */
    public static final int EXCHANGE_SILO_OFFSET = 34;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 35;

    /**
     * Where {@link #legDealsSuppressed()} starts, from the message's start.
     */
    public static final int LEG_DEALS_SUPPRESSED_OFFSET = 43;

    /**
     * Where {@link #incrementPrice()} starts, from the message's start.
     */
    public static final int INCREMENT_PRICE_OFFSET = 44;

    /**
     * The decimal places of {@link #incrementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INCREMENT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #incrementQty()} starts, from the message's start.
     */
    public static final int INCREMENT_QTY_OFFSET = 52;

    /**
     * The decimal places of {@link #incrementQty()}: its raw integer is the value times ten to this power.
     */
    public static final int INCREMENT_QTY_DECIMALS = 9;

    /**
     * Where {@link #minPrice()} starts, from the message's start.
     */
    public static final int MIN_PRICE_OFFSET = 60;

    /**
     * The decimal places of {@link #minPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_DECIMALS = 9;

    /**
     * Where {@link #maxPrice()} starts, from the message's start.
     */
    public static final int MAX_PRICE_OFFSET = 68;

    /**
     * The decimal places of {@link #maxPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_DECIMALS = 9;

    /**
     * Where {@link #numOfDecimalPrice()} starts, from the message's start.
     */
    public static final int NUM_OF_DECIMAL_PRICE_OFFSET = 76;

    /**
     * Where {@link #numOfDecimalQty()} starts, from the message's start.
     */
    public static final int NUM_OF_DECIMAL_QTY_OFFSET = 77;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 78;

    /**
     * Where {@link #baseNumLots()} starts, from the message's start.
     */
    public static final int BASE_NUM_LOTS_OFFSET = 82;

    /**
     * Where {@link #denominator()} starts, from the message's start.
     */
    public static final int DENOMINATOR_OFFSET = 86;

    /**
     * Where {@link #impliedType()} starts, from the message's start.
     */
    public static final int IMPLIED_TYPE_OFFSET = 90;

    /**
     * Where {@link #offExchangeIncrementPriceOptional()} starts, from the message's start.
     */
    public static final int OFF_EXCHANGE_INCREMENT_PRICE_OPTIONAL_OFFSET = 91;

    /**
     * The decimal places of {@link #offExchangeIncrementPriceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int OFF_EXCHANGE_INCREMENT_PRICE_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #offExchangeIncrementQtyOptional()} starts, from the message's start.
     */
    public static final int OFF_EXCHANGE_INCREMENT_QTY_OPTIONAL_OFFSET = 99;

    /**
     * The decimal places of {@link #offExchangeIncrementQtyOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int OFF_EXCHANGE_INCREMENT_QTY_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #numOfDecimalStrikePrice()} starts, from the message's start.
     */
    public static final int NUM_OF_DECIMAL_STRIKE_PRICE_OFFSET = 107;

    /**
     * Where {@link #numOfCyclesOptional()} starts, from the message's start.
     */
    public static final int NUM_OF_CYCLES_OPTIONAL_OFFSET = 108;

    /**
     * Where {@link #lotSizeMultiplierOptional()} starts, from the message's start.
     */
    public static final int LOT_SIZE_MULTIPLIER_OPTIONAL_OFFSET = 110;

    /**
     * The decimal places of {@link #lotSizeMultiplierOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int LOT_SIZE_MULTIPLIER_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #blockOnly()} starts, from the message's start.
     */
    public static final int BLOCK_ONLY_OFFSET = 118;

    /**
     * Where {@link #flexAllowed()} starts, from the message's start.
     */
    public static final int FLEX_ALLOWED_OFFSET = 119;

    /**
     * Where {@link #gtAllowed()} starts, from the message's start.
     */
    public static final int GT_ALLOWED_OFFSET = 120;

    /**
     * Where {@link #mifidRegulatedMarket()} starts, from the message's start.
     */
    public static final int MIFID_REGULATED_MARKET_OFFSET = 121;

    /**
     * Where {@link #stripType()} starts, from the message's start.
     */
    public static final int STRIP_TYPE_OFFSET = 122;

    /**
     * Where {@link #hubId()} starts, from the message's start.
     */
    public static final int HUB_ID_OFFSET = 124;

    /**
     * Where {@link #overrideBlockMin()} starts, from the message's start.
     */
    public static final int OVERRIDE_BLOCK_MIN_OFFSET = 128;

    /**
     * Where {@link #testMarketIndicator()} starts, from the message's start.
     */
    public static final int TEST_MARKET_INDICATOR_OFFSET = 129;

    /**
     * Where {@link #screenTickValue()} starts, from the message's start.
     */
    public static final int SCREEN_TICK_VALUE_OFFSET = 130;

    /**
     * The decimal places of {@link #screenTickValue()}: its raw integer is the value times ten to this power.
     */
    public static final int SCREEN_TICK_VALUE_DECIMALS = 9;

    /**
     * Where {@link #blockTickValue()} starts, from the message's start.
     */
    public static final int BLOCK_TICK_VALUE_OFFSET = 138;

    /**
     * The decimal places of {@link #blockTickValue()}: its raw integer is the value times ten to this power.
     */
    public static final int BLOCK_TICK_VALUE_DECIMALS = 9;

    /**
     * Where {@link #blockDetailsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int BLOCK_DETAILS_GROUPS_BLOCK_LENGTH_OFFSET = 146;

    /**
     * Where {@link #blockDetailsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int BLOCK_DETAILS_GROUPS_NUM_IN_GROUP_OFFSET = 148;

    /**
     * Where {@link #blockDetailsGroup()} starts, from the message's start.
     */
    public static final int BLOCK_DETAILS_GROUP_OFFSET = 150;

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

    private final TextView strategySecurityIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView physicalCodeDataView = new TextView(0, (byte) ' ', false, false);

    private final BlockDetailsGroupList blockDetailsGroupList = new BlockDetailsGroupList();

    private final SecurityAltIdGroupList securityAltIdGroupList = new SecurityAltIdGroupList();

    private final ReportStrategyLegsGroupList reportStrategyLegsGroupList = new ReportStrategyLegsGroupList();

    private int blockDetailsGroupStart;

    private int blockDetailsGroupCount;

    private int blockDetailsGroupStride;

    private int blockDetailsGroupEnd;

    private int securityAltIdGroupStart;

    private int securityAltIdGroupCount;

    private int securityAltIdGroupStride;

    private int securityAltIdGroupEnd;

    private int reportStrategyLegsGroupStart;

    private int reportStrategyLegsGroupCount;

    private int reportStrategyLegsGroupStride;

    private int reportStrategyLegsGroupEnd;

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

    private int strategySecurityIdDataStart;

    private int strategySecurityIdDataEnd;

    private int physicalCodeDataStart;

    private int physicalCodeDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionReportStrategyMessage() {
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
            throw new DecodeException("Security Definition Report Strategy Message states its Block Details Group entries are " + stride + " bytes, fewer than the " + BlockDetailsGroupEntry.BYTE_LENGTH + " this library reads");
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
            throw new DecodeException("Security Definition Report Strategy Message states its Security Alt Id Group entries are " + stride + " bytes, fewer than the " + SecurityAltIdGroupEntry.BYTE_LENGTH + " this library reads");
        }
        securityAltIdGroupStart = (int) at;
        securityAltIdGroupCount = (int) count;
        securityAltIdGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        securityAltIdGroupEnd = (int) at;

        at = securityAltIdGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = reportStrategyLegsGroupsNumInGroup();
        stride = reportStrategyLegsGroupsBlockLength();
        if (stride < ReportStrategyLegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Report Strategy Message states its Report Strategy Legs Group entries are " + stride + " bytes, fewer than the " + ReportStrategyLegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        reportStrategyLegsGroupStart = (int) at;
        reportStrategyLegsGroupCount = (int) count;
        reportStrategyLegsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        reportStrategyLegsGroupEnd = (int) at;

        at = reportStrategyLegsGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = securityIdSecurityIdLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Strategy Message states a Security Id Data of " + count + " bytes");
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
            throw new DecodeException("Security Definition Report Strategy Message states a Unit Of Measure Data of " + count + " bytes");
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
            throw new DecodeException("Security Definition Report Strategy Message states a Price Denomination Data of " + count + " bytes");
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
            throw new DecodeException("Security Definition Report Strategy Message states a Cleared Alias Data of " + count + " bytes");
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
            throw new DecodeException("Security Definition Report Strategy Message states a Security Desc Data of " + count + " bytes");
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
            throw new DecodeException("Security Definition Report Strategy Message states a Price Unit Data of " + count + " bytes");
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
            throw new DecodeException("Security Definition Report Strategy Message states a Strip Name Data of " + count + " bytes");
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
            throw new DecodeException("Security Definition Report Strategy Message states a Hub Name Data of " + count + " bytes");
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
            throw new DecodeException("Security Definition Report Strategy Message states a Hub Alias Data of " + count + " bytes");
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
            throw new DecodeException("Security Definition Report Strategy Message states a Security Exchange Data of " + count + " bytes");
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
        count = strategySecurityIdStrategySecurityIdLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Strategy Message states a Strategy Security Id Data of " + count + " bytes");
        }
        strategySecurityIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        strategySecurityIdDataEnd = (int) at;

        at = strategySecurityIdDataEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = physicalCodePhysicalCodeLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Report Strategy Message states a Physical Code Data of " + count + " bytes");
        }
        physicalCodeDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        physicalCodeDataEnd = (int) at;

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
     * symbol
     *
     * @return the value
     */
    public int symbol() {
        return Codec.getIntLE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * underlyingStrategySymbol
     *
     * @return the value
     */
    public int underlyingStrategySymbol() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_STRATEGY_SYMBOL_OFFSET);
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
     * securitySubType
     *
     * @return the value
     */
    public short securitySubType() {
        return Codec.getShortLE(buffer, offset + SECURITY_SUB_TYPE_OFFSET);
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
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * legDealsSuppressed
     *
     * @return the value, or null when the protocol declares none for {@link #legDealsSuppressedRaw()}
     */
    public LegDealsSuppressed legDealsSuppressed() {
        return LegDealsSuppressed.get(legDealsSuppressedRaw());
    }

    /**
     * legDealsSuppressed
     *
     * @return the value as it was sent
     */
    public short legDealsSuppressedRaw() {
        return (short) (buffer.getByte(offset + LEG_DEALS_SUPPRESSED_OFFSET) & 0xFF);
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
     * incrementQty
     *
     * @return the raw integer, the value times ten to the power of INCREMENT_QTY_DECIMALS
     */
    public long incrementQty() {
        return Codec.getLongLE(buffer, offset + INCREMENT_QTY_OFFSET);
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
     * productID
     *
     * @return the value
     */
    public int productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET);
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
     * denominator
     *
     * @return the value
     */
    public int denominator() {
        return Codec.getIntLE(buffer, offset + DENOMINATOR_OFFSET);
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
     * offExchangeIncrementPrice
     *
     * @return the raw integer, the value times ten to the power of OFF_EXCHANGE_INCREMENT_PRICE_OPTIONAL_DECIMALS
     */
    public long offExchangeIncrementPriceOptional() {
        return Codec.getLongLE(buffer, offset + OFF_EXCHANGE_INCREMENT_PRICE_OPTIONAL_OFFSET);
    }

    /**
     * offExchangeIncrementQty
     *
     * @return the raw integer, the value times ten to the power of OFF_EXCHANGE_INCREMENT_QTY_OPTIONAL_DECIMALS
     */
    public long offExchangeIncrementQtyOptional() {
        return Codec.getLongLE(buffer, offset + OFF_EXCHANGE_INCREMENT_QTY_OPTIONAL_OFFSET);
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
    public short numOfCyclesOptional() {
        return Codec.getShortLE(buffer, offset + NUM_OF_CYCLES_OPTIONAL_OFFSET);
    }

    /**
     * lotSizeMultiplier
     *
     * @return the raw integer, the value times ten to the power of LOT_SIZE_MULTIPLIER_OPTIONAL_DECIMALS
     */
    public long lotSizeMultiplierOptional() {
        return Codec.getLongLE(buffer, offset + LOT_SIZE_MULTIPLIER_OPTIONAL_OFFSET);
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
     * mifidRegulatedMarket
     *
     * @return the value, or null when the protocol declares none for {@link #mifidRegulatedMarketRaw()}
     */
    public MifidRegulatedMarket mifidRegulatedMarket() {
        return MifidRegulatedMarket.get(mifidRegulatedMarketRaw());
    }

    /**
     * mifidRegulatedMarket
     *
     * @return the value as it was sent
     */
    public short mifidRegulatedMarketRaw() {
        return (short) (buffer.getByte(offset + MIFID_REGULATED_MARKET_OFFSET) & 0xFF);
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
     * @return the value, or null when the protocol declares none for {@link #testMarketIndicatorRaw()}
     */
    public TestMarketIndicator testMarketIndicator() {
        return TestMarketIndicator.get(testMarketIndicatorRaw());
    }

    /**
     * testMarketIndicator
     *
     * @return the value as it was sent
     */
    public short testMarketIndicatorRaw() {
        return (short) (buffer.getByte(offset + TEST_MARKET_INDICATOR_OFFSET) & 0xFF);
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
     * blockLength
     *
     * @return the value
     */
    public int reportStrategyLegsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfReportStrategyLegsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfReportStrategyLegsGroupsBlockLength() {
        return securityAltIdGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int reportStrategyLegsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + offsetOfReportStrategyLegsGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfReportStrategyLegsGroupsNumInGroup() {
        return securityAltIdGroupEnd + 2;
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
        return reportStrategyLegsGroupEnd;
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
        return reportStrategyLegsGroupEnd + 2;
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
     * Strategy Security Id Length
     *
     * @return the value
     */
    public int strategySecurityIdStrategySecurityIdLength() {
        return Codec.getShortLE(buffer, offset + offsetOfStrategySecurityIdStrategySecurityIdLength()) & 0xFFFF;
    }

    private int offsetOfStrategySecurityIdStrategySecurityIdLength() {
        return securityExchangeDataEnd;
    }

    /**
     * Strategy Security Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView strategySecurityIdData() {
        return strategySecurityIdDataView.wrap(buffer, offset + offsetOfStrategySecurityIdData(), strategySecurityIdDataEnd - strategySecurityIdDataStart);
    }

    private int offsetOfStrategySecurityIdData() {
        return securityExchangeDataEnd + 2;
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
        return strategySecurityIdDataEnd;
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
        return strategySecurityIdDataEnd + 2;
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

    /**
     * noLegs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #reportStrategyLegsGroupsNumInGroup()} counts
     */
    public ReportStrategyLegsGroupList reportStrategyLegsGroup() {
        return reportStrategyLegsGroupList.wrap(buffer, offset + reportStrategyLegsGroupStart, reportStrategyLegsGroupCount, reportStrategyLegsGroupStride);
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
        builder.append(", noRpts=").append(noRpts());
        builder.append(", listSeqNo=").append(listSeqNo());
        builder.append(", symbol=").append(symbol());
        builder.append(", underlyingStrategySymbol=").append(underlyingStrategySymbol());
        builder.append(", maturityDate=").append(maturityDate());
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        builder.append(", securitySubType=").append(securitySubType());
        ExchangeSilo exchangeSilo = exchangeSilo();
        if (exchangeSilo == null) {
            builder.append(", exchangeSilo=").append(exchangeSiloRaw());
        }
        else {
            builder.append(", exchangeSilo=").append(exchangeSilo.name());
        }
        builder.append(", transactTime=").append(transactTime());
        LegDealsSuppressed legDealsSuppressed = legDealsSuppressed();
        if (legDealsSuppressed == null) {
            builder.append(", legDealsSuppressed=").append(legDealsSuppressedRaw());
        }
        else {
            builder.append(", legDealsSuppressed=").append(legDealsSuppressed.name());
        }
        builder.append(", incrementPrice=").append(incrementPrice());
        builder.append(", incrementQty=").append(incrementQty());
        builder.append(", minPrice=").append(minPrice());
        builder.append(", maxPrice=").append(maxPrice());
        builder.append(", numOfDecimalPrice=").append(numOfDecimalPrice());
        builder.append(", numOfDecimalQty=").append(numOfDecimalQty());
        builder.append(", productId=").append(productId());
        builder.append(", baseNumLots=").append(baseNumLots());
        builder.append(", denominator=").append(denominator());
        builder.append(", impliedType=").append(impliedType());
        builder.append(", offExchangeIncrementPriceOptional=").append(offExchangeIncrementPriceOptional());
        builder.append(", offExchangeIncrementQtyOptional=").append(offExchangeIncrementQtyOptional());
        builder.append(", numOfDecimalStrikePrice=").append(numOfDecimalStrikePrice());
        builder.append(", numOfCyclesOptional=").append(numOfCyclesOptional());
        builder.append(", lotSizeMultiplierOptional=").append(lotSizeMultiplierOptional());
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
        MifidRegulatedMarket mifidRegulatedMarket = mifidRegulatedMarket();
        if (mifidRegulatedMarket == null) {
            builder.append(", mifidRegulatedMarket=").append(mifidRegulatedMarketRaw());
        }
        else {
            builder.append(", mifidRegulatedMarket=").append(mifidRegulatedMarket.name());
        }
        builder.append(", stripType=").append(stripType());
        builder.append(", hubId=").append(hubId());
        OverrideBlockMin overrideBlockMin = overrideBlockMin();
        if (overrideBlockMin == null) {
            builder.append(", overrideBlockMin=").append(overrideBlockMinRaw());
        }
        else {
            builder.append(", overrideBlockMin=").append(overrideBlockMin.name());
        }
        TestMarketIndicator testMarketIndicator = testMarketIndicator();
        if (testMarketIndicator == null) {
            builder.append(", testMarketIndicator=").append(testMarketIndicatorRaw());
        }
        else {
            builder.append(", testMarketIndicator=").append(testMarketIndicator.name());
        }
        builder.append(", screenTickValue=").append(screenTickValue());
        builder.append(", blockTickValue=").append(blockTickValue());
        builder.append(", blockDetailsGroupsBlockLength=").append(blockDetailsGroupsBlockLength());
        builder.append(", blockDetailsGroupsNumInGroup=").append(blockDetailsGroupsNumInGroup());
        builder.append(", securityAltIdGroupsBlockLength=").append(securityAltIdGroupsBlockLength());
        builder.append(", securityAltIdGroupsNumInGroup=").append(securityAltIdGroupsNumInGroup());
        builder.append(", reportStrategyLegsGroupsBlockLength=").append(reportStrategyLegsGroupsBlockLength());
        builder.append(", reportStrategyLegsGroupsNumInGroup=").append(reportStrategyLegsGroupsNumInGroup());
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
        builder.append(", strategySecurityIdStrategySecurityIdLength=").append(strategySecurityIdStrategySecurityIdLength());
        builder.append(", strategySecurityIdData=").append(strategySecurityIdData());
        builder.append(", physicalCodePhysicalCodeLength=").append(physicalCodePhysicalCodeLength());
        builder.append(", physicalCodeData=").append(physicalCodeData());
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
        builder.append(", reportStrategyLegsGroup=[");
        ReportStrategyLegsGroupList entries2 = reportStrategyLegsGroup();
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
