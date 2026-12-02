package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.messages.application;

import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.Anonymous;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.BuyLeiOrderOrigin;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.BuyLeiRoutingArrangementIndicator;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.BuyUmirAccountType;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.BuyUmirRegulationId;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.Bypass;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.CrossSide;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.CrossType;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.Ncib;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.NonResident;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.ProgramTrade;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.SellLeiOrderOrigin;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.SellLeiRoutingArrangementIndicator;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.SellUmirAccountType;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.SellUmirRegulationId;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.SettlementType;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums.ShortMarkingExempt;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Codec;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Flyweight;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.Message;
import omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.types.TextView;

/**
 * Represents the NewOrderCrossCaEquitiesV2 message from the OrderEntry protocol.
 *
 * <p>
 * New Order Cross V2 message with Anonymous flag
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderCrossCaEquitiesV2 extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Cross Ca Equities V 2";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 347;

    /**
     * Where {@link #brokerId()} starts, from the message's start.
     */
    public static final int BROKER_ID_OFFSET = 0;

    /**
     * Where {@link #crossClOrdId()} starts, from the message's start.
     */
    public static final int CROSS_CL_ORD_ID_OFFSET = 2;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 20;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 21;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 29;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 33;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 47;

    /**
     * Where {@link #futSettlDate()} starts, from the message's start.
     */
    public static final int FUT_SETTL_DATE_OFFSET = 48;

    /**
     * Where {@link #umirUserId()} starts, from the message's start.
     */
    public static final int UMIR_USER_ID_OFFSET = 52;

    /**
     * Where {@link #basketTrade()} starts, from the message's start.
     */
    public static final int BASKET_TRADE_OFFSET = 64;

    /**
     * Where {@link #programTrade()} starts, from the message's start.
     */
    public static final int PROGRAM_TRADE_OFFSET = 68;

    /**
     * Where {@link #nonResident()} starts, from the message's start.
     */
    public static final int NON_RESIDENT_OFFSET = 69;

    /**
     * Where {@link #bypass()} starts, from the message's start.
     */
    public static final int BYPASS_OFFSET = 70;

    /**
     * Where {@link #ncib()} starts, from the message's start.
     */
    public static final int NCIB_OFFSET = 71;

    /**
     * Where {@link #crossSide()} starts, from the message's start.
     */
    public static final int CROSS_SIDE_OFFSET = 72;

    /**
     * Where {@link #shortMarkingExempt()} starts, from the message's start.
     */
    public static final int SHORT_MARKING_EXEMPT_OFFSET = 73;

    /**
     * Where {@link #buyUmirAccountType()} starts, from the message's start.
     */
    public static final int BUY_UMIR_ACCOUNT_TYPE_OFFSET = 74;

    /**
     * Where {@link #buyAccount()} starts, from the message's start.
     */
    public static final int BUY_ACCOUNT_OFFSET = 75;

    /**
     * Where {@link #buyUmirRegulationId()} starts, from the message's start.
     */
    public static final int BUY_UMIR_REGULATION_ID_OFFSET = 91;

    /**
     * Where {@link #buyJitney()} starts, from the message's start.
     */
    public static final int BUY_JITNEY_OFFSET = 92;

    /**
     * Where {@link #buyLeiCustomerAccount()} starts, from the message's start.
     */
    public static final int BUY_LEI_CUSTOMER_ACCOUNT_OFFSET = 94;

    /**
     * Where {@link #buyLeiAlgorithmId()} starts, from the message's start.
     */
    public static final int BUY_LEI_ALGORITHM_ID_OFFSET = 114;

    /**
     * Where {@link #buyCustomerLei()} starts, from the message's start.
     */
    public static final int BUY_CUSTOMER_LEI_OFFSET = 134;

    /**
     * Where {@link #buyBrokerLei()} starts, from the message's start.
     */
    public static final int BUY_BROKER_LEI_OFFSET = 186;

    /**
     * Where {@link #buyLeiOrderOrigin()} starts, from the message's start.
     */
    public static final int BUY_LEI_ORDER_ORIGIN_OFFSET = 206;

    /**
     * Where {@link #buyLeiRoutingArrangementIndicator()} starts, from the message's start.
     */
    public static final int BUY_LEI_ROUTING_ARRANGEMENT_INDICATOR_OFFSET = 207;

    /**
     * Where {@link #sellUmirAccountType()} starts, from the message's start.
     */
    public static final int SELL_UMIR_ACCOUNT_TYPE_OFFSET = 208;

    /**
     * Where {@link #sellAccount()} starts, from the message's start.
     */
    public static final int SELL_ACCOUNT_OFFSET = 209;

    /**
     * Where {@link #sellUmirRegulationId()} starts, from the message's start.
     */
    public static final int SELL_UMIR_REGULATION_ID_OFFSET = 225;

    /**
     * Where {@link #sellJitney()} starts, from the message's start.
     */
    public static final int SELL_JITNEY_OFFSET = 226;

    /**
     * Where {@link #sellLeiCustomerAccount()} starts, from the message's start.
     */
    public static final int SELL_LEI_CUSTOMER_ACCOUNT_OFFSET = 228;

    /**
     * Where {@link #sellLeiAlgorithmId()} starts, from the message's start.
     */
    public static final int SELL_LEI_ALGORITHM_ID_OFFSET = 248;

    /**
     * Where {@link #sellCustomerLei()} starts, from the message's start.
     */
    public static final int SELL_CUSTOMER_LEI_OFFSET = 268;

    /**
     * Where {@link #sellBrokerLei()} starts, from the message's start.
     */
    public static final int SELL_BROKER_LEI_OFFSET = 320;

    /**
     * Where {@link #sellLeiOrderOrigin()} starts, from the message's start.
     */
    public static final int SELL_LEI_ORDER_ORIGIN_OFFSET = 340;

    /**
     * Where {@link #sellLeiRoutingArrangementIndicator()} starts, from the message's start.
     */
    public static final int SELL_LEI_ROUTING_ARRANGEMENT_INDICATOR_OFFSET = 341;

    /**
     * Where {@link #anonymous()} starts, from the message's start.
     */
    public static final int ANONYMOUS_OFFSET = 342;

    private final TextView crossClOrdIdView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(14, (byte) '\u0000', false, true);

    private final TextView umirUserIdView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView buyAccountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView buyLeiCustomerAccountView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView buyLeiAlgorithmIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView buyCustomerLeiView = new TextView(52, (byte) '\u0000', false, true);

    private final TextView buyBrokerLeiView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView sellAccountView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView sellLeiCustomerAccountView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView sellLeiAlgorithmIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView sellCustomerLeiView = new TextView(52, (byte) '\u0000', false, true);

    private final TextView sellBrokerLeiView = new TextView(20, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderCrossCaEquitiesV2() {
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
     * Identifies the broker
     *
     * @return the value
     */
    public int brokerId() {
        return Codec.getShortLE(buffer, offset + BROKER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Client order identifier for a New Order Cross
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView crossClOrdId() {
        return crossClOrdIdView.wrap(buffer, offset + CROSS_CL_ORD_ID_OFFSET);
    }

    /**
     * Identifies the type of cross being printed
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * Identifies the type of cross being printed
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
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
     * Number of shares for order
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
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
     * Side for a New Order Cross
     *
     * @return the value, or null when the protocol declares none for {@link #crossSideRaw()}
     */
    public CrossSide crossSide() {
        return CrossSide.get(crossSideRaw());
    }

    /**
     * Side for a New Order Cross
     *
     * @return the value as it was sent
     */
    public char crossSideRaw() {
        return (char) (buffer.getByte(offset + CROSS_SIDE_OFFSET) & 0xFF);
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
     * UMIRAccountType for Buy side
     *
     * @return the value, or null when the protocol declares none for {@link #buyUmirAccountTypeRaw()}
     */
    public BuyUmirAccountType buyUmirAccountType() {
        return BuyUmirAccountType.get(buyUmirAccountTypeRaw());
    }

    /**
     * UMIRAccountType for Buy side
     *
     * @return the value as it was sent
     */
    public char buyUmirAccountTypeRaw() {
        return (char) (buffer.getByte(offset + BUY_UMIR_ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Account for Buy side of New Order Cross
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyAccount() {
        return buyAccountView.wrap(buffer, offset + BUY_ACCOUNT_OFFSET);
    }

    /**
     * UMIRRegulationID for Buy side
     *
     * @return the value, or null when the protocol declares none for {@link #buyUmirRegulationIdRaw()}
     */
    public BuyUmirRegulationId buyUmirRegulationId() {
        return BuyUmirRegulationId.get(buyUmirRegulationIdRaw());
    }

    /**
     * UMIRRegulationID for Buy side
     *
     * @return the value as it was sent
     */
    public char buyUmirRegulationIdRaw() {
        return (char) (buffer.getByte(offset + BUY_UMIR_REGULATION_ID_OFFSET) & 0xFF);
    }

    /**
     * Jitney for Buy side
     *
     * @return the value
     */
    public int buyJitney() {
        return Codec.getShortLE(buffer, offset + BUY_JITNEY_OFFSET) & 0xFFFF;
    }

    /**
     * LEICustomerAccount for Buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyLeiCustomerAccount() {
        return buyLeiCustomerAccountView.wrap(buffer, offset + BUY_LEI_CUSTOMER_ACCOUNT_OFFSET);
    }

    /**
     * LEIAlgorithmID for Buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyLeiAlgorithmId() {
        return buyLeiAlgorithmIdView.wrap(buffer, offset + BUY_LEI_ALGORITHM_ID_OFFSET);
    }

    /**
     * CustomerLEI for Buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyCustomerLei() {
        return buyCustomerLeiView.wrap(buffer, offset + BUY_CUSTOMER_LEI_OFFSET);
    }

    /**
     * BrokerLEI for Buy side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView buyBrokerLei() {
        return buyBrokerLeiView.wrap(buffer, offset + BUY_BROKER_LEI_OFFSET);
    }

    /**
     * LEIOrderOrigin for Buy side
     *
     * @return the value, or null when the protocol declares none for {@link #buyLeiOrderOriginRaw()}
     */
    public BuyLeiOrderOrigin buyLeiOrderOrigin() {
        return BuyLeiOrderOrigin.get(buyLeiOrderOriginRaw());
    }

    /**
     * LEIOrderOrigin for Buy side
     *
     * @return the value as it was sent
     */
    public short buyLeiOrderOriginRaw() {
        return (short) (buffer.getByte(offset + BUY_LEI_ORDER_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * LEIRoutingArrangementIndicator for Buy side
     *
     * @return the value, or null when the protocol declares none for {@link #buyLeiRoutingArrangementIndicatorRaw()}
     */
    public BuyLeiRoutingArrangementIndicator buyLeiRoutingArrangementIndicator() {
        return BuyLeiRoutingArrangementIndicator.get(buyLeiRoutingArrangementIndicatorRaw());
    }

    /**
     * LEIRoutingArrangementIndicator for Buy side
     *
     * @return the value as it was sent
     */
    public char buyLeiRoutingArrangementIndicatorRaw() {
        return (char) (buffer.getByte(offset + BUY_LEI_ROUTING_ARRANGEMENT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * UMIRAccountType for Sell side
     *
     * @return the value, or null when the protocol declares none for {@link #sellUmirAccountTypeRaw()}
     */
    public SellUmirAccountType sellUmirAccountType() {
        return SellUmirAccountType.get(sellUmirAccountTypeRaw());
    }

    /**
     * UMIRAccountType for Sell side
     *
     * @return the value as it was sent
     */
    public char sellUmirAccountTypeRaw() {
        return (char) (buffer.getByte(offset + SELL_UMIR_ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Account for Sell side of New Order Cross
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellAccount() {
        return sellAccountView.wrap(buffer, offset + SELL_ACCOUNT_OFFSET);
    }

    /**
     * UMIRRegulationID for Sell side
     *
     * @return the value, or null when the protocol declares none for {@link #sellUmirRegulationIdRaw()}
     */
    public SellUmirRegulationId sellUmirRegulationId() {
        return SellUmirRegulationId.get(sellUmirRegulationIdRaw());
    }

    /**
     * UMIRRegulationID for Sell side
     *
     * @return the value as it was sent
     */
    public char sellUmirRegulationIdRaw() {
        return (char) (buffer.getByte(offset + SELL_UMIR_REGULATION_ID_OFFSET) & 0xFF);
    }

    /**
     * Jitney for Sell side
     *
     * @return the value
     */
    public int sellJitney() {
        return Codec.getShortLE(buffer, offset + SELL_JITNEY_OFFSET) & 0xFFFF;
    }

    /**
     * LEICustomerAccount for Sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellLeiCustomerAccount() {
        return sellLeiCustomerAccountView.wrap(buffer, offset + SELL_LEI_CUSTOMER_ACCOUNT_OFFSET);
    }

    /**
     * LEIAlgorithmID for Sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellLeiAlgorithmId() {
        return sellLeiAlgorithmIdView.wrap(buffer, offset + SELL_LEI_ALGORITHM_ID_OFFSET);
    }

    /**
     * CustomerLEI for Sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellCustomerLei() {
        return sellCustomerLeiView.wrap(buffer, offset + SELL_CUSTOMER_LEI_OFFSET);
    }

    /**
     * BrokerLEI for Sell side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView sellBrokerLei() {
        return sellBrokerLeiView.wrap(buffer, offset + SELL_BROKER_LEI_OFFSET);
    }

    /**
     * LEIOrderOrigin for Sell side
     *
     * @return the value, or null when the protocol declares none for {@link #sellLeiOrderOriginRaw()}
     */
    public SellLeiOrderOrigin sellLeiOrderOrigin() {
        return SellLeiOrderOrigin.get(sellLeiOrderOriginRaw());
    }

    /**
     * LEIOrderOrigin for Sell side
     *
     * @return the value as it was sent
     */
    public short sellLeiOrderOriginRaw() {
        return (short) (buffer.getByte(offset + SELL_LEI_ORDER_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * LEIRoutingArrangementIndicator for Sell side
     *
     * @return the value, or null when the protocol declares none for {@link #sellLeiRoutingArrangementIndicatorRaw()}
     */
    public SellLeiRoutingArrangementIndicator sellLeiRoutingArrangementIndicator() {
        return SellLeiRoutingArrangementIndicator.get(sellLeiRoutingArrangementIndicatorRaw());
    }

    /**
     * LEIRoutingArrangementIndicator for Sell side
     *
     * @return the value as it was sent
     */
    public char sellLeiRoutingArrangementIndicatorRaw() {
        return (char) (buffer.getByte(offset + SELL_LEI_ROUTING_ARRANGEMENT_INDICATOR_OFFSET) & 0xFF);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("brokerId=").append(brokerId());
        builder.append(", crossClOrdId=").append(crossClOrdId());
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        builder.append(", price=").append(price());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", symbol=").append(symbol());
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
        }
        builder.append(", futSettlDate=").append(futSettlDate());
        builder.append(", umirUserId=").append(umirUserId());
        builder.append(", basketTrade=").append(basketTrade());
        ProgramTrade programTrade = programTrade();
        if (programTrade == null) {
            builder.append(", programTrade=").append(programTradeRaw());
        }
        else {
            builder.append(", programTrade=").append(programTrade.name());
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
        CrossSide crossSide = crossSide();
        if (crossSide == null) {
            builder.append(", crossSide=").append(crossSideRaw());
        }
        else {
            builder.append(", crossSide=").append(crossSide.name());
        }
        ShortMarkingExempt shortMarkingExempt = shortMarkingExempt();
        if (shortMarkingExempt == null) {
            builder.append(", shortMarkingExempt=").append(shortMarkingExemptRaw());
        }
        else {
            builder.append(", shortMarkingExempt=").append(shortMarkingExempt.name());
        }
        BuyUmirAccountType buyUmirAccountType = buyUmirAccountType();
        if (buyUmirAccountType == null) {
            builder.append(", buyUmirAccountType=").append(buyUmirAccountTypeRaw());
        }
        else {
            builder.append(", buyUmirAccountType=").append(buyUmirAccountType.name());
        }
        builder.append(", buyAccount=").append(buyAccount());
        BuyUmirRegulationId buyUmirRegulationId = buyUmirRegulationId();
        if (buyUmirRegulationId == null) {
            builder.append(", buyUmirRegulationId=").append(buyUmirRegulationIdRaw());
        }
        else {
            builder.append(", buyUmirRegulationId=").append(buyUmirRegulationId.name());
        }
        builder.append(", buyJitney=").append(buyJitney());
        builder.append(", buyLeiCustomerAccount=").append(buyLeiCustomerAccount());
        builder.append(", buyLeiAlgorithmId=").append(buyLeiAlgorithmId());
        builder.append(", buyCustomerLei=").append(buyCustomerLei());
        builder.append(", buyBrokerLei=").append(buyBrokerLei());
        BuyLeiOrderOrigin buyLeiOrderOrigin = buyLeiOrderOrigin();
        if (buyLeiOrderOrigin == null) {
            builder.append(", buyLeiOrderOrigin=").append(buyLeiOrderOriginRaw());
        }
        else {
            builder.append(", buyLeiOrderOrigin=").append(buyLeiOrderOrigin.name());
        }
        BuyLeiRoutingArrangementIndicator buyLeiRoutingArrangementIndicator = buyLeiRoutingArrangementIndicator();
        if (buyLeiRoutingArrangementIndicator == null) {
            builder.append(", buyLeiRoutingArrangementIndicator=").append(buyLeiRoutingArrangementIndicatorRaw());
        }
        else {
            builder.append(", buyLeiRoutingArrangementIndicator=").append(buyLeiRoutingArrangementIndicator.name());
        }
        SellUmirAccountType sellUmirAccountType = sellUmirAccountType();
        if (sellUmirAccountType == null) {
            builder.append(", sellUmirAccountType=").append(sellUmirAccountTypeRaw());
        }
        else {
            builder.append(", sellUmirAccountType=").append(sellUmirAccountType.name());
        }
        builder.append(", sellAccount=").append(sellAccount());
        SellUmirRegulationId sellUmirRegulationId = sellUmirRegulationId();
        if (sellUmirRegulationId == null) {
            builder.append(", sellUmirRegulationId=").append(sellUmirRegulationIdRaw());
        }
        else {
            builder.append(", sellUmirRegulationId=").append(sellUmirRegulationId.name());
        }
        builder.append(", sellJitney=").append(sellJitney());
        builder.append(", sellLeiCustomerAccount=").append(sellLeiCustomerAccount());
        builder.append(", sellLeiAlgorithmId=").append(sellLeiAlgorithmId());
        builder.append(", sellCustomerLei=").append(sellCustomerLei());
        builder.append(", sellBrokerLei=").append(sellBrokerLei());
        SellLeiOrderOrigin sellLeiOrderOrigin = sellLeiOrderOrigin();
        if (sellLeiOrderOrigin == null) {
            builder.append(", sellLeiOrderOrigin=").append(sellLeiOrderOriginRaw());
        }
        else {
            builder.append(", sellLeiOrderOrigin=").append(sellLeiOrderOrigin.name());
        }
        SellLeiRoutingArrangementIndicator sellLeiRoutingArrangementIndicator = sellLeiRoutingArrangementIndicator();
        if (sellLeiRoutingArrangementIndicator == null) {
            builder.append(", sellLeiRoutingArrangementIndicator=").append(sellLeiRoutingArrangementIndicatorRaw());
        }
        else {
            builder.append(", sellLeiRoutingArrangementIndicator=").append(sellLeiRoutingArrangementIndicator.name());
        }
        Anonymous anonymous = anonymous();
        if (anonymous == null) {
            builder.append(", anonymous=").append(anonymousRaw());
        }
        else {
            builder.append(", anonymous=").append(anonymous.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
