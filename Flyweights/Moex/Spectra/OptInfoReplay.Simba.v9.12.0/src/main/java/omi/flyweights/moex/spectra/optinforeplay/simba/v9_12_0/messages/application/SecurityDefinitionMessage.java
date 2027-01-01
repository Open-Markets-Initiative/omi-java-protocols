package omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.enums.MarketSegmentId;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.enums.NegativePrices;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.enums.SectionId;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.enums.SecurityAltIdSource;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.enums.SecurityTradingStatus;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.enums.TradingSessionId;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.groups.EventsGroupEntry;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.groups.EventsGroupList;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.groups.InstrAttribGroupEntry;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.groups.InstrAttribGroupList;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.groups.LegsGroupEntry;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.groups.LegsGroupList;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.groups.MdFeedTypesGroupEntry;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.groups.MdFeedTypesGroupList;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.groups.UnderlyingsGroupEntry;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.groups.UnderlyingsGroupList;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.types.DecodeException;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.types.Message;
import omi.flyweights.moex.spectra.optinforeplay.simba.v9_12_0.types.TextView;

/**
 * Represents the SecurityDefinitionMessage message from the OptInfoReplay protocol.
 *
 * <p>
 * SecurityDefinitionMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 365;

    /**
     * Where {@link #totNumReports()} starts, from the message's start.
     */
    public static final int TOT_NUM_REPORTS_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 29;

    /**
     * Where {@link #securityAltId()} starts, from the message's start.
     */
    public static final int SECURITY_ALT_ID_OFFSET = 33;

    /**
     * Where {@link #securityAltIdSource()} starts, from the message's start.
     */
    public static final int SECURITY_ALT_ID_SOURCE_OFFSET = 58;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 59;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 63;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 69;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 5;

    /**
     * Where {@link #contractMultiplier()} starts, from the message's start.
     */
    public static final int CONTRACT_MULTIPLIER_OFFSET = 77;

    /**
     * The decimal places of {@link #contractMultiplier()}: its raw integer is the value times ten to this power.
     */
    public static final int CONTRACT_MULTIPLIER_DECIMALS = 8;

    /**
     * Where {@link #securityTradingStatus()} starts, from the message's start.
     */
    public static final int SECURITY_TRADING_STATUS_OFFSET = 85;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 86;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 89;

    /**
     * Where {@link #tradingSessionId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_ID_OFFSET = 90;

    /**
     * Where {@link #exchangeTradingSessionIdInt32NullOptional()} starts, from the message's start.
     */
    public static final int EXCHANGE_TRADING_SESSION_ID_INT_32_NULL_OPTIONAL_OFFSET = 91;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 95;

    /**
     * The decimal places of {@link #volatility()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLATILITY_DECIMALS = 5;

    /**
     * Where {@link #highLimitPx()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PX_OFFSET = 103;

    /**
     * The decimal places of {@link #highLimitPx()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PX_DECIMALS = 5;

    /**
     * Where {@link #lowLimitPx()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PX_OFFSET = 111;

    /**
     * The decimal places of {@link #lowLimitPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PX_DECIMALS = 5;

    /**
     * Where {@link #minPriceIncrement()} starts, from the message's start.
     */
    public static final int MIN_PRICE_INCREMENT_OFFSET = 119;

    /**
     * The decimal places of {@link #minPriceIncrement()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_INCREMENT_DECIMALS = 5;

    /**
     * Where {@link #minPriceIncrementAmount()} starts, from the message's start.
     */
    public static final int MIN_PRICE_INCREMENT_AMOUNT_OFFSET = 127;

    /**
     * The decimal places of {@link #minPriceIncrementAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_INCREMENT_AMOUNT_DECIMALS = 5;

    /**
     * Where {@link #initialMarginOnBuy()} starts, from the message's start.
     */
    public static final int INITIAL_MARGIN_ON_BUY_OFFSET = 135;

    /**
     * The decimal places of {@link #initialMarginOnBuy()}: its raw integer is the value times ten to this power.
     */
    public static final int INITIAL_MARGIN_ON_BUY_DECIMALS = 2;

    /**
     * Where {@link #initialMarginOnSell()} starts, from the message's start.
     */
    public static final int INITIAL_MARGIN_ON_SELL_OFFSET = 143;

    /**
     * The decimal places of {@link #initialMarginOnSell()}: its raw integer is the value times ten to this power.
     */
    public static final int INITIAL_MARGIN_ON_SELL_DECIMALS = 2;

    /**
     * Where {@link #initialMarginSyntetic()} starts, from the message's start.
     */
    public static final int INITIAL_MARGIN_SYNTETIC_OFFSET = 151;

    /**
     * The decimal places of {@link #initialMarginSyntetic()}: its raw integer is the value times ten to this power.
     */
    public static final int INITIAL_MARGIN_SYNTETIC_DECIMALS = 2;

    /**
     * Where {@link #theorPrice()} starts, from the message's start.
     */
    public static final int THEOR_PRICE_OFFSET = 159;

    /**
     * The decimal places of {@link #theorPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int THEOR_PRICE_DECIMALS = 5;

    /**
     * Where {@link #theorPriceLimit()} starts, from the message's start.
     */
    public static final int THEOR_PRICE_LIMIT_OFFSET = 167;

    /**
     * The decimal places of {@link #theorPriceLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int THEOR_PRICE_LIMIT_DECIMALS = 5;

    /**
     * Where {@link #underlyingQty()} starts, from the message's start.
     */
    public static final int UNDERLYING_QTY_OFFSET = 175;

    /**
     * The decimal places of {@link #underlyingQty()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_QTY_DECIMALS = 5;

    /**
     * Where {@link #underlyingCurrency()} starts, from the message's start.
     */
    public static final int UNDERLYING_CURRENCY_OFFSET = 183;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 186;

    /**
     * Where {@link #minPriceIncrementAmountCurr()} starts, from the message's start.
     */
    public static final int MIN_PRICE_INCREMENT_AMOUNT_CURR_OFFSET = 194;

    /**
     * The decimal places of {@link #minPriceIncrementAmountCurr()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_PRICE_INCREMENT_AMOUNT_CURR_DECIMALS = 5;

    /**
     * Where {@link #settlPriceOpen()} starts, from the message's start.
     */
    public static final int SETTL_PRICE_OPEN_OFFSET = 202;

    /**
     * The decimal places of {@link #settlPriceOpen()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTL_PRICE_OPEN_DECIMALS = 5;

    /**
     * Where {@link #valuationMethod()} starts, from the message's start.
     */
    public static final int VALUATION_METHOD_OFFSET = 210;

    /**
     * Where {@link #riskFreeRate()} starts, from the message's start.
     */
    public static final int RISK_FREE_RATE_OFFSET = 214;

    /**
     * Where {@link #fixedSpotDiscount()} starts, from the message's start.
     */
    public static final int FIXED_SPOT_DISCOUNT_OFFSET = 222;

    /**
     * Where {@link #projectedSpotDiscount()} starts, from the message's start.
     */
    public static final int PROJECTED_SPOT_DISCOUNT_OFFSET = 230;

    /**
     * Where {@link #settlCurrency()} starts, from the message's start.
     */
    public static final int SETTL_CURRENCY_OFFSET = 238;

    /**
     * Where {@link #negativePrices()} starts, from the message's start.
     */
    public static final int NEGATIVE_PRICES_OFFSET = 241;

    /**
     * Where {@link #derivativeContractMultiplier()} starts, from the message's start.
     */
    public static final int DERIVATIVE_CONTRACT_MULTIPLIER_OFFSET = 242;

    /**
     * Where {@link #interestRateRiskUp()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_RISK_UP_OFFSET = 246;

    /**
     * Where {@link #interestRateRiskDown()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_RISK_DOWN_OFFSET = 254;

    /**
     * Where {@link #riskFreeRate2()} starts, from the message's start.
     */
    public static final int RISK_FREE_RATE_2_OFFSET = 262;

    /**
     * Where {@link #interestRate2RiskUp()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_2_RISK_UP_OFFSET = 270;

    /**
     * Where {@link #interestRate2RiskDown()} starts, from the message's start.
     */
    public static final int INTEREST_RATE_2_RISK_DOWN_OFFSET = 278;

    /**
     * Where {@link #settlPrice()} starts, from the message's start.
     */
    public static final int SETTL_PRICE_OFFSET = 286;

    /**
     * The decimal places of {@link #settlPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTL_PRICE_DECIMALS = 5;

    /**
     * Where {@link #tradeModeId()} starts, from the message's start.
     */
    public static final int TRADE_MODE_ID_OFFSET = 294;

    /**
     * Where {@link #groupMask()} starts, from the message's start.
     */
    public static final int GROUP_MASK_OFFSET = 298;

    /**
     * Where {@link #sectionId()} starts, from the message's start.
     */
    public static final int SECTION_ID_OFFSET = 306;

    /**
     * Where {@link #baseContractId()} starts, from the message's start.
     */
    public static final int BASE_CONTRACT_ID_OFFSET = 310;

    /**
     * Where {@link #tradePeriodAccess()} starts, from the message's start.
     */
    public static final int TRADE_PERIOD_ACCESS_OFFSET = 314;

    /**
     * Where {@link #highLimitPxWeekend()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PX_WEEKEND_OFFSET = 322;

    /**
     * The decimal places of {@link #highLimitPxWeekend()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PX_WEEKEND_DECIMALS = 5;

    /**
     * Where {@link #lowLimitPxWeekend()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PX_WEEKEND_OFFSET = 330;

    /**
     * The decimal places of {@link #lowLimitPxWeekend()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PX_WEEKEND_DECIMALS = 5;

    /**
     * Where {@link #clearingSettlPrice()} starts, from the message's start.
     */
    public static final int CLEARING_SETTL_PRICE_OFFSET = 338;

    /**
     * The decimal places of {@link #clearingSettlPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLEARING_SETTL_PRICE_DECIMALS = 5;

    /**
     * Where {@link #mdFeedTypesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int MD_FEED_TYPES_GROUPS_BLOCK_LENGTH_OFFSET = 346;

    /**
     * Where {@link #mdFeedTypesGroupsNumInGroupUint()} starts, from the message's start.
     */
    public static final int MD_FEED_TYPES_GROUPS_NUM_IN_GROUP_UINT_OFFSET = 348;

    /**
     * Where {@link #mdFeedTypesGroup()} starts, from the message's start.
     */
    public static final int MD_FEED_TYPES_GROUP_OFFSET = 349;

    private final TextView symbolView = new TextView(25, (byte) '\u0000', false, true);

    private final TextView securityAltIdView = new TextView(25, (byte) '\u0000', false, true);

    private final TextView securityTypeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView cfiCodeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView underlyingCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView valuationMethodView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView settlCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView securityDescDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView quotationListDataView = new TextView(0, (byte) ' ', false, false);

    private final MdFeedTypesGroupList mdFeedTypesGroupList = new MdFeedTypesGroupList();

    private final UnderlyingsGroupList underlyingsGroupList = new UnderlyingsGroupList();

    private final LegsGroupList legsGroupList = new LegsGroupList();

    private final InstrAttribGroupList instrAttribGroupList = new InstrAttribGroupList();

    private final EventsGroupList eventsGroupList = new EventsGroupList();

    private int mdFeedTypesGroupStart;

    private int mdFeedTypesGroupCount;

    private int mdFeedTypesGroupStride;

    private int mdFeedTypesGroupEnd;

    private int underlyingsGroupStart;

    private int underlyingsGroupCount;

    private int underlyingsGroupStride;

    private int underlyingsGroupEnd;

    private int legsGroupStart;

    private int legsGroupCount;

    private int legsGroupStride;

    private int legsGroupEnd;

    private int instrAttribGroupStart;

    private int instrAttribGroupCount;

    private int instrAttribGroupStride;

    private int instrAttribGroupEnd;

    private int eventsGroupStart;

    private int eventsGroupCount;

    private int eventsGroupStride;

    private int eventsGroupEnd;

    private int securityDescDataStart;

    private int securityDescDataEnd;

    private int quotationListDataStart;

    private int quotationListDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionMessage() {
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

        at = MD_FEED_TYPES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = mdFeedTypesGroupsNumInGroupUint();
        stride = mdFeedTypesGroupsBlockLength();
        if (stride < MdFeedTypesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Message states its Md Feed Types Group entries are " + stride + " bytes, fewer than the " + MdFeedTypesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        mdFeedTypesGroupStart = (int) at;
        mdFeedTypesGroupCount = (int) count;
        mdFeedTypesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        mdFeedTypesGroupEnd = (int) at;

        at = mdFeedTypesGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = underlyingsGroupsNumInGroupUint();
        stride = underlyingsGroupsBlockLength();
        if (stride < UnderlyingsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Message states its Underlyings Group entries are " + stride + " bytes, fewer than the " + UnderlyingsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        underlyingsGroupStart = (int) at;
        underlyingsGroupCount = (int) count;
        underlyingsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        underlyingsGroupEnd = (int) at;

        at = underlyingsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = legsGroupsNumInGroupUint();
        stride = legsGroupsBlockLength();
        if (stride < LegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Message states its Legs Group entries are " + stride + " bytes, fewer than the " + LegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        legsGroupStart = (int) at;
        legsGroupCount = (int) count;
        legsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        legsGroupEnd = (int) at;

        at = legsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = instrAttribGroupsNumInGroupUint();
        stride = instrAttribGroupsBlockLength();
        if (stride < InstrAttribGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Message states its Instr Attrib Group entries are " + stride + " bytes, fewer than the " + InstrAttribGroupEntry.BYTE_LENGTH + " this library reads");
        }
        instrAttribGroupStart = (int) at;
        instrAttribGroupCount = (int) count;
        instrAttribGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        instrAttribGroupEnd = (int) at;

        at = instrAttribGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = eventsGroupsNumInGroupUint();
        stride = eventsGroupsBlockLength();
        if (stride < EventsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Security Definition Message states its Events Group entries are " + stride + " bytes, fewer than the " + EventsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        eventsGroupStart = (int) at;
        eventsGroupCount = (int) count;
        eventsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        eventsGroupEnd = (int) at;

        at = eventsGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = securityDescSecurityDescLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Message states a Security Desc Data of " + count + " bytes");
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
        count = quotationListQuotationListLength();
        if (count < 0) {
            throw new DecodeException("Security Definition Message states a Quotation List Data of " + count + " bytes");
        }
        quotationListDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quotationListDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * TotNumReports
     *
     * @return the value
     */
    public long totNumReports() {
        return Codec.getIntLE(buffer, offset + TOT_NUM_REPORTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * SecurityID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * SecurityAltID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityAltId() {
        return securityAltIdView.wrap(buffer, offset + SECURITY_ALT_ID_OFFSET);
    }

    /**
     * SecurityAltIDSource
     *
     * @return the value, or null when the protocol declares none for {@link #securityAltIdSourceRaw()}
     */
    public SecurityAltIdSource securityAltIdSource() {
        return SecurityAltIdSource.get(securityAltIdSourceRaw());
    }

    /**
     * SecurityAltIDSource
     *
     * @return the value as it was sent
     */
    public char securityAltIdSourceRaw() {
        return (char) (buffer.getByte(offset + SECURITY_ALT_ID_SOURCE_OFFSET) & 0xFF);
    }

    /**
     * SecurityType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityType() {
        return securityTypeView.wrap(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * SecurityType
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityTypeRaw() {
        return (Codec.getIntBE(buffer, offset + SECURITY_TYPE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * CFICode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cfiCode() {
        return cfiCodeView.wrap(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * CFICode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cfiCodeRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CFI_CODE_OFFSET);
    }

    /**
     * StrikePrice
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * ContractMultiplier
     *
     * @return the raw integer, the value times ten to the power of CONTRACT_MULTIPLIER_DECIMALS
     */
    public long contractMultiplier() {
        return Codec.getLongLE(buffer, offset + CONTRACT_MULTIPLIER_OFFSET);
    }

    /**
     * SecurityTradingStatus
     *
     * @return the value, or null when the protocol declares none for {@link #securityTradingStatusRaw()}
     */
    public SecurityTradingStatus securityTradingStatus() {
        return SecurityTradingStatus.get(securityTradingStatusRaw());
    }

    /**
     * SecurityTradingStatus
     *
     * @return the value as it was sent
     */
    public short securityTradingStatusRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TRADING_STATUS_OFFSET) & 0xFF);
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
     * Currency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * MarketSegmentID
     *
     * @return the value, or null when the protocol declares none for {@link #marketSegmentIdRaw()}
     */
    public MarketSegmentId marketSegmentId() {
        return MarketSegmentId.get(marketSegmentIdRaw());
    }

    /**
     * MarketSegmentID
     *
     * @return the value as it was sent
     */
    public char marketSegmentIdRaw() {
        return (char) (buffer.getByte(offset + MARKET_SEGMENT_ID_OFFSET) & 0xFF);
    }

    /**
     * TradingSessionID
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionIdRaw()}
     */
    public TradingSessionId tradingSessionId() {
        return TradingSessionId.get(tradingSessionIdRaw());
    }

    /**
     * TradingSessionID
     *
     * @return the value as it was sent
     */
    public short tradingSessionIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_ID_OFFSET) & 0xFF);
    }

    /**
     * ExchangeTradingSessionID
     *
     * @return the value
     */
    public int exchangeTradingSessionIdInt32NullOptional() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_TRADING_SESSION_ID_INT_32_NULL_OPTIONAL_OFFSET);
    }

    /**
     * Volatility
     *
     * @return the raw integer, the value times ten to the power of VOLATILITY_DECIMALS
     */
    public long volatility() {
        return Codec.getLongLE(buffer, offset + VOLATILITY_OFFSET);
    }

    /**
     * HighLimitPx
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PX_DECIMALS
     */
    public long highLimitPx() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PX_OFFSET);
    }

    /**
     * LowLimitPx
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PX_DECIMALS
     */
    public long lowLimitPx() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PX_OFFSET);
    }

    /**
     * MinPriceIncrement
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_INCREMENT_DECIMALS
     */
    public long minPriceIncrement() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_INCREMENT_OFFSET);
    }

    /**
     * MinPriceIncrementAmount
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_INCREMENT_AMOUNT_DECIMALS
     */
    public long minPriceIncrementAmount() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_INCREMENT_AMOUNT_OFFSET);
    }

    /**
     * InitialMarginOnBuy
     *
     * @return the raw integer, the value times ten to the power of INITIAL_MARGIN_ON_BUY_DECIMALS
     */
    public long initialMarginOnBuy() {
        return Codec.getLongLE(buffer, offset + INITIAL_MARGIN_ON_BUY_OFFSET);
    }

    /**
     * InitialMarginOnSell
     *
     * @return the raw integer, the value times ten to the power of INITIAL_MARGIN_ON_SELL_DECIMALS
     */
    public long initialMarginOnSell() {
        return Codec.getLongLE(buffer, offset + INITIAL_MARGIN_ON_SELL_OFFSET);
    }

    /**
     * InitialMarginSyntetic
     *
     * @return the raw integer, the value times ten to the power of INITIAL_MARGIN_SYNTETIC_DECIMALS
     */
    public long initialMarginSyntetic() {
        return Codec.getLongLE(buffer, offset + INITIAL_MARGIN_SYNTETIC_OFFSET);
    }

    /**
     * TheorPrice
     *
     * @return the raw integer, the value times ten to the power of THEOR_PRICE_DECIMALS
     */
    public long theorPrice() {
        return Codec.getLongLE(buffer, offset + THEOR_PRICE_OFFSET);
    }

    /**
     * TheorPriceLimit
     *
     * @return the raw integer, the value times ten to the power of THEOR_PRICE_LIMIT_DECIMALS
     */
    public long theorPriceLimit() {
        return Codec.getLongLE(buffer, offset + THEOR_PRICE_LIMIT_OFFSET);
    }

    /**
     * UnderlyingQty
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_QTY_DECIMALS
     */
    public long underlyingQty() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_QTY_OFFSET);
    }

    /**
     * UnderlyingCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingCurrency() {
        return underlyingCurrencyView.wrap(buffer, offset + UNDERLYING_CURRENCY_OFFSET);
    }

    /**
     * UnderlyingCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlyingCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + UNDERLYING_CURRENCY_OFFSET);
    }

    /**
     * FlagsSet bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public long flags() {
        return Codec.getLongLE(buffer, offset + FLAGS_OFFSET);
    }

    /**
     * 4 unused bits
     *
     * @return bits 0 through 3 of {@link #flags()}
     */
    public int flagsUnusedBits1To() {
        return (int) (flags() & 0xFL);
    }

    /**
     * AnonymousTrading
     *
     * @return bit 4 of {@link #flags()}
     */
    public boolean flagsAnonymousTrading() {
        return ((flags() >>> 4) & 1L) != 0L;
    }

    /**
     * PrivateTrading
     *
     * @return bit 5 of {@link #flags()}
     */
    public boolean flagsPrivateTrading() {
        return ((flags() >>> 5) & 1L) != 0L;
    }

    /**
     * 2 unused bits
     *
     * @return bits 6 through 7 of {@link #flags()}
     */
    public int flagsUnusedBits7To() {
        return (int) ((flags() >>> 6) & 0x3L);
    }

    /**
     * MultiLeg
     *
     * @return bit 8 of {@link #flags()}
     */
    public boolean flagsMultiLeg() {
        return ((flags() >>> 8) & 1L) != 0L;
    }

    /**
     * 9 unused bits
     *
     * @return bits 9 through 17 of {@link #flags()}
     */
    public int flagsUnusedBits10To() {
        return (int) ((flags() >>> 9) & 0x1FFL);
    }

    /**
     * Collateral
     *
     * @return bit 18 of {@link #flags()}
     */
    public boolean flagsCollateral() {
        return ((flags() >>> 18) & 1L) != 0L;
    }

    /**
     * IntradayExercise
     *
     * @return bit 19 of {@link #flags()}
     */
    public boolean flagsIntradayExercise() {
        return ((flags() >>> 19) & 1L) != 0L;
    }

    /**
     * 44 reserved bits
     *
     * @return bits 20 through 63 of {@link #flags()}
     */
    public long flagsReserved21To() {
        return (flags() >>> 20) & 0xFFFFFFFFFFFL;
    }

    /**
     * MinPriceIncrementAmountCurr
     *
     * @return the raw integer, the value times ten to the power of MIN_PRICE_INCREMENT_AMOUNT_CURR_DECIMALS
     */
    public long minPriceIncrementAmountCurr() {
        return Codec.getLongLE(buffer, offset + MIN_PRICE_INCREMENT_AMOUNT_CURR_OFFSET);
    }

    /**
     * SettlPriceOpen
     *
     * @return the raw integer, the value times ten to the power of SETTL_PRICE_OPEN_DECIMALS
     */
    public long settlPriceOpen() {
        return Codec.getLongLE(buffer, offset + SETTL_PRICE_OPEN_OFFSET);
    }

    /**
     * ValuationMethod
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView valuationMethod() {
        return valuationMethodView.wrap(buffer, offset + VALUATION_METHOD_OFFSET);
    }

    /**
     * ValuationMethod
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long valuationMethodRaw() {
        return (Codec.getIntBE(buffer, offset + VALUATION_METHOD_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * RiskFreeRate
     *
     * @return the value
     */
    public double riskFreeRate() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + RISK_FREE_RATE_OFFSET));
    }

    /**
     * FixedSpotDiscount
     *
     * @return the value
     */
    public double fixedSpotDiscount() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + FIXED_SPOT_DISCOUNT_OFFSET));
    }

    /**
     * ProjectedSpotDiscount
     *
     * @return the value
     */
    public double projectedSpotDiscount() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + PROJECTED_SPOT_DISCOUNT_OFFSET));
    }

    /**
     * SettlCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlCurrency() {
        return settlCurrencyView.wrap(buffer, offset + SETTL_CURRENCY_OFFSET);
    }

    /**
     * SettlCurrency
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long settlCurrencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SETTL_CURRENCY_OFFSET);
    }

    /**
     * NegativePrices
     *
     * @return the value, or null when the protocol declares none for {@link #negativePricesRaw()}
     */
    public NegativePrices negativePrices() {
        return NegativePrices.get(negativePricesRaw());
    }

    /**
     * NegativePrices
     *
     * @return the value as it was sent
     */
    public short negativePricesRaw() {
        return (short) (buffer.getByte(offset + NEGATIVE_PRICES_OFFSET) & 0xFF);
    }

    /**
     * DerivativeContractMultiplier
     *
     * @return the value
     */
    public int derivativeContractMultiplier() {
        return Codec.getIntLE(buffer, offset + DERIVATIVE_CONTRACT_MULTIPLIER_OFFSET);
    }

    /**
     * InterestRateRiskUp
     *
     * @return the value
     */
    public double interestRateRiskUp() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + INTEREST_RATE_RISK_UP_OFFSET));
    }

    /**
     * InterestRateRiskDown
     *
     * @return the value
     */
    public double interestRateRiskDown() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + INTEREST_RATE_RISK_DOWN_OFFSET));
    }

    /**
     * RiskFreeRate2
     *
     * @return the value
     */
    public double riskFreeRate2() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + RISK_FREE_RATE_2_OFFSET));
    }

    /**
     * InterestRate2RiskUp
     *
     * @return the value
     */
    public double interestRate2RiskUp() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + INTEREST_RATE_2_RISK_UP_OFFSET));
    }

    /**
     * InterestRate2RiskDown
     *
     * @return the value
     */
    public double interestRate2RiskDown() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + INTEREST_RATE_2_RISK_DOWN_OFFSET));
    }

    /**
     * SettlPrice
     *
     * @return the raw integer, the value times ten to the power of SETTL_PRICE_DECIMALS
     */
    public long settlPrice() {
        return Codec.getLongLE(buffer, offset + SETTL_PRICE_OFFSET);
    }

    /**
     * TradeModeID
     *
     * @return the value
     */
    public int tradeModeId() {
        return Codec.getIntLE(buffer, offset + TRADE_MODE_ID_OFFSET);
    }

    /**
     * GroupMask
     *
     * @return the value
     */
    public long groupMask() {
        return Codec.getLongLE(buffer, offset + GROUP_MASK_OFFSET);
    }

    /**
     * SectionID
     *
     * @return the value, or null when the protocol declares none for {@link #sectionIdRaw()}
     */
    public SectionId sectionId() {
        return SectionId.get(sectionIdRaw());
    }

    /**
     * SectionID
     *
     * @return the value as it was sent
     */
    public int sectionIdRaw() {
        return Codec.getIntLE(buffer, offset + SECTION_ID_OFFSET);
    }

    /**
     * BaseContractID
     *
     * @return the value
     */
    public int baseContractId() {
        return Codec.getIntLE(buffer, offset + BASE_CONTRACT_ID_OFFSET);
    }

    /**
     * TradePeriodAccessSet bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public long tradePeriodAccess() {
        return Codec.getLongLE(buffer, offset + TRADE_PERIOD_ACCESS_OFFSET);
    }

    /**
     * DaySession
     *
     * @return bit 0 of {@link #tradePeriodAccess()}
     */
    public boolean tradePeriodAccessDaySession() {
        return (tradePeriodAccess() & 1L) != 0L;
    }

    /**
     * EveningSession
     *
     * @return bit 1 of {@link #tradePeriodAccess()}
     */
    public boolean tradePeriodAccessEveningSession() {
        return ((tradePeriodAccess() >>> 1) & 1L) != 0L;
    }

    /**
     * WeekendSession
     *
     * @return bit 2 of {@link #tradePeriodAccess()}
     */
    public boolean tradePeriodAccessWeekendSession() {
        return ((tradePeriodAccess() >>> 2) & 1L) != 0L;
    }

    /**
     * MorningSession
     *
     * @return bit 3 of {@link #tradePeriodAccess()}
     */
    public boolean tradePeriodAccessMorningSession() {
        return ((tradePeriodAccess() >>> 3) & 1L) != 0L;
    }

    /**
     * 60 reserved bits
     *
     * @return bits 4 through 63 of {@link #tradePeriodAccess()}
     */
    public long tradePeriodAccessReserved5To() {
        return (tradePeriodAccess() >>> 4) & 0xFFFFFFFFFFFFFFFL;
    }

    /**
     * HighLimitPxWeekend
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PX_WEEKEND_DECIMALS
     */
    public long highLimitPxWeekend() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PX_WEEKEND_OFFSET);
    }

    /**
     * LowLimitPxWeekend
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PX_WEEKEND_DECIMALS
     */
    public long lowLimitPxWeekend() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PX_WEEKEND_OFFSET);
    }

    /**
     * ClearingSettlPrice
     *
     * @return the raw integer, the value times ten to the power of CLEARING_SETTL_PRICE_DECIMALS
     */
    public long clearingSettlPrice() {
        return Codec.getLongLE(buffer, offset + CLEARING_SETTL_PRICE_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int mdFeedTypesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + MD_FEED_TYPES_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short mdFeedTypesGroupsNumInGroupUint() {
        return (short) (buffer.getByte(offset + MD_FEED_TYPES_GROUPS_NUM_IN_GROUP_UINT_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int underlyingsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfUnderlyingsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfUnderlyingsGroupsBlockLength() {
        return mdFeedTypesGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short underlyingsGroupsNumInGroupUint() {
        return (short) (buffer.getByte(offset + offsetOfUnderlyingsGroupsNumInGroupUint()) & 0xFF);
    }

    private int offsetOfUnderlyingsGroupsNumInGroupUint() {
        return mdFeedTypesGroupEnd + 2;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int legsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfLegsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfLegsGroupsBlockLength() {
        return underlyingsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short legsGroupsNumInGroupUint() {
        return (short) (buffer.getByte(offset + offsetOfLegsGroupsNumInGroupUint()) & 0xFF);
    }

    private int offsetOfLegsGroupsNumInGroupUint() {
        return underlyingsGroupEnd + 2;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int instrAttribGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfInstrAttribGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfInstrAttribGroupsBlockLength() {
        return legsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short instrAttribGroupsNumInGroupUint() {
        return (short) (buffer.getByte(offset + offsetOfInstrAttribGroupsNumInGroupUint()) & 0xFF);
    }

    private int offsetOfInstrAttribGroupsNumInGroupUint() {
        return legsGroupEnd + 2;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int eventsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfEventsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfEventsGroupsBlockLength() {
        return instrAttribGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short eventsGroupsNumInGroupUint() {
        return (short) (buffer.getByte(offset + offsetOfEventsGroupsNumInGroupUint()) & 0xFF);
    }

    private int offsetOfEventsGroupsNumInGroupUint() {
        return instrAttribGroupEnd + 2;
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
        return eventsGroupEnd;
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
        return eventsGroupEnd + 2;
    }

    /**
     * Quotation List Length
     *
     * @return the value
     */
    public int quotationListQuotationListLength() {
        return Codec.getShortLE(buffer, offset + offsetOfQuotationListQuotationListLength()) & 0xFFFF;
    }

    private int offsetOfQuotationListQuotationListLength() {
        return securityDescDataEnd;
    }

    /**
     * Quotation List Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView quotationListData() {
        return quotationListDataView.wrap(buffer, offset + offsetOfQuotationListData(), quotationListDataEnd - quotationListDataStart);
    }

    private int offsetOfQuotationListData() {
        return securityDescDataEnd + 2;
    }

    /**
     * NoMDFeedTypes
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #mdFeedTypesGroupsNumInGroupUint()} counts
     */
    public MdFeedTypesGroupList mdFeedTypesGroup() {
        return mdFeedTypesGroupList.wrap(buffer, offset + mdFeedTypesGroupStart, mdFeedTypesGroupCount, mdFeedTypesGroupStride);
    }

    /**
     * NoUnderlyings
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #underlyingsGroupsNumInGroupUint()} counts
     */
    public UnderlyingsGroupList underlyingsGroup() {
        return underlyingsGroupList.wrap(buffer, offset + underlyingsGroupStart, underlyingsGroupCount, underlyingsGroupStride);
    }

    /**
     * NoLegs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #legsGroupsNumInGroupUint()} counts
     */
    public LegsGroupList legsGroup() {
        return legsGroupList.wrap(buffer, offset + legsGroupStart, legsGroupCount, legsGroupStride);
    }

    /**
     * NoInstrAttrib
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #instrAttribGroupsNumInGroupUint()} counts
     */
    public InstrAttribGroupList instrAttribGroup() {
        return instrAttribGroupList.wrap(buffer, offset + instrAttribGroupStart, instrAttribGroupCount, instrAttribGroupStride);
    }

    /**
     * NoEvents
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #eventsGroupsNumInGroupUint()} counts
     */
    public EventsGroupList eventsGroup() {
        return eventsGroupList.wrap(buffer, offset + eventsGroupStart, eventsGroupCount, eventsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("totNumReports=").append(totNumReports());
        builder.append(", symbol=").append(symbol());
        builder.append(", securityId=").append(securityId());
        builder.append(", securityAltId=").append(securityAltId());
        SecurityAltIdSource securityAltIdSource = securityAltIdSource();
        if (securityAltIdSource == null) {
            builder.append(", securityAltIdSource=").append(securityAltIdSourceRaw());
        }
        else {
            builder.append(", securityAltIdSource=").append(securityAltIdSource.name());
        }
        builder.append(", securityType=").append(securityType());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", contractMultiplier=").append(contractMultiplier());
        SecurityTradingStatus securityTradingStatus = securityTradingStatus();
        if (securityTradingStatus == null) {
            builder.append(", securityTradingStatus=").append(securityTradingStatusRaw());
        }
        else {
            builder.append(", securityTradingStatus=").append(securityTradingStatus.name());
        }
        builder.append(", currency=").append(currency());
        MarketSegmentId marketSegmentId = marketSegmentId();
        if (marketSegmentId == null) {
            builder.append(", marketSegmentId=").append(marketSegmentIdRaw());
        }
        else {
            builder.append(", marketSegmentId=").append(marketSegmentId.name());
        }
        TradingSessionId tradingSessionId = tradingSessionId();
        if (tradingSessionId == null) {
            builder.append(", tradingSessionId=").append(tradingSessionIdRaw());
        }
        else {
            builder.append(", tradingSessionId=").append(tradingSessionId.name());
        }
        builder.append(", exchangeTradingSessionIdInt32NullOptional=").append(exchangeTradingSessionIdInt32NullOptional());
        builder.append(", volatility=").append(volatility());
        builder.append(", highLimitPx=").append(highLimitPx());
        builder.append(", lowLimitPx=").append(lowLimitPx());
        builder.append(", minPriceIncrement=").append(minPriceIncrement());
        builder.append(", minPriceIncrementAmount=").append(minPriceIncrementAmount());
        builder.append(", initialMarginOnBuy=").append(initialMarginOnBuy());
        builder.append(", initialMarginOnSell=").append(initialMarginOnSell());
        builder.append(", initialMarginSyntetic=").append(initialMarginSyntetic());
        builder.append(", theorPrice=").append(theorPrice());
        builder.append(", theorPriceLimit=").append(theorPriceLimit());
        builder.append(", underlyingQty=").append(underlyingQty());
        builder.append(", underlyingCurrency=").append(underlyingCurrency());
        builder.append(", flags=").append(flags());
        builder.append(", minPriceIncrementAmountCurr=").append(minPriceIncrementAmountCurr());
        builder.append(", settlPriceOpen=").append(settlPriceOpen());
        builder.append(", valuationMethod=").append(valuationMethod());
        builder.append(", riskFreeRate=").append(riskFreeRate());
        builder.append(", fixedSpotDiscount=").append(fixedSpotDiscount());
        builder.append(", projectedSpotDiscount=").append(projectedSpotDiscount());
        builder.append(", settlCurrency=").append(settlCurrency());
        NegativePrices negativePrices = negativePrices();
        if (negativePrices == null) {
            builder.append(", negativePrices=").append(negativePricesRaw());
        }
        else {
            builder.append(", negativePrices=").append(negativePrices.name());
        }
        builder.append(", derivativeContractMultiplier=").append(derivativeContractMultiplier());
        builder.append(", interestRateRiskUp=").append(interestRateRiskUp());
        builder.append(", interestRateRiskDown=").append(interestRateRiskDown());
        builder.append(", riskFreeRate2=").append(riskFreeRate2());
        builder.append(", interestRate2RiskUp=").append(interestRate2RiskUp());
        builder.append(", interestRate2RiskDown=").append(interestRate2RiskDown());
        builder.append(", settlPrice=").append(settlPrice());
        builder.append(", tradeModeId=").append(tradeModeId());
        builder.append(", groupMask=").append(groupMask());
        SectionId sectionId = sectionId();
        if (sectionId == null) {
            builder.append(", sectionId=").append(sectionIdRaw());
        }
        else {
            builder.append(", sectionId=").append(sectionId.name());
        }
        builder.append(", baseContractId=").append(baseContractId());
        builder.append(", tradePeriodAccess=").append(tradePeriodAccess());
        builder.append(", highLimitPxWeekend=").append(highLimitPxWeekend());
        builder.append(", lowLimitPxWeekend=").append(lowLimitPxWeekend());
        builder.append(", clearingSettlPrice=").append(clearingSettlPrice());
        builder.append(", mdFeedTypesGroupsBlockLength=").append(mdFeedTypesGroupsBlockLength());
        builder.append(", mdFeedTypesGroupsNumInGroupUint=").append(mdFeedTypesGroupsNumInGroupUint());
        builder.append(", underlyingsGroupsBlockLength=").append(underlyingsGroupsBlockLength());
        builder.append(", underlyingsGroupsNumInGroupUint=").append(underlyingsGroupsNumInGroupUint());
        builder.append(", legsGroupsBlockLength=").append(legsGroupsBlockLength());
        builder.append(", legsGroupsNumInGroupUint=").append(legsGroupsNumInGroupUint());
        builder.append(", instrAttribGroupsBlockLength=").append(instrAttribGroupsBlockLength());
        builder.append(", instrAttribGroupsNumInGroupUint=").append(instrAttribGroupsNumInGroupUint());
        builder.append(", eventsGroupsBlockLength=").append(eventsGroupsBlockLength());
        builder.append(", eventsGroupsNumInGroupUint=").append(eventsGroupsNumInGroupUint());
        builder.append(", securityDescSecurityDescLength=").append(securityDescSecurityDescLength());
        builder.append(", securityDescData=").append(securityDescData());
        builder.append(", quotationListQuotationListLength=").append(quotationListQuotationListLength());
        builder.append(", quotationListData=").append(quotationListData());
        builder.append(", mdFeedTypesGroup=[");
        MdFeedTypesGroupList entries = mdFeedTypesGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", underlyingsGroup=[");
        UnderlyingsGroupList entries1 = underlyingsGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", legsGroup=[");
        LegsGroupList entries2 = legsGroup();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", instrAttribGroup=[");
        InstrAttribGroupList entries3 = instrAttribGroup();
        for (int index = 0; index < entries3.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries3.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", eventsGroup=[");
        EventsGroupList entries4 = eventsGroup();
        for (int index = 0; index < entries4.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries4.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
