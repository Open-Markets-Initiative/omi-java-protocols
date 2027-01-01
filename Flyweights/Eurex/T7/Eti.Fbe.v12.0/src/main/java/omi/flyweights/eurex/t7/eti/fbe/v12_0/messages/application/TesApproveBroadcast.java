package omi.flyweights.eurex.t7.eti.fbe.v12_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.ApplId;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.CustOrderHandlingInst;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.HedgeType;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.MessageEventSource;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.PartyIdEnteringFirm;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.PartyIdSettlementLocation;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.PositionEffect;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.ProductComplex;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.Side;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.TradeAllocStatus;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.TradePublishIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.TradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.TradingCapacity;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.TrdRptStatus;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.enums.TrdType;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.groups.InstrumentAttributeGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.groups.InstrumentAttributeGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.groups.InstrumentEventGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.groups.InstrumentEventGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.groups.TrdInstrmntLegGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.groups.TrdInstrmntLegGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.groups.UnderlyingStipGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.groups.UnderlyingStipGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.DecodeException;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v12_0.types.TextView;

/**
 * Represents the TesApproveBroadcast message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TesApproveBroadcast extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tes Approve Broadcast";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 434;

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
     * Where {@link #allocQty()} starts, from the message's start.
     */
    public static final int ALLOC_QTY_OFFSET = 50;

    /**
     * The decimal places of {@link #allocQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ALLOC_QTY_DECIMALS = 4;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 58;

    /**
     * Where {@link #underlyingPx()} starts, from the message's start.
     */
    public static final int UNDERLYING_PX_OFFSET = 66;

    /**
     * The decimal places of {@link #underlyingPx()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_PX_DECIMALS = 8;

    /**
     * Where {@link #transBkdTime()} starts, from the message's start.
     */
    public static final int TRANS_BKD_TIME_OFFSET = 74;

    /**
     * Where {@link #relatedClosePrice()} starts, from the message's start.
     */
    public static final int RELATED_CLOSE_PRICE_OFFSET = 82;

    /**
     * The decimal places of {@link #relatedClosePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int RELATED_CLOSE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #relatedTradeQuantity()} starts, from the message's start.
     */
    public static final int RELATED_TRADE_QUANTITY_OFFSET = 90;

    /**
     * The decimal places of {@link #relatedTradeQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int RELATED_TRADE_QUANTITY_DECIMALS = 4;

    /**
     * Where {@link #relatedSecurityId()} starts, from the message's start.
     */
    public static final int RELATED_SECURITY_ID_OFFSET = 98;

    /**
     * Where {@link #relatedPx()} starts, from the message's start.
     */
    public static final int RELATED_PX_OFFSET = 106;

    /**
     * The decimal places of {@link #relatedPx()}: its raw integer is the value times ten to this power.
     */
    public static final int RELATED_PX_DECIMALS = 8;

    /**
     * Where {@link #underlyingQty()} starts, from the message's start.
     */
    public static final int UNDERLYING_QTY_OFFSET = 114;

    /**
     * The decimal places of {@link #underlyingQty()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_QTY_DECIMALS = 4;

    /**
     * Where {@link #compressionId()} starts, from the message's start.
     */
    public static final int COMPRESSION_ID_OFFSET = 122;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 130;

    /**
     * Where {@link #packageId()} starts, from the message's start.
     */
    public static final int PACKAGE_ID_OFFSET = 134;

    /**
     * Where {@link #tesExecId()} starts, from the message's start.
     */
    public static final int TES_EXEC_ID_OFFSET = 138;

    /**
     * Where {@link #allocId()} starts, from the message's start.
     */
    public static final int ALLOC_ID_OFFSET = 142;

    /**
     * Where {@link #underlyingSettlementDate()} starts, from the message's start.
     */
    public static final int UNDERLYING_SETTLEMENT_DATE_OFFSET = 146;

    /**
     * Where {@link #underlyingMaturityDate()} starts, from the message's start.
     */
    public static final int UNDERLYING_MATURITY_DATE_OFFSET = 150;

    /**
     * Where {@link #relatedTradeId()} starts, from the message's start.
     */
    public static final int RELATED_TRADE_ID_OFFSET = 154;

    /**
     * Where {@link #relatedMarketSegmentId()} starts, from the message's start.
     */
    public static final int RELATED_MARKET_SEGMENT_ID_OFFSET = 158;

    /**
     * Where {@link #negotiationId()} starts, from the message's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 162;

    /**
     * Where {@link #tesEnrichmentRuleId()} starts, from the message's start.
     */
    public static final int TES_ENRICHMENT_RULE_ID_OFFSET = 166;

    /**
     * Where {@link #autoApprovalRuleId()} starts, from the message's start.
     */
    public static final int AUTO_APPROVAL_RULE_ID_OFFSET = 170;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 174;

    /**
     * Where {@link #varTextLen()} starts, from the message's start.
     */
    public static final int VAR_TEXT_LEN_OFFSET = 176;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 178;

    /**
     * Where {@link #tradePublishIndicator()} starts, from the message's start.
     */
    public static final int TRADE_PUBLISH_INDICATOR_OFFSET = 179;

    /**
     * Where {@link #productComplex()} starts, from the message's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 180;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 181;

    /**
     * Where {@link #trdRptStatus()} starts, from the message's start.
     */
    public static final int TRD_RPT_STATUS_OFFSET = 182;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 183;

    /**
     * Where {@link #partyIdSettlementLocation()} starts, from the message's start.
     */
    public static final int PARTY_ID_SETTLEMENT_LOCATION_OFFSET = 184;

    /**
     * Where {@link #tradeAllocStatus()} starts, from the message's start.
     */
    public static final int TRADE_ALLOC_STATUS_OFFSET = 185;

    /**
     * Where {@link #hedgeType()} starts, from the message's start.
     */
    public static final int HEDGE_TYPE_OFFSET = 186;

    /**
     * Where {@link #noLegs()} starts, from the message's start.
     */
    public static final int NO_LEGS_OFFSET = 187;

    /**
     * Where {@link #noEvents()} starts, from the message's start.
     */
    public static final int NO_EVENTS_OFFSET = 188;

    /**
     * Where {@link #noInstrAttrib()} starts, from the message's start.
     */
    public static final int NO_INSTR_ATTRIB_OFFSET = 189;

    /**
     * Where {@link #noUnderlyingStips()} starts, from the message's start.
     */
    public static final int NO_UNDERLYING_STIPS_OFFSET = 190;

    /**
     * Where {@link #messageEventSource()} starts, from the message's start.
     */
    public static final int MESSAGE_EVENT_SOURCE_OFFSET = 191;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 192;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 212;

    /**
     * Where {@link #partyExecutingTrader()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_TRADER_OFFSET = 217;

    /**
     * Where {@link #partyIdEnteringFirm()} starts, from the message's start.
     */
    public static final int PARTY_ID_ENTERING_FIRM_OFFSET = 223;

    /**
     * Where {@link #partyEnteringTrader()} starts, from the message's start.
     */
    public static final int PARTY_ENTERING_TRADER_OFFSET = 224;

    /**
     * Where {@link #positionEffect()} starts, from the message's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 230;

    /**
     * Where {@link #rootPartyExecutingFirm()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_FIRM_OFFSET = 231;

    /**
     * Where {@link #rootPartyExecutingTrader()} starts, from the message's start.
     */
    public static final int ROOT_PARTY_EXECUTING_TRADER_OFFSET = 236;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 242;

    /**
     * Where {@link #freeText2()} starts, from the message's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 254;

    /**
     * Where {@link #freeText3()} starts, from the message's start.
     */
    public static final int FREE_TEXT_3_OFFSET = 266;

    /**
     * Where {@link #partyIdTakeUpTradingFirm()} starts, from the message's start.
     */
    public static final int PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET = 278;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 283;

    /**
     * Where {@link #partyIdPositionAccount()} starts, from the message's start.
     */
    public static final int PARTY_ID_POSITION_ACCOUNT_OFFSET = 285;

    /**
     * Where {@link #partyIdOrderOriginationFirm()} starts, from the message's start.
     */
    public static final int PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET = 317;

    /**
     * Where {@link #partyIdBeneficiary()} starts, from the message's start.
     */
    public static final int PARTY_ID_BENEFICIARY_OFFSET = 324;

    /**
     * Where {@link #partyIdLocationId()} starts, from the message's start.
     */
    public static final int PARTY_ID_LOCATION_ID_OFFSET = 333;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the message's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 335;

    /**
     * Where {@link #complianceText()} starts, from the message's start.
     */
    public static final int COMPLIANCE_TEXT_OFFSET = 336;

    /**
     * Where {@link #underlyingSecurityId()} starts, from the message's start.
     */
    public static final int UNDERLYING_SECURITY_ID_OFFSET = 356;

    /**
     * Where {@link #underlyingSecurityDesc()} starts, from the message's start.
     */
    public static final int UNDERLYING_SECURITY_DESC_OFFSET = 368;

    /**
     * Where {@link #underlyingCurrency()} starts, from the message's start.
     */
    public static final int UNDERLYING_CURRENCY_OFFSET = 398;

    /**
     * Where {@link #underlyingIssuer()} starts, from the message's start.
     */
    public static final int UNDERLYING_ISSUER_OFFSET = 401;

    /**
     * Where {@link #trdInstrmntLegGrpComp()} starts, from the message's start.
     */
    public static final int TRD_INSTRMNT_LEG_GRP_COMP_OFFSET = 434;

    private final TextView tradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView partyEnteringTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView rootPartyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView rootPartyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText3View = new TextView(12, (byte) ' ', false, true);

    private final TextView partyIdTakeUpTradingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView accountView = new TextView(2, (byte) ' ', false, true);

    private final TextView partyIdPositionAccountView = new TextView(32, (byte) ' ', false, true);

    private final TextView partyIdOrderOriginationFirmView = new TextView(7, (byte) ' ', false, true);

    private final TextView partyIdBeneficiaryView = new TextView(9, (byte) ' ', false, true);

    private final TextView partyIdLocationIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView complianceTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView underlyingSecurityIdView = new TextView(12, (byte) ' ', false, true);

    private final TextView underlyingSecurityDescView = new TextView(30, (byte) ' ', false, true);

    private final TextView underlyingCurrencyView = new TextView(3, (byte) ' ', false, true);

    private final TextView underlyingIssuerView = new TextView(30, (byte) ' ', false, true);

    private final TextView varTextView = new TextView(0, (byte) ' ', false, false);

    private final TrdInstrmntLegGrpCompList trdInstrmntLegGrpCompList = new TrdInstrmntLegGrpCompList();

    private final InstrumentEventGrpCompList instrumentEventGrpCompList = new InstrumentEventGrpCompList();

    private final InstrumentAttributeGrpCompList instrumentAttributeGrpCompList = new InstrumentAttributeGrpCompList();

    private final UnderlyingStipGrpCompList underlyingStipGrpCompList = new UnderlyingStipGrpCompList();

    private int trdInstrmntLegGrpCompStart;

    private int trdInstrmntLegGrpCompCount;

    private int trdInstrmntLegGrpCompStride;

    private int trdInstrmntLegGrpCompEnd;

    private int instrumentEventGrpCompStart;

    private int instrumentEventGrpCompCount;

    private int instrumentEventGrpCompStride;

    private int instrumentEventGrpCompEnd;

    private int instrumentAttributeGrpCompStart;

    private int instrumentAttributeGrpCompCount;

    private int instrumentAttributeGrpCompStride;

    private int instrumentAttributeGrpCompEnd;

    private int underlyingStipGrpCompStart;

    private int underlyingStipGrpCompCount;

    private int underlyingStipGrpCompStride;

    private int underlyingStipGrpCompEnd;

    private int varTextStart;

    private int varTextEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TesApproveBroadcast() {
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

        at = TRD_INSTRMNT_LEG_GRP_COMP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = noLegs();
        stride = TrdInstrmntLegGrpCompEntry.BYTE_LENGTH;
        trdInstrmntLegGrpCompStart = (int) at;
        trdInstrmntLegGrpCompCount = (int) count;
        trdInstrmntLegGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        trdInstrmntLegGrpCompEnd = (int) at;

        at = trdInstrmntLegGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noEvents();
        stride = InstrumentEventGrpCompEntry.BYTE_LENGTH;
        instrumentEventGrpCompStart = (int) at;
        instrumentEventGrpCompCount = (int) count;
        instrumentEventGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        instrumentEventGrpCompEnd = (int) at;

        at = instrumentEventGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noInstrAttrib();
        stride = InstrumentAttributeGrpCompEntry.BYTE_LENGTH;
        instrumentAttributeGrpCompStart = (int) at;
        instrumentAttributeGrpCompCount = (int) count;
        instrumentAttributeGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        instrumentAttributeGrpCompEnd = (int) at;

        at = instrumentAttributeGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noUnderlyingStips();
        stride = UnderlyingStipGrpCompEntry.BYTE_LENGTH;
        underlyingStipGrpCompStart = (int) at;
        underlyingStipGrpCompCount = (int) count;
        underlyingStipGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        underlyingStipGrpCompEnd = (int) at;

        at = underlyingStipGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = varTextLen();
        if (count < 0) {
            throw new DecodeException("Tes Approve Broadcast states a Var Text of " + count + " bytes");
        }
        varTextStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        varTextEnd = (int) at;

        return (int) at;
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
     * Alloc Qty
     *
     * @return the raw integer, the value times ten to the power of ALLOC_QTY_DECIMALS
     */
    public long allocQty() {
        return Codec.getLongLE(buffer, offset + ALLOC_QTY_OFFSET);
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
     * Underlying Px
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_PX_DECIMALS
     */
    public long underlyingPx() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_PX_OFFSET);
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
     * Related Close Price
     *
     * @return the raw integer, the value times ten to the power of RELATED_CLOSE_PRICE_DECIMALS
     */
    public long relatedClosePrice() {
        return Codec.getLongLE(buffer, offset + RELATED_CLOSE_PRICE_OFFSET);
    }

    /**
     * Related Trade Quantity
     *
     * @return the raw integer, the value times ten to the power of RELATED_TRADE_QUANTITY_DECIMALS
     */
    public long relatedTradeQuantity() {
        return Codec.getLongLE(buffer, offset + RELATED_TRADE_QUANTITY_OFFSET);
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
     * Related Px
     *
     * @return the raw integer, the value times ten to the power of RELATED_PX_DECIMALS
     */
    public long relatedPx() {
        return Codec.getLongLE(buffer, offset + RELATED_PX_OFFSET);
    }

    /**
     * Underlying Qty
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_QTY_DECIMALS
     */
    public long underlyingQty() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_QTY_OFFSET);
    }

    /**
     * Compression Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long compressionId() {
        return Codec.getLongLE(buffer, offset + COMPRESSION_ID_OFFSET);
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
     * Package Id
     *
     * @return the value
     */
    public long packageId() {
        return Codec.getIntLE(buffer, offset + PACKAGE_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Alloc Id
     *
     * @return the value
     */
    public long allocId() {
        return Codec.getIntLE(buffer, offset + ALLOC_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Underlying Settlement Date
     *
     * @return the value
     */
    public long underlyingSettlementDate() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_SETTLEMENT_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Underlying Maturity Date
     *
     * @return the value
     */
    public long underlyingMaturityDate() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Related Trade Id
     *
     * @return the value
     */
    public long relatedTradeId() {
        return Codec.getIntLE(buffer, offset + RELATED_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Related Market Segment Id
     *
     * @return the value
     */
    public int relatedMarketSegmentId() {
        return Codec.getIntLE(buffer, offset + RELATED_MARKET_SEGMENT_ID_OFFSET);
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
     * Tes Enrichment Rule Id
     *
     * @return the value
     */
    public long tesEnrichmentRuleId() {
        return Codec.getIntLE(buffer, offset + TES_ENRICHMENT_RULE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Auto Approval Rule Id
     *
     * @return the value
     */
    public long autoApprovalRuleId() {
        return Codec.getIntLE(buffer, offset + AUTO_APPROVAL_RULE_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Var Text Len
     *
     * @return the value
     */
    public int varTextLen() {
        return Codec.getShortLE(buffer, offset + VAR_TEXT_LEN_OFFSET) & 0xFFFF;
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
     * Trd Rpt Status
     *
     * @return the value, or null when the protocol declares none for {@link #trdRptStatusRaw()}
     */
    public TrdRptStatus trdRptStatus() {
        return TrdRptStatus.get(trdRptStatusRaw());
    }

    /**
     * Trd Rpt Status
     *
     * @return the value as it was sent
     */
    public short trdRptStatusRaw() {
        return (short) (buffer.getByte(offset + TRD_RPT_STATUS_OFFSET) & 0xFF);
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
     * Party Id Settlement Location
     *
     * @return the value, or null when the protocol declares none for {@link #partyIdSettlementLocationRaw()}
     */
    public PartyIdSettlementLocation partyIdSettlementLocation() {
        return PartyIdSettlementLocation.get(partyIdSettlementLocationRaw());
    }

    /**
     * Party Id Settlement Location
     *
     * @return the value as it was sent
     */
    public short partyIdSettlementLocationRaw() {
        return (short) (buffer.getByte(offset + PARTY_ID_SETTLEMENT_LOCATION_OFFSET) & 0xFF);
    }

    /**
     * Trade Alloc Status
     *
     * @return the value, or null when the protocol declares none for {@link #tradeAllocStatusRaw()}
     */
    public TradeAllocStatus tradeAllocStatus() {
        return TradeAllocStatus.get(tradeAllocStatusRaw());
    }

    /**
     * Trade Alloc Status
     *
     * @return the value as it was sent
     */
    public short tradeAllocStatusRaw() {
        return (short) (buffer.getByte(offset + TRADE_ALLOC_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Hedge Type
     *
     * @return the value, or null when the protocol declares none for {@link #hedgeTypeRaw()}
     */
    public HedgeType hedgeType() {
        return HedgeType.get(hedgeTypeRaw());
    }

    /**
     * Hedge Type
     *
     * @return the value as it was sent
     */
    public short hedgeTypeRaw() {
        return (short) (buffer.getByte(offset + HEDGE_TYPE_OFFSET) & 0xFF);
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
     * No Events
     *
     * @return the value
     */
    public short noEvents() {
        return (short) (buffer.getByte(offset + NO_EVENTS_OFFSET) & 0xFF);
    }

    /**
     * No Instr Attrib
     *
     * @return the value
     */
    public short noInstrAttrib() {
        return (short) (buffer.getByte(offset + NO_INSTR_ATTRIB_OFFSET) & 0xFF);
    }

    /**
     * No Underlying Stips
     *
     * @return the value
     */
    public short noUnderlyingStips() {
        return (short) (buffer.getByte(offset + NO_UNDERLYING_STIPS_OFFSET) & 0xFF);
    }

    /**
     * Message Event Source
     *
     * @return the value, or null when the protocol declares none for {@link #messageEventSourceRaw()}
     */
    public MessageEventSource messageEventSource() {
        return MessageEventSource.get(messageEventSourceRaw());
    }

    /**
     * Message Event Source
     *
     * @return the value as it was sent
     */
    public char messageEventSourceRaw() {
        return (char) (buffer.getByte(offset + MESSAGE_EVENT_SOURCE_OFFSET) & 0xFF);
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
     * Party Id Position Account
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyIdPositionAccount() {
        return partyIdPositionAccountView.wrap(buffer, offset + PARTY_ID_POSITION_ACCOUNT_OFFSET);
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
     * Compliance Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complianceText() {
        return complianceTextView.wrap(buffer, offset + COMPLIANCE_TEXT_OFFSET);
    }

    /**
     * Underlying Security Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSecurityId() {
        return underlyingSecurityIdView.wrap(buffer, offset + UNDERLYING_SECURITY_ID_OFFSET);
    }

    /**
     * Underlying Security Desc
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSecurityDesc() {
        return underlyingSecurityDescView.wrap(buffer, offset + UNDERLYING_SECURITY_DESC_OFFSET);
    }

    /**
     * Underlying Currency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingCurrency() {
        return underlyingCurrencyView.wrap(buffer, offset + UNDERLYING_CURRENCY_OFFSET);
    }

    /**
     * Underlying Currency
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
     * Underlying Issuer
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingIssuer() {
        return underlyingIssuerView.wrap(buffer, offset + UNDERLYING_ISSUER_OFFSET);
    }

    /**
     * Var Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView varText() {
        return varTextView.wrap(buffer, offset + offsetOfVarText(), varTextEnd - varTextStart);
    }

    private int offsetOfVarText() {
        return underlyingStipGrpCompEnd;
    }

    /**
     * Trd Instrmnt Leg Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noLegs()} counts
     */
    public TrdInstrmntLegGrpCompList trdInstrmntLegGrpComp() {
        return trdInstrmntLegGrpCompList.wrap(buffer, offset + trdInstrmntLegGrpCompStart, trdInstrmntLegGrpCompCount);
    }

    /**
     * Instrument Event Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noEvents()} counts
     */
    public InstrumentEventGrpCompList instrumentEventGrpComp() {
        return instrumentEventGrpCompList.wrap(buffer, offset + instrumentEventGrpCompStart, instrumentEventGrpCompCount);
    }

    /**
     * Instrument Attribute Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noInstrAttrib()} counts
     */
    public InstrumentAttributeGrpCompList instrumentAttributeGrpComp() {
        return instrumentAttributeGrpCompList.wrap(buffer, offset + instrumentAttributeGrpCompStart, instrumentAttributeGrpCompCount);
    }

    /**
     * Underlying Stip Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noUnderlyingStips()} counts
     */
    public UnderlyingStipGrpCompList underlyingStipGrpComp() {
        return underlyingStipGrpCompList.wrap(buffer, offset + underlyingStipGrpCompStart, underlyingStipGrpCompCount);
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
        builder.append(", allocQty=").append(allocQty());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", underlyingPx=").append(underlyingPx());
        builder.append(", transBkdTime=").append(transBkdTime());
        builder.append(", relatedClosePrice=").append(relatedClosePrice());
        builder.append(", relatedTradeQuantity=").append(relatedTradeQuantity());
        builder.append(", relatedSecurityId=").append(relatedSecurityId());
        builder.append(", relatedPx=").append(relatedPx());
        builder.append(", underlyingQty=").append(underlyingQty());
        builder.append(", compressionId=").append(Long.toUnsignedString(compressionId()));
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", packageId=").append(packageId());
        builder.append(", tesExecId=").append(tesExecId());
        builder.append(", allocId=").append(allocId());
        builder.append(", underlyingSettlementDate=").append(underlyingSettlementDate());
        builder.append(", underlyingMaturityDate=").append(underlyingMaturityDate());
        builder.append(", relatedTradeId=").append(relatedTradeId());
        builder.append(", relatedMarketSegmentId=").append(relatedMarketSegmentId());
        builder.append(", negotiationId=").append(negotiationId());
        builder.append(", tesEnrichmentRuleId=").append(tesEnrichmentRuleId());
        builder.append(", autoApprovalRuleId=").append(autoApprovalRuleId());
        TrdType trdType = trdType();
        if (trdType == null) {
            builder.append(", trdType=").append(trdTypeRaw());
        }
        else {
            builder.append(", trdType=").append(trdType.name());
        }
        builder.append(", varTextLen=").append(varTextLen());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        TradePublishIndicator tradePublishIndicator = tradePublishIndicator();
        if (tradePublishIndicator == null) {
            builder.append(", tradePublishIndicator=").append(tradePublishIndicatorRaw());
        }
        else {
            builder.append(", tradePublishIndicator=").append(tradePublishIndicator.name());
        }
        ProductComplex productComplex = productComplex();
        if (productComplex == null) {
            builder.append(", productComplex=").append(productComplexRaw());
        }
        else {
            builder.append(", productComplex=").append(productComplex.name());
        }
        TradeReportType tradeReportType = tradeReportType();
        if (tradeReportType == null) {
            builder.append(", tradeReportType=").append(tradeReportTypeRaw());
        }
        else {
            builder.append(", tradeReportType=").append(tradeReportType.name());
        }
        TrdRptStatus trdRptStatus = trdRptStatus();
        if (trdRptStatus == null) {
            builder.append(", trdRptStatus=").append(trdRptStatusRaw());
        }
        else {
            builder.append(", trdRptStatus=").append(trdRptStatus.name());
        }
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        PartyIdSettlementLocation partyIdSettlementLocation = partyIdSettlementLocation();
        if (partyIdSettlementLocation == null) {
            builder.append(", partyIdSettlementLocation=").append(partyIdSettlementLocationRaw());
        }
        else {
            builder.append(", partyIdSettlementLocation=").append(partyIdSettlementLocation.name());
        }
        TradeAllocStatus tradeAllocStatus = tradeAllocStatus();
        if (tradeAllocStatus == null) {
            builder.append(", tradeAllocStatus=").append(tradeAllocStatusRaw());
        }
        else {
            builder.append(", tradeAllocStatus=").append(tradeAllocStatus.name());
        }
        HedgeType hedgeType = hedgeType();
        if (hedgeType == null) {
            builder.append(", hedgeType=").append(hedgeTypeRaw());
        }
        else {
            builder.append(", hedgeType=").append(hedgeType.name());
        }
        builder.append(", noLegs=").append(noLegs());
        builder.append(", noEvents=").append(noEvents());
        builder.append(", noInstrAttrib=").append(noInstrAttrib());
        builder.append(", noUnderlyingStips=").append(noUnderlyingStips());
        MessageEventSource messageEventSource = messageEventSource();
        if (messageEventSource == null) {
            builder.append(", messageEventSource=").append(messageEventSourceRaw());
        }
        else {
            builder.append(", messageEventSource=").append(messageEventSource.name());
        }
        builder.append(", tradeReportId=").append(tradeReportId());
        builder.append(", partyExecutingFirm=").append(partyExecutingFirm());
        builder.append(", partyExecutingTrader=").append(partyExecutingTrader());
        PartyIdEnteringFirm partyIdEnteringFirm = partyIdEnteringFirm();
        if (partyIdEnteringFirm == null) {
            builder.append(", partyIdEnteringFirm=").append(partyIdEnteringFirmRaw());
        }
        else {
            builder.append(", partyIdEnteringFirm=").append(partyIdEnteringFirm.name());
        }
        builder.append(", partyEnteringTrader=").append(partyEnteringTrader());
        PositionEffect positionEffect = positionEffect();
        if (positionEffect == null) {
            builder.append(", positionEffect=").append(positionEffectRaw());
        }
        else {
            builder.append(", positionEffect=").append(positionEffect.name());
        }
        builder.append(", rootPartyExecutingFirm=").append(rootPartyExecutingFirm());
        builder.append(", rootPartyExecutingTrader=").append(rootPartyExecutingTrader());
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText3=").append(freeText3());
        builder.append(", partyIdTakeUpTradingFirm=").append(partyIdTakeUpTradingFirm());
        builder.append(", account=").append(account());
        builder.append(", partyIdPositionAccount=").append(partyIdPositionAccount());
        builder.append(", partyIdOrderOriginationFirm=").append(partyIdOrderOriginationFirm());
        builder.append(", partyIdBeneficiary=").append(partyIdBeneficiary());
        builder.append(", partyIdLocationId=").append(partyIdLocationId());
        CustOrderHandlingInst custOrderHandlingInst = custOrderHandlingInst();
        if (custOrderHandlingInst == null) {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInstRaw());
        }
        else {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst.name());
        }
        builder.append(", complianceText=").append(complianceText());
        builder.append(", underlyingSecurityId=").append(underlyingSecurityId());
        builder.append(", underlyingSecurityDesc=").append(underlyingSecurityDesc());
        builder.append(", underlyingCurrency=").append(underlyingCurrency());
        builder.append(", underlyingIssuer=").append(underlyingIssuer());
        builder.append(", varText=").append(varText());
        builder.append(", trdInstrmntLegGrpComp=[");
        TrdInstrmntLegGrpCompList entries = trdInstrmntLegGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", instrumentEventGrpComp=[");
        InstrumentEventGrpCompList entries1 = instrumentEventGrpComp();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", instrumentAttributeGrpComp=[");
        InstrumentAttributeGrpCompList entries2 = instrumentAttributeGrpComp();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", underlyingStipGrpComp=[");
        UnderlyingStipGrpCompList entries3 = underlyingStipGrpComp();
        for (int index = 0; index < entries3.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries3.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
