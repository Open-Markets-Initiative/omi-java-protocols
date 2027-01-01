package omi.flyweights.eurex.t7.eti.fbe.v13_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.ApplId;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.CustOrderHandlingInst;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.ExecutingTraderQualifier;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.MultiLegReportingType;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.MultilegPriceModel;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.OptionalEarlyTerminationIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.OrderAttributeLiquidityProvision;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.OrderAttributeRiskReduction;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.OrderOrigination;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.PositionEffect;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.ProductComplex;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.RelatedProductComplex;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.ReversalIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.RootPartyIdInvestmentDecisionMakerQualifier;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.Side;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.TradeAggregationTransType;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.TradePublishIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.TradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.TradingCapacity;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.TransferReason;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.TrdType;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.types.TextView;

/**
 * Represents the TesTradeBroadcast message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TesTradeBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tes Trade Broadcast";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 458;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #applSeqNum()} starts, from the message's start.
     */
    public static final int APPL_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #applSubId()} starts, from the message's start.
     */
    public static final int APPL_SUB_ID_OFFSET = 18;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 22;

    /**
     * Where {@link #applResendFlag()} starts, from the message's start.
     */
    public static final int APPL_RESEND_FLAG_OFFSET = 24;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 25;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 26;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 34;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 42;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 50;

    /**
     * The decimal places of {@link #lastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_QTY_DECIMALS = 4;

    /**
     * Where {@link #clearingTradePrice()} starts, from the message's start.
     */
    public static final int CLEARING_TRADE_PRICE_OFFSET = 58;

    /**
     * The decimal places of {@link #clearingTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLEARING_TRADE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #clearingTradeQty()} starts, from the message's start.
     */
    public static final int CLEARING_TRADE_QTY_OFFSET = 66;

    /**
     * The decimal places of {@link #clearingTradeQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CLEARING_TRADE_QTY_DECIMALS = 4;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 74;

    /**
     * Where {@link #relatedSecurityId()} starts, from the message's start.
     */
    public static final int RELATED_SECURITY_ID_OFFSET = 82;

    /**
     * Where {@link #rootPartyIdClientId()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_CLIENT_ID_OFFSET = 90;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 98;

    /**
     * Where {@link #rootPartyIdInvestmentDecisionMaker()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET = 106;

    /**
     * Where {@link #basketTrdMatchId()} starts, from the message's start.
     */
    public static final int BASKET_TRD_MATCH_ID_OFFSET = 114;

    /**
     * Where {@link #origBasketTrdMatchId()} starts, from the message's start.
     */
    public static final int ORIG_BASKET_TRD_MATCH_ID_OFFSET = 122;

    /**
     * Where {@link #sideLastPx()} starts, from the message's start.
     */
    public static final int SIDE_LAST_PX_OFFSET = 130;

    /**
     * The decimal places of {@link #sideLastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int SIDE_LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #sideLastQty()} starts, from the message's start.
     */
    public static final int SIDE_LAST_QTY_OFFSET = 138;

    /**
     * The decimal places of {@link #sideLastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int SIDE_LAST_QTY_DECIMALS = 4;

    /**
     * Where {@link #relatedClosePrice()} starts, from the message's start.
     */
    public static final int RELATED_CLOSE_PRICE_OFFSET = 146;

    /**
     * The decimal places of {@link #relatedClosePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int RELATED_CLOSE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #tesExecId()} starts, from the message's start.
     */
    public static final int TES_EXEC_ID_OFFSET = 154;

    /**
     * Where {@link #packageId()} starts, from the message's start.
     */
    public static final int PACKAGE_ID_OFFSET = 158;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 162;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 166;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 170;

    /**
     * Where {@link #sideTradeId()} starts, from the message's start.
     */
    public static final int SIDE_TRADE_ID_OFFSET = 174;

    /**
     * Where {@link #rootPartyIdSessionId()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_SESSION_ID_OFFSET = 178;

    /**
     * Where {@link #origTradeId()} starts, from the message's start.
     */
    public static final int ORIG_TRADE_ID_OFFSET = 182;

    /**
     * Where {@link #rootPartyIdExecutingUnit()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_EXECUTING_UNIT_OFFSET = 186;

    /**
     * Where {@link #rootPartyIdExecutingTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_EXECUTING_TRADER_OFFSET = 190;

    /**
     * Where {@link #rootPartyIdClearingUnit()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_CLEARING_UNIT_OFFSET = 194;

    /**
     * Where {@link #strategyLinkId()} starts, from the message's start.
     */
    public static final int STRATEGY_LINK_ID_OFFSET = 198;

    /**
     * Where {@link #relatedSymbol()} starts, from the message's start.
     */
    public static final int RELATED_SYMBOL_OFFSET = 202;

    /**
     * Where {@link #totNumTradeReports()} starts, from the message's start.
     */
    public static final int TOT_NUM_TRADE_REPORTS_OFFSET = 206;

    /**
     * Where {@link #negotiationId()} starts, from the message's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 210;

    /**
     * Where {@link #srqsRelatedTradeId()} starts, from the message's start.
     */
    public static final int SRQS_RELATED_TRADE_ID_OFFSET = 214;

    /**
     * Where {@link #basketProfileId()} starts, from the message's start.
     */
    public static final int BASKET_PROFILE_ID_OFFSET = 218;

    /**
     * Where {@link #securitySubType()} starts, from the message's start.
     */
    public static final int SECURITY_SUB_TYPE_OFFSET = 222;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 226;

    /**
     * Where {@link #productComplex()} starts, from the message's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 228;

    /**
     * Where {@link #relatedProductComplex()} starts, from the message's start.
     */
    public static final int RELATED_PRODUCT_COMPLEX_OFFSET = 229;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 230;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 231;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 232;

    /**
     * Where {@link #transferReason()} starts, from the message's start.
     */
    public static final int TRANSFER_REASON_OFFSET = 233;

    /**
     * Where {@link #tradePublishIndicator()} starts, from the message's start.
     */
    public static final int TRADE_PUBLISH_INDICATOR_OFFSET = 234;

    /**
     * Where {@link #optionalEarlyTerminationIndicator()} starts, from the message's start.
     */
    public static final int OPTIONAL_EARLY_TERMINATION_INDICATOR_OFFSET = 235;

    /**
     * Where {@link #multiLegReportingType()} starts, from the message's start.
     */
    public static final int MULTI_LEG_REPORTING_TYPE_OFFSET = 236;

    /**
     * Where {@link #positionEffect()} starts, from the message's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 237;

    /**
     * Where {@link #multilegPriceModel()} starts, from the message's start.
     */
    public static final int MULTILEG_PRICE_MODEL_OFFSET = 238;

    /**
     * Where {@link #orderAttributeLiquidityProvision()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTE_LIQUIDITY_PROVISION_OFFSET = 239;

    /**
     * Where {@link #orderAttributeRiskReduction()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTE_RISK_REDUCTION_OFFSET = 240;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 241;

    /**
     * Where {@link #rootPartyIdInvestmentDecisionMakerQualifier()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 242;

    /**
     * Where {@link #orderOrigination()} starts, from the message's start.
     */
    public static final int ORDER_ORIGINATION_OFFSET = 243;

    /**
     * Where {@link #reversalIndicator()} starts, from the message's start.
     */
    public static final int REVERSAL_INDICATOR_OFFSET = 244;

    /**
     * Where {@link #tradeAggregationTransType()} starts, from the message's start.
     */
    public static final int TRADE_AGGREGATION_TRANS_TYPE_OFFSET = 245;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 246;

    /**
     * Where {@link #rootPartyIdPositionAccount()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_POSITION_ACCOUNT_OFFSET = 248;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the message's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 280;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 281;

    /**
     * Where {@link #freeText2()} starts, from the message's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 293;

    /**
     * Where {@link #freeText3()} starts, from the message's start.
     */
    public static final int FREE_TEXT_3_OFFSET = 305;

    /**
     * Where {@link #rootPartyExecutingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_FIRM_OFFSET = 317;

    /**
     * Where {@link #rootPartyExecutingTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_TRADER_OFFSET = 322;

    /**
     * Where {@link #rootPartyClearingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CLEARING_FIRM_OFFSET = 328;

    /**
     * Where {@link #rootPartyClearingOrganization()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CLEARING_ORGANIZATION_OFFSET = 333;

    /**
     * Where {@link #rootPartyIdBeneficiary()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_BENEFICIARY_OFFSET = 337;

    /**
     * Where {@link #rootPartyIdTakeUpTradingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET = 346;

    /**
     * Where {@link #rootPartyIdOrderOriginationFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET = 351;

    /**
     * Where {@link #rootPartyIdExecutionVenue()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_EXECUTION_VENUE_OFFSET = 358;

    /**
     * Where {@link #regulatoryTradeId()} starts, from the message's start.
     */
    public static final int REGULATORY_TRADE_ID_OFFSET = 362;

    /**
     * Where {@link #basketPartyContraFirm()} starts, from the message's start.
     */
    public static final int BASKET_PARTY_CONTRA_FIRM_OFFSET = 414;

    /**
     * Where {@link #basketSideTradeReportId()} starts, from the message's start.
     */
    public static final int BASKET_SIDE_TRADE_REPORT_ID_OFFSET = 419;

    /**
     * Where {@link #feeIdntCode()} starts, from the message's start.
     */
    public static final int FEE_IDNT_CODE_OFFSET = 439;

    private final TextView accountView = new TextView(2, (byte) ' ', false, true);

    private final TextView rootPartyIdPositionAccountView = new TextView(32, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText3View = new TextView(12, (byte) ' ', false, true);

    private final TextView rootPartyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView rootPartyClearingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyClearingOrganizationView = new TextView(4, (byte) ' ', false, true);

    private final TextView rootPartyIdBeneficiaryView = new TextView(9, (byte) ' ', false, true);

    private final TextView rootPartyIdTakeUpTradingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyIdOrderOriginationFirmView = new TextView(7, (byte) ' ', false, true);

    private final TextView rootPartyIdExecutionVenueView = new TextView(4, (byte) ' ', false, true);

    private final TextView regulatoryTradeIdView = new TextView(52, (byte) ' ', false, true);

    private final TextView basketPartyContraFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView basketSideTradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView feeIdntCodeView = new TextView(15, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TesTradeBroadcast() {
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
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Appl Seq Num
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long applSeqNum() {
        return Codec.getLongLE(buffer, offset + APPL_SEQ_NUM_OFFSET);
    }

    /**
     * Appl Sub Id
     *
     * @return the value
     */
    public long applSubId() {
        return Codec.getIntLE(buffer, offset + APPL_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Partition Id
     *
     * @return the value
     */
    public int partitionId() {
        return Codec.getShortLE(buffer, offset + PARTITION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Appl Resend Flag
     *
     * @return the value, or null when the protocol declares none for {@link #applResendFlagRaw()}
     */
    public ApplResendFlag applResendFlag() {
        return ApplResendFlag.get(applResendFlagRaw());
    }

    /**
     * Appl Resend Flag
     *
     * @return the value as it was sent
     */
    public short applResendFlagRaw() {
        return (short) (buffer.getByte(offset + APPL_RESEND_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Appl Id
     *
     * @return the value, or null when the protocol declares none for {@link #applIdRaw()}
     */
    public ApplId applId() {
        return ApplId.get(applIdRaw());
    }

    /**
     * Appl Id
     *
     * @return the value as it was sent
     */
    public short applIdRaw() {
        return (short) (buffer.getByte(offset + APPL_ID_OFFSET) & 0xFF);
    }

    /**
     * Last Fragment
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * Last Fragment
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Last Qty
     *
     * @return the raw integer, the value times ten to the power of LAST_QTY_DECIMALS
     */
    public long lastQty() {
        return Codec.getLongLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Clearing Trade Price
     *
     * @return the raw integer, the value times ten to the power of CLEARING_TRADE_PRICE_DECIMALS
     */
    public long clearingTradePrice() {
        return Codec.getLongLE(buffer, offset + CLEARING_TRADE_PRICE_OFFSET);
    }

    /**
     * Clearing Trade Qty
     *
     * @return the raw integer, the value times ten to the power of CLEARING_TRADE_QTY_DECIMALS
     */
    public long clearingTradeQty() {
        return Codec.getLongLE(buffer, offset + CLEARING_TRADE_QTY_OFFSET);
    }

    /**
     * Transact Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Related Security Id
     *
     * @return the value
     */
    public long relatedSecurityId() {
        return Codec.getLongLE(buffer, offset + RELATED_SECURITY_ID_OFFSET);
    }

    /**
     * Root Party Id Client Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long rootPartyIdClientId() {
        return Codec.getLongLE(buffer, offset + ROOT_PARTY_ID_CLIENT_ID_OFFSET);
    }

    /**
     * Executing Trader
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executingTrader() {
        return Codec.getLongLE(buffer, offset + EXECUTING_TRADER_OFFSET);
    }

    /**
     * Root Party Id Investment Decision Maker
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long rootPartyIdInvestmentDecisionMaker() {
        return Codec.getLongLE(buffer, offset + ROOT_PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET);
    }

    /**
     * Basket Trd Match Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long basketTrdMatchId() {
        return Codec.getLongLE(buffer, offset + BASKET_TRD_MATCH_ID_OFFSET);
    }

    /**
     * Orig Basket Trd Match Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origBasketTrdMatchId() {
        return Codec.getLongLE(buffer, offset + ORIG_BASKET_TRD_MATCH_ID_OFFSET);
    }

    /**
     * Side Last Px
     *
     * @return the raw integer, the value times ten to the power of SIDE_LAST_PX_DECIMALS
     */
    public long sideLastPx() {
        return Codec.getLongLE(buffer, offset + SIDE_LAST_PX_OFFSET);
    }

    /**
     * Side Last Qty
     *
     * @return the raw integer, the value times ten to the power of SIDE_LAST_QTY_DECIMALS
     */
    public long sideLastQty() {
        return Codec.getLongLE(buffer, offset + SIDE_LAST_QTY_OFFSET);
    }

    /**
     * Related Close Price
     *
     * @return the raw integer, the value times ten to the power of RELATED_CLOSE_PRICE_DECIMALS
     */
    public long relatedClosePrice() {
        return Codec.getLongLE(buffer, offset + RELATED_CLOSE_PRICE_OFFSET);
    }

    /**
     * Tes Exec Id
     *
     * @return the value
     */
    public long tesExecId() {
        return Codec.getIntLE(buffer, offset + TES_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Package Id
     *
     * @return the value
     */
    public long packageId() {
        return Codec.getIntLE(buffer, offset + PACKAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Trade Id
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getIntLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side Trade Id
     *
     * @return the value
     */
    public long sideTradeId() {
        return Codec.getIntLE(buffer, offset + SIDE_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Root Party Id Session Id
     *
     * @return the value
     */
    public long rootPartyIdSessionId() {
        return Codec.getIntLE(buffer, offset + ROOT_PARTY_ID_SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Orig Trade Id
     *
     * @return the value
     */
    public long origTradeId() {
        return Codec.getIntLE(buffer, offset + ORIG_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Root Party Id Executing Unit
     *
     * @return the value
     */
    public long rootPartyIdExecutingUnit() {
        return Codec.getIntLE(buffer, offset + ROOT_PARTY_ID_EXECUTING_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Root Party Id Executing Trader
     *
     * @return the value
     */
    public long rootPartyIdExecutingTrader() {
        return Codec.getIntLE(buffer, offset + ROOT_PARTY_ID_EXECUTING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Root Party Id Clearing Unit
     *
     * @return the value
     */
    public long rootPartyIdClearingUnit() {
        return Codec.getIntLE(buffer, offset + ROOT_PARTY_ID_CLEARING_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Strategy Link Id
     *
     * @return the value
     */
    public long strategyLinkId() {
        return Codec.getIntLE(buffer, offset + STRATEGY_LINK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Related Symbol
     *
     * @return the value
     */
    public int relatedSymbol() {
        return Codec.getIntLE(buffer, offset + RELATED_SYMBOL_OFFSET);
    }

    /**
     * Tot Num Trade Reports
     *
     * @return the value
     */
    public int totNumTradeReports() {
        return Codec.getIntLE(buffer, offset + TOT_NUM_TRADE_REPORTS_OFFSET);
    }

    /**
     * Negotiation Id
     *
     * @return the value
     */
    public long negotiationId() {
        return Codec.getIntLE(buffer, offset + NEGOTIATION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Srqs Related Trade Id
     *
     * @return the value
     */
    public long srqsRelatedTradeId() {
        return Codec.getIntLE(buffer, offset + SRQS_RELATED_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Basket Profile Id
     *
     * @return the value
     */
    public long basketProfileId() {
        return Codec.getIntLE(buffer, offset + BASKET_PROFILE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security Sub Type
     *
     * @return the value
     */
    public int securitySubType() {
        return Codec.getIntLE(buffer, offset + SECURITY_SUB_TYPE_OFFSET);
    }

    /**
     * Trd Type
     *
     * @return the value, or null when the protocol declares none for {@link #trdTypeRaw()}
     */
    public TrdType trdType() {
        return TrdType.get(trdTypeRaw());
    }

    /**
     * Trd Type
     *
     * @return the value as it was sent
     */
    public int trdTypeRaw() {
        return Codec.getShortLE(buffer, offset + TRD_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Product Complex
     *
     * @return the value, or null when the protocol declares none for {@link #productComplexRaw()}
     */
    public ProductComplex productComplex() {
        return ProductComplex.get(productComplexRaw());
    }

    /**
     * Product Complex
     *
     * @return the value as it was sent
     */
    public short productComplexRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_COMPLEX_OFFSET) & 0xFF);
    }

    /**
     * Related Product Complex
     *
     * @return the value, or null when the protocol declares none for {@link #relatedProductComplexRaw()}
     */
    public RelatedProductComplex relatedProductComplex() {
        return RelatedProductComplex.get(relatedProductComplexRaw());
    }

    /**
     * Related Product Complex
     *
     * @return the value as it was sent
     */
    public short relatedProductComplexRaw() {
        return (short) (buffer.getByte(offset + RELATED_PRODUCT_COMPLEX_OFFSET) & 0xFF);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Trading Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityRaw()}
     */
    public TradingCapacity tradingCapacity() {
        return TradingCapacity.get(tradingCapacityRaw());
    }

    /**
     * Trading Capacity
     *
     * @return the value as it was sent
     */
    public short tradingCapacityRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Trade Report Type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeReportTypeRaw()}
     */
    public TradeReportType tradeReportType() {
        return TradeReportType.get(tradeReportTypeRaw());
    }

    /**
     * Trade Report Type
     *
     * @return the value as it was sent
     */
    public short tradeReportTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_REPORT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Transfer Reason
     *
     * @return the value, or null when the protocol declares none for {@link #transferReasonRaw()}
     */
    public TransferReason transferReason() {
        return TransferReason.get(transferReasonRaw());
    }

    /**
     * Transfer Reason
     *
     * @return the value as it was sent
     */
    public short transferReasonRaw() {
        return (short) (buffer.getByte(offset + TRANSFER_REASON_OFFSET) & 0xFF);
    }

    /**
     * Trade Publish Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #tradePublishIndicatorRaw()}
     */
    public TradePublishIndicator tradePublishIndicator() {
        return TradePublishIndicator.get(tradePublishIndicatorRaw());
    }

    /**
     * Trade Publish Indicator
     *
     * @return the value as it was sent
     */
    public short tradePublishIndicatorRaw() {
        return (short) (buffer.getByte(offset + TRADE_PUBLISH_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Optional Early Termination Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #optionalEarlyTerminationIndicatorRaw()}
     */
    public OptionalEarlyTerminationIndicator optionalEarlyTerminationIndicator() {
        return OptionalEarlyTerminationIndicator.get(optionalEarlyTerminationIndicatorRaw());
    }

    /**
     * Optional Early Termination Indicator
     *
     * @return the value as it was sent
     */
    public short optionalEarlyTerminationIndicatorRaw() {
        return (short) (buffer.getByte(offset + OPTIONAL_EARLY_TERMINATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Multi Leg Reporting Type
     *
     * @return the value, or null when the protocol declares none for {@link #multiLegReportingTypeRaw()}
     */
    public MultiLegReportingType multiLegReportingType() {
        return MultiLegReportingType.get(multiLegReportingTypeRaw());
    }

    /**
     * Multi Leg Reporting Type
     *
     * @return the value as it was sent
     */
    public short multiLegReportingTypeRaw() {
        return (short) (buffer.getByte(offset + MULTI_LEG_REPORTING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Position Effect
     *
     * @return the value, or null when the protocol declares none for {@link #positionEffectRaw()}
     */
    public PositionEffect positionEffect() {
        return PositionEffect.get(positionEffectRaw());
    }

    /**
     * Position Effect
     *
     * @return the value as it was sent
     */
    public char positionEffectRaw() {
        return (char) (buffer.getByte(offset + POSITION_EFFECT_OFFSET) & 0xFF);
    }

    /**
     * Multileg Price Model
     *
     * @return the value, or null when the protocol declares none for {@link #multilegPriceModelRaw()}
     */
    public MultilegPriceModel multilegPriceModel() {
        return MultilegPriceModel.get(multilegPriceModelRaw());
    }

    /**
     * Multileg Price Model
     *
     * @return the value as it was sent
     */
    public short multilegPriceModelRaw() {
        return (short) (buffer.getByte(offset + MULTILEG_PRICE_MODEL_OFFSET) & 0xFF);
    }

    /**
     * Order Attribute Liquidity Provision
     *
     * @return the value, or null when the protocol declares none for {@link #orderAttributeLiquidityProvisionRaw()}
     */
    public OrderAttributeLiquidityProvision orderAttributeLiquidityProvision() {
        return OrderAttributeLiquidityProvision.get(orderAttributeLiquidityProvisionRaw());
    }

    /**
     * Order Attribute Liquidity Provision
     *
     * @return the value as it was sent
     */
    public short orderAttributeLiquidityProvisionRaw() {
        return (short) (buffer.getByte(offset + ORDER_ATTRIBUTE_LIQUIDITY_PROVISION_OFFSET) & 0xFF);
    }

    /**
     * Order Attribute Risk Reduction
     *
     * @return the value, or null when the protocol declares none for {@link #orderAttributeRiskReductionRaw()}
     */
    public OrderAttributeRiskReduction orderAttributeRiskReduction() {
        return OrderAttributeRiskReduction.get(orderAttributeRiskReductionRaw());
    }

    /**
     * Order Attribute Risk Reduction
     *
     * @return the value as it was sent
     */
    public short orderAttributeRiskReductionRaw() {
        return (short) (buffer.getByte(offset + ORDER_ATTRIBUTE_RISK_REDUCTION_OFFSET) & 0xFF);
    }

    /**
     * Executing Trader Qualifier
     *
     * @return the value, or null when the protocol declares none for {@link #executingTraderQualifierRaw()}
     */
    public ExecutingTraderQualifier executingTraderQualifier() {
        return ExecutingTraderQualifier.get(executingTraderQualifierRaw());
    }

    /**
     * Executing Trader Qualifier
     *
     * @return the value as it was sent
     */
    public short executingTraderQualifierRaw() {
        return (short) (buffer.getByte(offset + EXECUTING_TRADER_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Root Party Id Investment Decision Maker Qualifier
     *
     * @return the value, or null when the protocol declares none for {@link #rootPartyIdInvestmentDecisionMakerQualifierRaw()}
     */
    public RootPartyIdInvestmentDecisionMakerQualifier rootPartyIdInvestmentDecisionMakerQualifier() {
        return RootPartyIdInvestmentDecisionMakerQualifier.get(rootPartyIdInvestmentDecisionMakerQualifierRaw());
    }

    /**
     * Root Party Id Investment Decision Maker Qualifier
     *
     * @return the value as it was sent
     */
    public short rootPartyIdInvestmentDecisionMakerQualifierRaw() {
        return (short) (buffer.getByte(offset + ROOT_PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Order Origination
     *
     * @return the value, or null when the protocol declares none for {@link #orderOriginationRaw()}
     */
    public OrderOrigination orderOrigination() {
        return OrderOrigination.get(orderOriginationRaw());
    }

    /**
     * Order Origination
     *
     * @return the value as it was sent
     */
    public short orderOriginationRaw() {
        return (short) (buffer.getByte(offset + ORDER_ORIGINATION_OFFSET) & 0xFF);
    }

    /**
     * Reversal Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #reversalIndicatorRaw()}
     */
    public ReversalIndicator reversalIndicator() {
        return ReversalIndicator.get(reversalIndicatorRaw());
    }

    /**
     * Reversal Indicator
     *
     * @return the value as it was sent
     */
    public short reversalIndicatorRaw() {
        return (short) (buffer.getByte(offset + REVERSAL_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Trade Aggregation Trans Type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeAggregationTransTypeRaw()}
     */
    public TradeAggregationTransType tradeAggregationTransType() {
        return TradeAggregationTransType.get(tradeAggregationTransTypeRaw());
    }

    /**
     * Trade Aggregation Trans Type
     *
     * @return the value as it was sent
     */
    public short tradeAggregationTransTypeRaw() {
        return (short) (buffer.getByte(offset + TRADE_AGGREGATION_TRANS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Account
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long accountRaw() {
        return (Codec.getShortBE(buffer, offset + ACCOUNT_OFFSET) & 0xFFFFL);
    }

    /**
     * Root Party Id Position Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyIdPositionAccount() {
        return rootPartyIdPositionAccountView.wrap(buffer, offset + ROOT_PARTY_ID_POSITION_ACCOUNT_OFFSET);
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value, or null when the protocol declares none for {@link #custOrderHandlingInstRaw()}
     */
    public CustOrderHandlingInst custOrderHandlingInst() {
        return CustOrderHandlingInst.get(custOrderHandlingInstRaw());
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the value as it was sent
     */
    public char custOrderHandlingInstRaw() {
        return (char) (buffer.getByte(offset + CUST_ORDER_HANDLING_INST_OFFSET) & 0xFF);
    }

    /**
     * Free Text 1
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText1() {
        return freeText1View.wrap(buffer, offset + FREE_TEXT_1_OFFSET);
    }

    /**
     * Free Text 2
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText2() {
        return freeText2View.wrap(buffer, offset + FREE_TEXT_2_OFFSET);
    }

    /**
     * Free Text 3
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText3() {
        return freeText3View.wrap(buffer, offset + FREE_TEXT_3_OFFSET);
    }

    /**
     * Root Party Executing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyExecutingFirm() {
        return rootPartyExecutingFirmView.wrap(buffer, offset + ROOT_PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Root Party Executing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyExecutingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ROOT_PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Root Party Executing Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyExecutingTrader() {
        return rootPartyExecutingTraderView.wrap(buffer, offset + ROOT_PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Root Party Executing Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyExecutingTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ROOT_PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Root Party Clearing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyClearingFirm() {
        return rootPartyClearingFirmView.wrap(buffer, offset + ROOT_PARTY_CLEARING_FIRM_OFFSET);
    }

    /**
     * Root Party Clearing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyClearingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ROOT_PARTY_CLEARING_FIRM_OFFSET);
    }

    /**
     * Root Party Clearing Organization
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyClearingOrganization() {
        return rootPartyClearingOrganizationView.wrap(buffer, offset + ROOT_PARTY_CLEARING_ORGANIZATION_OFFSET);
    }

    /**
     * Root Party Clearing Organization
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyClearingOrganizationRaw() {
        return (Codec.getIntBE(buffer, offset + ROOT_PARTY_CLEARING_ORGANIZATION_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Root Party Id Beneficiary
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyIdBeneficiary() {
        return rootPartyIdBeneficiaryView.wrap(buffer, offset + ROOT_PARTY_ID_BENEFICIARY_OFFSET);
    }

    /**
     * Root Party Id Take Up Trading Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyIdTakeUpTradingFirm() {
        return rootPartyIdTakeUpTradingFirmView.wrap(buffer, offset + ROOT_PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET);
    }

    /**
     * Root Party Id Take Up Trading Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyIdTakeUpTradingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ROOT_PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET);
    }

    /**
     * Root Party Id Order Origination Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyIdOrderOriginationFirm() {
        return rootPartyIdOrderOriginationFirmView.wrap(buffer, offset + ROOT_PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET);
    }

    /**
     * Root Party Id Order Origination Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyIdOrderOriginationFirmRaw() {
        return Codec.getUnsigned7BE(buffer, offset + ROOT_PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET);
    }

    /**
     * Root Party Id Execution Venue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyIdExecutionVenue() {
        return rootPartyIdExecutionVenueView.wrap(buffer, offset + ROOT_PARTY_ID_EXECUTION_VENUE_OFFSET);
    }

    /**
     * Root Party Id Execution Venue
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyIdExecutionVenueRaw() {
        return (Codec.getIntBE(buffer, offset + ROOT_PARTY_ID_EXECUTION_VENUE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Regulatory Trade Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView regulatoryTradeId() {
        return regulatoryTradeIdView.wrap(buffer, offset + REGULATORY_TRADE_ID_OFFSET);
    }

    /**
     * Basket Party Contra Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basketPartyContraFirm() {
        return basketPartyContraFirmView.wrap(buffer, offset + BASKET_PARTY_CONTRA_FIRM_OFFSET);
    }

    /**
     * Basket Party Contra Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long basketPartyContraFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BASKET_PARTY_CONTRA_FIRM_OFFSET);
    }

    /**
     * Basket Side Trade Report Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView basketSideTradeReportId() {
        return basketSideTradeReportIdView.wrap(buffer, offset + BASKET_SIDE_TRADE_REPORT_ID_OFFSET);
    }

    /**
     * Fee Idnt Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView feeIdntCode() {
        return feeIdntCodeView.wrap(buffer, offset + FEE_IDNT_CODE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", applSeqNum=").append(Long.toUnsignedString(applSeqNum()));
        builder.append(", applSubId=").append(applSubId());
        builder.append(", partitionId=").append(partitionId());
        ApplResendFlag applResendFlag = applResendFlag();
        if (applResendFlag == null) {
            builder.append(", applResendFlag=").append(applResendFlagRaw());
        }
        else {
            builder.append(", applResendFlag=").append(applResendFlag.name());
        }
        ApplId applId = applId();
        if (applId == null) {
            builder.append(", applId=").append(applIdRaw());
        }
        else {
            builder.append(", applId=").append(applId.name());
        }
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", securityId=").append(securityId());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", clearingTradePrice=").append(clearingTradePrice());
        builder.append(", clearingTradeQty=").append(clearingTradeQty());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", relatedSecurityId=").append(relatedSecurityId());
        builder.append(", rootPartyIdClientId=").append(Long.toUnsignedString(rootPartyIdClientId()));
        builder.append(", executingTrader=").append(Long.toUnsignedString(executingTrader()));
        builder.append(", rootPartyIdInvestmentDecisionMaker=").append(Long.toUnsignedString(rootPartyIdInvestmentDecisionMaker()));
        builder.append(", basketTrdMatchId=").append(Long.toUnsignedString(basketTrdMatchId()));
        builder.append(", origBasketTrdMatchId=").append(Long.toUnsignedString(origBasketTrdMatchId()));
        builder.append(", sideLastPx=").append(sideLastPx());
        builder.append(", sideLastQty=").append(sideLastQty());
        builder.append(", relatedClosePrice=").append(relatedClosePrice());
        builder.append(", tesExecId=").append(tesExecId());
        builder.append(", packageId=").append(packageId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", sideTradeId=").append(sideTradeId());
        builder.append(", rootPartyIdSessionId=").append(rootPartyIdSessionId());
        builder.append(", origTradeId=").append(origTradeId());
        builder.append(", rootPartyIdExecutingUnit=").append(rootPartyIdExecutingUnit());
        builder.append(", rootPartyIdExecutingTrader=").append(rootPartyIdExecutingTrader());
        builder.append(", rootPartyIdClearingUnit=").append(rootPartyIdClearingUnit());
        builder.append(", strategyLinkId=").append(strategyLinkId());
        builder.append(", relatedSymbol=").append(relatedSymbol());
        builder.append(", totNumTradeReports=").append(totNumTradeReports());
        builder.append(", negotiationId=").append(negotiationId());
        builder.append(", srqsRelatedTradeId=").append(srqsRelatedTradeId());
        builder.append(", basketProfileId=").append(basketProfileId());
        builder.append(", securitySubType=").append(securitySubType());
        TrdType trdType = trdType();
        if (trdType == null) {
            builder.append(", trdType=").append(trdTypeRaw());
        }
        else {
            builder.append(", trdType=").append(trdType.name());
        }
        ProductComplex productComplex = productComplex();
        if (productComplex == null) {
            builder.append(", productComplex=").append(productComplexRaw());
        }
        else {
            builder.append(", productComplex=").append(productComplex.name());
        }
        RelatedProductComplex relatedProductComplex = relatedProductComplex();
        if (relatedProductComplex == null) {
            builder.append(", relatedProductComplex=").append(relatedProductComplexRaw());
        }
        else {
            builder.append(", relatedProductComplex=").append(relatedProductComplex.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        TradeReportType tradeReportType = tradeReportType();
        if (tradeReportType == null) {
            builder.append(", tradeReportType=").append(tradeReportTypeRaw());
        }
        else {
            builder.append(", tradeReportType=").append(tradeReportType.name());
        }
        TransferReason transferReason = transferReason();
        if (transferReason == null) {
            builder.append(", transferReason=").append(transferReasonRaw());
        }
        else {
            builder.append(", transferReason=").append(transferReason.name());
        }
        TradePublishIndicator tradePublishIndicator = tradePublishIndicator();
        if (tradePublishIndicator == null) {
            builder.append(", tradePublishIndicator=").append(tradePublishIndicatorRaw());
        }
        else {
            builder.append(", tradePublishIndicator=").append(tradePublishIndicator.name());
        }
        OptionalEarlyTerminationIndicator optionalEarlyTerminationIndicator = optionalEarlyTerminationIndicator();
        if (optionalEarlyTerminationIndicator == null) {
            builder.append(", optionalEarlyTerminationIndicator=").append(optionalEarlyTerminationIndicatorRaw());
        }
        else {
            builder.append(", optionalEarlyTerminationIndicator=").append(optionalEarlyTerminationIndicator.name());
        }
        MultiLegReportingType multiLegReportingType = multiLegReportingType();
        if (multiLegReportingType == null) {
            builder.append(", multiLegReportingType=").append(multiLegReportingTypeRaw());
        }
        else {
            builder.append(", multiLegReportingType=").append(multiLegReportingType.name());
        }
        PositionEffect positionEffect = positionEffect();
        if (positionEffect == null) {
            builder.append(", positionEffect=").append(positionEffectRaw());
        }
        else {
            builder.append(", positionEffect=").append(positionEffect.name());
        }
        MultilegPriceModel multilegPriceModel = multilegPriceModel();
        if (multilegPriceModel == null) {
            builder.append(", multilegPriceModel=").append(multilegPriceModelRaw());
        }
        else {
            builder.append(", multilegPriceModel=").append(multilegPriceModel.name());
        }
        OrderAttributeLiquidityProvision orderAttributeLiquidityProvision = orderAttributeLiquidityProvision();
        if (orderAttributeLiquidityProvision == null) {
            builder.append(", orderAttributeLiquidityProvision=").append(orderAttributeLiquidityProvisionRaw());
        }
        else {
            builder.append(", orderAttributeLiquidityProvision=").append(orderAttributeLiquidityProvision.name());
        }
        OrderAttributeRiskReduction orderAttributeRiskReduction = orderAttributeRiskReduction();
        if (orderAttributeRiskReduction == null) {
            builder.append(", orderAttributeRiskReduction=").append(orderAttributeRiskReductionRaw());
        }
        else {
            builder.append(", orderAttributeRiskReduction=").append(orderAttributeRiskReduction.name());
        }
        ExecutingTraderQualifier executingTraderQualifier = executingTraderQualifier();
        if (executingTraderQualifier == null) {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifierRaw());
        }
        else {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifier.name());
        }
        RootPartyIdInvestmentDecisionMakerQualifier rootPartyIdInvestmentDecisionMakerQualifier = rootPartyIdInvestmentDecisionMakerQualifier();
        if (rootPartyIdInvestmentDecisionMakerQualifier == null) {
            builder.append(", rootPartyIdInvestmentDecisionMakerQualifier=").append(rootPartyIdInvestmentDecisionMakerQualifierRaw());
        }
        else {
            builder.append(", rootPartyIdInvestmentDecisionMakerQualifier=").append(rootPartyIdInvestmentDecisionMakerQualifier.name());
        }
        OrderOrigination orderOrigination = orderOrigination();
        if (orderOrigination == null) {
            builder.append(", orderOrigination=").append(orderOriginationRaw());
        }
        else {
            builder.append(", orderOrigination=").append(orderOrigination.name());
        }
        ReversalIndicator reversalIndicator = reversalIndicator();
        if (reversalIndicator == null) {
            builder.append(", reversalIndicator=").append(reversalIndicatorRaw());
        }
        else {
            builder.append(", reversalIndicator=").append(reversalIndicator.name());
        }
        TradeAggregationTransType tradeAggregationTransType = tradeAggregationTransType();
        if (tradeAggregationTransType == null) {
            builder.append(", tradeAggregationTransType=").append(tradeAggregationTransTypeRaw());
        }
        else {
            builder.append(", tradeAggregationTransType=").append(tradeAggregationTransType.name());
        }
        builder.append(", account=").append(account());
        builder.append(", rootPartyIdPositionAccount=").append(rootPartyIdPositionAccount());
        CustOrderHandlingInst custOrderHandlingInst = custOrderHandlingInst();
        if (custOrderHandlingInst == null) {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInstRaw());
        }
        else {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst.name());
        }
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText3=").append(freeText3());
        builder.append(", rootPartyExecutingFirm=").append(rootPartyExecutingFirm());
        builder.append(", rootPartyExecutingTrader=").append(rootPartyExecutingTrader());
        builder.append(", rootPartyClearingFirm=").append(rootPartyClearingFirm());
        builder.append(", rootPartyClearingOrganization=").append(rootPartyClearingOrganization());
        builder.append(", rootPartyIdBeneficiary=").append(rootPartyIdBeneficiary());
        builder.append(", rootPartyIdTakeUpTradingFirm=").append(rootPartyIdTakeUpTradingFirm());
        builder.append(", rootPartyIdOrderOriginationFirm=").append(rootPartyIdOrderOriginationFirm());
        builder.append(", rootPartyIdExecutionVenue=").append(rootPartyIdExecutionVenue());
        builder.append(", regulatoryTradeId=").append(regulatoryTradeId());
        builder.append(", basketPartyContraFirm=").append(basketPartyContraFirm());
        builder.append(", basketSideTradeReportId=").append(basketSideTradeReportId());
        builder.append(", feeIdntCode=").append(feeIdntCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
