package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.AllocHandlInst;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.CommodityDerivIndicator;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.CustOrderHandlingInst;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.DirectElectronicAccess;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.ExecInst;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.LiquidityProvision;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.ManualOrderIndicator;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OrdType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OrderState;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.OrderStatus;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.PositionEffect;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SelfMatchPreventionInstruction;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.Side;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.TimeInForce;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.TradingCapacity;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the ExecutionReportSnapshotMessage message from the Bgw protocol.
 *
 * <p>
 * ExecutionReport_SnapshotMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExecutionReportSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Execution Report Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 380;

    /**
     * Where {@link #originatorUserId()} starts, from the message's start.
     */
    public static final int ORIGINATOR_USER_ID_OFFSET = 0;

    /**
     * Where {@link #systemId()} starts, from the message's start.
     */
    public static final int SYSTEM_ID_OFFSET = 20;

    /**
     * Where {@link #systemSequenceId()} starts, from the message's start.
     */
    public static final int SYSTEM_SEQUENCE_ID_OFFSET = 28;

    /**
     * Where {@link #transactTimeUtcTimestamp()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_UTC_TIMESTAMP_OFFSET = 32;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 40;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 48;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 52;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 53;

    /**
     * Where {@link #originalSystemId()} starts, from the message's start.
     */
    public static final int ORIGINAL_SYSTEM_ID_OFFSET = 54;

    /**
     * Where {@link #originalCreationTimestamp()} starts, from the message's start.
     */
    public static final int ORIGINAL_CREATION_TIMESTAMP_OFFSET = 62;

    /**
     * Where {@link #maxShow()} starts, from the message's start.
     */
    public static final int MAX_SHOW_OFFSET = 70;

    /**
     * The decimal places of {@link #maxShow()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_SHOW_DECIMALS = 9;

    /**
     * Where {@link #leavesQty()} starts, from the message's start.
     */
    public static final int LEAVES_QTY_OFFSET = 78;

    /**
     * The decimal places of {@link #leavesQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LEAVES_QTY_DECIMALS = 9;

    /**
     * Where {@link #cumQty()} starts, from the message's start.
     */
    public static final int CUM_QTY_OFFSET = 86;

    /**
     * The decimal places of {@link #cumQty()}: its raw integer is the value times ten to this power.
     */
    public static final int CUM_QTY_DECIMALS = 9;

    /**
     * Where {@link #priceOptional()} starts, from the message's start.
     */
    public static final int PRICE_OPTIONAL_OFFSET = 94;

    /**
     * The decimal places of {@link #priceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 102;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 9;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 110;

    /**
     * Where {@link #timePriority()} starts, from the message's start.
     */
    public static final int TIME_PRIORITY_OFFSET = 112;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 120;

    /**
     * Where {@link #orderStatus()} starts, from the message's start.
     */
    public static final int ORDER_STATUS_OFFSET = 121;

    /**
     * Where {@link #orderState()} starts, from the message's start.
     */
    public static final int ORDER_STATE_OFFSET = 122;

    /**
     * Where {@link #giveUpClearingFirm()} starts, from the message's start.
     */
    public static final int GIVE_UP_CLEARING_FIRM_OFFSET = 123;

    /**
     * Where {@link #clearingFirmOptional()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_OPTIONAL_OFFSET = 127;

    /**
     * Where {@link #directElectronicAccess()} starts, from the message's start.
     */
    public static final int DIRECT_ELECTRONIC_ACCESS_OFFSET = 131;

    /**
     * Where {@link #tradingCapacity()} starts, from the message's start.
     */
    public static final int TRADING_CAPACITY_OFFSET = 132;

    /**
     * Where {@link #liquidityProvision()} starts, from the message's start.
     */
    public static final int LIQUIDITY_PROVISION_OFFSET = 133;

    /**
     * Where {@link #commodityDerivIndicator()} starts, from the message's start.
     */
    public static final int COMMODITY_DERIV_INDICATOR_OFFSET = 134;

    /**
     * Where {@link #investmentDecision()} starts, from the message's start.
     */
    public static final int INVESTMENT_DECISION_OFFSET = 135;

    /**
     * Where {@link #executionDecision()} starts, from the message's start.
     */
    public static final int EXECUTION_DECISION_OFFSET = 143;

    /**
     * Where {@link #clientIdCode()} starts, from the message's start.
     */
    public static final int CLIENT_ID_CODE_OFFSET = 151;

    /**
     * Where {@link #mifidId()} starts, from the message's start.
     */
    public static final int MIFID_ID_OFFSET = 159;

    /**
     * Where {@link #selfMatchPreventionId()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_ID_OFFSET = 167;

    /**
     * Where {@link #selfMatchPreventionInstruction()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_INSTRUCTION_OFFSET = 175;

    /**
     * Where {@link #manualOrderIndicator()} starts, from the message's start.
     */
    public static final int MANUAL_ORDER_INDICATOR_OFFSET = 176;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 177;

    /**
     * Where {@link #custOrderHandlingInst()} starts, from the message's start.
     */
    public static final int CUST_ORDER_HANDLING_INST_OFFSET = 178;

    /**
     * Where {@link #positionEffect()} starts, from the message's start.
     */
    public static final int POSITION_EFFECT_OFFSET = 179;

    /**
     * Where {@link #allocHandlInst()} starts, from the message's start.
     */
    public static final int ALLOC_HANDL_INST_OFFSET = 180;

    /**
     * Where {@link #clearingAccountOptional()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OPTIONAL_OFFSET = 181;

    /**
     * Where {@link #customerAccountRefId()} starts, from the message's start.
     */
    public static final int CUSTOMER_ACCOUNT_REF_ID_OFFSET = 195;

    /**
     * Where {@link #memo()} starts, from the message's start.
     */
    public static final int MEMO_OFFSET = 207;

    /**
     * Where {@link #allocationAccount()} starts, from the message's start.
     */
    public static final int ALLOCATION_ACCOUNT_OFFSET = 237;

    /**
     * Where {@link #onBehalfOfCompId()} starts, from the message's start.
     */
    public static final int ON_BEHALF_OF_COMP_ID_OFFSET = 257;

    /**
     * Where {@link #onBehalfOfSubIDOptional()} starts, from the message's start.
     */
    public static final int ON_BEHALF_OF_SUB_ID_OPTIONAL_OFFSET = 298;

    /**
     * Where {@link #onBehalfOfLocationIDOptional()} starts, from the message's start.
     */
    public static final int ON_BEHALF_OF_LOCATION_ID_OPTIONAL_OFFSET = 339;

    private final TextView originatorUserIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView clearingAccountOptionalView = new TextView(14, (byte) '\u0000', false, true);

    private final TextView customerAccountRefIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView memoView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView allocationAccountView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView onBehalfOfCompIdView = new TextView(41, (byte) '\u0000', false, true);

    private final TextView onBehalfOfSubIDOptionalView = new TextView(41, (byte) '\u0000', false, true);

    private final TextView onBehalfOfLocationIDOptionalView = new TextView(41, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExecutionReportSnapshotMessage() {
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
     * originatorUserID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originatorUserId() {
        return originatorUserIdView.wrap(buffer, offset + ORIGINATOR_USER_ID_OFFSET);
    }

    /**
     * systemID
     *
     * @return the value
     */
    public long systemId() {
        return Codec.getLongLE(buffer, offset + SYSTEM_ID_OFFSET);
    }

    /**
     * systemSequenceID
     *
     * @return the value
     */
    public int systemSequenceId() {
        return Codec.getIntLE(buffer, offset + SYSTEM_SEQUENCE_ID_OFFSET);
    }

    /**
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTimeUtcTimestamp() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_UTC_TIMESTAMP_OFFSET);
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
     * symbol
     *
     * @return the value
     */
    public int symbol() {
        return Codec.getIntLE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * ordType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * ordType
     *
     * @return the value as it was sent
     */
    public short ordTypeRaw() {
        return (short) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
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
     * originalSystemID
     *
     * @return the value
     */
    public long originalSystemId() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_SYSTEM_ID_OFFSET);
    }

    /**
     * originalCreationTimestamp
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalCreationTimestamp() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_CREATION_TIMESTAMP_OFFSET);
    }

    /**
     * maxShow
     *
     * @return the raw integer, the value times ten to the power of MAX_SHOW_DECIMALS
     */
    public long maxShow() {
        return Codec.getLongLE(buffer, offset + MAX_SHOW_OFFSET);
    }

    /**
     * leavesQty
     *
     * @return the raw integer, the value times ten to the power of LEAVES_QTY_DECIMALS
     */
    public long leavesQty() {
        return Codec.getLongLE(buffer, offset + LEAVES_QTY_OFFSET);
    }

    /**
     * cumQty
     *
     * @return the raw integer, the value times ten to the power of CUM_QTY_DECIMALS
     */
    public long cumQty() {
        return Codec.getLongLE(buffer, offset + CUM_QTY_OFFSET);
    }

    /**
     * price
     *
     * @return the raw integer, the value times ten to the power of PRICE_OPTIONAL_DECIMALS
     */
    public long priceOptional() {
        return Codec.getLongLE(buffer, offset + PRICE_OPTIONAL_OFFSET);
    }

    /**
     * stopPx
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     */
    public long stopPx() {
        return Codec.getLongLE(buffer, offset + STOP_PX_OFFSET);
    }

    /**
     * expireDate
     *
     * @return the value
     */
    public int expireDate() {
        return Codec.getShortLE(buffer, offset + EXPIRE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * timePriority
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timePriority() {
        return Codec.getLongLE(buffer, offset + TIME_PRIORITY_OFFSET);
    }

    /**
     * timeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * timeInForce
     *
     * @return the value as it was sent
     */
    public short timeInForceRaw() {
        return (short) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * orderStatus
     *
     * @return the value, or null when the protocol declares none for {@link #orderStatusRaw()}
     */
    public OrderStatus orderStatus() {
        return OrderStatus.get(orderStatusRaw());
    }

    /**
     * orderStatus
     *
     * @return the value as it was sent
     */
    public short orderStatusRaw() {
        return (short) (buffer.getByte(offset + ORDER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * orderState
     *
     * @return the value, or null when the protocol declares none for {@link #orderStateRaw()}
     */
    public OrderState orderState() {
        return OrderState.get(orderStateRaw());
    }

    /**
     * orderState
     *
     * @return the value as it was sent
     */
    public short orderStateRaw() {
        return (short) (buffer.getByte(offset + ORDER_STATE_OFFSET) & 0xFF);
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
    public int clearingFirmOptional() {
        return Codec.getIntLE(buffer, offset + CLEARING_FIRM_OPTIONAL_OFFSET);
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
     * execInst
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * execInst
     *
     * @return the value as it was sent
     */
    public char execInstRaw() {
        return (char) (buffer.getByte(offset + EXEC_INST_OFFSET) & 0xFF);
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
    public TextView clearingAccountOptional() {
        return clearingAccountOptionalView.wrap(buffer, offset + CLEARING_ACCOUNT_OPTIONAL_OFFSET);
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
    public TextView onBehalfOfSubIDOptional() {
        return onBehalfOfSubIDOptionalView.wrap(buffer, offset + ON_BEHALF_OF_SUB_ID_OPTIONAL_OFFSET);
    }

    /**
     * onBehalfOfLocationID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView onBehalfOfLocationIDOptional() {
        return onBehalfOfLocationIDOptionalView.wrap(buffer, offset + ON_BEHALF_OF_LOCATION_ID_OPTIONAL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("originatorUserId=").append(originatorUserId());
        builder.append(", systemId=").append(systemId());
        builder.append(", systemSequenceId=").append(systemSequenceId());
        builder.append(", transactTimeUtcTimestamp=").append(transactTimeUtcTimestamp());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", symbol=").append(symbol());
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", originalSystemId=").append(originalSystemId());
        builder.append(", originalCreationTimestamp=").append(Long.toUnsignedString(originalCreationTimestamp()));
        builder.append(", maxShow=").append(maxShow());
        builder.append(", leavesQty=").append(leavesQty());
        builder.append(", cumQty=").append(cumQty());
        builder.append(", priceOptional=").append(priceOptional());
        builder.append(", stopPx=").append(stopPx());
        builder.append(", expireDate=").append(expireDate());
        builder.append(", timePriority=").append(timePriority());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        OrderStatus orderStatus = orderStatus();
        if (orderStatus == null) {
            builder.append(", orderStatus=").append(orderStatusRaw());
        }
        else {
            builder.append(", orderStatus=").append(orderStatus.name());
        }
        OrderState orderState = orderState();
        if (orderState == null) {
            builder.append(", orderState=").append(orderStateRaw());
        }
        else {
            builder.append(", orderState=").append(orderState.name());
        }
        builder.append(", giveUpClearingFirm=").append(giveUpClearingFirm());
        builder.append(", clearingFirmOptional=").append(clearingFirmOptional());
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
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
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
        builder.append(", clearingAccountOptional=").append(clearingAccountOptional());
        builder.append(", customerAccountRefId=").append(customerAccountRefId());
        builder.append(", memo=").append(memo());
        builder.append(", allocationAccount=").append(allocationAccount());
        builder.append(", onBehalfOfCompId=").append(onBehalfOfCompId());
        builder.append(", onBehalfOfSubIDOptional=").append(onBehalfOfSubIDOptional());
        builder.append(", onBehalfOfLocationIDOptional=").append(onBehalfOfLocationIDOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
