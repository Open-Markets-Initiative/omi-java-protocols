package omi.flyweights.eurex.t7.xti.fbe.v11_1.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.ApplId;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.ApplResendFlag;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.AutoExecType;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.BidPxIsLocked;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.ExecutingTraderQualifier;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.LastFragment;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.NumberOfRespDisclosureInstruction;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.OfferPxIsLocked;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.OrderAttributeLiquidityProvision;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.OrderOrigination;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.PartyIdInvestmentDecisionMakerQualifier;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.QuoteCondition;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.QuoteType;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.RespondentType;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.Side;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.SideDisclosureInstruction;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.SideIsLocked;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.TradingCapacity;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.ValueCheckTypeQuantity;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.ValueCheckTypeValue;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.groups.XetraEnLightTargetPartiesCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.groups.XetraEnLightTargetPartiesCompList;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.types.TextView;

/**
 * Represents the XetraEnLightOpenNegotiationRequesterNotification message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class XetraEnLightOpenNegotiationRequesterNotification extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Xetra En Light Open Negotiation Requester Notification";

    /**
     * The least length of the message in bytes, with no Xetra En Light Target Parties Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 394;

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
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 90;

    /**
     * Where {@link #autoExecExpiryTime()} starts, from the message's start.
     */
    public static final int AUTO_EXEC_EXPIRY_TIME_OFFSET = 98;

    /**
     * Where {@link #autoExecLimitPrice()} starts, from the message's start.
     */
    public static final int AUTO_EXEC_LIMIT_PRICE_OFFSET = 106;

    /**
     * The decimal places of {@link #autoExecLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUTO_EXEC_LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #partyIdClientId()} starts, from the message's start.
     */
    public static final int PARTY_ID_CLIENT_ID_OFFSET = 114;

    /**
     * Where {@link #partyIdInvestmentDecisionMaker()} starts, from the message's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET = 122;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 130;

    /**
     * Where {@link #negotiationId()} starts, from the message's start.
     */
    public static final int NEGOTIATION_ID_OFFSET = 138;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 142;

    /**
     * Where {@link #numberOfRespondents()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RESPONDENTS_OFFSET = 146;

    /**
     * Where {@link #settlDate()} starts, from the message's start.
     */
    public static final int SETTL_DATE_OFFSET = 150;

    /**
     * Where {@link #autoExecReferencePriceOffset()} starts, from the message's start.
     */
    public static final int AUTO_EXEC_REFERENCE_PRICE_OFFSET_OFFSET = 154;

    /**
     * Where {@link #autoExecMinNoOfQuotes()} starts, from the message's start.
     */
    public static final int AUTO_EXEC_MIN_NO_OF_QUOTES_OFFSET = 158;

    /**
     * Where {@link #noTargetPartyIDs()} starts, from the message's start.
     */
    public static final int NO_TARGET_PARTY_I_DS_OFFSET = 162;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 163;

    /**
     * Where {@link #quoteType()} starts, from the message's start.
     */
    public static final int QUOTE_TYPE_OFFSET = 164;

    /**
     * Where {@link #numberOfRespDisclosureInstruction()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RESP_DISCLOSURE_INSTRUCTION_OFFSET = 165;

    /**
     * Where {@link #respondentType()} starts, from the message's start.
     */
    public static final int RESPONDENT_TYPE_OFFSET = 166;

    /**
     * Where {@link #bidPxIsLocked()} starts, from the message's start.
     */
    public static final int BID_PX_IS_LOCKED_OFFSET = 167;

    /**
     * Where {@link #offerPxIsLocked()} starts, from the message's start.
     */
    public static final int OFFER_PX_IS_LOCKED_OFFSET = 168;

    /**
     * Where {@link #sideIsLocked()} starts, from the message's start.
     */
    public static final int SIDE_IS_LOCKED_OFFSET = 169;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 170;

    /**
     * Where {@link #valueCheckTypeValue()} starts, from the message's start.
     */
    public static final int VALUE_CHECK_TYPE_VALUE_OFFSET = 171;

    /**
     * Where {@link #valueCheckTypeQuantity()} starts, from the message's start.
     */
    public static final int VALUE_CHECK_TYPE_QUANTITY_OFFSET = 172;

    /**
     * Where {@link #autoExecType()} starts, from the message's start.
     */
    public static final int AUTO_EXEC_TYPE_OFFSET = 173;

    /**
     * Where {@link #sideDisclosureInstruction()} starts, from the message's start.
     */
    public static final int SIDE_DISCLOSURE_INSTRUCTION_OFFSET = 174;

    /**
     * Where {@link #orderAttributeLiquidityProvision()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTE_LIQUIDITY_PROVISION_OFFSET = 175;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 176;

    /**
     * Where {@link #partyIdInvestmentDecisionMakerQualifier()} starts, from the message's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 177;

    /**
     * Where {@link #orderOrigination()} starts, from the message's start.
     */
    public static final int ORDER_ORIGINATION_OFFSET = 178;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 179;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 180;

    /**
     * Where {@link #partyExecutingTrader()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_TRADER_OFFSET = 185;

    /**
     * Where {@link #partyEnteringTrader()} starts, from the message's start.
     */
    public static final int PARTY_ENTERING_TRADER_OFFSET = 191;

    /**
     * Where {@link #firmNegotiationId()} starts, from the message's start.
     */
    public static final int FIRM_NEGOTIATION_ID_OFFSET = 197;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 217;

    /**
     * Where {@link #freeText2()} starts, from the message's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 229;

    /**
     * Where {@link #freeText4()} starts, from the message's start.
     */
    public static final int FREE_TEXT_4_OFFSET = 241;

    /**
     * Where {@link #freeText5()} starts, from the message's start.
     */
    public static final int FREE_TEXT_5_OFFSET = 257;

    /**
     * Where {@link #xetraEnLightTargetPartiesComp()} starts, from the message's start.
     */
    public static final int XETRA_EN_LIGHT_TARGET_PARTIES_COMP_OFFSET = 394;

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView partyEnteringTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView firmNegotiationIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText4View = new TextView(16, (byte) ' ', false, true);

    private final TextView freeText5View = new TextView(132, (byte) ' ', false, true);

    private final XetraEnLightTargetPartiesCompList xetraEnLightTargetPartiesCompList = new XetraEnLightTargetPartiesCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public XetraEnLightOpenNegotiationRequesterNotification() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Xetra En Light Target Parties Comp entries as {@link #noTargetPartyIDs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = XETRA_EN_LIGHT_TARGET_PARTIES_COMP_OFFSET + (long) noTargetPartyIDs() * XetraEnLightTargetPartiesCompEntry.BYTE_LENGTH;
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
     * Expire Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireTime() {
        return Codec.getLongLE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    /**
     * Auto Exec Expiry Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long autoExecExpiryTime() {
        return Codec.getLongLE(buffer, offset + AUTO_EXEC_EXPIRY_TIME_OFFSET);
    }

    /**
     * Auto Exec Limit Price
     *
     * @return the raw integer, the value times ten to the power of AUTO_EXEC_LIMIT_PRICE_DECIMALS
     */
    public long autoExecLimitPrice() {
        return Codec.getLongLE(buffer, offset + AUTO_EXEC_LIMIT_PRICE_OFFSET);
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
     * Number Of Respondents
     *
     * @return the value
     */
    public long numberOfRespondents() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_RESPONDENTS_OFFSET) & 0xFFFFFFFFL;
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
     * Auto Exec Reference Price Offset
     *
     * @return the value
     */
    public int autoExecReferencePriceOffset() {
        return Codec.getIntLE(buffer, offset + AUTO_EXEC_REFERENCE_PRICE_OFFSET_OFFSET);
    }

    /**
     * Auto Exec Min No Of Quotes
     *
     * @return the value
     */
    public long autoExecMinNoOfQuotes() {
        return Codec.getIntLE(buffer, offset + AUTO_EXEC_MIN_NO_OF_QUOTES_OFFSET) & 0xFFFFFFFFL;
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
     * Value Check Type Value
     *
     * @return the value, or null when the protocol declares none for {@link #valueCheckTypeValueRaw()}
     */
    public ValueCheckTypeValue valueCheckTypeValue() {
        return ValueCheckTypeValue.get(valueCheckTypeValueRaw());
    }

    /**
     * Value Check Type Value
     *
     * @return the value as it was sent
     */
    public short valueCheckTypeValueRaw() {
        return (short) (buffer.getByte(offset + VALUE_CHECK_TYPE_VALUE_OFFSET) & 0xFF);
    }

    /**
     * Value Check Type Quantity
     *
     * @return the value, or null when the protocol declares none for {@link #valueCheckTypeQuantityRaw()}
     */
    public ValueCheckTypeQuantity valueCheckTypeQuantity() {
        return ValueCheckTypeQuantity.get(valueCheckTypeQuantityRaw());
    }

    /**
     * Value Check Type Quantity
     *
     * @return the value as it was sent
     */
    public short valueCheckTypeQuantityRaw() {
        return (short) (buffer.getByte(offset + VALUE_CHECK_TYPE_QUANTITY_OFFSET) & 0xFF);
    }

    /**
     * Auto Exec Type
     *
     * @return the value, or null when the protocol declares none for {@link #autoExecTypeRaw()}
     */
    public AutoExecType autoExecType() {
        return AutoExecType.get(autoExecTypeRaw());
    }

    /**
     * Auto Exec Type
     *
     * @return the value as it was sent
     */
    public short autoExecTypeRaw() {
        return (short) (buffer.getByte(offset + AUTO_EXEC_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Side Disclosure Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #sideDisclosureInstructionRaw()}
     */
    public SideDisclosureInstruction sideDisclosureInstruction() {
        return SideDisclosureInstruction.get(sideDisclosureInstructionRaw());
    }

    /**
     * Side Disclosure Instruction
     *
     * @return the value as it was sent
     */
    public short sideDisclosureInstructionRaw() {
        return (short) (buffer.getByte(offset + SIDE_DISCLOSURE_INSTRUCTION_OFFSET) & 0xFF);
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
     * Free Text 5
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText5() {
        return freeText5View.wrap(buffer, offset + FREE_TEXT_5_OFFSET);
    }

    /**
     * Xetra En Light Target Parties Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noTargetPartyIDs()} counts
     */
    public XetraEnLightTargetPartiesCompList xetraEnLightTargetPartiesComp() {
        return xetraEnLightTargetPartiesCompList.wrap(buffer, offset + XETRA_EN_LIGHT_TARGET_PARTIES_COMP_OFFSET, (int) noTargetPartyIDs());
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
        builder.append(", expireTime=").append(expireTime());
        builder.append(", autoExecExpiryTime=").append(autoExecExpiryTime());
        builder.append(", autoExecLimitPrice=").append(autoExecLimitPrice());
        builder.append(", partyIdClientId=").append(Long.toUnsignedString(partyIdClientId()));
        builder.append(", partyIdInvestmentDecisionMaker=").append(Long.toUnsignedString(partyIdInvestmentDecisionMaker()));
        builder.append(", executingTrader=").append(Long.toUnsignedString(executingTrader()));
        builder.append(", negotiationId=").append(negotiationId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", numberOfRespondents=").append(numberOfRespondents());
        builder.append(", settlDate=").append(settlDate());
        builder.append(", autoExecReferencePriceOffset=").append(autoExecReferencePriceOffset());
        builder.append(", autoExecMinNoOfQuotes=").append(autoExecMinNoOfQuotes());
        builder.append(", noTargetPartyIDs=").append(noTargetPartyIDs());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        QuoteType quoteType = quoteType();
        if (quoteType == null) {
            builder.append(", quoteType=").append(quoteTypeRaw());
        }
        else {
            builder.append(", quoteType=").append(quoteType.name());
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
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        ValueCheckTypeValue valueCheckTypeValue = valueCheckTypeValue();
        if (valueCheckTypeValue == null) {
            builder.append(", valueCheckTypeValue=").append(valueCheckTypeValueRaw());
        }
        else {
            builder.append(", valueCheckTypeValue=").append(valueCheckTypeValue.name());
        }
        ValueCheckTypeQuantity valueCheckTypeQuantity = valueCheckTypeQuantity();
        if (valueCheckTypeQuantity == null) {
            builder.append(", valueCheckTypeQuantity=").append(valueCheckTypeQuantityRaw());
        }
        else {
            builder.append(", valueCheckTypeQuantity=").append(valueCheckTypeQuantity.name());
        }
        AutoExecType autoExecType = autoExecType();
        if (autoExecType == null) {
            builder.append(", autoExecType=").append(autoExecTypeRaw());
        }
        else {
            builder.append(", autoExecType=").append(autoExecType.name());
        }
        SideDisclosureInstruction sideDisclosureInstruction = sideDisclosureInstruction();
        if (sideDisclosureInstruction == null) {
            builder.append(", sideDisclosureInstruction=").append(sideDisclosureInstructionRaw());
        }
        else {
            builder.append(", sideDisclosureInstruction=").append(sideDisclosureInstruction.name());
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
        PartyIdInvestmentDecisionMakerQualifier partyIdInvestmentDecisionMakerQualifier = partyIdInvestmentDecisionMakerQualifier();
        if (partyIdInvestmentDecisionMakerQualifier == null) {
            builder.append(", partyIdInvestmentDecisionMakerQualifier=").append(partyIdInvestmentDecisionMakerQualifierRaw());
        }
        else {
            builder.append(", partyIdInvestmentDecisionMakerQualifier=").append(partyIdInvestmentDecisionMakerQualifier.name());
        }
        OrderOrigination orderOrigination = orderOrigination();
        if (orderOrigination == null) {
            builder.append(", orderOrigination=").append(orderOriginationRaw());
        }
        else {
            builder.append(", orderOrigination=").append(orderOrigination.name());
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
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText4=").append(freeText4());
        builder.append(", freeText5=").append(freeText5());
        builder.append(", xetraEnLightTargetPartiesComp=[");
        XetraEnLightTargetPartiesCompList entries = xetraEnLightTargetPartiesComp();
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
