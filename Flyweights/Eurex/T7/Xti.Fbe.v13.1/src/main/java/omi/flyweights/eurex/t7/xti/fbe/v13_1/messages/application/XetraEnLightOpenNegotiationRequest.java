package omi.flyweights.eurex.t7.xti.fbe.v13_1.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.AutoExecType;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.BidPxIsLocked;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.ExecutingTraderQualifier;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.NumberOfRespDisclosureInstruction;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.OfferPxIsLocked;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.OrderAttributeLiquidityProvision;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.OrderOrigination;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.PartyIdInvestmentDecisionMakerQualifier;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.QuoteCondition;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.RespondentType;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.Side;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.SideDisclosureInstruction;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.SideIsLocked;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.TradingCapacity;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.ValueCheckTypeQuantity;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.enums.ValueCheckTypeValue;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.groups.XetraEnLightTargetPartiesCompEntry;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.groups.XetraEnLightTargetPartiesCompList;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v13_1.types.TextView;

/**
 * Represents the XetraEnLightOpenNegotiationRequest message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class XetraEnLightOpenNegotiationRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Xetra En Light Open Negotiation Request";

    /**
     * The least length of the message in bytes, with no Xetra En Light Target Parties Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 330;

    /**
     * Where {@link #networkMsgId()} starts, from the message's start.
     */
    public static final int NETWORK_MSG_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 14;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 18;

    /**
     * Where {@link #bidPx()} starts, from the message's start.
     */
    public static final int BID_PX_OFFSET = 26;

    /**
     * The decimal places of {@link #bidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_DECIMALS = 8;

    /**
     * Where {@link #offerPx()} starts, from the message's start.
     */
    public static final int OFFER_PX_OFFSET = 34;

    /**
     * The decimal places of {@link #offerPx()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PX_DECIMALS = 8;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 42;

    /**
     * The decimal places of {@link #orderQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_QTY_DECIMALS = 4;

    /**
     * Where {@link #validUntilTime()} starts, from the message's start.
     */
    public static final int VALID_UNTIL_TIME_OFFSET = 50;

    /**
     * Where {@link #autoExecLimitPrice()} starts, from the message's start.
     */
    public static final int AUTO_EXEC_LIMIT_PRICE_OFFSET = 58;

    /**
     * The decimal places of {@link #autoExecLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUTO_EXEC_LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #partyIdClientId()} starts, from the message's start.
     */
    public static final int PARTY_ID_CLIENT_ID_OFFSET = 66;

    /**
     * Where {@link #partyIdInvestmentDecisionMaker()} starts, from the message's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET = 74;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 82;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 90;

    /**
     * Where {@link #settlDate()} starts, from the message's start.
     */
    public static final int SETTL_DATE_OFFSET = 94;

    /**
     * Where {@link #autoExecExposureDuration()} starts, from the message's start.
     */
    public static final int AUTO_EXEC_EXPOSURE_DURATION_OFFSET = 98;

    /**
     * Where {@link #autoExecReferencePriceOffset()} starts, from the message's start.
     */
    public static final int AUTO_EXEC_REFERENCE_PRICE_OFFSET_OFFSET = 102;

    /**
     * Where {@link #autoExecMinNoOfQuotes()} starts, from the message's start.
     */
    public static final int AUTO_EXEC_MIN_NO_OF_QUOTES_OFFSET = 106;

    /**
     * Where {@link #noTargetPartyIDs()} starts, from the message's start.
     */
    public static final int NO_TARGET_PARTY_I_DS_OFFSET = 110;

    /**
     * Where {@link #numberOfRespDisclosureInstruction()} starts, from the message's start.
     */
    public static final int NUMBER_OF_RESP_DISCLOSURE_INSTRUCTION_OFFSET = 111;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 112;

    /**
     * Where {@link #valueCheckTypeValue()} starts, from the message's start.
     */
    public static final int VALUE_CHECK_TYPE_VALUE_OFFSET = 113;

    /**
     * Where {@link #valueCheckTypeQuantity()} starts, from the message's start.
     */
    public static final int VALUE_CHECK_TYPE_QUANTITY_OFFSET = 114;

    /**
     * Where {@link #respondentType()} starts, from the message's start.
     */
    public static final int RESPONDENT_TYPE_OFFSET = 115;

    /**
     * Where {@link #bidPxIsLocked()} starts, from the message's start.
     */
    public static final int BID_PX_IS_LOCKED_OFFSET = 116;

    /**
     * Where {@link #offerPxIsLocked()} starts, from the message's start.
     */
    public static final int OFFER_PX_IS_LOCKED_OFFSET = 117;

    /**
     * Where {@link #sideIsLocked()} starts, from the message's start.
     */
    public static final int SIDE_IS_LOCKED_OFFSET = 118;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 119;

    /**
     * Where {@link #autoExecType()} starts, from the message's start.
     */
    public static final int AUTO_EXEC_TYPE_OFFSET = 120;

    /**
     * Where {@link #sideDisclosureInstruction()} starts, from the message's start.
     */
    public static final int SIDE_DISCLOSURE_INSTRUCTION_OFFSET = 121;

    /**
     * Where {@link #orderAttributeLiquidityProvision()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTE_LIQUIDITY_PROVISION_OFFSET = 122;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 123;

    /**
     * Where {@link #partyIdInvestmentDecisionMakerQualifier()} starts, from the message's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 124;

    /**
     * Where {@link #orderOrigination()} starts, from the message's start.
     */
    public static final int ORDER_ORIGINATION_OFFSET = 125;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 126;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 127;

    /**
     * Where {@link #partyExecutingTrader()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_TRADER_OFFSET = 132;

    /**
     * Where {@link #freeText5()} starts, from the message's start.
     */
    public static final int FREE_TEXT_5_OFFSET = 138;

    /**
     * Where {@link #quoteReqId()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_OFFSET = 270;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 290;

    /**
     * Where {@link #freeText2()} starts, from the message's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 302;

    /**
     * Where {@link #freeText4()} starts, from the message's start.
     */
    public static final int FREE_TEXT_4_OFFSET = 314;

    /**
     * Where {@link #xetraEnLightTargetPartiesComp()} starts, from the message's start.
     */
    public static final int XETRA_EN_LIGHT_TARGET_PARTIES_COMP_OFFSET = 330;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView freeText5View = new TextView(132, (byte) ' ', false, true);

    private final TextView quoteReqIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText4View = new TextView(16, (byte) ' ', false, true);

    private final XetraEnLightTargetPartiesCompList xetraEnLightTargetPartiesCompList = new XetraEnLightTargetPartiesCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public XetraEnLightOpenNegotiationRequest() {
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
     * Network Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView networkMsgId() {
        return networkMsgIdView.wrap(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Network Msg Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long networkMsgIdRaw() {
        return Codec.getLongBE(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sender Sub Id
     *
     * @return the value
     */
    public long senderSubId() {
        return Codec.getIntLE(buffer, offset + SENDER_SUB_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Valid Until Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long validUntilTime() {
        return Codec.getLongLE(buffer, offset + VALID_UNTIL_TIME_OFFSET);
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
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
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
     * Auto Exec Exposure Duration
     *
     * @return the value
     */
    public long autoExecExposureDuration() {
        return Codec.getIntLE(buffer, offset + AUTO_EXEC_EXPOSURE_DURATION_OFFSET) & 0xFFFFFFFFL;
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
     * Quote Req Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteReqId() {
        return quoteReqIdView.wrap(buffer, offset + QUOTE_REQ_ID_OFFSET);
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
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", securityId=").append(securityId());
        builder.append(", bidPx=").append(bidPx());
        builder.append(", offerPx=").append(offerPx());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", validUntilTime=").append(validUntilTime());
        builder.append(", autoExecLimitPrice=").append(autoExecLimitPrice());
        builder.append(", partyIdClientId=").append(Long.toUnsignedString(partyIdClientId()));
        builder.append(", partyIdInvestmentDecisionMaker=").append(Long.toUnsignedString(partyIdInvestmentDecisionMaker()));
        builder.append(", executingTrader=").append(Long.toUnsignedString(executingTrader()));
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", settlDate=").append(settlDate());
        builder.append(", autoExecExposureDuration=").append(autoExecExposureDuration());
        builder.append(", autoExecReferencePriceOffset=").append(autoExecReferencePriceOffset());
        builder.append(", autoExecMinNoOfQuotes=").append(autoExecMinNoOfQuotes());
        builder.append(", noTargetPartyIDs=").append(noTargetPartyIDs());
        NumberOfRespDisclosureInstruction numberOfRespDisclosureInstruction = numberOfRespDisclosureInstruction();
        if (numberOfRespDisclosureInstruction == null) {
            builder.append(", numberOfRespDisclosureInstruction=").append(numberOfRespDisclosureInstructionRaw());
        }
        else {
            builder.append(", numberOfRespDisclosureInstruction=").append(numberOfRespDisclosureInstruction.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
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
        builder.append(", freeText5=").append(freeText5());
        builder.append(", quoteReqId=").append(quoteReqId());
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText4=").append(freeText4());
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
