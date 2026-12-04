package omi.flyweights.eurex.t7.edci.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.ApplId;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.ApplSeqIndicator;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.CrossMatchInstruction;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.CrossedIndicator;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.CustOrderHandlingInst;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.ExecInst;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.ExecType;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.ExecutingTraderQualifier;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.LastFragment;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.MatchType;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.OrdStatus;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.OrdType;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.OrderOrigination;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.PartyIdInvestmentDecisionMakerQualifier;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.ProductComplex;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.SelfMatchPreventionInstruction;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.Side;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.TimeInForce;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.TradingCapacity;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.TradingSessionSubId;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.enums.Triggered;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.groups.FillsGrpCompEntry;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.groups.FillsGrpCompList;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.Message;
import omi.flyweights.eurex.t7.edci.fbe.v15_0.types.TextView;

/**
 * Represents the OrderExecReportBroadcast message from the Edci protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecReportBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Exec Report Broadcast";

    /**
     * The least length of the message in bytes, with no Fills Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 282;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 2;

    /**
     * Where {@link #applSeqNum()} starts, from the message's start.
     */
    public static final int APPL_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #partyIdExecutingUnit()} starts, from the message's start.
     */
    public static final int PARTY_ID_EXECUTING_UNIT_OFFSET = 18;

    /**
     * Where {@link #partyIdGroup()} starts, from the message's start.
     */
    public static final int PARTY_ID_GROUP_OFFSET = 22;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 26;

    /**
     * Where {@link #applResendFlag()} starts, from the message's start.
     */
    public static final int APPL_RESEND_FLAG_OFFSET = 28;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 29;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 30;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 34;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 42;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 50;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 58;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 66;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 74;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 82;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 8;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 90;

    /**
     * The decimal places of {@link #leavesQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LEAVES_QTY_DECIMALS = 4;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 98;

    /**
     * The decimal places of {@link #cumQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CUM_QTY_DECIMALS = 4;

    /**
     * Where {@link #cxlQty()} starts, from the message's start.
     */
    public static final int CXL_QTY_OFFSET = 106;

    /**
     * The decimal places of {@link #cxlQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CXL_QTY_DECIMALS = 4;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 114;

    /**
     * The decimal places of {@link #orderQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_QTY_DECIMALS = 4;

    /**
     * Where {@link #partyIdClientId()} starts, from the message's start.
     */
    public static final int PARTY_ID_CLIENT_ID_OFFSET = 122;

    /**
     * Where {@link #partyIdInvestmentDecisionMaker()} starts, from the message's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET = 130;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 138;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 146;

    /**
     * Where {@link #matchInstCrossId()} starts, from the message's start.
     */
    public static final int MATCH_INST_CROSS_ID_OFFSET = 150;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 154;

    /**
     * Where {@link #partyIdSessionId()} starts, from the message's start.
     */
    public static final int PARTY_ID_SESSION_ID_OFFSET = 158;

    /**
     * Where {@link #partyIdExecutingTrader()} starts, from the message's start.
     */
    public static final int PARTY_ID_EXECUTING_TRADER_OFFSET = 162;

    /**
     * Where {@link #productComplex()} starts, from the message's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 166;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 167;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 168;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 169;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 170;

    /**
     * Where {@link #matchType()} starts, from the message's start.
     */
    public static final int MATCH_TYPE_OFFSET = 171;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 172;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 173;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 174;

    /**
     * Where {@link #triggered()} starts, from the message's start.
     */
    public static final int TRIGGERED_OFFSET = 175;

    /**
     * Where {@link #tradingSessionSubId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_SUB_ID_OFFSET = 176;

    /**
     * Where {@link #applSeqIndicator()} starts, from the message's start.
     */
    public static final int APPL_SEQ_INDICATOR_OFFSET = 177;

    /**
     * Where {@link #selfMatchPreventionInstruction()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_INSTRUCTION_OFFSET = 178;

    /**
     * Where {@link #crossMatchInstruction()} starts, from the message's start.
     */
    public static final int CROSS_MATCH_INSTRUCTION_OFFSET = 179;

    /**
     * Where {@link #partyIdInvestmentDecisionMakerQualifier()} starts, from the message's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 180;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 181;

    /**
     * Where {@link #noFills()} starts, from the message's start.
     */
    public static final int NO_FILLS_OFFSET = 182;

    /**
     * Where {@link #crossedIndicator()} starts, from the message's start.
     */
    public static final int CROSSED_INDICATOR_OFFSET = 183;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the message's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 184;

    /**
     * Where {@link #orderOrigination()} starts, from the message's start.
     */
    public static final int ORDER_ORIGINATION_OFFSET = 185;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 186;

    /**
     * Where {@link #freeText2()} starts, from the message's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 198;

    /**
     * Where {@link #freeText3()} starts, from the message's start.
     */
    public static final int FREE_TEXT_3_OFFSET = 210;

    /**
     * Where {@link #fixClOrdId()} starts, from the message's start.
     */
    public static final int FIX_CL_ORD_ID_OFFSET = 222;

    /**
     * Where {@link #fixOrigClOrdId()} starts, from the message's start.
     */
    public static final int FIX_ORIG_CL_ORD_ID_OFFSET = 242;

    /**
     * Where {@link #partyEndClientIdentification()} starts, from the message's start.
     */
    public static final int PARTY_END_CLIENT_IDENTIFICATION_OFFSET = 262;

    /**
     * Where {@link #fillsGrpComp()} starts, from the message's start.
     */
    public static final int FILLS_GRP_COMP_OFFSET = 282;

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText3View = new TextView(12, (byte) ' ', false, true);

    private final TextView fixClOrdIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView fixOrigClOrdIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView partyEndClientIdentificationView = new TextView(20, (byte) ' ', false, true);

    private final FillsGrpCompList fillsGrpCompList = new FillsGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecReportBroadcast() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Fills Grp Comp entries as {@link #noFills()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = FILLS_GRP_COMP_OFFSET + (long) noFills() * FillsGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Party Id Executing Unit
     *
     * @return the value
     */
    public long partyIdExecutingUnit() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_EXECUTING_UNIT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Id Group
     *
     * @return the value
     */
    public long partyIdGroup() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_GROUP_OFFSET) & 0xFFFFFFFFL;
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
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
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
     * Party Id Client Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyIdClientId() {
        return Codec.getLongLE(buffer, offset + PARTY_ID_CLIENT_ID_OFFSET);
    }

    /**
     * Party Id Investment Decision Maker
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyIdInvestmentDecisionMaker() {
        return Codec.getLongLE(buffer, offset + PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET);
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
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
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
     * Expire Date
     *
     * @return the value
     */
    public long expireDate() {
        return Codec.getIntLE(buffer, offset + EXPIRE_DATE_OFFSET) & 0xFFFFFFFFL;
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
     * Self Match Prevention Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #selfMatchPreventionInstructionRaw()}
     */
    public SelfMatchPreventionInstruction selfMatchPreventionInstruction() {
        return SelfMatchPreventionInstruction.get(selfMatchPreventionInstructionRaw());
    }

    /**
     * Self Match Prevention Instruction
     *
     * @return the value as it was sent
     */
    public short selfMatchPreventionInstructionRaw() {
        return (short) (buffer.getByte(offset + SELF_MATCH_PREVENTION_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Cross Match Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #crossMatchInstructionRaw()}
     */
    public CrossMatchInstruction crossMatchInstruction() {
        return CrossMatchInstruction.get(crossMatchInstructionRaw());
    }

    /**
     * Cross Match Instruction
     *
     * @return the value as it was sent
     */
    public short crossMatchInstructionRaw() {
        return (short) (buffer.getByte(offset + CROSS_MATCH_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Party Id Investment Decision Maker Qualifier
     *
     * @return the value, or null when the protocol declares none for {@link #partyIdInvestmentDecisionMakerQualifierRaw()}
     */
    public PartyIdInvestmentDecisionMakerQualifier partyIdInvestmentDecisionMakerQualifier() {
        return PartyIdInvestmentDecisionMakerQualifier.get(partyIdInvestmentDecisionMakerQualifierRaw());
    }

    /**
     * Party Id Investment Decision Maker Qualifier
     *
     * @return the value as it was sent
     */
    public short partyIdInvestmentDecisionMakerQualifierRaw() {
        return (short) (buffer.getByte(offset + PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET) & 0xFF);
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
     * No Fills
     *
     * @return the value
     */
    public short noFills() {
        return (short) (buffer.getByte(offset + NO_FILLS_OFFSET) & 0xFF);
    }

    /**
     * Crossed Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #crossedIndicatorRaw()}
     */
    public CrossedIndicator crossedIndicator() {
        return CrossedIndicator.get(crossedIndicatorRaw());
    }

    /**
     * Crossed Indicator
     *
     * @return the value as it was sent
     */
    public short crossedIndicatorRaw() {
        return (short) (buffer.getByte(offset + CROSSED_INDICATOR_OFFSET) & 0xFF);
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
     * Fix Orig Cl Ord Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fixOrigClOrdId() {
        return fixOrigClOrdIdView.wrap(buffer, offset + FIX_ORIG_CL_ORD_ID_OFFSET);
    }

    /**
     * Party End Client Identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyEndClientIdentification() {
        return partyEndClientIdentificationView.wrap(buffer, offset + PARTY_END_CLIENT_IDENTIFICATION_OFFSET);
    }

    /**
     * Fills Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noFills()} counts
     */
    public FillsGrpCompList fillsGrpComp() {
        return fillsGrpCompList.wrap(buffer, offset + FILLS_GRP_COMP_OFFSET, (int) noFills());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sendingTime=").append(sendingTime());
        builder.append(", applSeqNum=").append(Long.toUnsignedString(applSeqNum()));
        builder.append(", partyIdExecutingUnit=").append(partyIdExecutingUnit());
        builder.append(", partyIdGroup=").append(partyIdGroup());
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
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", origClOrdId=").append(Long.toUnsignedString(origClOrdId()));
        builder.append(", securityId=").append(securityId());
        builder.append(", execId=").append(execId());
        builder.append(", price=").append(price());
        builder.append(", stopPx=").append(stopPx());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", cxlQty=").append(cxlQty());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", partyIdClientId=").append(Long.toUnsignedString(partyIdClientId()));
        builder.append(", partyIdInvestmentDecisionMaker=").append(Long.toUnsignedString(partyIdInvestmentDecisionMaker()));
        builder.append(", executingTrader=").append(Long.toUnsignedString(executingTrader()));
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", matchInstCrossId=").append(matchInstCrossId());
        builder.append(", expireDate=").append(expireDate());
        builder.append(", partyIdSessionId=").append(partyIdSessionId());
        builder.append(", partyIdExecutingTrader=").append(partyIdExecutingTrader());
        ProductComplex productComplex = productComplex();
        if (productComplex == null) {
            builder.append(", productComplex=").append(productComplexRaw());
        }
        else {
            builder.append(", productComplex=").append(productComplex.name());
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
        MatchType matchType = matchType();
        if (matchType == null) {
            builder.append(", matchType=").append(matchTypeRaw());
        }
        else {
            builder.append(", matchType=").append(matchType.name());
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
        Triggered triggered = triggered();
        if (triggered == null) {
            builder.append(", triggered=").append(triggeredRaw());
        }
        else {
            builder.append(", triggered=").append(triggered.name());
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
        SelfMatchPreventionInstruction selfMatchPreventionInstruction = selfMatchPreventionInstruction();
        if (selfMatchPreventionInstruction == null) {
            builder.append(", selfMatchPreventionInstruction=").append(selfMatchPreventionInstructionRaw());
        }
        else {
            builder.append(", selfMatchPreventionInstruction=").append(selfMatchPreventionInstruction.name());
        }
        CrossMatchInstruction crossMatchInstruction = crossMatchInstruction();
        if (crossMatchInstruction == null) {
            builder.append(", crossMatchInstruction=").append(crossMatchInstructionRaw());
        }
        else {
            builder.append(", crossMatchInstruction=").append(crossMatchInstruction.name());
        }
        PartyIdInvestmentDecisionMakerQualifier partyIdInvestmentDecisionMakerQualifier = partyIdInvestmentDecisionMakerQualifier();
        if (partyIdInvestmentDecisionMakerQualifier == null) {
            builder.append(", partyIdInvestmentDecisionMakerQualifier=").append(partyIdInvestmentDecisionMakerQualifierRaw());
        }
        else {
            builder.append(", partyIdInvestmentDecisionMakerQualifier=").append(partyIdInvestmentDecisionMakerQualifier.name());
        }
        ExecutingTraderQualifier executingTraderQualifier = executingTraderQualifier();
        if (executingTraderQualifier == null) {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifierRaw());
        }
        else {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifier.name());
        }
        builder.append(", noFills=").append(noFills());
        CrossedIndicator crossedIndicator = crossedIndicator();
        if (crossedIndicator == null) {
            builder.append(", crossedIndicator=").append(crossedIndicatorRaw());
        }
        else {
            builder.append(", crossedIndicator=").append(crossedIndicator.name());
        }
        CustOrderHandlingInst custOrderHandlingInst = custOrderHandlingInst();
        if (custOrderHandlingInst == null) {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInstRaw());
        }
        else {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst.name());
        }
        OrderOrigination orderOrigination = orderOrigination();
        if (orderOrigination == null) {
            builder.append(", orderOrigination=").append(orderOriginationRaw());
        }
        else {
            builder.append(", orderOrigination=").append(orderOrigination.name());
        }
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText3=").append(freeText3());
        builder.append(", fixClOrdId=").append(fixClOrdId());
        builder.append(", fixOrigClOrdId=").append(fixOrigClOrdId());
        builder.append(", partyEndClientIdentification=").append(partyEndClientIdentification());
        builder.append(", fillsGrpComp=[");
        FillsGrpCompList entries = fillsGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
