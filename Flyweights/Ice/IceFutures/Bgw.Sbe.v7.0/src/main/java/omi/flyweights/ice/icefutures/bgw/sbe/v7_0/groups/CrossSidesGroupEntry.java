package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.AllocHandlInst;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.CommodityDerivIndicator;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.CustOrderHandlingInst;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.DirectElectronicAccess;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.LiquidityProvision;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.ManualOrderIndicator;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.PositionEffect;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SelfMatchPreventionInstruction;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.Side;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.TradingCapacity;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Cross Sides Group.
 *
 * <p>
 * noSides
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class CrossSidesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 265;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the entry's start.
     */
    public static final int CL_ORD_ID_OFFSET = 1;

    /**
     * Where {@link #giveUpClearingFirm()} starts, from the entry's start.
     */
    public static final int GIVE_UP_CLEARING_FIRM_OFFSET = 9;

    /**
     * Where {@link #clearingFirm()} starts, from the entry's start.
     */
    public static final int CLEARING_FIRM_OFFSET = 13;

    /**
     * Where {@link #directElectronicAccess()} starts, from the entry's start.
     */
    public static final int DIRECT_ELECTRONIC_ACCESS_OFFSET = 17;

    /**
     * Where {@link #tradingCapacity()} starts, from the entry's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 18;

    /**
     * Where {@link #liquidityProvision()} starts, from the entry's start.
     */
    public static final int LIQUIDITY_PROVISION_OFFSET = 19;

    /**
     * Where {@link #commodityDerivIndicator()} starts, from the entry's start.
     */
    public static final int COMMODITY_DERIV_INDICATOR_OFFSET = 20;

    /**
     * Where {@link #investmentDecision()} starts, from the entry's start.
     */
    public static final int INVESTMENT_DECISION_OFFSET = 21;

    /**
     * Where {@link #executionDecision()} starts, from the entry's start.
     */
    public static final int EXECUTION_DECISION_OFFSET = 29;

    /**
     * Where {@link #clientIdCode()} starts, from the entry's start.
     */
    public static final int CLIENT_ID_CODE_OFFSET = 37;

    /**
     * Where {@link #mifidId()} starts, from the entry's start.
     */
    public static final int MIFID_ID_OFFSET = 45;

    /**
     * Where {@link #selfMatchPreventionId()} starts, from the entry's start.
     */
    public static final int SELF_MATCH_PREVENTION_ID_OFFSET = 53;

    /**
     * Where {@link #selfMatchPreventionInstruction()} starts, from the entry's start.
     */
    public static final int SELF_MATCH_PREVENTION_INSTRUCTION_OFFSET = 61;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the entry's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 62;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the entry's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 63;

    /**
     * Where {@link #positionEffect()} starts, from the entry's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 64;

    /**
     * Where {@link #allocHandlInst()} starts, from the entry's start.
     */
    public static final int ALLOC_HANDL_INST_OFFSET = 65;

    /**
     * Where {@link #clearingAccount()} starts, from the entry's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 66;

    /**
     * Where {@link #customerAccountRefId()} starts, from the entry's start.
     */
    public static final int CUSTOMER_ACCOUNT_REF_ID_OFFSET = 80;

    /**
     * Where {@link #memo()} starts, from the entry's start.
     */
    public static final int MEMO_OFFSET = 92;

    /**
     * Where {@link #allocationAccount()} starts, from the entry's start.
     */
    public static final int ALLOCATION_ACCOUNT_OFFSET = 122;

    /**
     * Where {@link #onBehalfOfCompId()} starts, from the entry's start.
     */
    public static final int ON_BEHALF_OF_COMP_ID_OFFSET = 142;

    /**
     * Where {@link #onBehalfOfSubId()} starts, from the entry's start.
     */
    public static final int ON_BEHALF_OF_SUB_ID_OFFSET = 183;

    /**
     * Where {@link #onBehalfOfLocationId()} starts, from the entry's start.
     */
    public static final int ON_BEHALF_OF_LOCATION_ID_OFFSET = 224;

    private final TextView clearingAccountView = new TextView(14, (byte) '\u0000', false, true);

    private final TextView customerAccountRefIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView memoView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView allocationAccountView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView onBehalfOfCompIdView = new TextView(41, (byte) '\u0000', false, true);

    private final TextView onBehalfOfSubIdView = new TextView(41, (byte) '\u0000', false, true);

    private final TextView onBehalfOfLocationIdView = new TextView(41, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public CrossSidesGroupEntry() {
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
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * clOrdID
     *
     * @return the value
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * giveUpClearingFirm
     *
     * @return the value
     */
    public int giveUpClearingFirm() {
        return Codec.getIntLE(buffer, offset + GIVE_UP_CLEARING_FIRM_OFFSET);
    }

    /**
     * clearingFirm
     *
     * @return the value
     */
    public int clearingFirm() {
        return Codec.getIntLE(buffer, offset + CLEARING_FIRM_OFFSET);
    }

    /**
     * directElectronicAccess
     *
     * @return the value, or null when the protocol declares none for {@link #directElectronicAccessRaw()}
     */
    public DirectElectronicAccess directElectronicAccess() {
        return DirectElectronicAccess.get(directElectronicAccessRaw());
    }

    /**
     * directElectronicAccess
     *
     * @return the value as it was sent
     */
    public short directElectronicAccessRaw() {
        return (short) (buffer.getByte(offset + DIRECT_ELECTRONIC_ACCESS_OFFSET) & 0xFF);
    }

    /**
     * tradingCapacity
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCapacityRaw()}
     */
    public TradingCapacity tradingCapacity() {
        return TradingCapacity.get(tradingCapacityRaw());
    }

    /**
     * tradingCapacity
     *
     * @return the value as it was sent
     */
    public short tradingCapacityRaw() {
        return (short) (buffer.getByte(offset + TRADING_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * liquidityProvision
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityProvisionRaw()}
     */
    public LiquidityProvision liquidityProvision() {
        return LiquidityProvision.get(liquidityProvisionRaw());
    }

    /**
     * liquidityProvision
     *
     * @return the value as it was sent
     */
    public short liquidityProvisionRaw() {
        return (short) (buffer.getByte(offset + LIQUIDITY_PROVISION_OFFSET) & 0xFF);
    }

    /**
     * commodityDerivIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #commodityDerivIndicatorRaw()}
     */
    public CommodityDerivIndicator commodityDerivIndicator() {
        return CommodityDerivIndicator.get(commodityDerivIndicatorRaw());
    }

    /**
     * commodityDerivIndicator
     *
     * @return the value as it was sent
     */
    public short commodityDerivIndicatorRaw() {
        return (short) (buffer.getByte(offset + COMMODITY_DERIV_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * investmentDecision
     *
     * @return the value
     */
    public long investmentDecision() {
        return Codec.getLongLE(buffer, offset + INVESTMENT_DECISION_OFFSET);
    }

    /**
     * executionDecision
     *
     * @return the value
     */
    public long executionDecision() {
        return Codec.getLongLE(buffer, offset + EXECUTION_DECISION_OFFSET);
    }

    /**
     * clientIDCode
     *
     * @return the value
     */
    public long clientIdCode() {
        return Codec.getLongLE(buffer, offset + CLIENT_ID_CODE_OFFSET);
    }

    /**
     * mifidID
     *
     * @return the value
     */
    public long mifidId() {
        return Codec.getLongLE(buffer, offset + MIFID_ID_OFFSET);
    }

    /**
     * selfMatchPreventionID
     *
     * @return the value
     */
    public long selfMatchPreventionId() {
        return Codec.getLongLE(buffer, offset + SELF_MATCH_PREVENTION_ID_OFFSET);
    }

    /**
     * selfMatchPreventionInstruction
     *
     * @return the value, or null when the protocol declares none for {@link #selfMatchPreventionInstructionRaw()}
     */
    public SelfMatchPreventionInstruction selfMatchPreventionInstruction() {
        return SelfMatchPreventionInstruction.get(selfMatchPreventionInstructionRaw());
    }

    /**
     * selfMatchPreventionInstruction
     *
     * @return the value as it was sent
     */
    public char selfMatchPreventionInstructionRaw() {
        return (char) (buffer.getByte(offset + SELF_MATCH_PREVENTION_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * manualOrderIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #manualOrderIndicatorRaw()}
     */
    public ManualOrderIndicator manualOrderIndicator() {
        return ManualOrderIndicator.get(manualOrderIndicatorRaw());
    }

    /**
     * manualOrderIndicator
     *
     * @return the value as it was sent
     */
    public short manualOrderIndicatorRaw() {
        return (short) (buffer.getByte(offset + MANUAL_ORDER_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * custOrderHandlingInst
     *
     * @return the value, or null when the protocol declares none for {@link #custOrderHandlingInstRaw()}
     */
    public CustOrderHandlingInst custOrderHandlingInst() {
        return CustOrderHandlingInst.get(custOrderHandlingInstRaw());
    }

    /**
     * custOrderHandlingInst
     *
     * @return the value as it was sent
     */
    public char custOrderHandlingInstRaw() {
        return (char) (buffer.getByte(offset + CUST_ORDER_HANDLING_INST_OFFSET) & 0xFF);
    }

    /**
     * positionEffect
     *
     * @return the value, or null when the protocol declares none for {@link #positionEffectRaw()}
     */
    public PositionEffect positionEffect() {
        return PositionEffect.get(positionEffectRaw());
    }

    /**
     * positionEffect
     *
     * @return the value as it was sent
     */
    public char positionEffectRaw() {
        return (char) (buffer.getByte(offset + POSITION_EFFECT_OFFSET) & 0xFF);
    }

    /**
     * allocHandlInst
     *
     * @return the value, or null when the protocol declares none for {@link #allocHandlInstRaw()}
     */
    public AllocHandlInst allocHandlInst() {
        return AllocHandlInst.get(allocHandlInstRaw());
    }

    /**
     * allocHandlInst
     *
     * @return the value as it was sent
     */
    public char allocHandlInstRaw() {
        return (char) (buffer.getByte(offset + ALLOC_HANDL_INST_OFFSET) & 0xFF);
    }

    /**
     * clearingAccount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * customerAccountRefID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView customerAccountRefId() {
        return customerAccountRefIdView.wrap(buffer, offset + CUSTOMER_ACCOUNT_REF_ID_OFFSET);
    }

    /**
     * memo
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView memo() {
        return memoView.wrap(buffer, offset + MEMO_OFFSET);
    }

    /**
     * allocationAccount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView allocationAccount() {
        return allocationAccountView.wrap(buffer, offset + ALLOCATION_ACCOUNT_OFFSET);
    }

    /**
     * onBehalfOfCompId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView onBehalfOfCompId() {
        return onBehalfOfCompIdView.wrap(buffer, offset + ON_BEHALF_OF_COMP_ID_OFFSET);
    }

    /**
     * onBehalfOfSubID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView onBehalfOfSubId() {
        return onBehalfOfSubIdView.wrap(buffer, offset + ON_BEHALF_OF_SUB_ID_OFFSET);
    }

    /**
     * onBehalfOfLocationID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView onBehalfOfLocationId() {
        return onBehalfOfLocationIdView.wrap(buffer, offset + ON_BEHALF_OF_LOCATION_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        Side side = side();
        if (side == null) {
            builder.append("side=").append(sideRaw());
        }
        else {
            builder.append("side=").append(side.name());
        }
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", giveUpClearingFirm=").append(giveUpClearingFirm());
        builder.append(", clearingFirm=").append(clearingFirm());
        DirectElectronicAccess directElectronicAccess = directElectronicAccess();
        if (directElectronicAccess == null) {
            builder.append(", directElectronicAccess=").append(directElectronicAccessRaw());
        }
        else {
            builder.append(", directElectronicAccess=").append(directElectronicAccess.name());
        }
        TradingCapacity tradingCapacity = tradingCapacity();
        if (tradingCapacity == null) {
            builder.append(", tradingCapacity=").append(tradingCapacityRaw());
        }
        else {
            builder.append(", tradingCapacity=").append(tradingCapacity.name());
        }
        LiquidityProvision liquidityProvision = liquidityProvision();
        if (liquidityProvision == null) {
            builder.append(", liquidityProvision=").append(liquidityProvisionRaw());
        }
        else {
            builder.append(", liquidityProvision=").append(liquidityProvision.name());
        }
        CommodityDerivIndicator commodityDerivIndicator = commodityDerivIndicator();
        if (commodityDerivIndicator == null) {
            builder.append(", commodityDerivIndicator=").append(commodityDerivIndicatorRaw());
        }
        else {
            builder.append(", commodityDerivIndicator=").append(commodityDerivIndicator.name());
        }
        builder.append(", investmentDecision=").append(investmentDecision());
        builder.append(", executionDecision=").append(executionDecision());
        builder.append(", clientIdCode=").append(clientIdCode());
        builder.append(", mifidId=").append(mifidId());
        builder.append(", selfMatchPreventionId=").append(selfMatchPreventionId());
        SelfMatchPreventionInstruction selfMatchPreventionInstruction = selfMatchPreventionInstruction();
        if (selfMatchPreventionInstruction == null) {
            builder.append(", selfMatchPreventionInstruction=").append(selfMatchPreventionInstructionRaw());
        }
        else {
            builder.append(", selfMatchPreventionInstruction=").append(selfMatchPreventionInstruction.name());
        }
        ManualOrderIndicator manualOrderIndicator = manualOrderIndicator();
        if (manualOrderIndicator == null) {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicatorRaw());
        }
        else {
            builder.append(", manualOrderIndicator=").append(manualOrderIndicator.name());
        }
        CustOrderHandlingInst custOrderHandlingInst = custOrderHandlingInst();
        if (custOrderHandlingInst == null) {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInstRaw());
        }
        else {
            builder.append(", custOrderHandlingInst=").append(custOrderHandlingInst.name());
        }
        PositionEffect positionEffect = positionEffect();
        if (positionEffect == null) {
            builder.append(", positionEffect=").append(positionEffectRaw());
        }
        else {
            builder.append(", positionEffect=").append(positionEffect.name());
        }
        AllocHandlInst allocHandlInst = allocHandlInst();
        if (allocHandlInst == null) {
            builder.append(", allocHandlInst=").append(allocHandlInstRaw());
        }
        else {
            builder.append(", allocHandlInst=").append(allocHandlInst.name());
        }
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", customerAccountRefId=").append(customerAccountRefId());
        builder.append(", memo=").append(memo());
        builder.append(", allocationAccount=").append(allocationAccount());
        builder.append(", onBehalfOfCompId=").append(onBehalfOfCompId());
        builder.append(", onBehalfOfSubId=").append(onBehalfOfSubId());
        builder.append(", onBehalfOfLocationId=").append(onBehalfOfLocationId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
