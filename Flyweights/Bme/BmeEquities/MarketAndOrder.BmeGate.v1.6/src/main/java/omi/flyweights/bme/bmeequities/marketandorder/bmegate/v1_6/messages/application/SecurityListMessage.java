package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.AdmissionRequestedByIssuer;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.AutomaticExpiration;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.CommodityDerivativeIndicator;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.CpRegType;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.DoubleVolumeCapReached;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.ExerciseStyle;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.InvestmentFundClass;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.LiquidInstrument;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.NavCommunicationTerm;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.NetAssetValueIndicator;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.PriceTickRule;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.PutOrCall;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.ReferenceTradingVenue;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.RetailServiceFlag;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.SecurityStatus;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.SelfMatchPrevention;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.SettlementSystem;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.TradingObligation;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.TradingScope;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the SecurityListMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Message sent by the server to provide the definition of one security. It shares the same layout as the Security List Update Report message, but with a different Message Type
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityListMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security List Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 976;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 4;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 8;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 12;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 16;

    /**
     * Where {@link #symbolIsin()} starts, from the message's start.
     */
    public static final int SYMBOL_ISIN_OFFSET = 38;

    /**
     * Where {@link #fisn()} starts, from the message's start.
     */
    public static final int FISN_OFFSET = 50;

    /**
     * Where {@link #issuerLei()} starts, from the message's start.
     */
    public static final int ISSUER_LEI_OFFSET = 85;

    /**
     * Where {@link #securityGroup()} starts, from the message's start.
     */
    public static final int SECURITY_GROUP_OFFSET = 105;

    /**
     * Where {@link #cfiCode()} starts, from the message's start.
     */
    public static final int CFI_CODE_OFFSET = 107;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 113;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 115;

    /**
     * Where {@link #issueDate()} starts, from the message's start.
     */
    public static final int ISSUE_DATE_OFFSET = 119;

    /**
     * Where {@link #contractMultiplier()} starts, from the message's start.
     */
    public static final int CONTRACT_MULTIPLIER_OFFSET = 123;

    /**
     * The decimal places of {@link #contractMultiplier()}: its raw integer is the value times ten to this power.
     */
    public static final int CONTRACT_MULTIPLIER_DECIMALS = 4;

    /**
     * Where {@link #liSpre()} starts, from the message's start.
     */
    public static final int LI_SPRE_OFFSET = 131;

    /**
     * The decimal places of {@link #liSpre()}: its raw integer is the value times ten to this power.
     */
    public static final int LI_SPRE_DECIMALS = 4;

    /**
     * Where {@link #sstIpre()} starts, from the message's start.
     */
    public static final int SST_IPRE_OFFSET = 139;

    /**
     * The decimal places of {@link #sstIpre()}: its raw integer is the value times ten to this power.
     */
    public static final int SST_IPRE_DECIMALS = 4;

    /**
     * Where {@link #liSpost()} starts, from the message's start.
     */
    public static final int LI_SPOST_OFFSET = 147;

    /**
     * The decimal places of {@link #liSpost()}: its raw integer is the value times ten to this power.
     */
    public static final int LI_SPOST_DECIMALS = 4;

    /**
     * Where {@link #sstIpost()} starts, from the message's start.
     */
    public static final int SST_IPOST_OFFSET = 155;

    /**
     * The decimal places of {@link #sstIpost()}: its raw integer is the value times ten to this power.
     */
    public static final int SST_IPOST_DECIMALS = 4;

    /**
     * Where {@link #liquidInstrument()} starts, from the message's start.
     */
    public static final int LIQUID_INSTRUMENT_OFFSET = 163;

    /**
     * Where {@link #admissionRequestedByIssuer()} starts, from the message's start.
     */
    public static final int ADMISSION_REQUESTED_BY_ISSUER_OFFSET = 164;

    /**
     * Where {@link #minTradeVol()} starts, from the message's start.
     */
    public static final int MIN_TRADE_VOL_OFFSET = 165;

    /**
     * Where {@link #roundLot()} starts, from the message's start.
     */
    public static final int ROUND_LOT_OFFSET = 169;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 173;

    /**
     * Where {@link #modalityMaskB()} starts, from the message's start.
     */
    public static final int MODALITY_MASK_B_OFFSET = 176;

    /**
     * Where {@link #securityDescription()} starts, from the message's start.
     */
    public static final int SECURITY_DESCRIPTION_OFFSET = 180;

    /**
     * Where {@link #tradingObligation()} starts, from the message's start.
     */
    public static final int TRADING_OBLIGATION_OFFSET = 260;

    /**
     * Where {@link #securityName()} starts, from the message's start.
     */
    public static final int SECURITY_NAME_OFFSET = 261;

    /**
     * Where {@link #netAssetValueIdentifier()} starts, from the message's start.
     */
    public static final int NET_ASSET_VALUE_IDENTIFIER_OFFSET = 301;

    /**
     * Where {@link #securitySubType()} starts, from the message's start.
     */
    public static final int SECURITY_SUB_TYPE_OFFSET = 308;

    /**
     * Where {@link #maturityMonthYear()} starts, from the message's start.
     */
    public static final int MATURITY_MONTH_YEAR_OFFSET = 310;

    /**
     * Where {@link #securityStatus()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_OFFSET = 318;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 319;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #strikeValue()} starts, from the message's start.
     */
    public static final int STRIKE_VALUE_OFFSET = 327;

    /**
     * The decimal places of {@link #strikeValue()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_VALUE_DECIMALS = 4;

    /**
     * Where {@link #exerciseStyle()} starts, from the message's start.
     */
    public static final int EXERCISE_STYLE_OFFSET = 335;

    /**
     * Where {@link #putOrCall()} starts, from the message's start.
     */
    public static final int PUT_OR_CALL_OFFSET = 336;

    /**
     * Where {@link #positionLimit()} starts, from the message's start.
     */
    public static final int POSITION_LIMIT_OFFSET = 337;

    /**
     * The decimal places of {@link #positionLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int POSITION_LIMIT_DECIMALS = 4;

    /**
     * Where {@link #ntPositionLimit()} starts, from the message's start.
     */
    public static final int NT_POSITION_LIMIT_OFFSET = 345;

    /**
     * Where {@link #issuer()} starts, from the message's start.
     */
    public static final int ISSUER_OFFSET = 353;

    /**
     * Where {@link #cpRegType()} starts, from the message's start.
     */
    public static final int CP_REG_TYPE_OFFSET = 365;

    /**
     * Where {@link #barrier()} starts, from the message's start.
     */
    public static final int BARRIER_OFFSET = 366;

    /**
     * The decimal places of {@link #barrier()}: its raw integer is the value times ten to this power.
     */
    public static final int BARRIER_DECIMALS = 6;

    /**
     * Where {@link #lastTradingDay()} starts, from the message's start.
     */
    public static final int LAST_TRADING_DAY_OFFSET = 374;

    /**
     * Where {@link #automaticExpiration()} starts, from the message's start.
     */
    public static final int AUTOMATIC_EXPIRATION_OFFSET = 378;

    /**
     * Where {@link #feeType()} starts, from the message's start.
     */
    public static final int FEE_TYPE_OFFSET = 379;

    /**
     * Where {@link #barrier2()} starts, from the message's start.
     */
    public static final int BARRIER_2_OFFSET = 381;

    /**
     * The decimal places of {@link #barrier2()}: its raw integer is the value times ten to this power.
     */
    public static final int BARRIER_2_DECIMALS = 6;

    /**
     * Where {@link #triggerBarrier()} starts, from the message's start.
     */
    public static final int TRIGGER_BARRIER_OFFSET = 389;

    /**
     * The decimal places of {@link #triggerBarrier()}: its raw integer is the value times ten to this power.
     */
    public static final int TRIGGER_BARRIER_DECIMALS = 6;

    /**
     * Where {@link #triggerUpperBarrier()} starts, from the message's start.
     */
    public static final int TRIGGER_UPPER_BARRIER_OFFSET = 397;

    /**
     * The decimal places of {@link #triggerUpperBarrier()}: its raw integer is the value times ten to this power.
     */
    public static final int TRIGGER_UPPER_BARRIER_DECIMALS = 6;

    /**
     * Where {@link #averageQuarterlyTurnover()} starts, from the message's start.
     */
    public static final int AVERAGE_QUARTERLY_TURNOVER_OFFSET = 405;

    /**
     * The decimal places of {@link #averageQuarterlyTurnover()}: its raw integer is the value times ten to this power.
     */
    public static final int AVERAGE_QUARTERLY_TURNOVER_DECIMALS = 4;

    /**
     * Where {@link #tradingScope()} starts, from the message's start.
     */
    public static final int TRADING_SCOPE_OFFSET = 413;

    /**
     * Where {@link #sicavCounterpartyMember()} starts, from the message's start.
     */
    public static final int SICAV_COUNTERPARTY_MEMBER_OFFSET = 414;

    /**
     * Where {@link #netAssetValueIndicator()} starts, from the message's start.
     */
    public static final int NET_ASSET_VALUE_INDICATOR_OFFSET = 418;

    /**
     * Where {@link #referenceTradingVenue()} starts, from the message's start.
     */
    public static final int REFERENCE_TRADING_VENUE_OFFSET = 419;

    /**
     * Where {@link #outstandingCapital()} starts, from the message's start.
     */
    public static final int OUTSTANDING_CAPITAL_OFFSET = 420;

    /**
     * The decimal places of {@link #outstandingCapital()}: its raw integer is the value times ten to this power.
     */
    public static final int OUTSTANDING_CAPITAL_DECIMALS = 4;

    /**
     * Where {@link #firstTradingDate()} starts, from the message's start.
     */
    public static final int FIRST_TRADING_DATE_OFFSET = 428;

    /**
     * Where {@link #settlementSystem()} starts, from the message's start.
     */
    public static final int SETTLEMENT_SYSTEM_OFFSET = 432;

    /**
     * Where {@link #numberOfDecimals()} starts, from the message's start.
     */
    public static final int NUMBER_OF_DECIMALS_OFFSET = 433;

    /**
     * Where {@link #numberOfHolders()} starts, from the message's start.
     */
    public static final int NUMBER_OF_HOLDERS_OFFSET = 434;

    /**
     * Where {@link #outstandingShares()} starts, from the message's start.
     */
    public static final int OUTSTANDING_SHARES_OFFSET = 438;

    /**
     * Where {@link #minimumAuthorizedShares()} starts, from the message's start.
     */
    public static final int MINIMUM_AUTHORIZED_SHARES_OFFSET = 442;

    /**
     * Where {@link #minimumCapital()} starts, from the message's start.
     */
    public static final int MINIMUM_CAPITAL_OFFSET = 446;

    /**
     * The decimal places of {@link #minimumCapital()}: its raw integer is the value times ten to this power.
     */
    public static final int MINIMUM_CAPITAL_DECIMALS = 4;

    /**
     * Where {@link #lastAdmissionDate()} starts, from the message's start.
     */
    public static final int LAST_ADMISSION_DATE_OFFSET = 454;

    /**
     * Where {@link #barrierReturn()} starts, from the message's start.
     */
    public static final int BARRIER_RETURN_OFFSET = 458;

    /**
     * The decimal places of {@link #barrierReturn()}: its raw integer is the value times ten to this power.
     */
    public static final int BARRIER_RETURN_DECIMALS = 6;

    /**
     * Where {@link #investmentFundManager()} starts, from the message's start.
     */
    public static final int INVESTMENT_FUND_MANAGER_OFFSET = 466;

    /**
     * Where {@link #effectiveAmountFiltersRoutedOrders()} starts, from the message's start.
     */
    public static final int EFFECTIVE_AMOUNT_FILTERS_ROUTED_ORDERS_OFFSET = 546;

    /**
     * The decimal places of {@link #effectiveAmountFiltersRoutedOrders()}: its raw integer is the value times ten to this power.
     */
    public static final int EFFECTIVE_AMOUNT_FILTERS_ROUTED_ORDERS_DECIMALS = 4;

    /**
     * Where {@link #orderNumberOfDecimals()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OF_DECIMALS_OFFSET = 554;

    /**
     * Where {@link #investmentFundClass()} starts, from the message's start.
     */
    public static final int INVESTMENT_FUND_CLASS_OFFSET = 555;

    /**
     * Where {@link #masterFundName()} starts, from the message's start.
     */
    public static final int MASTER_FUND_NAME_OFFSET = 556;

    /**
     * Where {@link #investmentFundManagementCompany()} starts, from the message's start.
     */
    public static final int INVESTMENT_FUND_MANAGEMENT_COMPANY_OFFSET = 636;

    /**
     * Where {@link #investmentFundDepository()} starts, from the message's start.
     */
    public static final int INVESTMENT_FUND_DEPOSITORY_OFFSET = 716;

    /**
     * Where {@link #investmentFundCategory()} starts, from the message's start.
     */
    public static final int INVESTMENT_FUND_CATEGORY_OFFSET = 796;

    /**
     * Where {@link #investmentFundMinimumSubscriptionAmount()} starts, from the message's start.
     */
    public static final int INVESTMENT_FUND_MINIMUM_SUBSCRIPTION_AMOUNT_OFFSET = 876;

    /**
     * The decimal places of {@link #investmentFundMinimumSubscriptionAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int INVESTMENT_FUND_MINIMUM_SUBSCRIPTION_AMOUNT_DECIMALS = 4;

    /**
     * Where {@link #investmentFundMinimumMaintenanceAmount()} starts, from the message's start.
     */
    public static final int INVESTMENT_FUND_MINIMUM_MAINTENANCE_AMOUNT_OFFSET = 884;

    /**
     * The decimal places of {@link #investmentFundMinimumMaintenanceAmount()}: its raw integer is the value times ten to this power.
     */
    public static final int INVESTMENT_FUND_MINIMUM_MAINTENANCE_AMOUNT_DECIMALS = 4;

    /**
     * Where {@link #investmentFundCutOffTime()} starts, from the message's start.
     */
    public static final int INVESTMENT_FUND_CUT_OFF_TIME_OFFSET = 892;

    /**
     * Where {@link #navCommunicationTerm()} starts, from the message's start.
     */
    public static final int NAV_COMMUNICATION_TERM_OFFSET = 900;

    /**
     * Where {@link #investmentFundNumberOfDecimals()} starts, from the message's start.
     */
    public static final int INVESTMENT_FUND_NUMBER_OF_DECIMALS_OFFSET = 901;

    /**
     * Where {@link #commodityDerivativeIndicator()} starts, from the message's start.
     */
    public static final int COMMODITY_DERIVATIVE_INDICATOR_OFFSET = 902;

    /**
     * Where {@link #doubleVolumeCapReached()} starts, from the message's start.
     */
    public static final int DOUBLE_VOLUME_CAP_REACHED_OFFSET = 903;

    /**
     * Where {@link #adt()} starts, from the message's start.
     */
    public static final int ADT_OFFSET = 904;

    /**
     * The decimal places of {@link #adt()}: its raw integer is the value times ten to this power.
     */
    public static final int ADT_DECIMALS = 4;

    /**
     * Where {@link #baseProduct()} starts, from the message's start.
     */
    public static final int BASE_PRODUCT_OFFSET = 912;

    /**
     * Where {@link #subProduct()} starts, from the message's start.
     */
    public static final int SUB_PRODUCT_OFFSET = 916;

    /**
     * Where {@link #furtherSubProduct()} starts, from the message's start.
     */
    public static final int FURTHER_SUB_PRODUCT_OFFSET = 920;

    /**
     * Where {@link #adnt()} starts, from the message's start.
     */
    public static final int ADNT_OFFSET = 924;

    /**
     * The decimal places of {@link #adnt()}: its raw integer is the value times ten to this power.
     */
    public static final int ADNT_DECIMALS = 4;

    /**
     * Where {@link #priceTickRule()} starts, from the message's start.
     */
    public static final int PRICE_TICK_RULE_OFFSET = 932;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 933;

    /**
     * Where {@link #underlyingIsin()} starts, from the message's start.
     */
    public static final int UNDERLYING_ISIN_OFFSET = 955;

    /**
     * Where {@link #underlyingCurrency()} starts, from the message's start.
     */
    public static final int UNDERLYING_CURRENCY_OFFSET = 967;

    /**
     * Where {@link #minimumDisplayQty()} starts, from the message's start.
     */
    public static final int MINIMUM_DISPLAY_QTY_OFFSET = 970;

    /**
     * Where {@link #retailServiceFlag()} starts, from the message's start.
     */
    public static final int RETAIL_SERVICE_FLAG_OFFSET = 974;

    /**
     * Where {@link #selfMatchPrevention()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_OFFSET = 975;

    private final TextView marketIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView marketSegmentIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(22, (byte) '\u0000', false, true);

    private final TextView symbolIsinView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView fisnView = new TextView(35, (byte) '\u0000', false, true);

    private final TextView issuerLeiView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView securityGroupView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView cfiCodeView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView securityTypeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView currencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView securityDescriptionView = new TextView(80, (byte) '\u0000', false, true);

    private final TextView securityNameView = new TextView(40, (byte) '\u0000', false, true);

    private final TextView netAssetValueIdentifierView = new TextView(7, (byte) '\u0000', false, true);

    private final TextView securitySubTypeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView maturityMonthYearView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView issuerView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView feeTypeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView sicavCounterpartyMemberView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView investmentFundManagerView = new TextView(80, (byte) '\u0000', false, true);

    private final TextView masterFundNameView = new TextView(80, (byte) '\u0000', false, true);

    private final TextView investmentFundManagementCompanyView = new TextView(80, (byte) '\u0000', false, true);

    private final TextView investmentFundDepositoryView = new TextView(80, (byte) '\u0000', false, true);

    private final TextView investmentFundCategoryView = new TextView(80, (byte) '\u0000', false, true);

    private final TextView baseProductView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView subProductView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView furtherSubProductView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView underlyingSymbolView = new TextView(22, (byte) '\u0000', false, true);

    private final TextView underlyingIsinView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView underlyingCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityListMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Operating MIC Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketId() {
        return marketIdView.wrap(buffer, offset + MARKET_ID_OFFSET);
    }

    /**
     * Operating MIC Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Segment MIC Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketSegmentId() {
        return marketSegmentIdView.wrap(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Segment MIC Code
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketSegmentIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_SEGMENT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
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
     * Instrument ISIN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolIsin() {
        return symbolIsinView.wrap(buffer, offset + SYMBOL_ISIN_OFFSET);
    }

    /**
     * FISN
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fisn() {
        return fisnView.wrap(buffer, offset + FISN_OFFSET);
    }

    /**
     * Issuer LEI
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuerLei() {
        return issuerLeiView.wrap(buffer, offset + ISSUER_LEI_OFFSET);
    }

    /**
     * Security group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityGroup() {
        return securityGroupView.wrap(buffer, offset + SECURITY_GROUP_OFFSET);
    }

    /**
     * Security group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityGroupRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_GROUP_OFFSET) & 0xFFFFL);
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
     * Security type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityType() {
        return securityTypeView.wrap(buffer, offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * Security type
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securityTypeRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Expiration date
     *
     * @return the value
     */
    public int maturityDate() {
        return Codec.getIntLE(buffer, offset + MATURITY_DATE_OFFSET);
    }

    /**
     * Date security issued
     *
     * @return the value
     */
    public int issueDate() {
        return Codec.getIntLE(buffer, offset + ISSUE_DATE_OFFSET);
    }

    /**
     * Conversion factor between price units and monetary units
     *
     * @return the raw integer, the value times ten to the power of CONTRACT_MULTIPLIER_DECIMALS
     */
    public long contractMultiplier() {
        return Codec.getLongLE(buffer, offset + CONTRACT_MULTIPLIER_OFFSET);
    }

    /**
     * LIS pretransparency threshold
     *
     * @return the raw integer, the value times ten to the power of LI_SPRE_DECIMALS
     */
    public long liSpre() {
        return Codec.getLongLE(buffer, offset + LI_SPRE_OFFSET);
    }

    /**
     * SSTI pretransparency threshold
     *
     * @return the raw integer, the value times ten to the power of SST_IPRE_DECIMALS
     */
    public long sstIpre() {
        return Codec.getLongLE(buffer, offset + SST_IPRE_OFFSET);
    }

    /**
     * LIS posttransparency threshold
     *
     * @return the raw integer, the value times ten to the power of LI_SPOST_DECIMALS
     */
    public long liSpost() {
        return Codec.getLongLE(buffer, offset + LI_SPOST_OFFSET);
    }

    /**
     * SSTI posttransparency threshold
     *
     * @return the raw integer, the value times ten to the power of SST_IPOST_DECIMALS
     */
    public long sstIpost() {
        return Codec.getLongLE(buffer, offset + SST_IPOST_OFFSET);
    }

    /**
     * Liquid Instrument
     *
     * @return the value, or null when the protocol declares none for {@link #liquidInstrumentRaw()}
     */
    public LiquidInstrument liquidInstrument() {
        return LiquidInstrument.get(liquidInstrumentRaw());
    }

    /**
     * Liquid Instrument
     *
     * @return the value as it was sent
     */
    public short liquidInstrumentRaw() {
        return (short) (buffer.getByte(offset + LIQUID_INSTRUMENT_OFFSET) & 0xFF);
    }

    /**
     * Security request for admission to trading by the issuer
     *
     * @return the value, or null when the protocol declares none for {@link #admissionRequestedByIssuerRaw()}
     */
    public AdmissionRequestedByIssuer admissionRequestedByIssuer() {
        return AdmissionRequestedByIssuer.get(admissionRequestedByIssuerRaw());
    }

    /**
     * Security request for admission to trading by the issuer
     *
     * @return the value as it was sent
     */
    public short admissionRequestedByIssuerRaw() {
        return (short) (buffer.getByte(offset + ADMISSION_REQUESTED_BY_ISSUER_OFFSET) & 0xFF);
    }

    /**
     * Minimum Tradeable Volume
     *
     * @return the value
     */
    public long minTradeVol() {
        return Codec.getIntLE(buffer, offset + MIN_TRADE_VOL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Lot Size
     *
     * @return the value
     */
    public long roundLot() {
        return Codec.getIntLE(buffer, offset + ROUND_LOT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Currency code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * Currency code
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
     * Modality mask ∑ 2^(ModalityCode - 100) ModalityCode valid values are the TradingSessionID values listed in Table 25 - TradingSessionID in “BMEGate Codification Tables”
     *
     * @return the value
     */
    public long modalityMaskB() {
        return Codec.getIntLE(buffer, offset + MODALITY_MASK_B_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security Description
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityDescription() {
        return securityDescriptionView.wrap(buffer, offset + SECURITY_DESCRIPTION_OFFSET);
    }

    /**
     * Trading obligation. Indicates whether the security has to be traded in a regulated exchange
     *
     * @return the value, or null when the protocol declares none for {@link #tradingObligationRaw()}
     */
    public TradingObligation tradingObligation() {
        return TradingObligation.get(tradingObligationRaw());
    }

    /**
     * Trading obligation. Indicates whether the security has to be traded in a regulated exchange
     *
     * @return the value as it was sent
     */
    public short tradingObligationRaw() {
        return (short) (buffer.getByte(offset + TRADING_OBLIGATION_OFFSET) & 0xFF);
    }

    /**
     * Security Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securityName() {
        return securityNameView.wrap(buffer, offset + SECURITY_NAME_OFFSET);
    }

    /**
     * Net Asset Value Identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView netAssetValueIdentifier() {
        return netAssetValueIdentifierView.wrap(buffer, offset + NET_ASSET_VALUE_IDENTIFIER_OFFSET);
    }

    /**
     * Net Asset Value Identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long netAssetValueIdentifierRaw() {
        return Codec.getUnsigned7BE(buffer, offset + NET_ASSET_VALUE_IDENTIFIER_OFFSET);
    }

    /**
     * Subtype
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySubType() {
        return securitySubTypeView.wrap(buffer, offset + SECURITY_SUB_TYPE_OFFSET);
    }

    /**
     * Subtype
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySubTypeRaw() {
        return (Codec.getShortBE(buffer, offset + SECURITY_SUB_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Maturity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView maturityMonthYear() {
        return maturityMonthYearView.wrap(buffer, offset + MATURITY_MONTH_YEAR_OFFSET);
    }

    /**
     * Maturity
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long maturityMonthYearRaw() {
        return Codec.getLongBE(buffer, offset + MATURITY_MONTH_YEAR_OFFSET);
    }

    /**
     * Security Status
     *
     * @return the value, or null when the protocol declares none for {@link #securityStatusRaw()}
     */
    public SecurityStatus securityStatus() {
        return SecurityStatus.get(securityStatusRaw());
    }

    /**
     * Security Status
     *
     * @return the value as it was sent
     */
    public char securityStatusRaw() {
        return (char) (buffer.getByte(offset + SECURITY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Exercise price. Only present for warrants
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    /**
     * Trading Unit. Number of shares for each security
     *
     * @return the raw integer, the value times ten to the power of STRIKE_VALUE_DECIMALS
     */
    public long strikeValue() {
        return Codec.getLongLE(buffer, offset + STRIKE_VALUE_OFFSET);
    }

    /**
     * Exercise style
     *
     * @return the value, or null when the protocol declares none for {@link #exerciseStyleRaw()}
     */
    public ExerciseStyle exerciseStyle() {
        return ExerciseStyle.get(exerciseStyleRaw());
    }

    /**
     * Exercise style
     *
     * @return the value as it was sent
     */
    public char exerciseStyleRaw() {
        return (char) (buffer.getByte(offset + EXERCISE_STYLE_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the contract is a put or a call
     *
     * @return the value, or null when the protocol declares none for {@link #putOrCallRaw()}
     */
    public PutOrCall putOrCall() {
        return PutOrCall.get(putOrCallRaw());
    }

    /**
     * Indicates whether the contract is a put or a call
     *
     * @return the value as it was sent
     */
    public char putOrCallRaw() {
        return (char) (buffer.getByte(offset + PUT_OR_CALL_OFFSET) & 0xFF);
    }

    /**
     * Capital of listed securities
     *
     * @return the raw integer, the value times ten to the power of POSITION_LIMIT_DECIMALS
     */
    public long positionLimit() {
        return Codec.getLongLE(buffer, offset + POSITION_LIMIT_OFFSET);
    }

    /**
     * Volume of listed securities (Near Term Position Limit)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long ntPositionLimit() {
        return Codec.getLongLE(buffer, offset + NT_POSITION_LIMIT_OFFSET);
    }

    /**
     * Issuer
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issuer() {
        return issuerView.wrap(buffer, offset + ISSUER_OFFSET);
    }

    /**
     * Indicates if it is an institutional security or not
     *
     * @return the value, or null when the protocol declares none for {@link #cpRegTypeRaw()}
     */
    public CpRegType cpRegType() {
        return CpRegType.get(cpRegTypeRaw());
    }

    /**
     * Indicates if it is an institutional security or not
     *
     * @return the value as it was sent
     */
    public short cpRegTypeRaw() {
        return (short) (buffer.getByte(offset + CP_REG_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Barrier
     *
     * @return the raw integer, the value times ten to the power of BARRIER_DECIMALS
     */
    public long barrier() {
        return Codec.getLongLE(buffer, offset + BARRIER_OFFSET);
    }

    /**
     * Last Trading Day
     *
     * @return the value
     */
    public int lastTradingDay() {
        return Codec.getIntLE(buffer, offset + LAST_TRADING_DAY_OFFSET);
    }

    /**
     * Automatic Expiration
     *
     * @return the value, or null when the protocol declares none for {@link #automaticExpirationRaw()}
     */
    public AutomaticExpiration automaticExpiration() {
        return AutomaticExpiration.get(automaticExpirationRaw());
    }

    /**
     * Automatic Expiration
     *
     * @return the value as it was sent
     */
    public short automaticExpirationRaw() {
        return (short) (buffer.getByte(offset + AUTOMATIC_EXPIRATION_OFFSET) & 0xFF);
    }

    /**
     * Fee Type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView feeType() {
        return feeTypeView.wrap(buffer, offset + FEE_TYPE_OFFSET);
    }

    /**
     * Fee Type
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long feeTypeRaw() {
        return (Codec.getShortBE(buffer, offset + FEE_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * Second Barrier
     *
     * @return the raw integer, the value times ten to the power of BARRIER_2_DECIMALS
     */
    public long barrier2() {
        return Codec.getLongLE(buffer, offset + BARRIER_2_OFFSET);
    }

    /**
     * Trigger Lower Barrier
     *
     * @return the raw integer, the value times ten to the power of TRIGGER_BARRIER_DECIMALS
     */
    public long triggerBarrier() {
        return Codec.getLongLE(buffer, offset + TRIGGER_BARRIER_OFFSET);
    }

    /**
     * Trigger Upper Barrier
     *
     * @return the raw integer, the value times ten to the power of TRIGGER_UPPER_BARRIER_DECIMALS
     */
    public long triggerUpperBarrier() {
        return Codec.getLongLE(buffer, offset + TRIGGER_UPPER_BARRIER_OFFSET);
    }

    /**
     * Average Quarterly Turnover
     *
     * @return the raw integer, the value times ten to the power of AVERAGE_QUARTERLY_TURNOVER_DECIMALS
     */
    public long averageQuarterlyTurnover() {
        return Codec.getLongLE(buffer, offset + AVERAGE_QUARTERLY_TURNOVER_OFFSET);
    }

    /**
     * Trading Scope
     *
     * @return the value, or null when the protocol declares none for {@link #tradingScopeRaw()}
     */
    public TradingScope tradingScope() {
        return TradingScope.get(tradingScopeRaw());
    }

    /**
     * Trading Scope
     *
     * @return the value as it was sent
     */
    public short tradingScopeRaw() {
        return (short) (buffer.getByte(offset + TRADING_SCOPE_OFFSET) & 0xFF);
    }

    /**
     * SICAV/Fund Counterparty Member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sicavCounterpartyMember() {
        return sicavCounterpartyMemberView.wrap(buffer, offset + SICAV_COUNTERPARTY_MEMBER_OFFSET);
    }

    /**
     * SICAV/Fund Counterparty Member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long sicavCounterpartyMemberRaw() {
        return (Codec.getIntBE(buffer, offset + SICAV_COUNTERPARTY_MEMBER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Net Asset Value Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #netAssetValueIndicatorRaw()}
     */
    public NetAssetValueIndicator netAssetValueIndicator() {
        return NetAssetValueIndicator.get(netAssetValueIndicatorRaw());
    }

    /**
     * Net Asset Value Indicator
     *
     * @return the value as it was sent
     */
    public short netAssetValueIndicatorRaw() {
        return (short) (buffer.getByte(offset + NET_ASSET_VALUE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Reference Trading Venue
     *
     * @return the value, or null when the protocol declares none for {@link #referenceTradingVenueRaw()}
     */
    public ReferenceTradingVenue referenceTradingVenue() {
        return ReferenceTradingVenue.get(referenceTradingVenueRaw());
    }

    /**
     * Reference Trading Venue
     *
     * @return the value as it was sent
     */
    public char referenceTradingVenueRaw() {
        return (char) (buffer.getByte(offset + REFERENCE_TRADING_VENUE_OFFSET) & 0xFF);
    }

    /**
     * Outstanding Capital
     *
     * @return the raw integer, the value times ten to the power of OUTSTANDING_CAPITAL_DECIMALS
     */
    public long outstandingCapital() {
        return Codec.getLongLE(buffer, offset + OUTSTANDING_CAPITAL_OFFSET);
    }

    /**
     * First Trading Date
     *
     * @return the value
     */
    public int firstTradingDate() {
        return Codec.getIntLE(buffer, offset + FIRST_TRADING_DATE_OFFSET);
    }

    /**
     * Settlement System
     *
     * @return the value, or null when the protocol declares none for {@link #settlementSystemRaw()}
     */
    public SettlementSystem settlementSystem() {
        return SettlementSystem.get(settlementSystemRaw());
    }

    /**
     * Settlement System
     *
     * @return the value as it was sent
     */
    public char settlementSystemRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_SYSTEM_OFFSET) & 0xFF);
    }

    /**
     * Number of Decimals
     *
     * @return the value
     */
    public short numberOfDecimals() {
        return (short) (buffer.getByte(offset + NUMBER_OF_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * Number of Holders
     *
     * @return the value
     */
    public long numberOfHolders() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_HOLDERS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Outstanding Number of Shares
     *
     * @return the value
     */
    public long outstandingShares() {
        return Codec.getIntLE(buffer, offset + OUTSTANDING_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum Authorized Shares
     *
     * @return the value
     */
    public long minimumAuthorizedShares() {
        return Codec.getIntLE(buffer, offset + MINIMUM_AUTHORIZED_SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Minimum Capital
     *
     * @return the raw integer, the value times ten to the power of MINIMUM_CAPITAL_DECIMALS
     */
    public long minimumCapital() {
        return Codec.getLongLE(buffer, offset + MINIMUM_CAPITAL_OFFSET);
    }

    /**
     * Last Trading Date
     *
     * @return the value
     */
    public int lastAdmissionDate() {
        return Codec.getIntLE(buffer, offset + LAST_ADMISSION_DATE_OFFSET);
    }

    /**
     * Barrier Return
     *
     * @return the raw integer, the value times ten to the power of BARRIER_RETURN_DECIMALS
     */
    public long barrierReturn() {
        return Codec.getLongLE(buffer, offset + BARRIER_RETURN_OFFSET);
    }

    /**
     * Investment Fund Manager Denomination
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView investmentFundManager() {
        return investmentFundManagerView.wrap(buffer, offset + INVESTMENT_FUND_MANAGER_OFFSET);
    }

    /**
     * Effective amount for filters for routed orders
     *
     * @return the raw integer, the value times ten to the power of EFFECTIVE_AMOUNT_FILTERS_ROUTED_ORDERS_DECIMALS
     */
    public long effectiveAmountFiltersRoutedOrders() {
        return Codec.getLongLE(buffer, offset + EFFECTIVE_AMOUNT_FILTERS_ROUTED_ORDERS_OFFSET);
    }

    /**
     * Number of Decimals in Order Entry
     *
     * @return the value
     */
    public short orderNumberOfDecimals() {
        return (short) (buffer.getByte(offset + ORDER_NUMBER_OF_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * Investment Fund Class
     *
     * @return the value, or null when the protocol declares none for {@link #investmentFundClassRaw()}
     */
    public InvestmentFundClass investmentFundClass() {
        return InvestmentFundClass.get(investmentFundClassRaw());
    }

    /**
     * Investment Fund Class
     *
     * @return the value as it was sent
     */
    public short investmentFundClassRaw() {
        return (short) (buffer.getByte(offset + INVESTMENT_FUND_CLASS_OFFSET) & 0xFF);
    }

    /**
     * Master Fund Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView masterFundName() {
        return masterFundNameView.wrap(buffer, offset + MASTER_FUND_NAME_OFFSET);
    }

    /**
     * Investment Fund Management Company Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView investmentFundManagementCompany() {
        return investmentFundManagementCompanyView.wrap(buffer, offset + INVESTMENT_FUND_MANAGEMENT_COMPANY_OFFSET);
    }

    /**
     * Investment Fund Depository Entity Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView investmentFundDepository() {
        return investmentFundDepositoryView.wrap(buffer, offset + INVESTMENT_FUND_DEPOSITORY_OFFSET);
    }

    /**
     * Investment Fund Category
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView investmentFundCategory() {
        return investmentFundCategoryView.wrap(buffer, offset + INVESTMENT_FUND_CATEGORY_OFFSET);
    }

    /**
     * Investment Fund Minimum Subscription Amount
     *
     * @return the raw integer, the value times ten to the power of INVESTMENT_FUND_MINIMUM_SUBSCRIPTION_AMOUNT_DECIMALS
     */
    public long investmentFundMinimumSubscriptionAmount() {
        return Codec.getLongLE(buffer, offset + INVESTMENT_FUND_MINIMUM_SUBSCRIPTION_AMOUNT_OFFSET);
    }

    /**
     * Investment Fund Minimum Maintenance Amount
     *
     * @return the raw integer, the value times ten to the power of INVESTMENT_FUND_MINIMUM_MAINTENANCE_AMOUNT_DECIMALS
     */
    public long investmentFundMinimumMaintenanceAmount() {
        return Codec.getLongLE(buffer, offset + INVESTMENT_FUND_MINIMUM_MAINTENANCE_AMOUNT_OFFSET);
    }

    /**
     * Investment Fund Cut Off Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long investmentFundCutOffTime() {
        return Codec.getLongLE(buffer, offset + INVESTMENT_FUND_CUT_OFF_TIME_OFFSET);
    }

    /**
     * Net Asset Value Communication Term
     *
     * @return the value, or null when the protocol declares none for {@link #navCommunicationTermRaw()}
     */
    public NavCommunicationTerm navCommunicationTerm() {
        return NavCommunicationTerm.get(navCommunicationTermRaw());
    }

    /**
     * Net Asset Value Communication Term
     *
     * @return the value as it was sent
     */
    public char navCommunicationTermRaw() {
        return (char) (buffer.getByte(offset + NAV_COMMUNICATION_TERM_OFFSET) & 0xFF);
    }

    /**
     * Investment Fund Number of Decimals
     *
     * @return the value
     */
    public short investmentFundNumberOfDecimals() {
        return (short) (buffer.getByte(offset + INVESTMENT_FUND_NUMBER_OF_DECIMALS_OFFSET) & 0xFF);
    }

    /**
     * Commodity Derivative Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #commodityDerivativeIndicatorRaw()}
     */
    public CommodityDerivativeIndicator commodityDerivativeIndicator() {
        return CommodityDerivativeIndicator.get(commodityDerivativeIndicatorRaw());
    }

    /**
     * Commodity Derivative Indicator
     *
     * @return the value as it was sent
     */
    public char commodityDerivativeIndicatorRaw() {
        return (char) (buffer.getByte(offset + COMMODITY_DERIVATIVE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Double Volume Cap Reached
     *
     * @return the value, or null when the protocol declares none for {@link #doubleVolumeCapReachedRaw()}
     */
    public DoubleVolumeCapReached doubleVolumeCapReached() {
        return DoubleVolumeCapReached.get(doubleVolumeCapReachedRaw());
    }

    /**
     * Double Volume Cap Reached
     *
     * @return the value as it was sent
     */
    public short doubleVolumeCapReachedRaw() {
        return (short) (buffer.getByte(offset + DOUBLE_VOLUME_CAP_REACHED_OFFSET) & 0xFF);
    }

    /**
     * Average Daily Turnover
     *
     * @return the raw integer, the value times ten to the power of ADT_DECIMALS
     */
    public long adt() {
        return Codec.getLongLE(buffer, offset + ADT_OFFSET);
    }

    /**
     * Base Product
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView baseProduct() {
        return baseProductView.wrap(buffer, offset + BASE_PRODUCT_OFFSET);
    }

    /**
     * Base Product
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long baseProductRaw() {
        return (Codec.getIntBE(buffer, offset + BASE_PRODUCT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * SubProduct
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView subProduct() {
        return subProductView.wrap(buffer, offset + SUB_PRODUCT_OFFSET);
    }

    /**
     * SubProduct
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long subProductRaw() {
        return (Codec.getIntBE(buffer, offset + SUB_PRODUCT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Further SubProduct
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView furtherSubProduct() {
        return furtherSubProductView.wrap(buffer, offset + FURTHER_SUB_PRODUCT_OFFSET);
    }

    /**
     * Further SubProduct
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long furtherSubProductRaw() {
        return (Codec.getIntBE(buffer, offset + FURTHER_SUB_PRODUCT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Average Daily Number of Trades
     *
     * @return the raw integer, the value times ten to the power of ADNT_DECIMALS
     */
    public long adnt() {
        return Codec.getLongLE(buffer, offset + ADNT_OFFSET);
    }

    /**
     * Price Tick rules for security
     *
     * @return the value, or null when the protocol declares none for {@link #priceTickRuleRaw()}
     */
    public PriceTickRule priceTickRule() {
        return PriceTickRule.get(priceTickRuleRaw());
    }

    /**
     * Price Tick rules for security
     *
     * @return the value as it was sent
     */
    public short priceTickRuleRaw() {
        return (short) (buffer.getByte(offset + PRICE_TICK_RULE_OFFSET) & 0xFF);
    }

    /**
     * Underlying Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Underlying ISIN Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIsin() {
        return underlyingIsinView.wrap(buffer, offset + UNDERLYING_ISIN_OFFSET);
    }

    /**
     * Underlying Strike Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingCurrency() {
        return underlyingCurrencyView.wrap(buffer, offset + UNDERLYING_CURRENCY_OFFSET);
    }

    /**
     * Underlying Strike Currency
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
     * Minimum Display Volume
     *
     * @return the value
     */
    public long minimumDisplayQty() {
        return Codec.getIntLE(buffer, offset + MINIMUM_DISPLAY_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Availability of Retail Service for the security
     *
     * @return the value, or null when the protocol declares none for {@link #retailServiceFlagRaw()}
     */
    public RetailServiceFlag retailServiceFlag() {
        return RetailServiceFlag.get(retailServiceFlagRaw());
    }

    /**
     * Availability of Retail Service for the security
     *
     * @return the value as it was sent
     */
    public short retailServiceFlagRaw() {
        return (short) (buffer.getByte(offset + RETAIL_SERVICE_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Indicates whether the security admits self- match prevention
     *
     * @return the value, or null when the protocol declares none for {@link #selfMatchPreventionRaw()}
     */
    public SelfMatchPrevention selfMatchPrevention() {
        return SelfMatchPrevention.get(selfMatchPreventionRaw());
    }

    /**
     * Indicates whether the security admits self- match prevention
     *
     * @return the value as it was sent
     */
    public short selfMatchPreventionRaw() {
        return (short) (buffer.getByte(offset + SELF_MATCH_PREVENTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", marketId=").append(marketId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", symbol=").append(symbol());
        builder.append(", symbolIsin=").append(symbolIsin());
        builder.append(", fisn=").append(fisn());
        builder.append(", issuerLei=").append(issuerLei());
        builder.append(", securityGroup=").append(securityGroup());
        builder.append(", cfiCode=").append(cfiCode());
        builder.append(", securityType=").append(securityType());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", issueDate=").append(issueDate());
        builder.append(", contractMultiplier=").append(contractMultiplier());
        builder.append(", liSpre=").append(liSpre());
        builder.append(", sstIpre=").append(sstIpre());
        builder.append(", liSpost=").append(liSpost());
        builder.append(", sstIpost=").append(sstIpost());
        LiquidInstrument liquidInstrument = liquidInstrument();
        if (liquidInstrument == null) {
            builder.append(", liquidInstrument=").append(liquidInstrumentRaw());
        }
        else {
            builder.append(", liquidInstrument=").append(liquidInstrument.name());
        }
        AdmissionRequestedByIssuer admissionRequestedByIssuer = admissionRequestedByIssuer();
        if (admissionRequestedByIssuer == null) {
            builder.append(", admissionRequestedByIssuer=").append(admissionRequestedByIssuerRaw());
        }
        else {
            builder.append(", admissionRequestedByIssuer=").append(admissionRequestedByIssuer.name());
        }
        builder.append(", minTradeVol=").append(minTradeVol());
        builder.append(", roundLot=").append(roundLot());
        builder.append(", currency=").append(currency());
        builder.append(", modalityMaskB=").append(modalityMaskB());
        builder.append(", securityDescription=").append(securityDescription());
        TradingObligation tradingObligation = tradingObligation();
        if (tradingObligation == null) {
            builder.append(", tradingObligation=").append(tradingObligationRaw());
        }
        else {
            builder.append(", tradingObligation=").append(tradingObligation.name());
        }
        builder.append(", securityName=").append(securityName());
        builder.append(", netAssetValueIdentifier=").append(netAssetValueIdentifier());
        builder.append(", securitySubType=").append(securitySubType());
        builder.append(", maturityMonthYear=").append(maturityMonthYear());
        SecurityStatus securityStatus = securityStatus();
        if (securityStatus == null) {
            builder.append(", securityStatus=").append(securityStatusRaw());
        }
        else {
            builder.append(", securityStatus=").append(securityStatus.name());
        }
        builder.append(", strikePrice=").append(strikePrice());
        builder.append(", strikeValue=").append(strikeValue());
        ExerciseStyle exerciseStyle = exerciseStyle();
        if (exerciseStyle == null) {
            builder.append(", exerciseStyle=").append(exerciseStyleRaw());
        }
        else {
            builder.append(", exerciseStyle=").append(exerciseStyle.name());
        }
        PutOrCall putOrCall = putOrCall();
        if (putOrCall == null) {
            builder.append(", putOrCall=").append(putOrCallRaw());
        }
        else {
            builder.append(", putOrCall=").append(putOrCall.name());
        }
        builder.append(", positionLimit=").append(positionLimit());
        builder.append(", ntPositionLimit=").append(Long.toUnsignedString(ntPositionLimit()));
        builder.append(", issuer=").append(issuer());
        CpRegType cpRegType = cpRegType();
        if (cpRegType == null) {
            builder.append(", cpRegType=").append(cpRegTypeRaw());
        }
        else {
            builder.append(", cpRegType=").append(cpRegType.name());
        }
        builder.append(", barrier=").append(barrier());
        builder.append(", lastTradingDay=").append(lastTradingDay());
        AutomaticExpiration automaticExpiration = automaticExpiration();
        if (automaticExpiration == null) {
            builder.append(", automaticExpiration=").append(automaticExpirationRaw());
        }
        else {
            builder.append(", automaticExpiration=").append(automaticExpiration.name());
        }
        builder.append(", feeType=").append(feeType());
        builder.append(", barrier2=").append(barrier2());
        builder.append(", triggerBarrier=").append(triggerBarrier());
        builder.append(", triggerUpperBarrier=").append(triggerUpperBarrier());
        builder.append(", averageQuarterlyTurnover=").append(averageQuarterlyTurnover());
        TradingScope tradingScope = tradingScope();
        if (tradingScope == null) {
            builder.append(", tradingScope=").append(tradingScopeRaw());
        }
        else {
            builder.append(", tradingScope=").append(tradingScope.name());
        }
        builder.append(", sicavCounterpartyMember=").append(sicavCounterpartyMember());
        NetAssetValueIndicator netAssetValueIndicator = netAssetValueIndicator();
        if (netAssetValueIndicator == null) {
            builder.append(", netAssetValueIndicator=").append(netAssetValueIndicatorRaw());
        }
        else {
            builder.append(", netAssetValueIndicator=").append(netAssetValueIndicator.name());
        }
        ReferenceTradingVenue referenceTradingVenue = referenceTradingVenue();
        if (referenceTradingVenue == null) {
            builder.append(", referenceTradingVenue=").append(referenceTradingVenueRaw());
        }
        else {
            builder.append(", referenceTradingVenue=").append(referenceTradingVenue.name());
        }
        builder.append(", outstandingCapital=").append(outstandingCapital());
        builder.append(", firstTradingDate=").append(firstTradingDate());
        SettlementSystem settlementSystem = settlementSystem();
        if (settlementSystem == null) {
            builder.append(", settlementSystem=").append(settlementSystemRaw());
        }
        else {
            builder.append(", settlementSystem=").append(settlementSystem.name());
        }
        builder.append(", numberOfDecimals=").append(numberOfDecimals());
        builder.append(", numberOfHolders=").append(numberOfHolders());
        builder.append(", outstandingShares=").append(outstandingShares());
        builder.append(", minimumAuthorizedShares=").append(minimumAuthorizedShares());
        builder.append(", minimumCapital=").append(minimumCapital());
        builder.append(", lastAdmissionDate=").append(lastAdmissionDate());
        builder.append(", barrierReturn=").append(barrierReturn());
        builder.append(", investmentFundManager=").append(investmentFundManager());
        builder.append(", effectiveAmountFiltersRoutedOrders=").append(effectiveAmountFiltersRoutedOrders());
        builder.append(", orderNumberOfDecimals=").append(orderNumberOfDecimals());
        InvestmentFundClass investmentFundClass = investmentFundClass();
        if (investmentFundClass == null) {
            builder.append(", investmentFundClass=").append(investmentFundClassRaw());
        }
        else {
            builder.append(", investmentFundClass=").append(investmentFundClass.name());
        }
        builder.append(", masterFundName=").append(masterFundName());
        builder.append(", investmentFundManagementCompany=").append(investmentFundManagementCompany());
        builder.append(", investmentFundDepository=").append(investmentFundDepository());
        builder.append(", investmentFundCategory=").append(investmentFundCategory());
        builder.append(", investmentFundMinimumSubscriptionAmount=").append(investmentFundMinimumSubscriptionAmount());
        builder.append(", investmentFundMinimumMaintenanceAmount=").append(investmentFundMinimumMaintenanceAmount());
        builder.append(", investmentFundCutOffTime=").append(investmentFundCutOffTime());
        NavCommunicationTerm navCommunicationTerm = navCommunicationTerm();
        if (navCommunicationTerm == null) {
            builder.append(", navCommunicationTerm=").append(navCommunicationTermRaw());
        }
        else {
            builder.append(", navCommunicationTerm=").append(navCommunicationTerm.name());
        }
        builder.append(", investmentFundNumberOfDecimals=").append(investmentFundNumberOfDecimals());
        CommodityDerivativeIndicator commodityDerivativeIndicator = commodityDerivativeIndicator();
        if (commodityDerivativeIndicator == null) {
            builder.append(", commodityDerivativeIndicator=").append(commodityDerivativeIndicatorRaw());
        }
        else {
            builder.append(", commodityDerivativeIndicator=").append(commodityDerivativeIndicator.name());
        }
        DoubleVolumeCapReached doubleVolumeCapReached = doubleVolumeCapReached();
        if (doubleVolumeCapReached == null) {
            builder.append(", doubleVolumeCapReached=").append(doubleVolumeCapReachedRaw());
        }
        else {
            builder.append(", doubleVolumeCapReached=").append(doubleVolumeCapReached.name());
        }
        builder.append(", adt=").append(adt());
        builder.append(", baseProduct=").append(baseProduct());
        builder.append(", subProduct=").append(subProduct());
        builder.append(", furtherSubProduct=").append(furtherSubProduct());
        builder.append(", adnt=").append(adnt());
        PriceTickRule priceTickRule = priceTickRule();
        if (priceTickRule == null) {
            builder.append(", priceTickRule=").append(priceTickRuleRaw());
        }
        else {
            builder.append(", priceTickRule=").append(priceTickRule.name());
        }
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", underlyingIsin=").append(underlyingIsin());
        builder.append(", underlyingCurrency=").append(underlyingCurrency());
        builder.append(", minimumDisplayQty=").append(minimumDisplayQty());
        RetailServiceFlag retailServiceFlag = retailServiceFlag();
        if (retailServiceFlag == null) {
            builder.append(", retailServiceFlag=").append(retailServiceFlagRaw());
        }
        else {
            builder.append(", retailServiceFlag=").append(retailServiceFlag.name());
        }
        SelfMatchPrevention selfMatchPrevention = selfMatchPrevention();
        if (selfMatchPrevention == null) {
            builder.append(", selfMatchPrevention=").append(selfMatchPreventionRaw());
        }
        else {
            builder.append(", selfMatchPrevention=").append(selfMatchPrevention.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
