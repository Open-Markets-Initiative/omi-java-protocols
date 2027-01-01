package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application;

import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.Anonymous;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.Bypass;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.DisplayIndicator;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.ExDestination;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.ExecInst;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.HandlingInst;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.LeiOrderOrigin;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.LeiRoutingArrangementIndicator;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.MatchingStateParticipation;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.Ncib;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.NoTradeFeat;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.NonResident;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.OrdType;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.ProgramTrade;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.RoutingInst;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.SettlementType;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.ShortMarkingExempt;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.Side;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.TimeInForce;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.UmirAccountType;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.UmirRegulationId;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Codec;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Flyweight;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Message;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.TextView;

/**
 * Represents the NewOrderCaEquitiesV2 message from the OrderEntry protocol.
 *
 * <p>
 * New order V2 message for Cboe Canada Equities, adds PegDifference
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderCaEquitiesV2 extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Ca Equities V 2";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 261;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 0;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 16;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 36;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 38;

    /**
     * Where {@link #handlingInst()} starts, from the message's start.
     */
    public static final int HANDLING_INST_OFFSET = 39;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 40;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 44;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 45;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #stopPx()} starts, from the message's start.
     */
    public static final int STOP_PX_OFFSET = 53;

    /**
     * The decimal places of {@link #stopPx()}: its raw integer is the value times ten to this power.
     */
    public static final int STOP_PX_DECIMALS = 4;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 61;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 62;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 76;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 77;

    /**
     * Where {@link #futSettlDate()} starts, from the message's start.
     */
    public static final int FUT_SETTL_DATE_OFFSET = 78;

    /**
     * Where {@link #exDestination()} starts, from the message's start.
     */
    public static final int EX_DESTINATION_OFFSET = 82;

    /**
     * Where {@link #maxFloor()} starts, from the message's start.
     */
    public static final int MAX_FLOOR_OFFSET = 83;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 87;

    /**
     * Where {@link #expireDate()} starts, from the message's start.
     */
    public static final int EXPIRE_DATE_OFFSET = 95;

    /**
     * Where {@link #leiOrderOrigin()} starts, from the message's start.
     */
    public static final int LEI_ORDER_ORIGIN_OFFSET = 99;

    /**
     * Where {@link #leiRoutingArrangementIndicator()} starts, from the message's start.
     */
    public static final int LEI_ROUTING_ARRANGEMENT_INDICATOR_OFFSET = 100;

    /**
     * Where {@link #umirAccountType()} starts, from the message's start.
     */
    public static final int UMIR_ACCOUNT_TYPE_OFFSET = 101;

    /**
     * Where {@link #umirUserId()} starts, from the message's start.
     */
    public static final int UMIR_USER_ID_OFFSET = 102;

    /**
     * Where {@link #basketTrade()} starts, from the message's start.
     */
    public static final int BASKET_TRADE_OFFSET = 114;

    /**
     * Where {@link #programTrade()} starts, from the message's start.
     */
    public static final int PROGRAM_TRADE_OFFSET = 118;

    /**
     * Where {@link #jitney()} starts, from the message's start.
     */
    public static final int JITNEY_OFFSET = 119;

    /**
     * Where {@link #anonymous()} starts, from the message's start.
     */
    public static final int ANONYMOUS_OFFSET = 121;

    /**
     * Where {@link #umirRegulationId()} starts, from the message's start.
     */
    public static final int UMIR_REGULATION_ID_OFFSET = 122;

    /**
     * Where {@link #nonResident()} starts, from the message's start.
     */
    public static final int NON_RESIDENT_OFFSET = 123;

    /**
     * Where {@link #bypass()} starts, from the message's start.
     */
    public static final int BYPASS_OFFSET = 124;

    /**
     * Where {@link #ncib()} starts, from the message's start.
     */
    public static final int NCIB_OFFSET = 125;

    /**
     * Where {@link #noTradeFeat()} starts, from the message's start.
     */
    public static final int NO_TRADE_FEAT_OFFSET = 126;

    /**
     * Where {@link #noTradeKey()} starts, from the message's start.
     */
    public static final int NO_TRADE_KEY_OFFSET = 127;

    /**
     * Where {@link #shortMarkingExempt()} starts, from the message's start.
     */
    public static final int SHORT_MARKING_EXEMPT_OFFSET = 133;

    /**
     * Where {@link #leiCustomerAccount()} starts, from the message's start.
     */
    public static final int LEI_CUSTOMER_ACCOUNT_OFFSET = 134;

    /**
     * Where {@link #leiAlgorithmId()} starts, from the message's start.
     */
    public static final int LEI_ALGORITHM_ID_OFFSET = 154;

    /**
     * Where {@link #customerLei()} starts, from the message's start.
     */
    public static final int CUSTOMER_LEI_OFFSET = 174;

    /**
     * Where {@link #brokerLei()} starts, from the message's start.
     */
    public static final int BROKER_LEI_OFFSET = 226;

    /**
     * Where {@link #routingInst()} starts, from the message's start.
     */
    public static final int ROUTING_INST_OFFSET = 246;

    /**
     * Where {@link #displayIndicator()} starts, from the message's start.
     */
    public static final int DISPLAY_INDICATOR_OFFSET = 247;

    /**
     * Where {@link #matchingStateParticipation()} starts, from the message's start.
     */
    public static final int MATCHING_STATE_PARTICIPATION_OFFSET = 248;

    /**
     * Where {@link #trueMinQty()} starts, from the message's start.
     */
    public static final int TRUE_MIN_QTY_OFFSET = 249;

    /**
     * Where {@link #pegDifference()} starts, from the message's start.
     */
    public static final int PEG_DIFFERENCE_OFFSET = 253;

    /**
     * The decimal places of {@link #pegDifference()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_DIFFERENCE_DECIMALS = 4;

    private final TextView accountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView clOrdIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(14, (byte) '\u0000', false, true);

    private final TextView umirUserIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView noTradeKeyView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView leiCustomerAccountView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView leiAlgorithmIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView customerLeiView = new TextView(52, (byte) '\u0000', false, true);

    private final TextView brokerLeiView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderCaEquitiesV2() {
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
     * Reflected back on Execution Reports associated with this order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView account() {
        return accountView.wrap(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Client order identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clOrdId() {
        return clOrdIdView.wrap(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * Identifies the broker
     *
     * @return the value
     */
    public int brokerId() {
        return Codec.getShortLE(buffer, offset + BROKER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Execution Instruction for the order
     *
     * @return the value, or null when the protocol declares none for {@link #execInstRaw()}
     */
    public ExecInst execInst() {
        return ExecInst.get(execInstRaw());
    }

    /**
     * Execution Instruction for the order
     *
     * @return the value as it was sent
     */
    public char execInstRaw() {
        return (char) (buffer.getByte(offset + EXEC_INST_OFFSET) & 0xFF);
    }

    /**
     * Handling instruction for the order
     *
     * @return the value, or null when the protocol declares none for {@link #handlingInstRaw()}
     */
    public HandlingInst handlingInst() {
        return HandlingInst.get(handlingInstRaw());
    }

    /**
     * Handling instruction for the order
     *
     * @return the value as it was sent
     */
    public char handlingInstRaw() {
        return (char) (buffer.getByte(offset + HANDLING_INST_OFFSET) & 0xFF);
    }

    /**
     * Number of shares for order
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Order type
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Limit Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The trigger price for Stop and Stop Limit orders
     *
     * @return the raw integer, the value times ten to the power of STOP_PX_DECIMALS
     */
    public long stopPx() {
        return Codec.getLongLE(buffer, offset + STOP_PX_OFFSET);
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Symbol (upper case)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Time in force for the order
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time in force for the order
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the settlement period
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTypeRaw()}
     */
    public SettlementType settlementType() {
        return SettlementType.get(settlementTypeRaw());
    }

    /**
     * Indicates the settlement period
     *
     * @return the value as it was sent
     */
    public short settlementTypeRaw() {
        return (short) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Specific date of trade settlement
     *
     * @return the value
     */
    public long futSettlDate() {
        return Codec.getIntLE(buffer, offset + FUT_SETTL_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Destination book of the order
     *
     * @return the value, or null when the protocol declares none for {@link #exDestinationRaw()}
     */
    public ExDestination exDestination() {
        return ExDestination.get(exDestinationRaw());
    }

    /**
     * Destination book of the order
     *
     * @return the value as it was sent
     */
    public char exDestinationRaw() {
        return (char) (buffer.getByte(offset + EX_DESTINATION_OFFSET) & 0xFF);
    }

    /**
     * Portion of OrderQty to display, used for iceberg orders
     *
     * @return the value
     */
    public long maxFloor() {
        return Codec.getIntLE(buffer, offset + MAX_FLOOR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Specifies the UTC Date/Time timestamp that the order expires
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireTime() {
        return Codec.getLongLE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    /**
     * Specifies the date on which a GTD order will expire
     *
     * @return the value
     */
    public long expireDate() {
        return Codec.getIntLE(buffer, offset + EXPIRE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identify the type of customer sending the order
     *
     * @return the value, or null when the protocol declares none for {@link #leiOrderOriginRaw()}
     */
    public LeiOrderOrigin leiOrderOrigin() {
        return LeiOrderOrigin.get(leiOrderOriginRaw());
    }

    /**
     * Identify the type of customer sending the order
     *
     * @return the value as it was sent
     */
    public short leiOrderOriginRaw() {
        return (short) (buffer.getByte(offset + LEI_ORDER_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Routing arrangement is in place
     *
     * @return the value, or null when the protocol declares none for {@link #leiRoutingArrangementIndicatorRaw()}
     */
    public LeiRoutingArrangementIndicator leiRoutingArrangementIndicator() {
        return LeiRoutingArrangementIndicator.get(leiRoutingArrangementIndicatorRaw());
    }

    /**
     * Routing arrangement is in place
     *
     * @return the value as it was sent
     */
    public char leiRoutingArrangementIndicatorRaw() {
        return (char) (buffer.getByte(offset + LEI_ROUTING_ARRANGEMENT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * The capacity for the order
     *
     * @return the value, or null when the protocol declares none for {@link #umirAccountTypeRaw()}
     */
    public UmirAccountType umirAccountType() {
        return UmirAccountType.get(umirAccountTypeRaw());
    }

    /**
     * The capacity for the order
     *
     * @return the value as it was sent
     */
    public char umirAccountTypeRaw() {
        return (char) (buffer.getByte(offset + UMIR_ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the trader responsible for the order, also known as Trader ID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView umirUserId() {
        return umirUserIdView.wrap(buffer, offset + UMIR_USER_ID_OFFSET);
    }

    /**
     * Identification for order as part of a basket trade
     *
     * @return the value
     */
    public long basketTrade() {
        return Codec.getIntLE(buffer, offset + BASKET_TRADE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identify this order as part of a program trade
     *
     * @return the value, or null when the protocol declares none for {@link #programTradeRaw()}
     */
    public ProgramTrade programTrade() {
        return ProgramTrade.get(programTradeRaw());
    }

    /**
     * Identify this order as part of a program trade
     *
     * @return the value as it was sent
     */
    public char programTradeRaw() {
        return (char) (buffer.getByte(offset + PROGRAM_TRADE_OFFSET) & 0xFF);
    }

    /**
     * Broker on whose behalf this order is being submitted if different than the executing broker
     *
     * @return the value
     */
    public int jitney() {
        return Codec.getShortLE(buffer, offset + JITNEY_OFFSET) & 0xFFFF;
    }

    /**
     * Anonymize this order when trade reporting (Y or N)
     *
     * @return the value, or null when the protocol declares none for {@link #anonymousRaw()}
     */
    public Anonymous anonymous() {
        return Anonymous.get(anonymousRaw());
    }

    /**
     * Anonymize this order when trade reporting (Y or N)
     *
     * @return the value as it was sent
     */
    public char anonymousRaw() {
        return (char) (buffer.getByte(offset + ANONYMOUS_OFFSET) & 0xFF);
    }

    /**
     * Reported to feeds, does not affect order handling
     *
     * @return the value, or null when the protocol declares none for {@link #umirRegulationIdRaw()}
     */
    public UmirRegulationId umirRegulationId() {
        return UmirRegulationId.get(umirRegulationIdRaw());
    }

    /**
     * Reported to feeds, does not affect order handling
     *
     * @return the value as it was sent
     */
    public char umirRegulationIdRaw() {
        return (char) (buffer.getByte(offset + UMIR_REGULATION_ID_OFFSET) & 0xFF);
    }

    /**
     * Identifies an order as Non-Resident
     *
     * @return the value, or null when the protocol declares none for {@link #nonResidentRaw()}
     */
    public NonResident nonResident() {
        return NonResident.get(nonResidentRaw());
    }

    /**
     * Identifies an order as Non-Resident
     *
     * @return the value as it was sent
     */
    public char nonResidentRaw() {
        return (char) (buffer.getByte(offset + NON_RESIDENT_OFFSET) & 0xFF);
    }

    /**
     * Identifies an order as eligible to match against the displayed volume only
     *
     * @return the value, or null when the protocol declares none for {@link #bypassRaw()}
     */
    public Bypass bypass() {
        return Bypass.get(bypassRaw());
    }

    /**
     * Identifies an order as eligible to match against the displayed volume only
     *
     * @return the value as it was sent
     */
    public char bypassRaw() {
        return (char) (buffer.getByte(offset + BYPASS_OFFSET) & 0xFF);
    }

    /**
     * Identifies Normal Course Issuer Bid orders
     *
     * @return the value, or null when the protocol declares none for {@link #ncibRaw()}
     */
    public Ncib ncib() {
        return Ncib.get(ncibRaw());
    }

    /**
     * Identifies Normal Course Issuer Bid orders
     *
     * @return the value as it was sent
     */
    public char ncibRaw() {
        return (char) (buffer.getByte(offset + NCIB_OFFSET) & 0xFF);
    }

    /**
     * Defines how to prevent a self-trade
     *
     * @return the value, or null when the protocol declares none for {@link #noTradeFeatRaw()}
     */
    public NoTradeFeat noTradeFeat() {
        return NoTradeFeat.get(noTradeFeatRaw());
    }

    /**
     * Defines how to prevent a self-trade
     *
     * @return the value as it was sent
     */
    public char noTradeFeatRaw() {
        return (char) (buffer.getByte(offset + NO_TRADE_FEAT_OFFSET) & 0xFF);
    }

    /**
     * Identifier for self-trade prevention
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView noTradeKey() {
        return noTradeKeyView.wrap(buffer, offset + NO_TRADE_KEY_OFFSET);
    }

    /**
     * Identifier for self-trade prevention
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long noTradeKeyRaw() {
        return Codec.getUnsigned6BE(buffer, offset + NO_TRADE_KEY_OFFSET);
    }

    /**
     * Used by regulators to identify directional neutral accounts
     *
     * @return the value, or null when the protocol declares none for {@link #shortMarkingExemptRaw()}
     */
    public ShortMarkingExempt shortMarkingExempt() {
        return ShortMarkingExempt.get(shortMarkingExemptRaw());
    }

    /**
     * Used by regulators to identify directional neutral accounts
     *
     * @return the value as it was sent
     */
    public char shortMarkingExemptRaw() {
        return (char) (buffer.getByte(offset + SHORT_MARKING_EXEMPT_OFFSET) & 0xFF);
    }

    /**
     * Account number for clients not eligible to obtain an LEI
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView leiCustomerAccount() {
        return leiCustomerAccountView.wrap(buffer, offset + LEI_CUSTOMER_ACCOUNT_OFFSET);
    }

    /**
     * Unique identifier for the end-client orders automatically generated on a predetermined basis
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView leiAlgorithmId() {
        return leiAlgorithmIdView.wrap(buffer, offset + LEI_ALGORITHM_ID_OFFSET);
    }

    /**
     * LEI for clients eligible to obtain an LEI
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView customerLei() {
        return customerLeiView.wrap(buffer, offset + CUSTOMER_LEI_OFFSET);
    }

    /**
     * Non-PO IIROC Dealer Member (Correspondent Broker)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerLei() {
        return brokerLeiView.wrap(buffer, offset + BROKER_LEI_OFFSET);
    }

    /**
     * Routing instruction for the order
     *
     * @return the value, or null when the protocol declares none for {@link #routingInstRaw()}
     */
    public RoutingInst routingInst() {
        return RoutingInst.get(routingInstRaw());
    }

    /**
     * Routing instruction for the order
     *
     * @return the value as it was sent
     */
    public char routingInstRaw() {
        return (char) (buffer.getByte(offset + ROUTING_INST_OFFSET) & 0xFF);
    }

    /**
     * Display visibility indicator
     *
     * @return the value, or null when the protocol declares none for {@link #displayIndicatorRaw()}
     */
    public DisplayIndicator displayIndicator() {
        return DisplayIndicator.get(displayIndicatorRaw());
    }

    /**
     * Display visibility indicator
     *
     * @return the value as it was sent
     */
    public char displayIndicatorRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Indicates which order flow type a Passive Dark order elects to interact with
     *
     * @return the value, or null when the protocol declares none for {@link #matchingStateParticipationRaw()}
     */
    public MatchingStateParticipation matchingStateParticipation() {
        return MatchingStateParticipation.get(matchingStateParticipationRaw());
    }

    /**
     * Indicates which order flow type a Passive Dark order elects to interact with
     *
     * @return the value as it was sent
     */
    public char matchingStateParticipationRaw() {
        return (char) (buffer.getByte(offset + MATCHING_STATE_PARTICIPATION_OFFSET) & 0xFF);
    }

    /**
     * All fills must be at least of size TrueMinQty
     *
     * @return the value
     */
    public long trueMinQty() {
        return Codec.getIntLE(buffer, offset + TRUE_MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Optional tag for use with Primary Peg orders
     *
     * @return the raw integer, the value times ten to the power of PEG_DIFFERENCE_DECIMALS
     */
    public long pegDifference() {
        return Codec.getLongLE(buffer, offset + PEG_DIFFERENCE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("account=").append(account());
        builder.append(", clOrdId=").append(clOrdId());
        builder.append(", brokerId=").append(brokerId());
        ExecInst execInst = execInst();
        if (execInst == null) {
            builder.append(", execInst=").append(execInstRaw());
        }
        else {
            builder.append(", execInst=").append(execInst.name());
        }
        HandlingInst handlingInst = handlingInst();
        if (handlingInst == null) {
            builder.append(", handlingInst=").append(handlingInstRaw());
        }
        else {
            builder.append(", handlingInst=").append(handlingInst.name());
        }
        builder.append(", orderQty=").append(orderQty());
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        builder.append(", price=").append(price());
        builder.append(", stopPx=").append(stopPx());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", symbol=").append(symbol());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
        }
        builder.append(", futSettlDate=").append(futSettlDate());
        ExDestination exDestination = exDestination();
        if (exDestination == null) {
            builder.append(", exDestination=").append(exDestinationRaw());
        }
        else {
            builder.append(", exDestination=").append(exDestination.name());
        }
        builder.append(", maxFloor=").append(maxFloor());
        builder.append(", expireTime=").append(expireTime());
        builder.append(", expireDate=").append(expireDate());
        LeiOrderOrigin leiOrderOrigin = leiOrderOrigin();
        if (leiOrderOrigin == null) {
            builder.append(", leiOrderOrigin=").append(leiOrderOriginRaw());
        }
        else {
            builder.append(", leiOrderOrigin=").append(leiOrderOrigin.name());
        }
        LeiRoutingArrangementIndicator leiRoutingArrangementIndicator = leiRoutingArrangementIndicator();
        if (leiRoutingArrangementIndicator == null) {
            builder.append(", leiRoutingArrangementIndicator=").append(leiRoutingArrangementIndicatorRaw());
        }
        else {
            builder.append(", leiRoutingArrangementIndicator=").append(leiRoutingArrangementIndicator.name());
        }
        UmirAccountType umirAccountType = umirAccountType();
        if (umirAccountType == null) {
            builder.append(", umirAccountType=").append(umirAccountTypeRaw());
        }
        else {
            builder.append(", umirAccountType=").append(umirAccountType.name());
        }
        builder.append(", umirUserId=").append(umirUserId());
        builder.append(", basketTrade=").append(basketTrade());
        ProgramTrade programTrade = programTrade();
        if (programTrade == null) {
            builder.append(", programTrade=").append(programTradeRaw());
        }
        else {
            builder.append(", programTrade=").append(programTrade.name());
        }
        builder.append(", jitney=").append(jitney());
        Anonymous anonymous = anonymous();
        if (anonymous == null) {
            builder.append(", anonymous=").append(anonymousRaw());
        }
        else {
            builder.append(", anonymous=").append(anonymous.name());
        }
        UmirRegulationId umirRegulationId = umirRegulationId();
        if (umirRegulationId == null) {
            builder.append(", umirRegulationId=").append(umirRegulationIdRaw());
        }
        else {
            builder.append(", umirRegulationId=").append(umirRegulationId.name());
        }
        NonResident nonResident = nonResident();
        if (nonResident == null) {
            builder.append(", nonResident=").append(nonResidentRaw());
        }
        else {
            builder.append(", nonResident=").append(nonResident.name());
        }
        Bypass bypass = bypass();
        if (bypass == null) {
            builder.append(", bypass=").append(bypassRaw());
        }
        else {
            builder.append(", bypass=").append(bypass.name());
        }
        Ncib ncib = ncib();
        if (ncib == null) {
            builder.append(", ncib=").append(ncibRaw());
        }
        else {
            builder.append(", ncib=").append(ncib.name());
        }
        NoTradeFeat noTradeFeat = noTradeFeat();
        if (noTradeFeat == null) {
            builder.append(", noTradeFeat=").append(noTradeFeatRaw());
        }
        else {
            builder.append(", noTradeFeat=").append(noTradeFeat.name());
        }
        builder.append(", noTradeKey=").append(noTradeKey());
        ShortMarkingExempt shortMarkingExempt = shortMarkingExempt();
        if (shortMarkingExempt == null) {
            builder.append(", shortMarkingExempt=").append(shortMarkingExemptRaw());
        }
        else {
            builder.append(", shortMarkingExempt=").append(shortMarkingExempt.name());
        }
        builder.append(", leiCustomerAccount=").append(leiCustomerAccount());
        builder.append(", leiAlgorithmId=").append(leiAlgorithmId());
        builder.append(", customerLei=").append(customerLei());
        builder.append(", brokerLei=").append(brokerLei());
        RoutingInst routingInst = routingInst();
        if (routingInst == null) {
            builder.append(", routingInst=").append(routingInstRaw());
        }
        else {
            builder.append(", routingInst=").append(routingInst.name());
        }
        DisplayIndicator displayIndicator = displayIndicator();
        if (displayIndicator == null) {
            builder.append(", displayIndicator=").append(displayIndicatorRaw());
        }
        else {
            builder.append(", displayIndicator=").append(displayIndicator.name());
        }
        MatchingStateParticipation matchingStateParticipation = matchingStateParticipation();
        if (matchingStateParticipation == null) {
            builder.append(", matchingStateParticipation=").append(matchingStateParticipationRaw());
        }
        else {
            builder.append(", matchingStateParticipation=").append(matchingStateParticipation.name());
        }
        builder.append(", trueMinQty=").append(trueMinQty());
        builder.append(", pegDifference=").append(pegDifference());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
