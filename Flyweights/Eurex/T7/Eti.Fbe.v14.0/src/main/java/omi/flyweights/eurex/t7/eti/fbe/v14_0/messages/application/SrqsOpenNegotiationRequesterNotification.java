package omi.flyweights.eurex.t7.eti.fbe.v14_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ApplId;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.BidPxIsLocked;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.NumberOfRespDisclosureInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.OfferPxIsLocked;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.OrderQtyIsLocked;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ProductComplex;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.QuoteCondition;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.QuoteSubType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.QuoteType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.RespondentType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ShowLastDealOnClosure;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.Side;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.SideIsLocked;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.TradeAggregationTransType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.QuotReqLegsGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.QuotReqLegsGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.TargetPartiesCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.TargetPartiesCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.TextView;

/**
 * Represents the SrqsOpenNegotiationRequesterNotification message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SrqsOpenNegotiationRequesterNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Srqs Open Negotiation Requester Notification";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 586;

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
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 34;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 42;

    /**
     * Where {@link #bidPx()} starts, from the message's start.
     */
    public static final int BID_PX_OFFSET = 50;

    /**
     * The decimal places of {@link #bidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_DECIMALS = 8;

    /**
     * Where {@link #offerPx()} starts, from the message's start.
     */
    public static final int OFFER_PX_OFFSET = 58;

    /**
     * The decimal places of {@link #offerPx()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PX_DECIMALS = 8;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 66;

    /**
     * The decimal places of {@link #orderQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_QTY_DECIMALS = 4;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 74;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 82;

    /**
     * The decimal places of {@link #lastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_QTY_DECIMALS = 4;

    /**
     * Where {@link #quoteRefPrice()} starts, from the message's start.
     */
    public static final int QUOTE_REF_PRICE_OFFSET = 90;

    /**
     * The decimal places of {@link #quoteRefPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int QUOTE_REF_PRICE_DECIMALS = 8;

    /**
     * Where {@link #underlyingDeltaPercentage()} starts, from the message's start.
     */
    public static final int UNDERLYING_DELTA_PERCENTAGE_OFFSET = 98;

    /**
     * The decimal places of {@link #underlyingDeltaPercentage()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_DELTA_PERCENTAGE_DECIMALS = 4;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 106;

    /**
     * Where {@link #tradeToRequestRatio()} starts, from the message's start.
     */
    public static final int TRADE_TO_REQUEST_RATIO_OFFSET = 114;

    /**
     * The decimal places of {@link #tradeToRequestRatio()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_TO_REQUEST_RATIO_DECIMALS = 4;

    /**
     * Where {@link #negotiationId()} starts, from the message's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 122;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 126;

    /**
     * Where {@link #securitySubType()} starts, from the message's start.
     */
    public static final int SECURITY_SUB_TYPE_OFFSET = 130;

    /**
     * Where {@link #numberOfRespondents()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RESPONDENTS_OFFSET = 134;

    /**
     * Where {@link #quoteType()} starts, from the message's start.
     */
    public static final int QUOTE_TYPE_OFFSET = 138;

    /**
     * Where {@link #quoteSubType()} starts, from the message's start.
     */
    public static final int QUOTE_SUB_TYPE_OFFSET = 139;

    /**
     * Where {@link #noLegs()} starts, from the message's start.
     */
    public static final int NO_LEGS_OFFSET = 140;

    /**
     * Where {@link #noTargetPartyIDs()} starts, from the message's start.
     */
    public static final int NO_TARGET_PARTY_I_DS_OFFSET = 141;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 142;

    /**
     * Where {@link #productComplex()} starts, from the message's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 143;

    /**
     * Where {@link #numberOfRespDisclosureInstruction()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RESP_DISCLOSURE_INSTRUCTION_OFFSET = 144;

    /**
     * Where {@link #respondentType()} starts, from the message's start.
     */
    public static final int RESPONDENT_TYPE_OFFSET = 145;

    /**
     * Where {@link #showLastDealOnClosure()} starts, from the message's start.
     */
    public static final int SHOW_LAST_DEAL_ON_CLOSURE_OFFSET = 146;

    /**
     * Where {@link #bidPxIsLocked()} starts, from the message's start.
     */
    public static final int BID_PX_IS_LOCKED_OFFSET = 147;

    /**
     * Where {@link #offerPxIsLocked()} starts, from the message's start.
     */
    public static final int OFFER_PX_IS_LOCKED_OFFSET = 148;

    /**
     * Where {@link #sideIsLocked()} starts, from the message's start.
     */
    public static final int SIDE_IS_LOCKED_OFFSET = 149;

    /**
     * Where {@link #orderQtyIsLocked()} starts, from the message's start.
     */
    public static final int ORDER_QTY_IS_LOCKED_OFFSET = 150;

    /**
     * Where {@link #tradeAggregationTransType()} starts, from the message's start.
     */
    public static final int TRADE_AGGREGATION_TRANS_TYPE_OFFSET = 151;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 152;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 153;

    /**
     * Where {@link #partyExecutingTrader()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_TRADER_OFFSET = 158;

    /**
     * Where {@link #partyEnteringTrader()} starts, from the message's start.
     */
    public static final int PARTY_ENTERING_TRADER_OFFSET = 164;

    /**
     * Where {@link #firmNegotiationId()} starts, from the message's start.
     */
    public static final int FIRM_NEGOTIATION_ID_OFFSET = 170;

    /**
     * Where {@link #freeText()} starts, from the message's start.
     */
    public static final int FREE_TEXT_OFFSET = 190;

    /**
     * Where {@link #partyOrderOriginationTrader()} starts, from the message's start.
     */
    public static final int PARTY_ORDER_ORIGINATION_TRADER_OFFSET = 322;

    /**
     * Where {@link #chargeId()} starts, from the message's start.
     */
    public static final int CHARGE_ID_OFFSET = 454;

    /**
     * Where {@link #quotReqLegsGrpComp()} starts, from the message's start.
     */
    public static final int QUOT_REQ_LEGS_GRP_COMP_OFFSET = 586;

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView partyEnteringTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView firmNegotiationIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView freeTextView = new TextView(132, (byte) ' ', false, true);

    private final TextView partyOrderOriginationTraderView = new TextView(132, (byte) ' ', false, true);

    private final TextView chargeIdView = new TextView(132, (byte) ' ', false, true);

    private final QuotReqLegsGrpCompList quotReqLegsGrpCompList = new QuotReqLegsGrpCompList();

    private final TargetPartiesCompList targetPartiesCompList = new TargetPartiesCompList();

    private int quotReqLegsGrpCompStart;

    private int quotReqLegsGrpCompCount;

    private int quotReqLegsGrpCompStride;

    private int quotReqLegsGrpCompEnd;

    private int targetPartiesCompStart;

    private int targetPartiesCompCount;

    private int targetPartiesCompStride;

    private int targetPartiesCompEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SrqsOpenNegotiationRequesterNotification() {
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

        at = QUOT_REQ_LEGS_GRP_COMP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = noLegs();
        stride = QuotReqLegsGrpCompEntry.BYTE_LENGTH;
        quotReqLegsGrpCompStart = (int) at;
        quotReqLegsGrpCompCount = (int) count;
        quotReqLegsGrpCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quotReqLegsGrpCompEnd = (int) at;

        at = quotReqLegsGrpCompEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = noTargetPartyIDs();
        stride = TargetPartiesCompEntry.BYTE_LENGTH;
        targetPartiesCompStart = (int) at;
        targetPartiesCompCount = (int) count;
        targetPartiesCompStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        targetPartiesCompEnd = (int) at;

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
     * Transact Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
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
     * Bid Px
     *
     * @return the raw integer, the value times ten to the power of BID_PX_DECIMALS
     */
    public long bidPx() {
        return Codec.getLongLE(buffer, offset + BID_PX_OFFSET);
    }

    /**
     * Offer Px
     *
     * @return the raw integer, the value times ten to the power of OFFER_PX_DECIMALS
     */
    public long offerPx() {
        return Codec.getLongLE(buffer, offset + OFFER_PX_OFFSET);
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
     * Quote Ref Price
     *
     * @return the raw integer, the value times ten to the power of QUOTE_REF_PRICE_DECIMALS
     */
    public long quoteRefPrice() {
        return Codec.getLongLE(buffer, offset + QUOTE_REF_PRICE_OFFSET);
    }

    /**
     * Underlying Delta Percentage
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_DELTA_PERCENTAGE_DECIMALS
     */
    public long underlyingDeltaPercentage() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_DELTA_PERCENTAGE_OFFSET);
    }

    /**
     * Expire Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireTime() {
        return Codec.getLongLE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    /**
     * Trade To Request Ratio
     *
     * @return the raw integer, the value times ten to the power of TRADE_TO_REQUEST_RATIO_DECIMALS
     */
    public long tradeToRequestRatio() {
        return Codec.getLongLE(buffer, offset + TRADE_TO_REQUEST_RATIO_OFFSET);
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
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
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
     * Number Of Respondents
     *
     * @return the value
     */
    public long numberOfRespondents() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_RESPONDENTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quote Type
     *
     * @return the value, or null when the protocol declares none for {@link #quoteTypeRaw()}
     */
    public QuoteType quoteType() {
        return QuoteType.get(quoteTypeRaw());
    }

    /**
     * Quote Type
     *
     * @return the value as it was sent
     */
    public short quoteTypeRaw() {
        return (short) (buffer.getByte(offset + QUOTE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Quote Sub Type
     *
     * @return the value, or null when the protocol declares none for {@link #quoteSubTypeRaw()}
     */
    public QuoteSubType quoteSubType() {
        return QuoteSubType.get(quoteSubTypeRaw());
    }

    /**
     * Quote Sub Type
     *
     * @return the value as it was sent
     */
    public short quoteSubTypeRaw() {
        return (short) (buffer.getByte(offset + QUOTE_SUB_TYPE_OFFSET) & 0xFF);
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
     * No Target Party I Ds
     *
     * @return the value
     */
    public short noTargetPartyIDs() {
        return (short) (buffer.getByte(offset + NO_TARGET_PARTY_I_DS_OFFSET) & 0xFF);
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
     * Number Of Resp Disclosure Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #numberOfRespDisclosureInstructionRaw()}
     */
    public NumberOfRespDisclosureInstruction numberOfRespDisclosureInstruction() {
        return NumberOfRespDisclosureInstruction.get(numberOfRespDisclosureInstructionRaw());
    }

    /**
     * Number Of Resp Disclosure Instruction
     *
     * @return the value as it was sent
     */
    public short numberOfRespDisclosureInstructionRaw() {
        return (short) (buffer.getByte(offset + NUMBER_OF_RESP_DISCLOSURE_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Respondent Type
     *
     * @return the value, or null when the protocol declares none for {@link #respondentTypeRaw()}
     */
    public RespondentType respondentType() {
        return RespondentType.get(respondentTypeRaw());
    }

    /**
     * Respondent Type
     *
     * @return the value as it was sent
     */
    public short respondentTypeRaw() {
        return (short) (buffer.getByte(offset + RESPONDENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Show Last Deal On Closure
     *
     * @return the value, or null when the protocol declares none for {@link #showLastDealOnClosureRaw()}
     */
    public ShowLastDealOnClosure showLastDealOnClosure() {
        return ShowLastDealOnClosure.get(showLastDealOnClosureRaw());
    }

    /**
     * Show Last Deal On Closure
     *
     * @return the value as it was sent
     */
    public short showLastDealOnClosureRaw() {
        return (short) (buffer.getByte(offset + SHOW_LAST_DEAL_ON_CLOSURE_OFFSET) & 0xFF);
    }

    /**
     * Bid Px Is Locked
     *
     * @return the value, or null when the protocol declares none for {@link #bidPxIsLockedRaw()}
     */
    public BidPxIsLocked bidPxIsLocked() {
        return BidPxIsLocked.get(bidPxIsLockedRaw());
    }

    /**
     * Bid Px Is Locked
     *
     * @return the value as it was sent
     */
    public short bidPxIsLockedRaw() {
        return (short) (buffer.getByte(offset + BID_PX_IS_LOCKED_OFFSET) & 0xFF);
    }

    /**
     * Offer Px Is Locked
     *
     * @return the value, or null when the protocol declares none for {@link #offerPxIsLockedRaw()}
     */
    public OfferPxIsLocked offerPxIsLocked() {
        return OfferPxIsLocked.get(offerPxIsLockedRaw());
    }

    /**
     * Offer Px Is Locked
     *
     * @return the value as it was sent
     */
    public short offerPxIsLockedRaw() {
        return (short) (buffer.getByte(offset + OFFER_PX_IS_LOCKED_OFFSET) & 0xFF);
    }

    /**
     * Side Is Locked
     *
     * @return the value, or null when the protocol declares none for {@link #sideIsLockedRaw()}
     */
    public SideIsLocked sideIsLocked() {
        return SideIsLocked.get(sideIsLockedRaw());
    }

    /**
     * Side Is Locked
     *
     * @return the value as it was sent
     */
    public short sideIsLockedRaw() {
        return (short) (buffer.getByte(offset + SIDE_IS_LOCKED_OFFSET) & 0xFF);
    }

    /**
     * Order Qty Is Locked
     *
     * @return the value, or null when the protocol declares none for {@link #orderQtyIsLockedRaw()}
     */
    public OrderQtyIsLocked orderQtyIsLocked() {
        return OrderQtyIsLocked.get(orderQtyIsLockedRaw());
    }

    /**
     * Order Qty Is Locked
     *
     * @return the value as it was sent
     */
    public short orderQtyIsLockedRaw() {
        return (short) (buffer.getByte(offset + ORDER_QTY_IS_LOCKED_OFFSET) & 0xFF);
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
     * Quote Condition
     *
     * @return the value, or null when the protocol declares none for {@link #quoteConditionRaw()}
     */
    public QuoteCondition quoteCondition() {
        return QuoteCondition.get(quoteConditionRaw());
    }

    /**
     * Quote Condition
     *
     * @return the value as it was sent
     */
    public char quoteConditionRaw() {
        return (char) (buffer.getByte(offset + QUOTE_CONDITION_OFFSET) & 0xFF);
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
     * Firm Negotiation Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmNegotiationId() {
        return firmNegotiationIdView.wrap(buffer, offset + FIRM_NEGOTIATION_ID_OFFSET);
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
     * Party Order Origination Trader
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView partyOrderOriginationTrader() {
        return partyOrderOriginationTraderView.wrap(buffer, offset + PARTY_ORDER_ORIGINATION_TRADER_OFFSET);
    }

    /**
     * Charge Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView chargeId() {
        return chargeIdView.wrap(buffer, offset + CHARGE_ID_OFFSET);
    }

    /**
     * Quot Req Legs Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noLegs()} counts
     */
    public QuotReqLegsGrpCompList quotReqLegsGrpComp() {
        return quotReqLegsGrpCompList.wrap(buffer, offset + quotReqLegsGrpCompStart, quotReqLegsGrpCompCount);
    }

    /**
     * Target Parties Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noTargetPartyIDs()} counts
     */
    public TargetPartiesCompList targetPartiesComp() {
        return targetPartiesCompList.wrap(buffer, offset + targetPartiesCompStart, targetPartiesCompCount);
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
        builder.append(", transactTime=").append(transactTime());
        builder.append(", securityId=").append(securityId());
        builder.append(", bidPx=").append(bidPx());
        builder.append(", offerPx=").append(offerPx());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", quoteRefPrice=").append(quoteRefPrice());
        builder.append(", underlyingDeltaPercentage=").append(underlyingDeltaPercentage());
        builder.append(", expireTime=").append(expireTime());
        builder.append(", tradeToRequestRatio=").append(Long.toUnsignedString(tradeToRequestRatio()));
        builder.append(", negotiationId=").append(negotiationId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", securitySubType=").append(securitySubType());
        builder.append(", numberOfRespondents=").append(numberOfRespondents());
        QuoteType quoteType = quoteType();
        if (quoteType == null) {
            builder.append(", quoteType=").append(quoteTypeRaw());
        }
        else {
            builder.append(", quoteType=").append(quoteType.name());
        }
        QuoteSubType quoteSubType = quoteSubType();
        if (quoteSubType == null) {
            builder.append(", quoteSubType=").append(quoteSubTypeRaw());
        }
        else {
            builder.append(", quoteSubType=").append(quoteSubType.name());
        }
        builder.append(", noLegs=").append(noLegs());
        builder.append(", noTargetPartyIDs=").append(noTargetPartyIDs());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        ProductComplex productComplex = productComplex();
        if (productComplex == null) {
            builder.append(", productComplex=").append(productComplexRaw());
        }
        else {
            builder.append(", productComplex=").append(productComplex.name());
        }
        NumberOfRespDisclosureInstruction numberOfRespDisclosureInstruction = numberOfRespDisclosureInstruction();
        if (numberOfRespDisclosureInstruction == null) {
            builder.append(", numberOfRespDisclosureInstruction=").append(numberOfRespDisclosureInstructionRaw());
        }
        else {
            builder.append(", numberOfRespDisclosureInstruction=").append(numberOfRespDisclosureInstruction.name());
        }
        RespondentType respondentType = respondentType();
        if (respondentType == null) {
            builder.append(", respondentType=").append(respondentTypeRaw());
        }
        else {
            builder.append(", respondentType=").append(respondentType.name());
        }
        ShowLastDealOnClosure showLastDealOnClosure = showLastDealOnClosure();
        if (showLastDealOnClosure == null) {
            builder.append(", showLastDealOnClosure=").append(showLastDealOnClosureRaw());
        }
        else {
            builder.append(", showLastDealOnClosure=").append(showLastDealOnClosure.name());
        }
        BidPxIsLocked bidPxIsLocked = bidPxIsLocked();
        if (bidPxIsLocked == null) {
            builder.append(", bidPxIsLocked=").append(bidPxIsLockedRaw());
        }
        else {
            builder.append(", bidPxIsLocked=").append(bidPxIsLocked.name());
        }
        OfferPxIsLocked offerPxIsLocked = offerPxIsLocked();
        if (offerPxIsLocked == null) {
            builder.append(", offerPxIsLocked=").append(offerPxIsLockedRaw());
        }
        else {
            builder.append(", offerPxIsLocked=").append(offerPxIsLocked.name());
        }
        SideIsLocked sideIsLocked = sideIsLocked();
        if (sideIsLocked == null) {
            builder.append(", sideIsLocked=").append(sideIsLockedRaw());
        }
        else {
            builder.append(", sideIsLocked=").append(sideIsLocked.name());
        }
        OrderQtyIsLocked orderQtyIsLocked = orderQtyIsLocked();
        if (orderQtyIsLocked == null) {
            builder.append(", orderQtyIsLocked=").append(orderQtyIsLockedRaw());
        }
        else {
            builder.append(", orderQtyIsLocked=").append(orderQtyIsLocked.name());
        }
        TradeAggregationTransType tradeAggregationTransType = tradeAggregationTransType();
        if (tradeAggregationTransType == null) {
            builder.append(", tradeAggregationTransType=").append(tradeAggregationTransTypeRaw());
        }
        else {
            builder.append(", tradeAggregationTransType=").append(tradeAggregationTransType.name());
        }
        QuoteCondition quoteCondition = quoteCondition();
        if (quoteCondition == null) {
            builder.append(", quoteCondition=").append(quoteConditionRaw());
        }
        else {
            builder.append(", quoteCondition=").append(quoteCondition.name());
        }
        builder.append(", partyExecutingFirm=").append(partyExecutingFirm());
        builder.append(", partyExecutingTrader=").append(partyExecutingTrader());
        builder.append(", partyEnteringTrader=").append(partyEnteringTrader());
        builder.append(", firmNegotiationId=").append(firmNegotiationId());
        builder.append(", freeText=").append(freeText());
        builder.append(", partyOrderOriginationTrader=").append(partyOrderOriginationTrader());
        builder.append(", chargeId=").append(chargeId());
        builder.append(", quotReqLegsGrpComp=[");
        QuotReqLegsGrpCompList entries = quotReqLegsGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", targetPartiesComp=[");
        TargetPartiesCompList entries1 = targetPartiesComp();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
