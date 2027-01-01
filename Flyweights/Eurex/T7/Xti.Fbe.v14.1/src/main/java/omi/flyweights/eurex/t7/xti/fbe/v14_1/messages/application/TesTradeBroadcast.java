package omi.flyweights.eurex.t7.xti.fbe.v14_1.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.ApplId;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.ClearingInstruction;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.DeliveryType;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.ExecutingTraderQualifier;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.LastCouponDeviationIndicator;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.LastFragment;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.LastMkt;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.OrderAttributeLiquidityProvision;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.OrderOrigination;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.RefinancingEligibilityIndicator;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.ReversalIndicator;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.RootPartyIdInvestmentDecisionMakerQualifier;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.Side;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.TradePlatform;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.TradePublishIndicator;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.TradeReportType;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.TradingCapacity;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.TransactionCostCode;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.TransferReason;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.TrdType;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.types.TextView;

/**
 * Represents the TesTradeBroadcast message from the Xti protocol.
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
    public static final int BYTE_LENGTH = 474;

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
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 58;

    /**
     * Where {@link #transBkdTime()} starts, from the message's start.
     */
    public static final int TRANS_BKD_TIME_OFFSET = 66;

    /**
     * Where {@link #settlCurrAmt()} starts, from the message's start.
     */
    public static final int SETTL_CURR_AMT_OFFSET = 74;

    /**
     * The decimal places of {@link #settlCurrAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTL_CURR_AMT_DECIMALS = 8;

    /**
     * Where {@link #sideGrossTradeAmt()} starts, from the message's start.
     */
    public static final int SIDE_GROSS_TRADE_AMT_OFFSET = 82;

    /**
     * The decimal places of {@link #sideGrossTradeAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int SIDE_GROSS_TRADE_AMT_DECIMALS = 8;

    /**
     * Where {@link #settlCurrFxRate()} starts, from the message's start.
     */
    public static final int SETTL_CURR_FX_RATE_OFFSET = 90;

    /**
     * The decimal places of {@link #settlCurrFxRate()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTL_CURR_FX_RATE_DECIMALS = 8;

    /**
     * Where {@link #accruedInterestAmt()} starts, from the message's start.
     */
    public static final int ACCRUED_INTEREST_AMT_OFFSET = 98;

    /**
     * The decimal places of {@link #accruedInterestAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int ACCRUED_INTEREST_AMT_DECIMALS = 8;

    /**
     * Where {@link #couponRate()} starts, from the message's start.
     */
    public static final int COUPON_RATE_OFFSET = 106;

    /**
     * The decimal places of {@link #couponRate()}: its raw integer is the value times ten to this power.
     */
    public static final int COUPON_RATE_DECIMALS = 7;

    /**
     * Where {@link #rootPartyIdClientId()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_CLIENT_ID_OFFSET = 114;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 122;

    /**
     * Where {@link #rootPartyIdInvestmentDecisionMaker()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET = 130;

    /**
     * Where {@link #transactionCostAmt()} starts, from the message's start.
     */
    public static final int TRANSACTION_COST_AMT_OFFSET = 138;

    /**
     * The decimal places of {@link #transactionCostAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int TRANSACTION_COST_AMT_DECIMALS = 8;

    /**
     * Where {@link #packageId()} starts, from the message's start.
     */
    public static final int PACKAGE_ID_OFFSET = 146;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 150;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 154;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 158;

    /**
     * Where {@link #sideTradeId()} starts, from the message's start.
     */
    public static final int SIDE_TRADE_ID_OFFSET = 162;

    /**
     * Where {@link #rootPartyIdSessionId()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_SESSION_ID_OFFSET = 166;

    /**
     * Where {@link #rootPartyIdSettlementUnit()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_SETTLEMENT_UNIT_OFFSET = 170;

    /**
     * Where {@link #rootPartyIdContraUnit()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_CONTRA_UNIT_OFFSET = 174;

    /**
     * Where {@link #rootPartyIdContraSettlementUnit()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_CONTRA_SETTLEMENT_UNIT_OFFSET = 178;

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
     * Where {@link #settlDate()} starts, from the message's start.
     */
    public static final int SETTL_DATE_OFFSET = 198;

    /**
     * Where {@link #numDaysInterest()} starts, from the message's start.
     */
    public static final int NUM_DAYS_INTEREST_OFFSET = 202;

    /**
     * Where {@link #negotiationId()} starts, from the message's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 206;

    /**
     * Where {@link #srqsRelatedTradeId()} starts, from the message's start.
     */
    public static final int SRQS_RELATED_TRADE_ID_OFFSET = 210;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 214;

    /**
     * Where {@link #lastMkt()} starts, from the message's start.
     */
    public static final int LAST_MKT_OFFSET = 216;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 218;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 219;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 220;

    /**
     * Where {@link #transferReason()} starts, from the message's start.
     */
    public static final int TRANSFER_REASON_OFFSET = 221;

    /**
     * Where {@link #tradePublishIndicator()} starts, from the message's start.
     */
    public static final int TRADE_PUBLISH_INDICATOR_OFFSET = 222;

    /**
     * Where {@link #deliveryType()} starts, from the message's start.
     */
    public static final int DELIVERY_TYPE_OFFSET = 223;

    /**
     * Where {@link #lastCouponDeviationIndicator()} starts, from the message's start.
     */
    public static final int LAST_COUPON_DEVIATION_INDICATOR_OFFSET = 224;

    /**
     * Where {@link #refinancingEligibilityIndicator()} starts, from the message's start.
     */
    public static final int REFINANCING_ELIGIBILITY_INDICATOR_OFFSET = 225;

    /**
     * Where {@link #clearingInstruction()} starts, from the message's start.
     */
    public static final int CLEARING_INSTRUCTION_OFFSET = 226;

    /**
     * Where {@link #orderAttributeLiquidityProvision()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTE_LIQUIDITY_PROVISION_OFFSET = 227;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 228;

    /**
     * Where {@link #rootPartyIdInvestmentDecisionMakerQualifier()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 229;

    /**
     * Where {@link #orderOrigination()} starts, from the message's start.
     */
    public static final int ORDER_ORIGINATION_OFFSET = 230;

    /**
     * Where {@link #reversalIndicator()} starts, from the message's start.
     */
    public static final int REVERSAL_INDICATOR_OFFSET = 231;

    /**
     * Where {@link #transactionCostCode()} starts, from the message's start.
     */
    public static final int TRANSACTION_COST_CODE_OFFSET = 232;

    /**
     * Where {@link #tradePlatform()} starts, from the message's start.
     */
    public static final int TRADE_PLATFORM_OFFSET = 233;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 234;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 236;

    /**
     * Where {@link #freeText2()} starts, from the message's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 248;

    /**
     * Where {@link #freeText4()} starts, from the message's start.
     */
    public static final int FREE_TEXT_4_OFFSET = 260;

    /**
     * Where {@link #settlCurrency()} starts, from the message's start.
     */
    public static final int SETTL_CURRENCY_OFFSET = 276;

    /**
     * Where {@link #rootPartyExecutingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_FIRM_OFFSET = 279;

    /**
     * Where {@link #rootPartyExecutingTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_TRADER_OFFSET = 284;

    /**
     * Where {@link #rootPartyClearingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CLEARING_FIRM_OFFSET = 290;

    /**
     * Where {@link #rootPartyExecutingFirmKvNumber()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_FIRM_KV_NUMBER_OFFSET = 295;

    /**
     * Where {@link #rootPartySettlementAccount()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_SETTLEMENT_ACCOUNT_OFFSET = 299;

    /**
     * Where {@link #rootPartySettlementLocation()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_SETTLEMENT_LOCATION_OFFSET = 334;

    /**
     * Where {@link #rootPartySettlementFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_SETTLEMENT_FIRM_OFFSET = 337;

    /**
     * Where {@link #rootPartyContraFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CONTRA_FIRM_OFFSET = 342;

    /**
     * Where {@link #rootPartyContraSettlementFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CONTRA_SETTLEMENT_FIRM_OFFSET = 347;

    /**
     * Where {@link #rootPartyContraFirmKvNumber()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CONTRA_FIRM_KV_NUMBER_OFFSET = 352;

    /**
     * Where {@link #rootPartyContraSettlementAccount()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CONTRA_SETTLEMENT_ACCOUNT_OFFSET = 356;

    /**
     * Where {@link #rootPartyContraSettlementLocation()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CONTRA_SETTLEMENT_LOCATION_OFFSET = 391;

    /**
     * Where {@link #rootPartyIdExecutionVenue()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_EXECUTION_VENUE_OFFSET = 394;

    /**
     * Where {@link #regulatoryTradeId()} starts, from the message's start.
     */
    public static final int REGULATORY_TRADE_ID_OFFSET = 398;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 450;

    private final TextView accountView = new TextView(2, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText4View = new TextView(16, (byte) ' ', false, true);

    private final TextView settlCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView rootPartyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView rootPartyClearingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyExecutingFirmKvNumberView = new TextView(4, (byte) ' ', false, true);

    private final TextView rootPartySettlementAccountView = new TextView(35, (byte) ' ', false, true);

    private final TextView rootPartySettlementLocationView = new TextView(3, (byte) ' ', false, true);

    private final TextView rootPartySettlementFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyContraFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyContraSettlementFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyContraFirmKvNumberView = new TextView(4, (byte) ' ', false, true);

    private final TextView rootPartyContraSettlementAccountView = new TextView(35, (byte) ' ', false, true);

    private final TextView rootPartyContraSettlementLocationView = new TextView(3, (byte) ' ', false, true);

    private final TextView rootPartyIdExecutionVenueView = new TextView(4, (byte) ' ', false, true);

    private final TextView regulatoryTradeIdView = new TextView(52, (byte) ' ', false, true);

    private final TextView tradeReportIdView = new TextView(20, (byte) ' ', false, true);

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
     * Transact Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Trans Bkd Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transBkdTime() {
        return Codec.getLongLE(buffer, offset + TRANS_BKD_TIME_OFFSET);
    }

    /**
     * Settl Curr Amt
     *
     * @return the raw integer, the value times ten to the power of SETTL_CURR_AMT_DECIMALS
     */
    public long settlCurrAmt() {
        return Codec.getLongLE(buffer, offset + SETTL_CURR_AMT_OFFSET);
    }

    /**
     * Side Gross Trade Amt
     *
     * @return the raw integer, the value times ten to the power of SIDE_GROSS_TRADE_AMT_DECIMALS
     */
    public long sideGrossTradeAmt() {
        return Codec.getLongLE(buffer, offset + SIDE_GROSS_TRADE_AMT_OFFSET);
    }

    /**
     * Settl Curr Fx Rate
     *
     * @return the raw integer, the value times ten to the power of SETTL_CURR_FX_RATE_DECIMALS
     */
    public long settlCurrFxRate() {
        return Codec.getLongLE(buffer, offset + SETTL_CURR_FX_RATE_OFFSET);
    }

    /**
     * Accrued Interest Amt
     *
     * @return the raw integer, the value times ten to the power of ACCRUED_INTEREST_AMT_DECIMALS
     */
    public long accruedInterestAmt() {
        return Codec.getLongLE(buffer, offset + ACCRUED_INTEREST_AMT_OFFSET);
    }

    /**
     * Coupon Rate
     *
     * @return the raw integer, the value times ten to the power of COUPON_RATE_DECIMALS
     */
    public long couponRate() {
        return Codec.getLongLE(buffer, offset + COUPON_RATE_OFFSET);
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
     * Transaction Cost Amt
     *
     * @return the raw integer, the value times ten to the power of TRANSACTION_COST_AMT_DECIMALS
     */
    public long transactionCostAmt() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_COST_AMT_OFFSET);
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
     * Root Party Id Settlement Unit
     *
     * @return the value
     */
    public long rootPartyIdSettlementUnit() {
        return Codec.getIntLE(buffer, offset + ROOT_PARTY_ID_SETTLEMENT_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Root Party Id Contra Unit
     *
     * @return the value
     */
    public long rootPartyIdContraUnit() {
        return Codec.getIntLE(buffer, offset + ROOT_PARTY_ID_CONTRA_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Root Party Id Contra Settlement Unit
     *
     * @return the value
     */
    public long rootPartyIdContraSettlementUnit() {
        return Codec.getIntLE(buffer, offset + ROOT_PARTY_ID_CONTRA_SETTLEMENT_UNIT_OFFSET) & 0xFFFFFFFFL;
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
     * Settl Date
     *
     * @return the value
     */
    public long settlDate() {
        return Codec.getIntLE(buffer, offset + SETTL_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Num Days Interest
     *
     * @return the value
     */
    public long numDaysInterest() {
        return Codec.getIntLE(buffer, offset + NUM_DAYS_INTEREST_OFFSET) & 0xFFFFFFFFL;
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
     * Last Mkt
     *
     * @return the value, or null when the protocol declares none for {@link #lastMktRaw()}
     */
    public LastMkt lastMkt() {
        return LastMkt.get(lastMktRaw());
    }

    /**
     * Last Mkt
     *
     * @return the value as it was sent
     */
    public int lastMktRaw() {
        return Codec.getShortLE(buffer, offset + LAST_MKT_OFFSET) & 0xFFFF;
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
     * Delivery Type
     *
     * @return the value, or null when the protocol declares none for {@link #deliveryTypeRaw()}
     */
    public DeliveryType deliveryType() {
        return DeliveryType.get(deliveryTypeRaw());
    }

    /**
     * Delivery Type
     *
     * @return the value as it was sent
     */
    public short deliveryTypeRaw() {
        return (short) (buffer.getByte(offset + DELIVERY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Last Coupon Deviation Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #lastCouponDeviationIndicatorRaw()}
     */
    public LastCouponDeviationIndicator lastCouponDeviationIndicator() {
        return LastCouponDeviationIndicator.get(lastCouponDeviationIndicatorRaw());
    }

    /**
     * Last Coupon Deviation Indicator
     *
     * @return the value as it was sent
     */
    public short lastCouponDeviationIndicatorRaw() {
        return (short) (buffer.getByte(offset + LAST_COUPON_DEVIATION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Refinancing Eligibility Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #refinancingEligibilityIndicatorRaw()}
     */
    public RefinancingEligibilityIndicator refinancingEligibilityIndicator() {
        return RefinancingEligibilityIndicator.get(refinancingEligibilityIndicatorRaw());
    }

    /**
     * Refinancing Eligibility Indicator
     *
     * @return the value as it was sent
     */
    public short refinancingEligibilityIndicatorRaw() {
        return (short) (buffer.getByte(offset + REFINANCING_ELIGIBILITY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Clearing Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #clearingInstructionRaw()}
     */
    public ClearingInstruction clearingInstruction() {
        return ClearingInstruction.get(clearingInstructionRaw());
    }

    /**
     * Clearing Instruction
     *
     * @return the value as it was sent
     */
    public short clearingInstructionRaw() {
        return (short) (buffer.getByte(offset + CLEARING_INSTRUCTION_OFFSET) & 0xFF);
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
     * Transaction Cost Code
     *
     * @return the value, or null when the protocol declares none for {@link #transactionCostCodeRaw()}
     */
    public TransactionCostCode transactionCostCode() {
        return TransactionCostCode.get(transactionCostCodeRaw());
    }

    /**
     * Transaction Cost Code
     *
     * @return the value as it was sent
     */
    public short transactionCostCodeRaw() {
        return (short) (buffer.getByte(offset + TRANSACTION_COST_CODE_OFFSET) & 0xFF);
    }

    /**
     * Trade Platform
     *
     * @return the value, or null when the protocol declares none for {@link #tradePlatformRaw()}
     */
    public TradePlatform tradePlatform() {
        return TradePlatform.get(tradePlatformRaw());
    }

    /**
     * Trade Platform
     *
     * @return the value as it was sent
     */
    public short tradePlatformRaw() {
        return (short) (buffer.getByte(offset + TRADE_PLATFORM_OFFSET) & 0xFF);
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
     * Free Text 4
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText4() {
        return freeText4View.wrap(buffer, offset + FREE_TEXT_4_OFFSET);
    }

    /**
     * Settl Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView settlCurrency() {
        return settlCurrencyView.wrap(buffer, offset + SETTL_CURRENCY_OFFSET);
    }

    /**
     * Settl Currency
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
     * Root Party Executing Firm Kv Number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyExecutingFirmKvNumber() {
        return rootPartyExecutingFirmKvNumberView.wrap(buffer, offset + ROOT_PARTY_EXECUTING_FIRM_KV_NUMBER_OFFSET);
    }

    /**
     * Root Party Executing Firm Kv Number
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyExecutingFirmKvNumberRaw() {
        return (Codec.getIntBE(buffer, offset + ROOT_PARTY_EXECUTING_FIRM_KV_NUMBER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Root Party Settlement Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartySettlementAccount() {
        return rootPartySettlementAccountView.wrap(buffer, offset + ROOT_PARTY_SETTLEMENT_ACCOUNT_OFFSET);
    }

    /**
     * Root Party Settlement Location
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartySettlementLocation() {
        return rootPartySettlementLocationView.wrap(buffer, offset + ROOT_PARTY_SETTLEMENT_LOCATION_OFFSET);
    }

    /**
     * Root Party Settlement Location
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartySettlementLocationRaw() {
        return Codec.getUnsigned3BE(buffer, offset + ROOT_PARTY_SETTLEMENT_LOCATION_OFFSET);
    }

    /**
     * Root Party Settlement Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartySettlementFirm() {
        return rootPartySettlementFirmView.wrap(buffer, offset + ROOT_PARTY_SETTLEMENT_FIRM_OFFSET);
    }

    /**
     * Root Party Settlement Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartySettlementFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ROOT_PARTY_SETTLEMENT_FIRM_OFFSET);
    }

    /**
     * Root Party Contra Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyContraFirm() {
        return rootPartyContraFirmView.wrap(buffer, offset + ROOT_PARTY_CONTRA_FIRM_OFFSET);
    }

    /**
     * Root Party Contra Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyContraFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ROOT_PARTY_CONTRA_FIRM_OFFSET);
    }

    /**
     * Root Party Contra Settlement Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyContraSettlementFirm() {
        return rootPartyContraSettlementFirmView.wrap(buffer, offset + ROOT_PARTY_CONTRA_SETTLEMENT_FIRM_OFFSET);
    }

    /**
     * Root Party Contra Settlement Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyContraSettlementFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ROOT_PARTY_CONTRA_SETTLEMENT_FIRM_OFFSET);
    }

    /**
     * Root Party Contra Firm Kv Number
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyContraFirmKvNumber() {
        return rootPartyContraFirmKvNumberView.wrap(buffer, offset + ROOT_PARTY_CONTRA_FIRM_KV_NUMBER_OFFSET);
    }

    /**
     * Root Party Contra Firm Kv Number
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyContraFirmKvNumberRaw() {
        return (Codec.getIntBE(buffer, offset + ROOT_PARTY_CONTRA_FIRM_KV_NUMBER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Root Party Contra Settlement Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyContraSettlementAccount() {
        return rootPartyContraSettlementAccountView.wrap(buffer, offset + ROOT_PARTY_CONTRA_SETTLEMENT_ACCOUNT_OFFSET);
    }

    /**
     * Root Party Contra Settlement Location
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootPartyContraSettlementLocation() {
        return rootPartyContraSettlementLocationView.wrap(buffer, offset + ROOT_PARTY_CONTRA_SETTLEMENT_LOCATION_OFFSET);
    }

    /**
     * Root Party Contra Settlement Location
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootPartyContraSettlementLocationRaw() {
        return Codec.getUnsigned3BE(buffer, offset + ROOT_PARTY_CONTRA_SETTLEMENT_LOCATION_OFFSET);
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
     * Trade Report Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradeReportId() {
        return tradeReportIdView.wrap(buffer, offset + TRADE_REPORT_ID_OFFSET);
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
        builder.append(", transactTime=").append(transactTime());
        builder.append(", transBkdTime=").append(transBkdTime());
        builder.append(", settlCurrAmt=").append(settlCurrAmt());
        builder.append(", sideGrossTradeAmt=").append(sideGrossTradeAmt());
        builder.append(", settlCurrFxRate=").append(settlCurrFxRate());
        builder.append(", accruedInterestAmt=").append(accruedInterestAmt());
        builder.append(", couponRate=").append(couponRate());
        builder.append(", rootPartyIdClientId=").append(Long.toUnsignedString(rootPartyIdClientId()));
        builder.append(", executingTrader=").append(Long.toUnsignedString(executingTrader()));
        builder.append(", rootPartyIdInvestmentDecisionMaker=").append(Long.toUnsignedString(rootPartyIdInvestmentDecisionMaker()));
        builder.append(", transactionCostAmt=").append(transactionCostAmt());
        builder.append(", packageId=").append(packageId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", sideTradeId=").append(sideTradeId());
        builder.append(", rootPartyIdSessionId=").append(rootPartyIdSessionId());
        builder.append(", rootPartyIdSettlementUnit=").append(rootPartyIdSettlementUnit());
        builder.append(", rootPartyIdContraUnit=").append(rootPartyIdContraUnit());
        builder.append(", rootPartyIdContraSettlementUnit=").append(rootPartyIdContraSettlementUnit());
        builder.append(", origTradeId=").append(origTradeId());
        builder.append(", rootPartyIdExecutingUnit=").append(rootPartyIdExecutingUnit());
        builder.append(", rootPartyIdExecutingTrader=").append(rootPartyIdExecutingTrader());
        builder.append(", rootPartyIdClearingUnit=").append(rootPartyIdClearingUnit());
        builder.append(", settlDate=").append(settlDate());
        builder.append(", numDaysInterest=").append(numDaysInterest());
        builder.append(", negotiationId=").append(negotiationId());
        builder.append(", srqsRelatedTradeId=").append(srqsRelatedTradeId());
        TrdType trdType = trdType();
        if (trdType == null) {
            builder.append(", trdType=").append(trdTypeRaw());
        }
        else {
            builder.append(", trdType=").append(trdType.name());
        }
        LastMkt lastMkt = lastMkt();
        if (lastMkt == null) {
            builder.append(", lastMkt=").append(lastMktRaw());
        }
        else {
            builder.append(", lastMkt=").append(lastMkt.name());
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
        DeliveryType deliveryType = deliveryType();
        if (deliveryType == null) {
            builder.append(", deliveryType=").append(deliveryTypeRaw());
        }
        else {
            builder.append(", deliveryType=").append(deliveryType.name());
        }
        LastCouponDeviationIndicator lastCouponDeviationIndicator = lastCouponDeviationIndicator();
        if (lastCouponDeviationIndicator == null) {
            builder.append(", lastCouponDeviationIndicator=").append(lastCouponDeviationIndicatorRaw());
        }
        else {
            builder.append(", lastCouponDeviationIndicator=").append(lastCouponDeviationIndicator.name());
        }
        RefinancingEligibilityIndicator refinancingEligibilityIndicator = refinancingEligibilityIndicator();
        if (refinancingEligibilityIndicator == null) {
            builder.append(", refinancingEligibilityIndicator=").append(refinancingEligibilityIndicatorRaw());
        }
        else {
            builder.append(", refinancingEligibilityIndicator=").append(refinancingEligibilityIndicator.name());
        }
        ClearingInstruction clearingInstruction = clearingInstruction();
        if (clearingInstruction == null) {
            builder.append(", clearingInstruction=").append(clearingInstructionRaw());
        }
        else {
            builder.append(", clearingInstruction=").append(clearingInstruction.name());
        }
        OrderAttributeLiquidityProvision orderAttributeLiquidityProvision = orderAttributeLiquidityProvision();
        if (orderAttributeLiquidityProvision == null) {
            builder.append(", orderAttributeLiquidityProvision=").append(orderAttributeLiquidityProvisionRaw());
        }
        else {
            builder.append(", orderAttributeLiquidityProvision=").append(orderAttributeLiquidityProvision.name());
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
        TransactionCostCode transactionCostCode = transactionCostCode();
        if (transactionCostCode == null) {
            builder.append(", transactionCostCode=").append(transactionCostCodeRaw());
        }
        else {
            builder.append(", transactionCostCode=").append(transactionCostCode.name());
        }
        TradePlatform tradePlatform = tradePlatform();
        if (tradePlatform == null) {
            builder.append(", tradePlatform=").append(tradePlatformRaw());
        }
        else {
            builder.append(", tradePlatform=").append(tradePlatform.name());
        }
        builder.append(", account=").append(account());
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText4=").append(freeText4());
        builder.append(", settlCurrency=").append(settlCurrency());
        builder.append(", rootPartyExecutingFirm=").append(rootPartyExecutingFirm());
        builder.append(", rootPartyExecutingTrader=").append(rootPartyExecutingTrader());
        builder.append(", rootPartyClearingFirm=").append(rootPartyClearingFirm());
        builder.append(", rootPartyExecutingFirmKvNumber=").append(rootPartyExecutingFirmKvNumber());
        builder.append(", rootPartySettlementAccount=").append(rootPartySettlementAccount());
        builder.append(", rootPartySettlementLocation=").append(rootPartySettlementLocation());
        builder.append(", rootPartySettlementFirm=").append(rootPartySettlementFirm());
        builder.append(", rootPartyContraFirm=").append(rootPartyContraFirm());
        builder.append(", rootPartyContraSettlementFirm=").append(rootPartyContraSettlementFirm());
        builder.append(", rootPartyContraFirmKvNumber=").append(rootPartyContraFirmKvNumber());
        builder.append(", rootPartyContraSettlementAccount=").append(rootPartyContraSettlementAccount());
        builder.append(", rootPartyContraSettlementLocation=").append(rootPartyContraSettlementLocation());
        builder.append(", rootPartyIdExecutionVenue=").append(rootPartyIdExecutionVenue());
        builder.append(", regulatoryTradeId=").append(regulatoryTradeId());
        builder.append(", tradeReportId=").append(tradeReportId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
