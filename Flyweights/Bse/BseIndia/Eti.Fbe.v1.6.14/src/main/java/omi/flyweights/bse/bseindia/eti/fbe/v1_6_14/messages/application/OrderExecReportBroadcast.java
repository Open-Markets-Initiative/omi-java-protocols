package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.messages.application;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.AccountType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplId;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplResendFlag;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ApplSeqIndicator;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ExecInst;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ExecRestatementReason;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ExecType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.LastFragment;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.OrdStatus;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.OrdType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.PartyIdEnteringFirm;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ProductComplex;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.Side;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.StpcFlag;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.TimeInForce;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.Triggered;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.FillsGrpCompEntry;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.FillsGrpCompList;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.InstrmntLegExecGrpCompEntry;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.InstrmntLegExecGrpCompList;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.LegOrdGrpCompEntry;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups.LegOrdGrpCompList;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Message;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.TextView;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the OrderExecReportBroadcast message from the Eti protocol.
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
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 346;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 2;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 10;

    /**
     * Where {@link #applSubId()} starts, from the message's start.
     */
    public static final int APPL_SUB_ID_OFFSET = 18;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 22;

    /**
     * Where {@link #applMsgId()} starts, from the message's start.
     */
    public static final int APPL_MSG_ID_OFFSET = 24;

    /**
     * Where {@link #applId()} starts, from the message's start.
     */
    public static final int APPL_ID_OFFSET = 40;

    /**
     * Where {@link #applResendFlag()} starts, from the message's start.
     */
    public static final int APPL_RESEND_FLAG_OFFSET = 41;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 42;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 50;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 58;

    /**
     * Where {@link #origClOrdId()} starts, from the message's start.
     */
    public static final int ORIG_CL_ORD_ID_OFFSET = 66;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 74;

    /**
     * Where {@link #maxPricePercentage()} starts, from the message's start.
     */
    public static final int MAX_PRICE_PERCENTAGE_OFFSET = 82;

    /**
     * The decimal places of {@link #maxPricePercentage()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_PERCENTAGE_DECIMALS = 8;

    /**
     * Where {@link #senderLocationId()} starts, from the message's start.
     */
    public static final int SENDER_LOCATION_ID_OFFSET = 90;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 98;

    /**
     * Where {@link #trdRegTsEntryTime()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_ENTRY_TIME_OFFSET = 106;

    /**
     * Where {@link #trdRegTsTimePriority()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_PRIORITY_OFFSET = 114;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 122;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 130;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 8;

    /**
     * Where {@link #underlyingDirtyPrice()} starts, from the message's start.
     */
    public static final int UNDERLYING_DIRTY_PRICE_OFFSET = 138;

    /**
     * The decimal places of {@link #underlyingDirtyPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_DIRTY_PRICE_DECIMALS = 8;

    /**
     * Where {@link #yield()} starts, from the message's start.
     */
    public static final int YIELD_OFFSET = 146;

    /**
     * The decimal places of {@link #yield()}: its raw integer is the value times ten to this power.
     */
    public static final int YIELD_DECIMALS = 8;

    /**
     * Where {@link #activityTime()} starts, from the message's start.
     */
    public static final int ACTIVITY_TIME_OFFSET = 154;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 174;

    /**
     * Where {@link #messageTag()} starts, from the message's start.
     */
    public static final int MESSAGE_TAG_OFFSET = 178;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 182;

    /**
     * Where {@link #maxShow()} starts, from the message's start.
     */
    public static final int MAX_SHOW_OFFSET = 186;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 190;

    /**
     * Where {@link #cxlQty()} starts, from the message's start.
     */
    public static final int CXL_QTY_OFFSET = 194;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 198;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 202;

    /**
     * Where {@link #partyIdExecutingUnit()} starts, from the message's start.
     */
    public static final int PARTY_ID_EXECUTING_UNIT_OFFSET = 206;

    /**
     * Where {@link #partyIdSessionId()} starts, from the message's start.
     */
    public static final int PARTY_ID_SESSION_ID_OFFSET = 210;

    /**
     * Where {@link #partyIdExecutingTrader()} starts, from the message's start.
     */
    public static final int PARTY_ID_EXECUTING_TRADER_OFFSET = 214;

    /**
     * Where {@link #partyIdEnteringTrader()} starts, from the message's start.
     */
    public static final int PARTY_ID_ENTERING_TRADER_OFFSET = 218;

    /**
     * Where {@link #noLegExecs()} starts, from the message's start.
     */
    public static final int NO_LEG_EXECS_OFFSET = 224;

    /**
     * Where {@link #execRestatementReason()} starts, from the message's start.
     */
    public static final int EXEC_RESTATEMENT_REASON_OFFSET = 226;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 228;

    /**
     * Where {@link #partyIdEnteringFirm()} starts, from the message's start.
     */
    public static final int PARTY_ID_ENTERING_FIRM_OFFSET = 229;

    /**
     * Where {@link #productComplex()} starts, from the message's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 230;

    /**
     * Where {@link #ordStatus()} starts, from the message's start.
     */
    public static final int ORD_STATUS_OFFSET = 231;

    /**
     * Where {@link #execType()} starts, from the message's start.
     */
    public static final int EXEC_TYPE_OFFSET = 232;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 233;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 234;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 235;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 236;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 237;

    /**
     * Where {@link #tradingSessionSubId()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_SUB_ID_OFFSET = 238;

    /**
     * Where {@link #applSeqIndicator()} starts, from the message's start.
     */
    public static final int APPL_SEQ_INDICATOR_OFFSET = 239;

    /**
     * Where {@link #stpcFlag()} starts, from the message's start.
     */
    public static final int STPC_FLAG_OFFSET = 240;

    /**
     * Where {@link #rolloverFlag()} starts, from the message's start.
     */
    public static final int ROLLOVER_FLAG_OFFSET = 241;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 242;

    /**
     * Where {@link #positionEffect()} starts, from the message's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 244;

    /**
     * Where {@link #partyIdTakeUpTradingFirm()} starts, from the message's start.
     */
    public static final int PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET = 245;

    /**
     * Where {@link #partyIdOrderOriginationFirm()} starts, from the message's start.
     */
    public static final int PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET = 250;

    /**
     * Where {@link #partyIdBeneficiary()} starts, from the message's start.
     */
    public static final int PARTY_ID_BENEFICIARY_OFFSET = 257;

    /**
     * Where {@link #partyIdLocationId()} starts, from the message's start.
     */
    public static final int PARTY_ID_LOCATION_ID_OFFSET = 266;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the message's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 268;

    /**
     * Where {@link #regulatoryText()} starts, from the message's start.
     */
    public static final int REGULATORY_TEXT_OFFSET = 269;

    /**
     * Where {@link #algoId()} starts, from the message's start.
     */
    public static final int ALGO_ID_OFFSET = 289;

    /**
     * Where {@link #clientCode()} starts, from the message's start.
     */
    public static final int CLIENT_CODE_OFFSET = 305;

    /**
     * Where {@link #cpCode()} starts, from the message's start.
     */
    public static final int CP_CODE_OFFSET = 317;

    /**
     * Where {@link #freeText()} starts, from the message's start.
     */
    public static final int FREE_TEXT_OFFSET = 329;

    /**
     * Where {@link #noFills()} starts, from the message's start.
     */
    public static final int NO_FILLS_OFFSET = 341;

    /**
     * Where {@link #noLegs()} starts, from the message's start.
     */
    public static final int NO_LEGS_OFFSET = 342;

    /**
     * Where {@link #triggered()} starts, from the message's start.
     */
    public static final int TRIGGERED_OFFSET = 343;

    /**
     * Where {@link #legOrdGrpComp()} starts, from the message's start.
     */
    public static final int LEG_ORD_GRP_COMP_OFFSET = 346;

    private final UnsafeBuffer applMsgIdView = new UnsafeBuffer(new byte[0]);

    private final TextView accountView = new TextView(2, (byte) ' ', false, true);

    private final TextView partyIdTakeUpTradingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyIdOrderOriginationFirmView = new TextView(7, (byte) ' ', false, true);

    private final TextView partyIdBeneficiaryView = new TextView(9, (byte) ' ', false, true);

    private final TextView partyIdLocationIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView regulatoryTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView algoIdView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clientCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView cpCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView freeTextView = new TextView(12, (byte) ' ', false, true);

    private final LegOrdGrpCompList legOrdGrpCompList = new LegOrdGrpCompList();

    private final FillsGrpCompList fillsGrpCompList = new FillsGrpCompList();

    private final InstrmntLegExecGrpCompList instrmntLegExecGrpCompList = new InstrmntLegExecGrpCompList();

    private int legOrdGrpCompStart;

    private int legOrdGrpCompCount;

    private int legOrdGrpCompStride;

    private int legOrdGrpCompEnd;

    private int fillsGrpCompStart;

    private int fillsGrpCompCount;

    private int fillsGrpCompStride;

    private int fillsGrpCompEnd;

    private int instrmntLegExecGrpCompStart;

    private int instrmntLegExecGrpCompCount;

    private int instrmntLegExecGrpCompStride;

    private int instrmntLegExecGrpCompEnd;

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

        at = LEG_ORD_GRP_COMP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = noLegs();
        stride = LegOrdGrpCompEntry.BYTE_LENGTH;
        legOrdGrpCompStart = (int) at;
        legOrdGrpCompCount = (int) count;
        legOrdGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        legOrdGrpCompEnd = (int) at;

        at = legOrdGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noFills();
        stride = FillsGrpCompEntry.BYTE_LENGTH;
        fillsGrpCompStart = (int) at;
        fillsGrpCompCount = (int) count;
        fillsGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        fillsGrpCompEnd = (int) at;

        at = fillsGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noLegExecs();
        stride = InstrmntLegExecGrpCompEntry.BYTE_LENGTH;
        instrmntLegExecGrpCompStart = (int) at;
        instrmntLegExecGrpCompCount = (int) count;
        instrmntLegExecGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        instrmntLegExecGrpCompEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Max Price Percentage
     *
     * @return the raw integer, the value times ten to the power of MAX_PRICE_PERCENTAGE_DECIMALS
     */
    public long maxPricePercentage() {
        return Codec.getLongLE(buffer, offset + MAX_PRICE_PERCENTAGE_OFFSET);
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
     * Trd Reg Ts Time Priority
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimePriority() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_PRIORITY_OFFSET);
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
     * Underlying Dirty Price
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_DIRTY_PRICE_DECIMALS
     */
    public long underlyingDirtyPrice() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_DIRTY_PRICE_OFFSET);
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
     * Activity Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long activityTime() {
        return Codec.getLongLE(buffer, offset + ACTIVITY_TIME_OFFSET);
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
     * Message Tag
     *
     * @return the value
     */
    public int messageTag() {
        return Codec.getIntLE(buffer, offset + MESSAGE_TAG_OFFSET);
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
     * Max Show
     *
     * @return the value
     */
    public int maxShow() {
        return Codec.getIntLE(buffer, offset + MAX_SHOW_OFFSET);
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
     * Cxl Qty
     *
     * @return the value
     */
    public int cxlQty() {
        return Codec.getIntLE(buffer, offset + CXL_QTY_OFFSET);
    }

    /**
     * Order Qty
     *
     * @return the value
     */
    public int orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET);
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
     * No Leg Execs
     *
     * @return the value
     */
    public int noLegExecs() {
        return Codec.getShortLE(buffer, offset + NO_LEG_EXECS_OFFSET) & 0xFFFF;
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
     * Party Id Entering Firm
     *
     * @return the value, or null when the protocol declares none for {@link #partyIdEnteringFirmRaw()}
     */
    public PartyIdEnteringFirm partyIdEnteringFirm() {
        return PartyIdEnteringFirm.get(partyIdEnteringFirmRaw());
    }

    /**
     * Party Id Entering Firm
     *
     * @return the value as it was sent
     */
    public short partyIdEnteringFirmRaw() {
        return (short) (buffer.getByte(offset + PARTY_ID_ENTERING_FIRM_OFFSET) & 0xFF);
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
     * Trading Capacity
     *
     * @return the value
     */
    public short tradingCapacity() {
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
     * @return the value
     */
    public short tradingSessionSubId() {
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
     * Stpc Flag
     *
     * @return the value, or null when the protocol declares none for {@link #stpcFlagRaw()}
     */
    public StpcFlag stpcFlag() {
        return StpcFlag.get(stpcFlagRaw());
    }

    /**
     * Stpc Flag
     *
     * @return the value as it was sent
     */
    public short stpcFlagRaw() {
        return (short) (buffer.getByte(offset + STPC_FLAG_OFFSET) & 0xFF);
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
     * Party Id Take Up Trading Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdTakeUpTradingFirm() {
        return partyIdTakeUpTradingFirmView.wrap(buffer, offset + PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET);
    }

    /**
     * Party Id Take Up Trading Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyIdTakeUpTradingFirmRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET);
    }

    /**
     * Party Id Order Origination Firm
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdOrderOriginationFirm() {
        return partyIdOrderOriginationFirmView.wrap(buffer, offset + PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET);
    }

    /**
     * Party Id Order Origination Firm
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyIdOrderOriginationFirmRaw() {
        return Codec.getUnsigned7BE(buffer, offset + PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET);
    }

    /**
     * Party Id Beneficiary
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdBeneficiary() {
        return partyIdBeneficiaryView.wrap(buffer, offset + PARTY_ID_BENEFICIARY_OFFSET);
    }

    /**
     * Party Id Location Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdLocationId() {
        return partyIdLocationIdView.wrap(buffer, offset + PARTY_ID_LOCATION_ID_OFFSET);
    }

    /**
     * Party Id Location Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyIdLocationIdRaw() {
        return (Codec.getShortBE(buffer, offset + PARTY_ID_LOCATION_ID_OFFSET) & 0xFFFFL);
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
     * Regulatory Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView regulatoryText() {
        return regulatoryTextView.wrap(buffer, offset + REGULATORY_TEXT_OFFSET);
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
     * No Fills
     *
     * @return the value
     */
    public short noFills() {
        return (short) (buffer.getByte(offset + NO_FILLS_OFFSET) & 0xFF);
    }

    /**
     * No Legs
     *
     * @return the value
     */
    public short noLegs() {
        return (short) (buffer.getByte(offset + NO_LEGS_OFFSET) & 0xFF);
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
     * Leg Ord Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noLegs()} counts
     */
    public LegOrdGrpCompList legOrdGrpComp() {
        return legOrdGrpCompList.wrap(buffer, offset + legOrdGrpCompStart, legOrdGrpCompCount);
    }

    /**
     * Fills Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noFills()} counts
     */
    public FillsGrpCompList fillsGrpComp() {
        return fillsGrpCompList.wrap(buffer, offset + fillsGrpCompStart, fillsGrpCompCount);
    }

    /**
     * Instrmnt Leg Exec Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noLegExecs()} counts
     */
    public InstrmntLegExecGrpCompList instrmntLegExecGrpComp() {
        return instrmntLegExecGrpCompList.wrap(buffer, offset + instrmntLegExecGrpCompStart, instrmntLegExecGrpCompCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trdRegTsTimeOut=").append(trdRegTsTimeOut());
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
        builder.append(", maxPricePercentage=").append(maxPricePercentage());
        builder.append(", senderLocationId=").append(Long.toUnsignedString(senderLocationId()));
        builder.append(", execId=").append(execId());
        builder.append(", trdRegTsEntryTime=").append(trdRegTsEntryTime());
        builder.append(", trdRegTsTimePriority=").append(trdRegTsTimePriority());
        builder.append(", price=").append(price());
        builder.append(", stopPx=").append(stopPx());
        builder.append(", underlyingDirtyPrice=").append(underlyingDirtyPrice());
        builder.append(", yield=").append(this.yield());
        builder.append(", activityTime=").append(activityTime());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", messageTag=").append(messageTag());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", maxShow=").append(maxShow());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", cxlQty=").append(cxlQty());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", expireDate=").append(expireDate());
        builder.append(", partyIdExecutingUnit=").append(partyIdExecutingUnit());
        builder.append(", partyIdSessionId=").append(partyIdSessionId());
        builder.append(", partyIdExecutingTrader=").append(partyIdExecutingTrader());
        builder.append(", partyIdEnteringTrader=").append(partyIdEnteringTrader());
        builder.append(", noLegExecs=").append(noLegExecs());
        ExecRestatementReason execRestatementReason = execRestatementReason();
        if (execRestatementReason == null) {
            builder.append(", execRestatementReason=").append(execRestatementReasonRaw());
        }
        else {
            builder.append(", execRestatementReason=").append(execRestatementReason.name());
        }
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        PartyIdEnteringFirm partyIdEnteringFirm = partyIdEnteringFirm();
        if (partyIdEnteringFirm == null) {
            builder.append(", partyIdEnteringFirm=").append(partyIdEnteringFirmRaw());
        }
        else {
            builder.append(", partyIdEnteringFirm=").append(partyIdEnteringFirm.name());
        }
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
        builder.append(", tradingCapacity=").append(tradingCapacity());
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
        builder.append(", tradingSessionSubId=").append(tradingSessionSubId());
        ApplSeqIndicator applSeqIndicator = applSeqIndicator();
        if (applSeqIndicator == null) {
            builder.append(", applSeqIndicator=").append(applSeqIndicatorRaw());
        }
        else {
            builder.append(", applSeqIndicator=").append(applSeqIndicator.name());
        }
        StpcFlag stpcFlag = stpcFlag();
        if (stpcFlag == null) {
            builder.append(", stpcFlag=").append(stpcFlagRaw());
        }
        else {
            builder.append(", stpcFlag=").append(stpcFlag.name());
        }
        builder.append(", rolloverFlag=").append(rolloverFlag());
        builder.append(", account=").append(account());
        builder.append(", positionEffect=").append(positionEffect());
        builder.append(", partyIdTakeUpTradingFirm=").append(partyIdTakeUpTradingFirm());
        builder.append(", partyIdOrderOriginationFirm=").append(partyIdOrderOriginationFirm());
        builder.append(", partyIdBeneficiary=").append(partyIdBeneficiary());
        builder.append(", partyIdLocationId=").append(partyIdLocationId());
        builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst());
        builder.append(", regulatoryText=").append(regulatoryText());
        builder.append(", algoId=").append(algoId());
        builder.append(", clientCode=").append(clientCode());
        builder.append(", cpCode=").append(cpCode());
        builder.append(", freeText=").append(freeText());
        builder.append(", noFills=").append(noFills());
        builder.append(", noLegs=").append(noLegs());
        Triggered triggered = triggered();
        if (triggered == null) {
            builder.append(", triggered=").append(triggeredRaw());
        }
        else {
            builder.append(", triggered=").append(triggered.name());
        }
        builder.append(", legOrdGrpComp=[");
        LegOrdGrpCompList entries = legOrdGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", fillsGrpComp=[");
        FillsGrpCompList entries1 = fillsGrpComp();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", instrmntLegExecGrpComp=[");
        InstrmntLegExecGrpCompList entries2 = instrmntLegExecGrpComp();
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
