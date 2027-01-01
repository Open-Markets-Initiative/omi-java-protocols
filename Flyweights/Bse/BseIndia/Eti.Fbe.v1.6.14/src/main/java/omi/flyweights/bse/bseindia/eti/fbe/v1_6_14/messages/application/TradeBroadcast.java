package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.AccountType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.AggressorIndicator;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplId;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplResendFlag;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.LastFragment;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.MatchSubType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.MatchType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.MultiLegReportingType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.OrdType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.OrderCategory;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.OrderSide;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.RelatedProductComplex;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.Side;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.TransferReason;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.TextView;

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
    public static final int BYTE_LENGTH = 346;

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
     * Where {@link #sideLastPx()} starts, from the message's start.
     */
    public static final int SIDE_LAST_PX_OFFSET = 66;

    /**
     * The decimal places of {@link #sideLastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int SIDE_LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #clearingTradePrice()} starts, from the message's start.
     */
    public static final int CLEARING_TRADE_PRICE_OFFSET = 74;

    /**
     * The decimal places of {@link #clearingTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLEARING_TRADE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #yield()} starts, from the message's start.
     */
    public static final int YIELD_OFFSET = 82;

    /**
     * The decimal places of {@link #yield()}: its raw integer is the value times ten to this power.
     */
    public static final int YIELD_DECIMALS = 8;

    /**
     * Where {@link #underlyingDirtyPrice()} starts, from the message's start.
     */
    public static final int UNDERLYING_DIRTY_PRICE_OFFSET = 90;

    /**
     * The decimal places of {@link #underlyingDirtyPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_DIRTY_PRICE_DECIMALS = 8;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 98;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 106;

    /**
     * Where {@link #senderLocationId()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_ID_OFFSET = 114;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 122;

    /**
     * Where {@link #activityTime()} starts, from the message's start.
     */
    public static final int ACTIVITY_TIME_OFFSET = 130;

    /**
     * Where {@link #messageTag()} starts, from the message's start.
     */
    public static final int MESSAGE_TAG_OFFSET = 150;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 154;

    /**
     * Where {@link #origTradeId()} starts, from the message's start.
     */
    public static final int ORIG_TRADE_ID_OFFSET = 158;

    /**
     * Where {@link #rootPartyIdExecutingUnit()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_EXECUTING_UNIT_OFFSET = 162;

    /**
     * Where {@link #rootPartyIdSessionId()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_SESSION_ID_OFFSET = 166;

    /**
     * Where {@link #rootPartyIdExecutingTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_EXECUTING_TRADER_OFFSET = 170;

    /**
     * Where {@link #rootPartyIdClearingUnit()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_CLEARING_UNIT_OFFSET = 174;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 178;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 182;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 186;

    /**
     * Where {@link #relatedSymbol()} starts, from the message's start.
     */
    public static final int RELATED_SYMBOL_OFFSET = 190;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 194;

    /**
     * Where {@link #sideLastQty()} starts, from the message's start.
     */
    public static final int SIDE_LAST_QTY_OFFSET = 198;

    /**
     * Where {@link #clearingTradeQty()} starts, from the message's start.
     */
    public static final int CLEARING_TRADE_QTY_OFFSET = 202;

    /**
     * Where {@link #sideTradeId()} starts, from the message's start.
     */
    public static final int SIDE_TRADE_ID_OFFSET = 206;

    /**
     * Where {@link #matchDate()} starts, from the message's start.
     */
    public static final int MATCH_DATE_OFFSET = 210;

    /**
     * Where {@link #trdMatchId()} starts, from the message's start.
     */
    public static final int TRD_MATCH_ID_OFFSET = 214;

    /**
     * Where {@link #strategyLinkId()} starts, from the message's start.
     */
    public static final int STRATEGY_LINK_ID_OFFSET = 218;

    /**
     * Where {@link #totNumTradeReports()} starts, from the message's start.
     */
    public static final int TOT_NUM_TRADE_REPORTS_OFFSET = 222;

    /**
     * Where {@link #multiLegReportingType()} starts, from the message's start.
     */
    public static final int MULTI_LEG_REPORTING_TYPE_OFFSET = 228;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 229;

    /**
     * Where {@link #transferReason()} starts, from the message's start.
     */
    public static final int TRANSFER_REASON_OFFSET = 230;

    /**
     * Where {@link #rolloverFlag()} starts, from the message's start.
     */
    public static final int ROLLOVER_FLAG_OFFSET = 231;

    /**
     * Where {@link #rootPartyIdBeneficiary()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_BENEFICIARY_OFFSET = 232;

    /**
     * Where {@link #rootPartyIdTakeUpTradingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET = 241;

    /**
     * Where {@link #rootPartyIdOrderOriginationFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET = 246;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 253;

    /**
     * Where {@link #matchType()} starts, from the message's start.
     */
    public static final int MATCH_TYPE_OFFSET = 254;

    /**
     * Where {@link #matchSubType()} starts, from the message's start.
     */
    public static final int MATCH_SUB_TYPE_OFFSET = 255;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 256;

    /**
     * Where {@link #aggressorIndicator()} starts, from the message's start.
     */
    public static final int AGGRESSOR_INDICATOR_OFFSET = 257;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 258;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 259;

    /**
     * Where {@link #positionEffect()} starts, from the message's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 261;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the message's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 262;

    /**
     * Where {@link #algoId()} starts, from the message's start.
     */
    public static final int ALGO_ID_OFFSET = 263;

    /**
     * Where {@link #clientCode()} starts, from the message's start.
     */
    public static final int CLIENT_CODE_OFFSET = 279;

    /**
     * Where {@link #cpCode()} starts, from the message's start.
     */
    public static final int CP_CODE_OFFSET = 291;

    /**
     * Where {@link #freeText()} starts, from the message's start.
     */
    public static final int FREE_TEXT_OFFSET = 303;

    /**
     * Where {@link #orderCategory()} starts, from the message's start.
     */
    public static final int ORDER_CATEGORY_OFFSET = 315;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 316;

    /**
     * Where {@link #relatedProductComplex()} starts, from the message's start.
     */
    public static final int RELATED_PRODUCT_COMPLEX_OFFSET = 317;

    /**
     * Where {@link #orderSide()} starts, from the message's start.
     */
    public static final int ORDER_SIDE_OFFSET = 318;

    /**
     * Where {@link #rootPartyClearingOrganization()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CLEARING_ORGANIZATION_OFFSET = 319;

    /**
     * Where {@link #rootPartyExecutingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_FIRM_OFFSET = 323;

    /**
     * Where {@link #rootPartyExecutingTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_TRADER_OFFSET = 328;

    /**
     * Where {@link #rootPartyClearingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CLEARING_FIRM_OFFSET = 334;

    private final TextView rootPartyIdBeneficiaryView = new TextView(9, (byte) ' ', false, true);

    private final TextView rootPartyIdTakeUpTradingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyIdOrderOriginationFirmView = new TextView(7, (byte) ' ', false, true);

    private final TextView accountView = new TextView(2, (byte) ' ', false, true);

    private final TextView algoIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clientCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView cpCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView freeTextView = new TextView(12, (byte) ' ', false, true);

    private final TextView rootPartyClearingOrganizationView = new TextView(4, (byte) ' ', false, true);

    private final TextView rootPartyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView rootPartyClearingFirmView = new TextView(5, (byte) ' ', false, true);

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
     * Side Last Px
     *
     * @return the raw integer, the value times ten to the power of SIDE_LAST_PX_DECIMALS
     */
    public long sideLastPx() {
        return Codec.getLongLE(buffer, offset + SIDE_LAST_PX_OFFSET);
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
     * Yield
     *
     * @return the raw integer, the value times ten to the power of YIELD_DECIMALS
     */
    public long yield() {
        return Codec.getLongLE(buffer, offset + YIELD_OFFSET);
    }

    /**
     * Underlying Dirty Price
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_DIRTY_PRICE_DECIMALS
     */
    public long underlyingDirtyPrice() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_DIRTY_PRICE_OFFSET);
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
     * Sender Location Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long senderLocationId() {
        return Codec.getLongLE(buffer, offset + SENDER_LOCATION_ID_OFFSET);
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
     * Activity Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long activityTime() {
        return Codec.getLongLE(buffer, offset + ACTIVITY_TIME_OFFSET);
    }

    /**
     * Message Tag
     *
     * @return the value
     */
    public int messageTag() {
        return Codec.getIntLE(buffer, offset + MESSAGE_TAG_OFFSET);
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
     * Cum Qty
     *
     * @return the value
     */
    public int cumQty() {
        return Codec.getIntLE(buffer, offset + CUM_QTY_OFFSET);
    }

    /**
     * Leaves Qty
     *
     * @return the value
     */
    public int leavesQty() {
        return Codec.getIntLE(buffer, offset + LEAVES_QTY_OFFSET);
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
     * Last Qty
     *
     * @return the value
     */
    public int lastQty() {
        return Codec.getIntLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Side Last Qty
     *
     * @return the value
     */
    public int sideLastQty() {
        return Codec.getIntLE(buffer, offset + SIDE_LAST_QTY_OFFSET);
    }

    /**
     * Clearing Trade Qty
     *
     * @return the value
     */
    public int clearingTradeQty() {
        return Codec.getIntLE(buffer, offset + CLEARING_TRADE_QTY_OFFSET);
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
     * @return the value
     */
    public short tradeReportType() {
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
     * Rollover Flag
     *
     * @return the value
     */
    public short rolloverFlag() {
        return (short) (buffer.getByte(offset + ROLLOVER_FLAG_OFFSET) & 0xFF);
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
     * Account Type
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Account Type
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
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
     * Aggressor Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorIndicatorRaw()}
     */
    public AggressorIndicator aggressorIndicator() {
        return AggressorIndicator.get(aggressorIndicatorRaw());
    }

    /**
     * Aggressor Indicator
     *
     * @return the value as it was sent
     */
    public short aggressorIndicatorRaw() {
        return (short) (buffer.getByte(offset + AGGRESSOR_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Trading Capacity
     *
     * @return the value
     */
    public short tradingCapacity() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OFFSET) & 0xFF);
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
     * Position Effect
     *
     * @return the character
     */
    public char positionEffect() {
        return (char) (buffer.getByte(offset + POSITION_EFFECT_OFFSET) & 0xFF);
    }

    /**
     * Cust Order Handling Inst
     *
     * @return the character
     */
    public char custOrderHandlingInst() {
        return (char) (buffer.getByte(offset + CUST_ORDER_HANDLING_INST_OFFSET) & 0xFF);
    }

    /**
     * Algo Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView algoId() {
        return algoIdView.wrap(buffer, offset + ALGO_ID_OFFSET);
    }

    /**
     * Client Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientCode() {
        return clientCodeView.wrap(buffer, offset + CLIENT_CODE_OFFSET);
    }

    /**
     * Cp Code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cpCode() {
        return cpCodeView.wrap(buffer, offset + CP_CODE_OFFSET);
    }

    /**
     * Free Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText() {
        return freeTextView.wrap(buffer, offset + FREE_TEXT_OFFSET);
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
        builder.append(", sideLastPx=").append(sideLastPx());
        builder.append(", clearingTradePrice=").append(clearingTradePrice());
        builder.append(", yield=").append(this.yield());
        builder.append(", underlyingDirtyPrice=").append(underlyingDirtyPrice());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", senderLocationId=").append(Long.toUnsignedString(senderLocationId()));
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", activityTime=").append(activityTime());
        builder.append(", messageTag=").append(messageTag());
        builder.append(", tradeId=").append(tradeId());
        builder.append(", origTradeId=").append(origTradeId());
        builder.append(", rootPartyIdExecutingUnit=").append(rootPartyIdExecutingUnit());
        builder.append(", rootPartyIdSessionId=").append(rootPartyIdSessionId());
        builder.append(", rootPartyIdExecutingTrader=").append(rootPartyIdExecutingTrader());
        builder.append(", rootPartyIdClearingUnit=").append(rootPartyIdClearingUnit());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", relatedSymbol=").append(relatedSymbol());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", sideLastQty=").append(sideLastQty());
        builder.append(", clearingTradeQty=").append(clearingTradeQty());
        builder.append(", sideTradeId=").append(sideTradeId());
        builder.append(", matchDate=").append(matchDate());
        builder.append(", trdMatchId=").append(trdMatchId());
        builder.append(", strategyLinkId=").append(strategyLinkId());
        builder.append(", totNumTradeReports=").append(totNumTradeReports());
        MultiLegReportingType multiLegReportingType = multiLegReportingType();
        if (multiLegReportingType == null) {
            builder.append(", multiLegReportingType=").append(multiLegReportingTypeRaw());
        }
        else {
            builder.append(", multiLegReportingType=").append(multiLegReportingType.name());
        }
        builder.append(", tradeReportType=").append(tradeReportType());
        TransferReason transferReason = transferReason();
        if (transferReason == null) {
            builder.append(", transferReason=").append(transferReasonRaw());
        }
        else {
            builder.append(", transferReason=").append(transferReason.name());
        }
        builder.append(", rolloverFlag=").append(rolloverFlag());
        builder.append(", rootPartyIdBeneficiary=").append(rootPartyIdBeneficiary());
        builder.append(", rootPartyIdTakeUpTradingFirm=").append(rootPartyIdTakeUpTradingFirm());
        builder.append(", rootPartyIdOrderOriginationFirm=").append(rootPartyIdOrderOriginationFirm());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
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
        AggressorIndicator aggressorIndicator = aggressorIndicator();
        if (aggressorIndicator == null) {
            builder.append(", aggressorIndicator=").append(aggressorIndicatorRaw());
        }
        else {
            builder.append(", aggressorIndicator=").append(aggressorIndicator.name());
        }
        builder.append(", tradingCapacity=").append(tradingCapacity());
        builder.append(", account=").append(account());
        builder.append(", positionEffect=").append(positionEffect());
        builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst());
        builder.append(", algoId=").append(algoId());
        builder.append(", clientCode=").append(clientCode());
        builder.append(", cpCode=").append(cpCode());
        builder.append(", freeText=").append(freeText());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
