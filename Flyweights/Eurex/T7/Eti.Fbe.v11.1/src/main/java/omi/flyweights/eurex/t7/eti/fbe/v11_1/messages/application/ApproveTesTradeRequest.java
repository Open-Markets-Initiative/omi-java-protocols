package omi.flyweights.eurex.t7.eti.fbe.v11_1.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.CustOrderHandlingInst;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.ExecutingTraderQualifier;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.OrderAttributeLiquidityProvision;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.OrderAttributeRiskReduction;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.OrderOrigination;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.PartyIdInvestmentDecisionMakerQualifier;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.PositionEffect;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.Side;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.TradeReportType;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.TradingCapacity;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.enums.TrdType;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v11_1.types.TextView;

/**
 * Represents the ApproveTesTradeRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ApproveTesTradeRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Approve Tes Trade Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 242;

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
     * Where {@link #partyIdClientId()} starts, from the message's start.
     */
    public static final int PARTY_ID_CLIENT_ID_OFFSET = 18;

    /**
     * Where {@link #partyIdInvestmentDecisionMaker()} starts, from the message's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET = 26;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 34;

    /**
     * Where {@link #allocQty()} starts, from the message's start.
     */
    public static final int ALLOC_QTY_OFFSET = 42;

    /**
     * The decimal places of {@link #allocQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ALLOC_QTY_DECIMALS = 4;

    /**
     * Where {@link #compressionId()} starts, from the message's start.
     */
    public static final int COMPRESSION_ID_OFFSET = 50;

    /**
     * Where {@link #packageId()} starts, from the message's start.
     */
    public static final int PACKAGE_ID_OFFSET = 58;

    /**
     * Where {@link #allocId()} starts, from the message's start.
     */
    public static final int ALLOC_ID_OFFSET = 62;

    /**
     * Where {@link #tesExecId()} starts, from the message's start.
     */
    public static final int TES_EXEC_ID_OFFSET = 66;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 70;

    /**
     * Where {@link #relatedMarketSegmentId()} starts, from the message's start.
     */
    public static final int RELATED_MARKET_SEGMENT_ID_OFFSET = 74;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 78;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 80;

    /**
     * Where {@link #tradeReportType()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_TYPE_OFFSET = 81;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 82;

    /**
     * Where {@link #orderAttributeLiquidityProvision()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTE_LIQUIDITY_PROVISION_OFFSET = 83;

    /**
     * Where {@link #partyIdInvestmentDecisionMakerQualifier()} starts, from the message's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 84;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 85;

    /**
     * Where {@link #orderAttributeRiskReduction()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTE_RISK_REDUCTION_OFFSET = 86;

    /**
     * Where {@link #orderOrigination()} starts, from the message's start.
     */
    public static final int ORDER_ORIGINATION_OFFSET = 87;

    /**
     * Where {@link #tradeReportId()} starts, from the message's start.
     */
    public static final int TRADE_REPORT_ID_OFFSET = 88;

    /**
     * Where {@link #positionEffect()} starts, from the message's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 108;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 109;

    /**
     * Where {@link #partyExecutingTrader()} starts, from the message's start.
     */
    public static final int PARTY_EXECUTING_TRADER_OFFSET = 114;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 120;

    /**
     * Where {@link #freeText1()} starts, from the message's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 122;

    /**
     * Where {@link #freeText2()} starts, from the message's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 134;

    /**
     * Where {@link #freeText3()} starts, from the message's start.
     */
    public static final int FREE_TEXT_3_OFFSET = 146;

    /**
     * Where {@link #partyIdTakeUpTradingFirm()} starts, from the message's start.
     */
    public static final int PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET = 158;

    /**
     * Where {@link #partyIdPositionAccount()} starts, from the message's start.
     */
    public static final int PARTY_ID_POSITION_ACCOUNT_OFFSET = 163;

    /**
     * Where {@link #partyIdOrderOriginationFirm()} starts, from the message's start.
     */
    public static final int PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET = 195;

    /**
     * Where {@link #partyIdBeneficiary()} starts, from the message's start.
     */
    public static final int PARTY_ID_BENEFICIARY_OFFSET = 202;

    /**
     * Where {@link #partyIdLocationId()} starts, from the message's start.
     */
    public static final int PARTY_ID_LOCATION_ID_OFFSET = 211;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the message's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 213;

    /**
     * Where {@link #complianceText()} starts, from the message's start.
     */
    public static final int COMPLIANCE_TEXT_OFFSET = 214;

    /**
     * Where {@link #partyEndClientIdentification()} starts, from the message's start.
     */
    public static final int PARTY_END_CLIENT_IDENTIFICATION_OFFSET = 234;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView tradeReportIdView = new TextView(20, (byte) ' ', false, true);

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView accountView = new TextView(2, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText3View = new TextView(12, (byte) ' ', false, true);

    private final TextView partyIdTakeUpTradingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyIdPositionAccountView = new TextView(32, (byte) ' ', false, true);

    private final TextView partyIdOrderOriginationFirmView = new TextView(7, (byte) ' ', false, true);

    private final TextView partyIdBeneficiaryView = new TextView(9, (byte) ' ', false, true);

    private final TextView partyIdLocationIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView complianceTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView partyEndClientIdentificationView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ApproveTesTradeRequest() {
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
     * Alloc Qty
     *
     * @return the raw integer, the value times ten to the power of ALLOC_QTY_DECIMALS
     */
    public long allocQty() {
        return Codec.getLongLE(buffer, offset + ALLOC_QTY_OFFSET);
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
     * Package Id
     *
     * @return the value
     */
    public long packageId() {
        return Codec.getIntLE(buffer, offset + PACKAGE_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Tes Exec Id
     *
     * @return the value
     */
    public long tesExecId() {
        return Codec.getIntLE(buffer, offset + TES_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Related Market Segment Id
     *
     * @return the value
     */
    public int relatedMarketSegmentId() {
        return Codec.getIntLE(buffer, offset + RELATED_MARKET_SEGMENT_ID_OFFSET);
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
     * Order Attribute Risk Reduction
     *
     * @return the value, or null when the protocol declares none for {@link #orderAttributeRiskReductionRaw()}
     */
    public OrderAttributeRiskReduction orderAttributeRiskReduction() {
        return OrderAttributeRiskReduction.get(orderAttributeRiskReductionRaw());
    }

    /**
     * Order Attribute Risk Reduction
     *
     * @return the value as it was sent
     */
    public short orderAttributeRiskReductionRaw() {
        return (short) (buffer.getByte(offset + ORDER_ATTRIBUTE_RISK_REDUCTION_OFFSET) & 0xFF);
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
     * Party End Client Identification
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long partyEndClientIdentificationRaw() {
        return Codec.getUnsigned5BE(buffer, offset + PARTY_END_CLIENT_IDENTIFICATION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", partyIdClientId=").append(Long.toUnsignedString(partyIdClientId()));
        builder.append(", partyIdInvestmentDecisionMaker=").append(Long.toUnsignedString(partyIdInvestmentDecisionMaker()));
        builder.append(", executingTrader=").append(Long.toUnsignedString(executingTrader()));
        builder.append(", allocQty=").append(allocQty());
        builder.append(", compressionId=").append(Long.toUnsignedString(compressionId()));
        builder.append(", packageId=").append(packageId());
        builder.append(", allocId=").append(allocId());
        builder.append(", tesExecId=").append(tesExecId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", relatedMarketSegmentId=").append(relatedMarketSegmentId());
        TrdType trdType = trdType();
        if (trdType == null) {
            builder.append(", trdType=").append(trdTypeRaw());
        }
        else {
            builder.append(", trdType=").append(trdType.name());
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
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrderAttributeLiquidityProvision orderAttributeLiquidityProvision = orderAttributeLiquidityProvision();
        if (orderAttributeLiquidityProvision == null) {
            builder.append(", orderAttributeLiquidityProvision=").append(orderAttributeLiquidityProvisionRaw());
        }
        else {
            builder.append(", orderAttributeLiquidityProvision=").append(orderAttributeLiquidityProvision.name());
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
        OrderAttributeRiskReduction orderAttributeRiskReduction = orderAttributeRiskReduction();
        if (orderAttributeRiskReduction == null) {
            builder.append(", orderAttributeRiskReduction=").append(orderAttributeRiskReductionRaw());
        }
        else {
            builder.append(", orderAttributeRiskReduction=").append(orderAttributeRiskReduction.name());
        }
        OrderOrigination orderOrigination = orderOrigination();
        if (orderOrigination == null) {
            builder.append(", orderOrigination=").append(orderOriginationRaw());
        }
        else {
            builder.append(", orderOrigination=").append(orderOrigination.name());
        }
        builder.append(", tradeReportId=").append(tradeReportId());
        PositionEffect positionEffect = positionEffect();
        if (positionEffect == null) {
            builder.append(", positionEffect=").append(positionEffectRaw());
        }
        else {
            builder.append(", positionEffect=").append(positionEffect.name());
        }
        builder.append(", partyExecutingFirm=").append(partyExecutingFirm());
        builder.append(", partyExecutingTrader=").append(partyExecutingTrader());
        builder.append(", account=").append(account());
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText3=").append(freeText3());
        builder.append(", partyIdTakeUpTradingFirm=").append(partyIdTakeUpTradingFirm());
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
        builder.append(", partyEndClientIdentification=").append(partyEndClientIdentification());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
