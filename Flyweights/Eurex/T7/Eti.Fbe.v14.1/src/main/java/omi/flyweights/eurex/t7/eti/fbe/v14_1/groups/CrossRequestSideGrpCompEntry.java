package omi.flyweights.eurex.t7.eti.fbe.v14_1.groups;

import omi.flyweights.eurex.t7.eti.fbe.v14_1.enums.CrossMatchInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.enums.CustOrderHandlingInst;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.enums.ExecutingTraderQualifier;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.enums.InputSource;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.enums.OrderAttributeLiquidityProvision;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.enums.OrderAttributeRiskReduction;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.enums.OrderOrigination;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.enums.PartyIdInvestmentDecisionMakerQualifier;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.enums.PositionEffect;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.enums.SelfMatchPreventionInstruction;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.enums.Side;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.enums.TradingCapacity;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v14_1.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Cross Request Side Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class CrossRequestSideGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 192;

    /**
     * Where {@link #clOrdId()} starts, from the entry's start.
     */
    public static final int CL_ORD_ID_OFFSET = 0;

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
     * Where {@link #maximumPrice()} starts, from the entry's start.
     */
    public static final int MAXIMUM_PRICE_OFFSET = 32;

    /**
     * The decimal places of {@link #maximumPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MAXIMUM_PRICE_DECIMALS = 8;

    /**
     * Where {@link #matchInstCrossId()} starts, from the entry's start.
     */
    public static final int MATCH_INST_CROSS_ID_OFFSET = 40;

    /**
     * Where {@link #inputSource()} starts, from the entry's start.
     */
    public static final int INPUT_SOURCE_OFFSET = 44;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 45;

    /**
     * Where {@link #selfMatchPreventionInstruction()} starts, from the entry's start.
     */
    public static final int SELF_MATCH_PREVENTION_INSTRUCTION_OFFSET = 46;

    /**
     * Where {@link #crossMatchInstruction()} starts, from the entry's start.
     */
    public static final int CROSS_MATCH_INSTRUCTION_OFFSET = 47;

    /**
     * Where {@link #tradingCapacity()} starts, from the entry's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 48;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the entry's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 49;

    /**
     * Where {@link #orderAttributeLiquidityProvision()} starts, from the entry's start.
     */
    public static final int ORDER_ATTRIBUTE_LIQUIDITY_PROVISION_OFFSET = 50;

    /**
     * Where {@link #partyIdInvestmentDecisionMakerQualifier()} starts, from the entry's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 51;

    /**
     * Where {@link #orderAttributeRiskReduction()} starts, from the entry's start.
     */
    public static final int ORDER_ATTRIBUTE_RISK_REDUCTION_OFFSET = 52;

    /**
     * Where {@link #orderOrigination()} starts, from the entry's start.
     */
    public static final int ORDER_ORIGINATION_OFFSET = 53;

    /**
     * Where {@link #positionEffect()} starts, from the entry's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 54;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the entry's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 55;

    /**
     * Where {@link #account()} starts, from the entry's start.
     */
    public static final int ACCOUNT_OFFSET = 56;

    /**
     * Where {@link #partyIdPositionAccount()} starts, from the entry's start.
     */
    public static final int PARTY_ID_POSITION_ACCOUNT_OFFSET = 58;

    /**
     * Where {@link #freeText1()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_1_OFFSET = 90;

    /**
     * Where {@link #freeText2()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_2_OFFSET = 102;

    /**
     * Where {@link #freeText3()} starts, from the entry's start.
     */
    public static final int FREE_TEXT_3_OFFSET = 114;

    /**
     * Where {@link #partyIdOrderOriginationFirm()} starts, from the entry's start.
     */
    public static final int PARTY_ID_ORDER_ORIGINATION_FIRM_OFFSET = 126;

    /**
     * Where {@link #partyIdBeneficiary()} starts, from the entry's start.
     */
    public static final int PARTY_ID_BENEFICIARY_OFFSET = 133;

    /**
     * Where {@link #partyIdTakeUpTradingFirm()} starts, from the entry's start.
     */
    public static final int PARTY_ID_TAKE_UP_TRADING_FIRM_OFFSET = 142;

    /**
     * Where {@link #sideComplianceText()} starts, from the entry's start.
     */
    public static final int SIDE_COMPLIANCE_TEXT_OFFSET = 147;

    /**
     * Where {@link #partyIdLocationId()} starts, from the entry's start.
     */
    public static final int PARTY_ID_LOCATION_ID_OFFSET = 167;

    /**
     * Where {@link #partyEndClientIdentification()} starts, from the entry's start.
     */
    public static final int PARTY_END_CLIENT_IDENTIFICATION_OFFSET = 169;

    private final TextView accountView = new TextView(2, (byte) ' ', false, true);

    private final TextView partyIdPositionAccountView = new TextView(32, (byte) ' ', false, true);

    private final TextView freeText1View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText2View = new TextView(12, (byte) ' ', false, true);

    private final TextView freeText3View = new TextView(12, (byte) ' ', false, true);

    private final TextView partyIdOrderOriginationFirmView = new TextView(7, (byte) ' ', false, true);

    private final TextView partyIdBeneficiaryView = new TextView(9, (byte) ' ', false, true);

    private final TextView partyIdTakeUpTradingFirmView = new TextView(5, (byte) ' ', false, true);

    private final TextView sideComplianceTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView partyIdLocationIdView = new TextView(2, (byte) ' ', false, true);

    private final TextView partyEndClientIdentificationView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public CrossRequestSideGrpCompEntry() {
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
     * Cl Ord Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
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
     * Maximum Price
     *
     * @return the raw integer, the value times ten to the power of MAXIMUM_PRICE_DECIMALS
     */
    public long maximumPrice() {
        return Codec.getLongLE(buffer, offset + MAXIMUM_PRICE_OFFSET);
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
     * Input Source
     *
     * @return the value, or null when the protocol declares none for {@link #inputSourceRaw()}
     */
    public InputSource inputSource() {
        return InputSource.get(inputSourceRaw());
    }

    /**
     * Input Source
     *
     * @return the value as it was sent
     */
    public short inputSourceRaw() {
        return (short) (buffer.getByte(offset + INPUT_SOURCE_OFFSET) & 0xFF);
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
     * Side Compliance Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sideComplianceText() {
        return sideComplianceTextView.wrap(buffer, offset + SIDE_COMPLIANCE_TEXT_OFFSET);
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
        builder.append("clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", partyIdClientId=").append(Long.toUnsignedString(partyIdClientId()));
        builder.append(", partyIdInvestmentDecisionMaker=").append(Long.toUnsignedString(partyIdInvestmentDecisionMaker()));
        builder.append(", executingTrader=").append(Long.toUnsignedString(executingTrader()));
        builder.append(", maximumPrice=").append(maximumPrice());
        builder.append(", matchInstCrossId=").append(matchInstCrossId());
        InputSource inputSource = inputSource();
        if (inputSource == null) {
            builder.append(", inputSource=").append(inputSourceRaw());
        }
        else {
            builder.append(", inputSource=").append(inputSource.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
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
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        ExecutingTraderQualifier executingTraderQualifier = executingTraderQualifier();
        if (executingTraderQualifier == null) {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifierRaw());
        }
        else {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifier.name());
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
        PositionEffect positionEffect = positionEffect();
        if (positionEffect == null) {
            builder.append(", positionEffect=").append(positionEffectRaw());
        }
        else {
            builder.append(", positionEffect=").append(positionEffect.name());
        }
        CustOrderHandlingInst custOrderHandlingInst = custOrderHandlingInst();
        if (custOrderHandlingInst == null) {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInstRaw());
        }
        else {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst.name());
        }
        builder.append(", account=").append(account());
        builder.append(", partyIdPositionAccount=").append(partyIdPositionAccount());
        builder.append(", freeText1=").append(freeText1());
        builder.append(", freeText2=").append(freeText2());
        builder.append(", freeText3=").append(freeText3());
        builder.append(", partyIdOrderOriginationFirm=").append(partyIdOrderOriginationFirm());
        builder.append(", partyIdBeneficiary=").append(partyIdBeneficiary());
        builder.append(", partyIdTakeUpTradingFirm=").append(partyIdTakeUpTradingFirm());
        builder.append(", sideComplianceText=").append(sideComplianceText());
        builder.append(", partyIdLocationId=").append(partyIdLocationId());
        builder.append(", partyEndClientIdentification=").append(partyEndClientIdentification());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
