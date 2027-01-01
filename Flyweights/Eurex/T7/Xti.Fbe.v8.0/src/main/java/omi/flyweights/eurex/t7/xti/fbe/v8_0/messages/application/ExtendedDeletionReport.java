package omi.flyweights.eurex.t7.xti.fbe.v8_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.ApplId;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.ApplSeqIndicator;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.ExDestinationType;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.ExecInst;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.ExecRestatementReason;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.ExecType;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.LastFragment;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.OrdStatus;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.OrdType;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.Side;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.TimeInForce;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.TradingCapacity;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.TradingSessionSubId;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.Triggered;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.types.TextView;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the ExtendedDeletionReport message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExtendedDeletionReport extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Extended Deletion Report";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 338;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 2;

    /**
     * Where {@link #notificationIn()} starts, from the message's start.
     */
    public static final int NOTIFICATION_IN_OFFSET = 10;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 18;

    /**
     * Where {@link #applSubId()} starts, from the message's start.
     */
    public static final int APPL_SUB_ID_OFFSET = 26;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 30;

    /**
     * Where {@link #applMsgId()} starts, from the message's start.
     */
    public static final int APPL_MSG_ID_OFFSET = 32;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 48;

    /**
     * Where {@link #applResendFlag()} starts, from the message's start.
     */
    public static final int APPL_RESEND_FLAG_OFFSET = 49;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 50;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 58;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 66;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 74;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 82;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 90;

    /**
     * Where {@link #trdRegTsEntryTime()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_ENTRY_TIME_OFFSET = 98;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 106;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 114;

    /**
     * The decimal places of {@link #leavesQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LEAVES_QTY_DECIMALS = 4;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 122;

    /**
     * The decimal places of {@link #cumQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CUM_QTY_DECIMALS = 4;

    /**
     * Where {@link #cxlQty()} starts, from the message's start.
     */
    public static final int CXL_QTY_OFFSET = 130;

    /**
     * The decimal places of {@link #cxlQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CXL_QTY_DECIMALS = 4;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 138;

    /**
     * The decimal places of {@link #orderQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_QTY_DECIMALS = 4;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 146;

    /**
     * The decimal places of {@link #displayQty()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_QTY_DECIMALS = 4;

    /**
     * Where {@link #displayLowQty()} starts, from the message's start.
     */
    public static final int DISPLAY_LOW_QTY_OFFSET = 154;

    /**
     * The decimal places of {@link #displayLowQty()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_LOW_QTY_DECIMALS = 4;

    /**
     * Where {@link #displayHighQty()} starts, from the message's start.
     */
    public static final int DISPLAY_HIGH_QTY_OFFSET = 162;

    /**
     * The decimal places of {@link #displayHighQty()}: its raw integer is the value times ten to this power.
     */
    public static final int DISPLAY_HIGH_QTY_DECIMALS = 4;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 170;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 8;

    /**
     * Where {@link #volumeDiscoveryPrice()} starts, from the message's start.
     */
    public static final int VOLUME_DISCOVERY_PRICE_OFFSET = 178;

    /**
     * The decimal places of {@link #volumeDiscoveryPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLUME_DISCOVERY_PRICE_DECIMALS = 8;

    /**
     * Where {@link #pegOffsetValueAbs()} starts, from the message's start.
     */
    public static final int PEG_OFFSET_VALUE_ABS_OFFSET = 186;

    /**
     * The decimal places of {@link #pegOffsetValueAbs()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_OFFSET_VALUE_ABS_DECIMALS = 8;

    /**
     * Where {@link #pegOffsetValuePct()} starts, from the message's start.
     */
    public static final int PEG_OFFSET_VALUE_PCT_OFFSET = 194;

    /**
     * The decimal places of {@link #pegOffsetValuePct()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_OFFSET_VALUE_PCT_DECIMALS = 4;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 202;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 210;

    /**
     * Where {@link #orderIdSfx()} starts, from the message's start.
     */
    public static final int ORDER_ID_SFX_OFFSET = 214;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 218;

    /**
     * Where {@link #matchInstCrossId()} starts, from the message's start.
     */
    public static final int MATCH_INST_CROSS_ID_OFFSET = 222;

    /**
     * Where {@link #partyIdExecutingUnit()} starts, from the message's start.
     */
    public static final int PARTY_ID_EXECUTING_UNIT_OFFSET = 226;

    /**
     * Where {@link #partyIdSessionId()} starts, from the message's start.
     */
    public static final int PARTY_ID_SESSION_ID_OFFSET = 230;

    /**
     * Where {@link #partyIdExecutingTrader()} starts, from the message's start.
     */
    public static final int PARTY_ID_EXECUTING_TRADER_OFFSET = 234;

    /**
     * Where {@link #partyIdEnteringTrader()} starts, from the message's start.
     */
    public static final int PARTY_ID_ENTERING_TRADER_OFFSET = 238;

    /**
     * Where {@link #execRestatementReason()} starts, from the message's start.
     */
    public static final int EXEC_RESTATEMENT_REASON_OFFSET = 242;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 244;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 245;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 246;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 247;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 248;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 249;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 250;

    /**
     * Where {@link #tradingSessionSubId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_SUB_ID_OFFSET = 251;

    /**
     * Where {@link #applSeqIndicator()} starts, from the message's start.
     */
    public static final int APPL_SEQ_INDICATOR_OFFSET = 252;

    /**
     * Where {@link #exDestinationType()} starts, from the message's start.
     */
    public static final int EX_DESTINATION_TYPE_OFFSET = 253;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 254;

    /**
     * Where {@link #freeText2()} starts, from the message's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 266;

    /**
     * Where {@link #freeText4()} starts, from the message's start.
     */
    public static final int FREE_TEXT_4_OFFSET = 278;

    /**
     * Where {@link #partyEnteringFirm()} starts, from the message's start.
     */
    public static final int PARTY_ENTERING_FIRM_OFFSET = 294;

    /**
     * Where {@link #partyEnteringTrader()} starts, from the message's start.
     */
    public static final int PARTY_ENTERING_TRADER_OFFSET = 299;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 305;

    /**
     * Where {@link #partyExecutingTrader()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_TRADER_OFFSET = 310;

    /**
     * Where {@link #fixClOrdId()} starts, from the message's start.
     */
    public static final int FIX_CL_ORD_ID_OFFSET = 316;

    /**
     * Where {@link #triggered()} starts, from the message's start.
     */
    public static final int TRIGGERED_OFFSET = 336;

    private final UnsafeBuffer applMsgIdView = new UnsafeBuffer(new byte[0]);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText4View = new TextView(16, (byte) ' ', false, true);

    private final TextView partyEnteringFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyEnteringTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView fixClOrdIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExtendedDeletionReport() {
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
     * Trd Reg Ts Time Out
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeOut() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_OUT_OFFSET);
    }

    /**
     * Notification In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long notificationIn() {
        return Codec.getLongLE(buffer, offset + NOTIFICATION_IN_OFFSET);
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
     * Appl Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer applMsgId() {
        applMsgIdView.wrap(buffer, offset + APPL_MSG_ID_OFFSET, 16);
        return applMsgIdView;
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
     * Orig Cl Ord Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long origClOrdId() {
        return Codec.getLongLE(buffer, offset + ORIG_CL_ORD_ID_OFFSET);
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
     * Exec Id
     *
     * @return nanoseconds since the Unix epoch
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * Trd Reg Ts Entry Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsEntryTime() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_ENTRY_TIME_OFFSET);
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
     * Cxl Qty
     *
     * @return the raw integer, the value times ten to the power of CXL_QTY_DECIMALS
     */
    public long cxlQty() {
        return Codec.getLongLE(buffer, offset + CXL_QTY_OFFSET);
    }

    /**
     * Order Qty
     *
     * @return the raw integer, the value times ten to the power of ORDER_QTY_DECIMALS
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Display Qty
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_QTY_DECIMALS
     */
    public long displayQty() {
        return Codec.getLongLE(buffer, offset + DISPLAY_QTY_OFFSET);
    }

    /**
     * Display Low Qty
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_LOW_QTY_DECIMALS
     */
    public long displayLowQty() {
        return Codec.getLongLE(buffer, offset + DISPLAY_LOW_QTY_OFFSET);
    }

    /**
     * Display High Qty
     *
     * @return the raw integer, the value times ten to the power of DISPLAY_HIGH_QTY_DECIMALS
     */
    public long displayHighQty() {
        return Codec.getLongLE(buffer, offset + DISPLAY_HIGH_QTY_OFFSET);
    }

    /**
     * Stop Px
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     */
    public long stopPx() {
        return Codec.getLongLE(buffer, offset + STOP_PX_OFFSET);
    }

    /**
     * Volume Discovery Price
     *
     * @return the raw integer, the value times ten to the power of VOLUME_DISCOVERY_PRICE_DECIMALS
     */
    public long volumeDiscoveryPrice() {
        return Codec.getLongLE(buffer, offset + VOLUME_DISCOVERY_PRICE_OFFSET);
    }

    /**
     * Peg Offset Value Abs
     *
     * @return the raw integer, the value times ten to the power of PEG_OFFSET_VALUE_ABS_DECIMALS
     */
    public long pegOffsetValueAbs() {
        return Codec.getLongLE(buffer, offset + PEG_OFFSET_VALUE_ABS_OFFSET);
    }

    /**
     * Peg Offset Value Pct
     *
     * @return the raw integer, the value times ten to the power of PEG_OFFSET_VALUE_PCT_DECIMALS
     */
    public long pegOffsetValuePct() {
        return Codec.getLongLE(buffer, offset + PEG_OFFSET_VALUE_PCT_OFFSET);
    }

    /**
     * Quote Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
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
     * Order Id Sfx
     *
     * @return the value
     */
    public long orderIdSfx() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_SFX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Expire Date
     *
     * @return the value
     */
    public long expireDate() {
        return Codec.getIntLE(buffer, offset + EXPIRE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Match Inst Cross Id
     *
     * @return the value
     */
    public long matchInstCrossId() {
        return Codec.getIntLE(buffer, offset + MATCH_INST_CROSS_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Id Executing Unit
     *
     * @return the value
     */
    public long partyIdExecutingUnit() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_EXECUTING_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Id Session Id
     *
     * @return the value
     */
    public long partyIdSessionId() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Id Executing Trader
     *
     * @return the value
     */
    public long partyIdExecutingTrader() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_EXECUTING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Id Entering Trader
     *
     * @return the value
     */
    public long partyIdEnteringTrader() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_ENTERING_TRADER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Exec Restatement Reason
     *
     * @return the value, or null when the protocol declares none for {@link #execRestatementReasonRaw()}
     */
    public ExecRestatementReason execRestatementReason() {
        return ExecRestatementReason.get(execRestatementReasonRaw());
    }

    /**
     * Exec Restatement Reason
     *
     * @return the value as it was sent
     */
    public int execRestatementReasonRaw() {
        return Codec.getShortLE(buffer, offset + EXEC_RESTATEMENT_REASON_OFFSET) & 0xFFFF;
    }

    /**
     * Ord Status
     *
     * @return the value, or null when the protocol declares none for {@link #ordStatusRaw()}
     */
    public OrdStatus ordStatus() {
        return OrdStatus.get(ordStatusRaw());
    }

    /**
     * Ord Status
     *
     * @return the value as it was sent
     */
    public char ordStatusRaw() {
        return (char) (buffer.getByte(offset + ORD_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Exec Type
     *
     * @return the value, or null when the protocol declares none for {@link #execTypeRaw()}
     */
    public ExecType execType() {
        return ExecType.get(execTypeRaw());
    }

    /**
     * Exec Type
     *
     * @return the value as it was sent
     */
    public char execTypeRaw() {
        return (char) (buffer.getByte(offset + EXEC_TYPE_OFFSET) & 0xFF);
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
     * Time In Force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time In Force
     *
     * @return the value as it was sent
     */
    public short timeInForceRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Exec Inst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * Exec Inst
     *
     * @return the value as it was sent
     */
    public short execInstRaw() {
        return (short) (buffer.getByte(offset + EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * Trading Session Sub Id
     *
     * @return the value, or null when the protocol declares none for {@link #tradingSessionSubIdRaw()}
     */
    public TradingSessionSubId tradingSessionSubId() {
        return TradingSessionSubId.get(tradingSessionSubIdRaw());
    }

    /**
     * Trading Session Sub Id
     *
     * @return the value as it was sent
     */
    public short tradingSessionSubIdRaw() {
        return (short) (buffer.getByte(offset + TRADING_SESSION_SUB_ID_OFFSET) & 0xFF);
    }

    /**
     * Appl Seq Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #applSeqIndicatorRaw()}
     */
    public ApplSeqIndicator applSeqIndicator() {
        return ApplSeqIndicator.get(applSeqIndicatorRaw());
    }

    /**
     * Appl Seq Indicator
     *
     * @return the value as it was sent
     */
    public short applSeqIndicatorRaw() {
        return (short) (buffer.getByte(offset + APPL_SEQ_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Ex Destination Type
     *
     * @return the value, or null when the protocol declares none for {@link #exDestinationTypeRaw()}
     */
    public ExDestinationType exDestinationType() {
        return ExDestinationType.get(exDestinationTypeRaw());
    }

    /**
     * Ex Destination Type
     *
     * @return the value as it was sent
     */
    public short exDestinationTypeRaw() {
        return (short) (buffer.getByte(offset + EX_DESTINATION_TYPE_OFFSET) & 0xFF);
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
     * Party Entering Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyEnteringFirm() {
        return partyEnteringFirmView.wrap(buffer, offset + PARTY_ENTERING_FIRM_OFFSET);
    }

    /**
     * Party Entering Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyEnteringFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_ENTERING_FIRM_OFFSET);
    }

    /**
     * Party Entering Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyEnteringTrader() {
        return partyEnteringTraderView.wrap(buffer, offset + PARTY_ENTERING_TRADER_OFFSET);
    }

    /**
     * Party Entering Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyEnteringTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PARTY_ENTERING_TRADER_OFFSET);
    }

    /**
     * Party Executing Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingFirm() {
        return partyExecutingFirmView.wrap(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Party Executing Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_EXECUTING_FIRM_OFFSET);
    }

    /**
     * Party Executing Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyExecutingTrader() {
        return partyExecutingTraderView.wrap(buffer, offset + PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Party Executing Trader
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyExecutingTraderRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PARTY_EXECUTING_TRADER_OFFSET);
    }

    /**
     * Fix Cl Ord Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fixClOrdId() {
        return fixClOrdIdView.wrap(buffer, offset + FIX_CL_ORD_ID_OFFSET);
    }

    /**
     * Triggered
     *
     * @return the value, or null when the protocol declares none for {@link #triggeredRaw()}
     */
    public Triggered triggered() {
        return Triggered.get(triggeredRaw());
    }

    /**
     * Triggered
     *
     * @return the value as it was sent
     */
    public short triggeredRaw() {
        return (short) (buffer.getByte(offset + TRIGGERED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trdRegTsTimeOut=").append(trdRegTsTimeOut());
        builder.append(", notificationIn=").append(notificationIn());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", applSubId=").append(applSubId());
        builder.append(", partitionId=").append(partitionId());
        builder.append(", applMsgId=");
        Codec.appendHex(builder, buffer, offset + APPL_MSG_ID_OFFSET, 16);
        ApplId applId = applId();
        if (applId == null) {
            builder.append(", applId=").append(applIdRaw());
        }
        else {
            builder.append(", applId=").append(applId.name());
        }
        ApplResendFlag applResendFlag = applResendFlag();
        if (applResendFlag == null) {
            builder.append(", applResendFlag=").append(applResendFlagRaw());
        }
        else {
            builder.append(", applResendFlag=").append(applResendFlag.name());
        }
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", origClOrdId=").append(Long.toUnsignedString(origClOrdId()));
        builder.append(", securityId=").append(securityId());
        builder.append(", execId=").append(execId());
        builder.append(", trdRegTsEntryTime=").append(trdRegTsEntryTime());
        builder.append(", price=").append(price());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", cxlQty=").append(cxlQty());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", displayQty=").append(displayQty());
        builder.append(", displayLowQty=").append(displayLowQty());
        builder.append(", displayHighQty=").append(displayHighQty());
        builder.append(", stopPx=").append(stopPx());
        builder.append(", volumeDiscoveryPrice=").append(volumeDiscoveryPrice());
        builder.append(", pegOffsetValueAbs=").append(pegOffsetValueAbs());
        builder.append(", pegOffsetValuePct=").append(pegOffsetValuePct());
        builder.append(", quoteId=").append(Long.toUnsignedString(quoteId()));
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", orderIdSfx=").append(orderIdSfx());
        builder.append(", expireDate=").append(expireDate());
        builder.append(", matchInstCrossId=").append(matchInstCrossId());
        builder.append(", partyIdExecutingUnit=").append(partyIdExecutingUnit());
        builder.append(", partyIdSessionId=").append(partyIdSessionId());
        builder.append(", partyIdExecutingTrader=").append(partyIdExecutingTrader());
        builder.append(", partyIdEnteringTrader=").append(partyIdEnteringTrader());
        ExecRestatementReason execRestatementReason = execRestatementReason();
        if (execRestatementReason == null) {
            builder.append(", execRestatementReason=").append(execRestatementReasonRaw());
        }
        else {
            builder.append(", execRestatementReason=").append(execRestatementReason.name());
        }
        OrdStatus ordStatus = ordStatus();
        if (ordStatus == null) {
            builder.append(", ordStatus=").append(ordStatusRaw());
        }
        else {
            builder.append(", ordStatus=").append(ordStatus.name());
        }
        ExecType execType = execType();
        if (execType == null) {
            builder.append(", execType=").append(execTypeRaw());
        }
        else {
            builder.append(", execType=").append(execType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
        }
        TradingSessionSubId tradingSessionSubId = tradingSessionSubId();
        if (tradingSessionSubId == null) {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubIdRaw());
        }
        else {
            builder.append(", tradingSessionSubId=").append(tradingSessionSubId.name());
        }
        ApplSeqIndicator applSeqIndicator = applSeqIndicator();
        if (applSeqIndicator == null) {
            builder.append(", applSeqIndicator=").append(applSeqIndicatorRaw());
        }
        else {
            builder.append(", applSeqIndicator=").append(applSeqIndicator.name());
        }
        ExDestinationType exDestinationType = exDestinationType();
        if (exDestinationType == null) {
            builder.append(", exDestinationType=").append(exDestinationTypeRaw());
        }
        else {
            builder.append(", exDestinationType=").append(exDestinationType.name());
        }
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText4=").append(freeText4());
        builder.append(", partyEnteringFirm=").append(partyEnteringFirm());
        builder.append(", partyEnteringTrader=").append(partyEnteringTrader());
        builder.append(", partyExecutingFirm=").append(partyExecutingFirm());
        builder.append(", partyExecutingTrader=").append(partyExecutingTrader());
        builder.append(", fixClOrdId=").append(fixClOrdId());
        Triggered triggered = triggered();
        if (triggered == null) {
            builder.append(", triggered=").append(triggeredRaw());
        }
        else {
            builder.append(", triggered=").append(triggered.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
