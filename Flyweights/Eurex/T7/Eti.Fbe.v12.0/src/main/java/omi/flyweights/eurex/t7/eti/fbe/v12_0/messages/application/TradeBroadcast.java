package omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.ApplId;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.CustOrderHandlingInst;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.ExecutingTraderQualifier;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.MatchSubType;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.MatchType;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.MultiLegReportingType;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.OrdType;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.OrderAttributeLiquidityProvision;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.OrderAttributeRiskReduction;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.OrderCategory;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.OrderOrigination;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.OrderSide;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.PositionEffect;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.RelatedProductComplex;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.RootPartyIdInvestmentDecisionMakerQualifier;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.Side;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.SideLiquidityInd;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.TradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.TradingCapacity;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.TransferReason;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.TextView;

/**
 * Represents the TradeBroadcast message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Broadcast";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 442;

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
     * Where {@link #relatedSecurityId()} starts, from the message's start.
     */
    public static final int RELATED_SECURITY_ID_OFFSET = 42;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 50;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 58;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 66;

    /**
     * The decimal places of {@link #lastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_QTY_DECIMALS = 4;

    /**
     * Where {@link #sideLastPx()} starts, from the message's start.
     */
    public static final int SIDE_LAST_PX_OFFSET = 74;

    /**
     * The decimal places of {@link #sideLastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int SIDE_LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #sideLastQty()} starts, from the message's start.
     */
    public static final int SIDE_LAST_QTY_OFFSET = 82;

    /**
     * The decimal places of {@link #sideLastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int SIDE_LAST_QTY_DECIMALS = 4;

    /**
     * Where {@link #clearingTradePrice()} starts, from the message's start.
     */
    public static final int CLEARING_TRADE_PRICE_OFFSET = 90;

    /**
     * The decimal places of {@link #clearingTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLEARING_TRADE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #clearingTradeQty()} starts, from the message's start.
     */
    public static final int CLEARING_TRADE_QTY_OFFSET = 98;

    /**
     * The decimal places of {@link #clearingTradeQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CLEARING_TRADE_QTY_DECIMALS = 4;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 106;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 114;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 122;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 130;

    /**
     * The decimal places of {@link #leavesQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LEAVES_QTY_DECIMALS = 4;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 138;

    /**
     * The decimal places of {@link #cumQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CUM_QTY_DECIMALS = 4;

    /**
     * Where {@link #rootPartyIdClientId()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_CLIENT_ID_OFFSET = 146;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 154;

    /**
     * Where {@link #rootPartyIdInvestmentDecisionMaker()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET = 162;

    /**
     * Where {@link #underlyingPx()} starts, from the message's start.
     */
    public static final int UNDERLYING_PX_OFFSET = 170;

    /**
     * The decimal places of {@link #underlyingPx()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_PX_DECIMALS = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 178;

    /**
     * Where {@link #origTradeId()} starts, from the message's start.
     */
    public static final int ORIG_TRADE_ID_OFFSET = 182;

    /**
     * Where {@link #massOrderReportId()} starts, from the message's start.
     */
    public static final int MASS_ORDER_REPORT_ID_OFFSET = 186;

    /**
     * Where {@link #rootPartyIdExecutingUnit()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_EXECUTING_UNIT_OFFSET = 190;

    /**
     * Where {@link #rootPartyIdSessionId()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_SESSION_ID_OFFSET = 194;

    /**
     * Where {@link #rootPartyIdExecutingTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_EXECUTING_TRADER_OFFSET = 198;

    /**
     * Where {@link #rootPartyIdClearingUnit()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_CLEARING_UNIT_OFFSET = 202;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 206;

    /**
     * Where {@link #relatedSymbol()} starts, from the message's start.
     */
    public static final int RELATED_SYMBOL_OFFSET = 210;

    /**
     * Where {@link #sideTradeId()} starts, from the message's start.
     */
    public static final int SIDE_TRADE_ID_OFFSET = 214;

    /**
     * Where {@link #matchDate()} starts, from the message's start.
     */
    public static final int MATCH_DATE_OFFSET = 218;

    /**
     * Where {@link #trdMatchId()} starts, from the message's start.
     */
    public static final int TRD_MATCH_ID_OFFSET = 222;

    /**
     * Where {@link #strategyLinkId()} starts, from the message's start.
     */
    public static final int STRATEGY_LINK_ID_OFFSET = 226;

    /**
     * Where {@link #totNumTradeReports()} starts, from the message's start.
     */
    public static final int TOT_NUM_TRADE_REPORTS_OFFSET = 230;

    /**
     * Where {@link #securitySubType()} starts, from the message's start.
     */
    public static final int SECURITY_SUB_TYPE_OFFSET = 234;

    /**
     * Where {@link #multiLegReportingType()} starts, from the message's start.
     */
    public static final int MULTI_LEG_REPORTING_TYPE_OFFSET = 238;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 239;

    /**
     * Where {@link #transferReason()} starts, from the message's start.
     */
    public static final int TRANSFER_REASON_OFFSET = 240;

    /**
     * Where {@link #rootPartyIdBeneficiary()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_BENEFICIARY_OFFSET = 241;

    /**
     * Where {@link #rootPartyIdTakeUpTradingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET = 250;

    /**
     * Where {@link #rootPartyIdOrderOriginationFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET = 255;

    /**
     * Where {@link #matchType()} starts, from the message's start.
     */
    public static final int MATCH_TYPE_OFFSET = 262;

    /**
     * Where {@link #matchSubType()} starts, from the message's start.
     */
    public static final int MATCH_SUB_TYPE_OFFSET = 263;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 264;

    /**
     * Where {@link #sideLiquidityInd()} starts, from the message's start.
     */
    public static final int SIDE_LIQUIDITY_IND_OFFSET = 265;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 266;

    /**
     * Where {@link #orderOrigination()} starts, from the message's start.
     */
    public static final int ORDER_ORIGINATION_OFFSET = 267;

    /**
     * Where {@link #orderAttributeLiquidityProvision()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTE_LIQUIDITY_PROVISION_OFFSET = 268;

    /**
     * Where {@link #orderAttributeRiskReduction()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTE_RISK_REDUCTION_OFFSET = 269;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 270;

    /**
     * Where {@link #rootPartyIdInvestmentDecisionMakerQualifier()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 271;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 272;

    /**
     * Where {@link #rootPartyIdPositionAccount()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_POSITION_ACCOUNT_OFFSET = 274;

    /**
     * Where {@link #positionEffect()} starts, from the message's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 306;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the message's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 307;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 308;

    /**
     * Where {@link #freeText2()} starts, from the message's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 320;

    /**
     * Where {@link #freeText3()} starts, from the message's start.
     */
    public static final int FREE_TEXT_3_OFFSET = 332;

    /**
     * Where {@link #orderCategory()} starts, from the message's start.
     */
    public static final int ORDER_CATEGORY_OFFSET = 344;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 345;

    /**
     * Where {@link #relatedProductComplex()} starts, from the message's start.
     */
    public static final int RELATED_PRODUCT_COMPLEX_OFFSET = 346;

    /**
     * Where {@link #orderSide()} starts, from the message's start.
     */
    public static final int ORDER_SIDE_OFFSET = 347;

    /**
     * Where {@link #rootPartyClearingOrganization()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CLEARING_ORGANIZATION_OFFSET = 348;

    /**
     * Where {@link #rootPartyExecutingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_FIRM_OFFSET = 352;

    /**
     * Where {@link #rootPartyExecutingTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_TRADER_OFFSET = 357;

    /**
     * Where {@link #rootPartyClearingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CLEARING_FIRM_OFFSET = 363;

    /**
     * Where {@link #regulatoryTradeId()} starts, from the message's start.
     */
    public static final int REGULATORY_TRADE_ID_OFFSET = 368;

    /**
     * Where {@link #rootPartyIdExecutionVenue()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_EXECUTION_VENUE_OFFSET = 420;

    /**
     * Where {@link #feeIdntCode()} starts, from the message's start.
     */
    public static final int FEE_IDNT_CODE_OFFSET = 424;

    private final TextView rootPartyIdBeneficiaryView = new TextView(9, (byte) ' ', false, true);

    private final TextView rootPartyIdTakeUpTradingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyIdOrderOriginationFirmView = new TextView(7, (byte) ' ', false, true);

    private final TextView accountView = new TextView(2, (byte) ' ', false, true);

    private final TextView rootPartyIdPositionAccountView = new TextView(32, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText3View = new TextView(12, (byte) ' ', false, true);

    private final TextView rootPartyClearingOrganizationView = new TextView(4, (byte) ' ', false, true);

    private final TextView rootPartyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView rootPartyClearingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView regulatoryTradeIdView = new TextView(52, (byte) ' ', false, true);

    private final TextView rootPartyIdExecutionVenueView = new TextView(4, (byte) ' ', false, true);

    private final TextView feeIdntCodeView = new TextView(15, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeBroadcast() {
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
     * Related Security Id
     *
     * @return the value
     */
    public long relatedSecurityId() {
        return Codec.getLongLE(buffer, offset + RELATED_SECURITY_ID_OFFSET);
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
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
     * Order Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Cl Ord Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Leaves Qty
     *
     * @return the raw integer, the value times ten to the power of LEAVES_QTY_DECIMALS
     */
    public long leavesQty() {
        return Codec.getLongLE(buffer, offset + LEAVES_QTY_OFFSET);
    }

    /**
     * Cum Qty
     *
     * @return the raw integer, the value times ten to the power of CUM_QTY_DECIMALS
     */
    public long cumQty() {
        return Codec.getLongLE(buffer, offset + CUM_QTY_OFFSET);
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
     * Underlying Px
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_PX_DECIMALS
     */
    public long underlyingPx() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_PX_OFFSET);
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
     * Orig Trade Id
     *
     * @return the value
     */
    public long origTradeId() {
        return Codec.getIntLE(buffer, offset + ORIG_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Mass Order Report Id
     *
     * @return the value
     */
    public long massOrderReportId() {
        return Codec.getIntLE(buffer, offset + MASS_ORDER_REPORT_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Root Party Id Session Id
     *
     * @return the value
     */
    public long rootPartyIdSessionId() {
        return Codec.getIntLE(buffer, offset + ROOT_PARTY_ID_SESSION_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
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
     * Side Trade Id
     *
     * @return the value
     */
    public long sideTradeId() {
        return Codec.getIntLE(buffer, offset + SIDE_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Match Date
     *
     * @return the value
     */
    public long matchDate() {
        return Codec.getIntLE(buffer, offset + MATCH_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trd Match Id
     *
     * @return the value
     */
    public long trdMatchId() {
        return Codec.getIntLE(buffer, offset + TRD_MATCH_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Tot Num Trade Reports
     *
     * @return the value
     */
    public int totNumTradeReports() {
        return Codec.getIntLE(buffer, offset + TOT_NUM_TRADE_REPORTS_OFFSET);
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
     * Match Type
     *
     * @return the value, or null when the protocol declares none for {@link #matchTypeRaw()}
     */
    public MatchType matchType() {
        return MatchType.get(matchTypeRaw());
    }

    /**
     * Match Type
     *
     * @return the value as it was sent
     */
    public short matchTypeRaw() {
        return (short) (buffer.getByte(offset + MATCH_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Match Sub Type
     *
     * @return the value, or null when the protocol declares none for {@link #matchSubTypeRaw()}
     */
    public MatchSubType matchSubType() {
        return MatchSubType.get(matchSubTypeRaw());
    }

    /**
     * Match Sub Type
     *
     * @return the value as it was sent
     */
    public short matchSubTypeRaw() {
        return (short) (buffer.getByte(offset + MATCH_SUB_TYPE_OFFSET) & 0xFF);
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
     * Side Liquidity Ind
     *
     * @return the value, or null when the protocol declares none for {@link #sideLiquidityIndRaw()}
     */
    public SideLiquidityInd sideLiquidityInd() {
        return SideLiquidityInd.get(sideLiquidityIndRaw());
    }

    /**
     * Side Liquidity Ind
     *
     * @return the value as it was sent
     */
    public short sideLiquidityIndRaw() {
        return (short) (buffer.getByte(offset + SIDE_LIQUIDITY_IND_OFFSET) & 0xFF);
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
     * Order Category
     *
     * @return the value, or null when the protocol declares none for {@link #orderCategoryRaw()}
     */
    public OrderCategory orderCategory() {
        return OrderCategory.get(orderCategoryRaw());
    }

    /**
     * Order Category
     *
     * @return the value as it was sent
     */
    public char orderCategoryRaw() {
        return (char) (buffer.getByte(offset + ORDER_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Ord Type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Ord Type
     *
     * @return the value as it was sent
     */
    public short ordTypeRaw() {
        return (short) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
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
     * Order Side
     *
     * @return the value, or null when the protocol declares none for {@link #orderSideRaw()}
     */
    public OrderSide orderSide() {
        return OrderSide.get(orderSideRaw());
    }

    /**
     * Order Side
     *
     * @return the value as it was sent
     */
    public short orderSideRaw() {
        return (short) (buffer.getByte(offset + ORDER_SIDE_OFFSET) & 0xFF);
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
        builder.append(", relatedSecurityId=").append(relatedSecurityId());
        builder.append(", price=").append(price());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", sideLastPx=").append(sideLastPx());
        builder.append(", sideLastQty=").append(sideLastQty());
        builder.append(", clearingTradePrice=").append(clearingTradePrice());
        builder.append(", clearingTradeQty=").append(clearingTradeQty());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", rootPartyIdClientId=").append(Long.toUnsignedString(rootPartyIdClientId()));
        builder.append(", executingTrader=").append(Long.toUnsignedString(executingTrader()));
        builder.append(", rootPartyIdInvestmentDecisionMaker=").append(Long.toUnsignedString(rootPartyIdInvestmentDecisionMaker()));
        builder.append(", underlyingPx=").append(underlyingPx());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", origTradeId=").append(origTradeId());
        builder.append(", massOrderReportId=").append(massOrderReportId());
        builder.append(", rootPartyIdExecutingUnit=").append(rootPartyIdExecutingUnit());
        builder.append(", rootPartyIdSessionId=").append(rootPartyIdSessionId());
        builder.append(", rootPartyIdExecutingTrader=").append(rootPartyIdExecutingTrader());
        builder.append(", rootPartyIdClearingUnit=").append(rootPartyIdClearingUnit());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", relatedSymbol=").append(relatedSymbol());
        builder.append(", sideTradeId=").append(sideTradeId());
        builder.append(", matchDate=").append(matchDate());
        builder.append(", trdMatchId=").append(trdMatchId());
        builder.append(", strategyLinkId=").append(strategyLinkId());
        builder.append(", totNumTradeReports=").append(totNumTradeReports());
        builder.append(", securitySubType=").append(securitySubType());
        MultiLegReportingType multiLegReportingType = multiLegReportingType();
        if (multiLegReportingType == null) {
            builder.append(", multiLegReportingType=").append(multiLegReportingTypeRaw());
        }
        else {
            builder.append(", multiLegReportingType=").append(multiLegReportingType.name());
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
        builder.append(", rootPartyIdBeneficiary=").append(rootPartyIdBeneficiary());
        builder.append(", rootPartyIdTakeUpTradingFirm=").append(rootPartyIdTakeUpTradingFirm());
        builder.append(", rootPartyIdOrderOriginationFirm=").append(rootPartyIdOrderOriginationFirm());
        MatchType matchType = matchType();
        if (matchType == null) {
            builder.append(", matchType=").append(matchTypeRaw());
        }
        else {
            builder.append(", matchType=").append(matchType.name());
        }
        MatchSubType matchSubType = matchSubType();
        if (matchSubType == null) {
            builder.append(", matchSubType=").append(matchSubTypeRaw());
        }
        else {
            builder.append(", matchSubType=").append(matchSubType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        SideLiquidityInd sideLiquidityInd = sideLiquidityInd();
        if (sideLiquidityInd == null) {
            builder.append(", sideLiquidityInd=").append(sideLiquidityIndRaw());
        }
        else {
            builder.append(", sideLiquidityInd=").append(sideLiquidityInd.name());
        }
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        OrderOrigination orderOrigination = orderOrigination();
        if (orderOrigination == null) {
            builder.append(", orderOrigination=").append(orderOriginationRaw());
        }
        else {
            builder.append(", orderOrigination=").append(orderOrigination.name());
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
        builder.append(", account=").append(account());
        builder.append(", rootPartyIdPositionAccount=").append(rootPartyIdPositionAccount());
        PositionEffect positionEffect = positionEffect();
        if (positionEffect == null) {
            builder.append(", positionEffect=").append(positionEffectRaw());
        }
        else {
            builder.append(", positionEffect=").append(positionEffect.name());
        }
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
        OrderCategory orderCategory = orderCategory();
        if (orderCategory == null) {
            builder.append(", orderCategory=").append(orderCategoryRaw());
        }
        else {
            builder.append(", orderCategory=").append(orderCategory.name());
        }
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        RelatedProductComplex relatedProductComplex = relatedProductComplex();
        if (relatedProductComplex == null) {
            builder.append(", relatedProductComplex=").append(relatedProductComplexRaw());
        }
        else {
            builder.append(", relatedProductComplex=").append(relatedProductComplex.name());
        }
        OrderSide orderSide = orderSide();
        if (orderSide == null) {
            builder.append(", orderSide=").append(orderSideRaw());
        }
        else {
            builder.append(", orderSide=").append(orderSide.name());
        }
        builder.append(", rootPartyClearingOrganization=").append(rootPartyClearingOrganization());
        builder.append(", rootPartyExecutingFirm=").append(rootPartyExecutingFirm());
        builder.append(", rootPartyExecutingTrader=").append(rootPartyExecutingTrader());
        builder.append(", rootPartyClearingFirm=").append(rootPartyClearingFirm());
        builder.append(", regulatoryTradeId=").append(regulatoryTradeId());
        builder.append(", rootPartyIdExecutionVenue=").append(rootPartyIdExecutionVenue());
        builder.append(", feeIdntCode=").append(feeIdntCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
