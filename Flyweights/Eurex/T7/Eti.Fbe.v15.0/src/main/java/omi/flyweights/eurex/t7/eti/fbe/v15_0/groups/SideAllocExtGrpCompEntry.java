package omi.flyweights.eurex.t7.eti.fbe.v15_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.CustOrderHandlingInst;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.ExecutingTraderQualifier;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.OrderAttributeLiquidityProvision;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.OrderAttributeRiskReduction;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.OrderOrigination;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.PartyIdInvestmentDecisionMakerQualifier;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.PositionEffect;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.Side;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.TradeAllocStatus;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.TradingCapacity;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Side Alloc Ext Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SideAllocExtGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 200;

    /**
     * Where {@link #allocQty()} starts, from the entry's start.
     */
    public static final int ALLOC_QTY_OFFSET = 0;

    /**
     * The decimal places of {@link #allocQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ALLOC_QTY_DECIMALS = 4;

    /**
     * Where {@link #partyIdClientId()} starts, from the entry's start.
     */
    public static final int PARTY_ID_CLIENT_ID_OFFSET = 8;

    /**
     * Where {@link #partyIdInvestmentDecisionMaker()} starts, from the entry's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET = 16;

    /**
     * Where {@link #executingTrader()} starts, from the entry's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 24;

    /**
     * Where {@link #individualAllocId()} starts, from the entry's start.
     */
    public static final int INDIVIDUAL_ALLOC_ID_OFFSET = 32;

    /**
     * Where {@link #partyExecutingFirm()} starts, from the entry's start.
     */
    public static final int PARTY_EXECUTING_FIRM_OFFSET = 36;

    /**
     * Where {@link #partyExecutingTrader()} starts, from the entry's start.
     */
    public static final int PARTY_EXECUTING_TRADER_OFFSET = 41;

    /**
     * Where {@link #tesEnrichmentRuleId()} starts, from the entry's start.
     */
    public static final int TES_ENRICHMENT_RULE_ID_OFFSET = 48;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 52;

    /**
     * Where {@link #tradeAllocStatus()} starts, from the entry's start.
     */
    public static final int TRADE_ALLOC_STATUS_OFFSET = 53;

    /**
     * Where {@link #tradingCapacity()} starts, from the entry's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 54;

    /**
     * Where {@link #positionEffect()} starts, from the entry's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 55;

    /**
     * Where {@link #orderAttributeLiquidityProvision()} starts, from the entry's start.
     */
    public static final int ORDER_ATTRIBUTE_LIQUIDITY_PROVISION_OFFSET = 56;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the entry's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 57;

    /**
     * Where {@link #partyIdInvestmentDecisionMakerQualifier()} starts, from the entry's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 58;

    /**
     * Where {@link #orderAttributeRiskReduction()} starts, from the entry's start.
     */
    public static final int ORDER_ATTRIBUTE_RISK_REDUCTION_OFFSET = 59;

    /**
     * Where {@link #orderOrigination()} starts, from the entry's start.
     */
    public static final int ORDER_ORIGINATION_OFFSET = 60;

    /**
     * Where {@link #account()} starts, from the entry's start.
     */
    public static final int ACCOUNT_OFFSET = 61;

    /**
     * Where {@link #partyIdPositionAccount()} starts, from the entry's start.
     */
    public static final int PARTY_ID_POSITION_ACCOUNT_OFFSET = 63;

    /**
     * Where {@link #partyIdTakeUpTradingFirm()} starts, from the entry's start.
     */
    public static final int PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET = 95;

    /**
     * Where {@link #freeText1()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 100;

    /**
     * Where {@link #freeText2()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 112;

    /**
     * Where {@link #freeText3()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_3_OFFSET = 124;

    /**
     * Where {@link #partyIdOrderOriginationFirm()} starts, from the entry's start.
     */
    public static final int PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET = 136;

    /**
     * Where {@link #partyIdBeneficiary()} starts, from the entry's start.
     */
    public static final int PARTY_ID_BENEFICIARY_OFFSET = 143;

    /**
     * Where {@link #partyIdLocationId()} starts, from the entry's start.
     */
    public static final int PARTY_ID_LOCATION_ID_OFFSET = 152;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the entry's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 154;

    /**
     * Where {@link #complianceText()} starts, from the entry's start.
     */
    public static final int COMPLIANCE_TEXT_OFFSET = 155;

    /**
     * Where {@link #partyEndClientIdentification()} starts, from the entry's start.
     */
    public static final int PARTY_END_CLIENT_IDENTIFICATION_OFFSET = 175;

    private final TextView partyExecutingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView partyExecutingTraderView = new TextView(6, (byte) ' ', false, true);

    private final TextView accountView = new TextView(2, (byte) ' ', false, true);

    private final TextView partyIdPositionAccountView = new TextView(32, (byte) ' ', false, true);

    private final TextView partyIdTakeUpTradingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText3View = new TextView(12, (byte) ' ', false, true);

    private final TextView partyIdOrderOriginationFirmView = new TextView(7, (byte) ' ', false, true);

    private final TextView partyIdBeneficiaryView = new TextView(9, (byte) ' ', false, true);

    private final TextView partyIdLocationIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView complianceTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView partyEndClientIdentificationView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SideAllocExtGrpCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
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
     * Individual Alloc Id
     *
     * @return the value
     */
    public long individualAllocId() {
        return Codec.getIntLE(buffer, offset + INDIVIDUAL_ALLOC_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Tes Enrichment Rule Id
     *
     * @return the value
     */
    public long tesEnrichmentRuleId() {
        return Codec.getIntLE(buffer, offset + TES_ENRICHMENT_RULE_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("allocQty=").append(allocQty());
        builder.append(", partyIdClientId=").append(Long.toUnsignedString(partyIdClientId()));
        builder.append(", partyIdInvestmentDecisionMaker=").append(Long.toUnsignedString(partyIdInvestmentDecisionMaker()));
        builder.append(", executingTrader=").append(Long.toUnsignedString(executingTrader()));
        builder.append(", individualAllocId=").append(individualAllocId());
        builder.append(", partyExecutingFirm=").append(partyExecutingFirm());
        builder.append(", partyExecutingTrader=").append(partyExecutingTrader());
        builder.append(", tesEnrichmentRuleId=").append(tesEnrichmentRuleId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        TradeAllocStatus tradeAllocStatus = tradeAllocStatus();
        if (tradeAllocStatus == null) {
            builder.append(", tradeAllocStatus=").append(tradeAllocStatusRaw());
        }
        else {
            builder.append(", tradeAllocStatus=").append(tradeAllocStatus.name());
        }
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        PositionEffect positionEffect = positionEffect();
        if (positionEffect == null) {
            builder.append(", positionEffect=").append(positionEffectRaw());
        }
        else {
            builder.append(", positionEffect=").append(positionEffect.name());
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
        builder.append(", account=").append(account());
        builder.append(", partyIdPositionAccount=").append(partyIdPositionAccount());
        builder.append(", partyIdTakeUpTradingFirm=").append(partyIdTakeUpTradingFirm());
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText3=").append(freeText3());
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
