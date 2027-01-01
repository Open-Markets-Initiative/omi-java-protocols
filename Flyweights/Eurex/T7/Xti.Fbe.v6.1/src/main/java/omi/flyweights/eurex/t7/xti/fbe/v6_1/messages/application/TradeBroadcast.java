package omi.flyweights.eurex.t7.xti.fbe.v6_1.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v6_1.enums.ApplId;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.enums.DeliveryType;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.enums.LastFragment;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.enums.LastMkt;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.enums.MatchSubType;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.enums.MatchType;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.enums.OrdType;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.enums.OrderCategory;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.enums.Side;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.enums.SideLiquidityInd;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.enums.TradeReportType;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.enums.TradingCapacity;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.enums.TransferReason;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v6_1.types.TextView;

/**
 * Represents the TradeBroadcast message from the Xti protocol.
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
    public static final int BYTE_LENGTH = 354;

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
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 42;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 50;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #settlCurrAmt()} starts, from the message's start.
     */
    public static final int SETTL_CURR_AMT_OFFSET = 58;

    /**
     * The decimal places of {@link #settlCurrAmt()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTL_CURR_AMT_DECIMALS = 8;

    /**
     * Where {@link #settlCurrFxRate()} starts, from the message's start.
     */
    public static final int SETTL_CURR_FX_RATE_OFFSET = 66;

    /**
     * The decimal places of {@link #settlCurrFxRate()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTL_CURR_FX_RATE_DECIMALS = 8;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 74;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 82;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 90;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 98;

    /**
     * Where {@link #origTradeId()} starts, from the message's start.
     */
    public static final int ORIG_TRADE_ID_OFFSET = 102;

    /**
     * Where {@link #rootPartyIdExecutingUnit()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_EXECUTING_UNIT_OFFSET = 106;

    /**
     * Where {@link #rootPartyIdSessionId()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_SESSION_ID_OFFSET = 110;

    /**
     * Where {@link #rootPartyIdExecutingTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_EXECUTING_TRADER_OFFSET = 114;

    /**
     * Where {@link #rootPartyIdSettlementUnit()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_SETTLEMENT_UNIT_OFFSET = 118;

    /**
     * Where {@link #rootPartyIdClearingUnit()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_CLEARING_UNIT_OFFSET = 122;

    /**
     * Where {@link #rootPartyIdContraUnit()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_CONTRA_UNIT_OFFSET = 126;

    /**
     * Where {@link #rootPartyIdContraSettlementUnit()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_ID_CONTRA_SETTLEMENT_UNIT_OFFSET = 130;

    /**
     * Where {@link #orderIdSfx()} starts, from the message's start.
     */
    public static final int ORDER_ID_SFX_OFFSET = 134;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 138;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 142;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 146;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 150;

    /**
     * Where {@link #sideTradeId()} starts, from the message's start.
     */
    public static final int SIDE_TRADE_ID_OFFSET = 154;

    /**
     * Where {@link #sideTradeReportId()} starts, from the message's start.
     */
    public static final int SIDE_TRADE_REPORT_ID_OFFSET = 158;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 162;

    /**
     * Where {@link #matchDate()} starts, from the message's start.
     */
    public static final int MATCH_DATE_OFFSET = 166;

    /**
     * Where {@link #settlDate()} starts, from the message's start.
     */
    public static final int SETTL_DATE_OFFSET = 170;

    /**
     * Where {@link #trdMatchId()} starts, from the message's start.
     */
    public static final int TRD_MATCH_ID_OFFSET = 174;

    /**
     * Where {@link #lastMkt()} starts, from the message's start.
     */
    public static final int LAST_MKT_OFFSET = 178;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 180;

    /**
     * Where {@link #transferReason()} starts, from the message's start.
     */
    public static final int TRANSFER_REASON_OFFSET = 181;

    /**
     * Where {@link #matchType()} starts, from the message's start.
     */
    public static final int MATCH_TYPE_OFFSET = 182;

    /**
     * Where {@link #matchSubType()} starts, from the message's start.
     */
    public static final int MATCH_SUB_TYPE_OFFSET = 183;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 184;

    /**
     * Where {@link #sideLiquidityInd()} starts, from the message's start.
     */
    public static final int SIDE_LIQUIDITY_IND_OFFSET = 185;

    /**
     * Where {@link #deliveryType()} starts, from the message's start.
     */
    public static final int DELIVERY_TYPE_OFFSET = 186;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 187;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 188;

    /**
     * Where {@link #settlCurrency()} starts, from the message's start.
     */
    public static final int SETTL_CURRENCY_OFFSET = 190;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 193;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 196;

    /**
     * Where {@link #freeText2()} starts, from the message's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 208;

    /**
     * Where {@link #freeText4()} starts, from the message's start.
     */
    public static final int FREE_TEXT_4_OFFSET = 220;

    /**
     * Where {@link #orderCategory()} starts, from the message's start.
     */
    public static final int ORDER_CATEGORY_OFFSET = 236;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 237;

    /**
     * Where {@link #rootPartyExecutingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_FIRM_OFFSET = 238;

    /**
     * Where {@link #rootPartyExecutingTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_TRADER_OFFSET = 243;

    /**
     * Where {@link #rootPartyClearingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CLEARING_FIRM_OFFSET = 249;

    /**
     * Where {@link #rootPartyExecutingFirmKvNumber()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_FIRM_KV_NUMBER_OFFSET = 254;

    /**
     * Where {@link #rootPartySettlementAccount()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_SETTLEMENT_ACCOUNT_OFFSET = 258;

    /**
     * Where {@link #rootPartySettlementLocation()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_SETTLEMENT_LOCATION_OFFSET = 293;

    /**
     * Where {@link #rootPartySettlementFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_SETTLEMENT_FIRM_OFFSET = 296;

    /**
     * Where {@link #rootPartyContraFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CONTRA_FIRM_OFFSET = 301;

    /**
     * Where {@link #rootPartyContraSettlementFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CONTRA_SETTLEMENT_FIRM_OFFSET = 306;

    /**
     * Where {@link #rootPartyContraFirmKvNumber()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CONTRA_FIRM_KV_NUMBER_OFFSET = 311;

    /**
     * Where {@link #rootPartyContraSettlementAccount()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CONTRA_SETTLEMENT_ACCOUNT_OFFSET = 315;

    /**
     * Where {@link #rootPartyContraSettlementLocation()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_CONTRA_SETTLEMENT_LOCATION_OFFSET = 350;

    private final TextView accountView = new TextView(2, (byte) ' ', false, true);

    private final TextView settlCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText4View = new TextView(16, (byte) ' ', false, true);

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
     * Settl Curr Amt
     *
     * @return the raw integer, the value times ten to the power of SETTL_CURR_AMT_DECIMALS
     */
    public long settlCurrAmt() {
        return Codec.getLongLE(buffer, offset + SETTL_CURR_AMT_OFFSET);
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
     * Root Party Id Settlement Unit
     *
     * @return the value
     */
    public long rootPartyIdSettlementUnit() {
        return Codec.getIntLE(buffer, offset + ROOT_PARTY_ID_SETTLEMENT_UNIT_OFFSET) & 0xFFFFFFFFL;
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
     * Order Id Sfx
     *
     * @return the value
     */
    public long orderIdSfx() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_SFX_OFFSET) & 0xFFFFFFFFL;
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
     * Last Qty
     *
     * @return the value
     */
    public int lastQty() {
        return Codec.getIntLE(buffer, offset + LAST_QTY_OFFSET);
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
     * Side Trade Report Id
     *
     * @return the value
     */
    public long sideTradeReportId() {
        return Codec.getIntLE(buffer, offset + SIDE_TRADE_REPORT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Number
     *
     * @return the value
     */
    public long tradeNumber() {
        return Codec.getIntLE(buffer, offset + TRADE_NUMBER_OFFSET) & 0xFFFFFFFFL;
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
     * Settl Date
     *
     * @return the value
     */
    public long settlDate() {
        return Codec.getIntLE(buffer, offset + SETTL_DATE_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", price=").append(price());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", settlCurrAmt=").append(settlCurrAmt());
        builder.append(", settlCurrFxRate=").append(settlCurrFxRate());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", tradeId=").append(tradeId());
        builder.append(", origTradeId=").append(origTradeId());
        builder.append(", rootPartyIdExecutingUnit=").append(rootPartyIdExecutingUnit());
        builder.append(", rootPartyIdSessionId=").append(rootPartyIdSessionId());
        builder.append(", rootPartyIdExecutingTrader=").append(rootPartyIdExecutingTrader());
        builder.append(", rootPartyIdSettlementUnit=").append(rootPartyIdSettlementUnit());
        builder.append(", rootPartyIdClearingUnit=").append(rootPartyIdClearingUnit());
        builder.append(", rootPartyIdContraUnit=").append(rootPartyIdContraUnit());
        builder.append(", rootPartyIdContraSettlementUnit=").append(rootPartyIdContraSettlementUnit());
        builder.append(", orderIdSfx=").append(orderIdSfx());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", sideTradeId=").append(sideTradeId());
        builder.append(", sideTradeReportId=").append(sideTradeReportId());
        builder.append(", tradeNumber=").append(tradeNumber());
        builder.append(", matchDate=").append(matchDate());
        builder.append(", settlDate=").append(settlDate());
        builder.append(", trdMatchId=").append(trdMatchId());
        LastMkt lastMkt = lastMkt();
        if (lastMkt == null) {
            builder.append(", lastMkt=").append(lastMktRaw());
        }
        else {
            builder.append(", lastMkt=").append(lastMkt.name());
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
        DeliveryType deliveryType = deliveryType();
        if (deliveryType == null) {
            builder.append(", deliveryType=").append(deliveryTypeRaw());
        }
        else {
            builder.append(", deliveryType=").append(deliveryType.name());
        }
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        builder.append(", account=").append(account());
        builder.append(", settlCurrency=").append(settlCurrency());
        builder.append(", currency=").append(currency());
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText4=").append(freeText4());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
