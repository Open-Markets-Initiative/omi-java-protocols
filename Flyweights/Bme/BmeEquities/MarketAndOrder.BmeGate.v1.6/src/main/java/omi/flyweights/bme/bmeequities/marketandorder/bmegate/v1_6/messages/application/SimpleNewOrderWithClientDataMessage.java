package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.AccountType;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.AlgorithmicTradeIndicator;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.AutomaticOrderFilterFlag;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.DeaFlag;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.LastCapacity;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.LiquidityProvisionActivity;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.OrderPlacement;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.Persistence;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.ReceivedDeptId;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.SelfMatchPreventionType;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.Side;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.TimeInForce;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the SimpleNewOrderWithClientDataMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Message sent by the client to enter a new order and, at the same time, the values for the Client Data parmeters. Note that no ClientDataID may be assigned
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleNewOrderWithClientDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple New Order With Client Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 118;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 0;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 4;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 21;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 25;

    /**
     * Where {@link #orderPlacement()} starts, from the message's start.
     */
    public static final int ORDER_PLACEMENT_OFFSET = 26;

    /**
     * Where {@link #algorithmicTradeIndicator()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_TRADE_INDICATOR_OFFSET = 27;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 28;

    /**
     * Where {@link #accountBolsa()} starts, from the message's start.
     */
    public static final int ACCOUNT_BOLSA_OFFSET = 32;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 48;

    /**
     * Where {@link #deaFlag()} starts, from the message's start.
     */
    public static final int DEA_FLAG_OFFSET = 53;

    /**
     * Where {@link #decisorId()} starts, from the message's start.
     */
    public static final int DECISOR_ID_OFFSET = 54;

    /**
     * Where {@link #executorId()} starts, from the message's start.
     */
    public static final int EXECUTOR_ID_OFFSET = 58;

    /**
     * Where {@link #liquidityProvisionActivity()} starts, from the message's start.
     */
    public static final int LIQUIDITY_PROVISION_ACTIVITY_OFFSET = 62;

    /**
     * Where {@link #giveInMember()} starts, from the message's start.
     */
    public static final int GIVE_IN_MEMBER_OFFSET = 63;

    /**
     * Where {@link #firmMnemonic()} starts, from the message's start.
     */
    public static final int FIRM_MNEMONIC_OFFSET = 67;

    /**
     * Where {@link #allocText()} starts, from the message's start.
     */
    public static final int ALLOC_TEXT_OFFSET = 77;

    /**
     * Where {@link #lastCapacity()} starts, from the message's start.
     */
    public static final int LAST_CAPACITY_OFFSET = 95;

    /**
     * Where {@link #selfMatchPreventionId()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_ID_OFFSET = 96;

    /**
     * Where {@link #automaticOrderFilterFlag()} starts, from the message's start.
     */
    public static final int AUTOMATIC_ORDER_FILTER_FLAG_OFFSET = 98;

    /**
     * Where {@link #receivedDeptId()} starts, from the message's start.
     */
    public static final int RECEIVED_DEPT_ID_OFFSET = 99;

    /**
     * Where {@link #persistence()} starts, from the message's start.
     */
    public static final int PERSISTENCE_OFFSET = 100;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 101;

    /**
     * Where {@link #selfMatchPreventionType()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_TYPE_OFFSET = 102;

    /**
     * Where {@link #clientDataReference()} starts, from the message's start.
     */
    public static final int CLIENT_DATA_REFERENCE_OFFSET = 103;

    private final TextView accountBolsaView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView giveInMemberView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView firmMnemonicView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView allocTextView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView clientDataReferenceView = new TextView(15, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleNewOrderWithClientDataMessage() {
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
     * Request ID (for application feedback)
     *
     * @return the value
     */
    public long requestId() {
        return Codec.getIntLE(buffer, offset + REQUEST_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Instrument (or Book) code
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Application Order ID (unique at security level)
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntLE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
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
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Limit price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Total order volume
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * GTD orders are not supported
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * GTD orders are not supported
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Routing Instruction
     *
     * @return the value, or null when the protocol declares none for {@link #orderPlacementRaw()}
     */
    public OrderPlacement orderPlacement() {
        return OrderPlacement.get(orderPlacementRaw());
    }

    /**
     * Routing Instruction
     *
     * @return the value as it was sent
     */
    public short orderPlacementRaw() {
        return (short) (buffer.getByte(offset + ORDER_PLACEMENT_OFFSET) & 0xFF);
    }

    /**
     * Algorithmic flag indicator
     *
     * @return the value, or null when the protocol declares none for {@link #algorithmicTradeIndicatorRaw()}
     */
    public AlgorithmicTradeIndicator algorithmicTradeIndicator() {
        return AlgorithmicTradeIndicator.get(algorithmicTradeIndicatorRaw());
    }

    /**
     * Algorithmic flag indicator
     *
     * @return the value as it was sent
     */
    public short algorithmicTradeIndicatorRaw() {
        return (short) (buffer.getByte(offset + ALGORITHMIC_TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Mifid II ClientID
     *
     * @return the value
     */
    public long clientId() {
        return Codec.getIntLE(buffer, offset + CLIENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Client code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountBolsa() {
        return accountBolsaView.wrap(buffer, offset + ACCOUNT_BOLSA_OFFSET);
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
        return Codec.getUnsigned5BE(buffer, offset + ACCOUNT_OFFSET);
    }

    /**
     * Direct Electronic Access indicator
     *
     * @return the value, or null when the protocol declares none for {@link #deaFlagRaw()}
     */
    public DeaFlag deaFlag() {
        return DeaFlag.get(deaFlagRaw());
    }

    /**
     * Direct Electronic Access indicator
     *
     * @return the value as it was sent
     */
    public short deaFlagRaw() {
        return (short) (buffer.getByte(offset + DEA_FLAG_OFFSET) & 0xFF);
    }

    /**
     * MIFID II DecisorID
     *
     * @return the value
     */
    public long decisorId() {
        return Codec.getIntLE(buffer, offset + DECISOR_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Mifid II ExecutorID
     *
     * @return the value
     */
    public long executorId() {
        return Codec.getIntLE(buffer, offset + EXECUTOR_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Liquidity Provision Activity Flag
     *
     * @return the value, or null when the protocol declares none for {@link #liquidityProvisionActivityRaw()}
     */
    public LiquidityProvisionActivity liquidityProvisionActivity() {
        return LiquidityProvisionActivity.get(liquidityProvisionActivityRaw());
    }

    /**
     * Liquidity Provision Activity Flag
     *
     * @return the value as it was sent
     */
    public short liquidityProvisionActivityRaw() {
        return (short) (buffer.getByte(offset + LIQUIDITY_PROVISION_ACTIVITY_OFFSET) & 0xFF);
    }

    /**
     * Give-in member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView giveInMember() {
        return giveInMemberView.wrap(buffer, offset + GIVE_IN_MEMBER_OFFSET);
    }

    /**
     * Give-in member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long giveInMemberRaw() {
        return (Codec.getIntBE(buffer, offset + GIVE_IN_MEMBER_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Firm Mnemonic
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmMnemonic() {
        return firmMnemonicView.wrap(buffer, offset + FIRM_MNEMONIC_OFFSET);
    }

    /**
     * Alloc Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView allocText() {
        return allocTextView.wrap(buffer, offset + ALLOC_TEXT_OFFSET);
    }

    /**
     * Last Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #lastCapacityRaw()}
     */
    public LastCapacity lastCapacity() {
        return LastCapacity.get(lastCapacityRaw());
    }

    /**
     * Last Capacity
     *
     * @return the value as it was sent
     */
    public char lastCapacityRaw() {
        return (char) (buffer.getByte(offset + LAST_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Self Match Prevention Id
     *
     * @return the value
     */
    public int selfMatchPreventionId() {
        return Codec.getShortLE(buffer, offset + SELF_MATCH_PREVENTION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Automatic Order Filter Flag
     *
     * @return the value, or null when the protocol declares none for {@link #automaticOrderFilterFlagRaw()}
     */
    public AutomaticOrderFilterFlag automaticOrderFilterFlag() {
        return AutomaticOrderFilterFlag.get(automaticOrderFilterFlagRaw());
    }

    /**
     * Automatic Order Filter Flag
     *
     * @return the value as it was sent
     */
    public char automaticOrderFilterFlagRaw() {
        return (char) (buffer.getByte(offset + AUTOMATIC_ORDER_FILTER_FLAG_OFFSET) & 0xFF);
    }

    /**
     * Received Dept Id
     *
     * @return the value, or null when the protocol declares none for {@link #receivedDeptIdRaw()}
     */
    public ReceivedDeptId receivedDeptId() {
        return ReceivedDeptId.get(receivedDeptIdRaw());
    }

    /**
     * Received Dept Id
     *
     * @return the value as it was sent
     */
    public char receivedDeptIdRaw() {
        return (char) (buffer.getByte(offset + RECEIVED_DEPT_ID_OFFSET) & 0xFF);
    }

    /**
     * Persistence type
     *
     * @return the value, or null when the protocol declares none for {@link #persistenceRaw()}
     */
    public Persistence persistence() {
        return Persistence.get(persistenceRaw());
    }

    /**
     * Persistence type
     *
     * @return the value as it was sent
     */
    public char persistenceRaw() {
        return (char) (buffer.getByte(offset + PERSISTENCE_OFFSET) & 0xFF);
    }

    /**
     * Capacity Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * Capacity Indicator
     *
     * @return the value as it was sent
     */
    public char accountTypeRaw() {
        return (char) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Self Match Prevention Type
     *
     * @return the value, or null when the protocol declares none for {@link #selfMatchPreventionTypeRaw()}
     */
    public SelfMatchPreventionType selfMatchPreventionType() {
        return SelfMatchPreventionType.get(selfMatchPreventionTypeRaw());
    }

    /**
     * Self Match Prevention Type
     *
     * @return the value as it was sent
     */
    public char selfMatchPreventionTypeRaw() {
        return (char) (buffer.getByte(offset + SELF_MATCH_PREVENTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Free to use by clients
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientDataReference() {
        return clientDataReferenceView.wrap(buffer, offset + CLIENT_DATA_REFERENCE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestId=").append(requestId());
        builder.append(", securityCode=").append(securityCode());
        builder.append(", orderId=").append(orderId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", price=").append(price());
        builder.append(", orderQty=").append(orderQty());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        OrderPlacement orderPlacement = orderPlacement();
        if (orderPlacement == null) {
            builder.append(", orderPlacement=").append(orderPlacementRaw());
        }
        else {
            builder.append(", orderPlacement=").append(orderPlacement.name());
        }
        AlgorithmicTradeIndicator algorithmicTradeIndicator = algorithmicTradeIndicator();
        if (algorithmicTradeIndicator == null) {
            builder.append(", algorithmicTradeIndicator=").append(algorithmicTradeIndicatorRaw());
        }
        else {
            builder.append(", algorithmicTradeIndicator=").append(algorithmicTradeIndicator.name());
        }
        builder.append(", clientId=").append(clientId());
        builder.append(", accountBolsa=").append(accountBolsa());
        builder.append(", account=").append(account());
        DeaFlag deaFlag = deaFlag();
        if (deaFlag == null) {
            builder.append(", deaFlag=").append(deaFlagRaw());
        }
        else {
            builder.append(", deaFlag=").append(deaFlag.name());
        }
        builder.append(", decisorId=").append(decisorId());
        builder.append(", executorId=").append(executorId());
        LiquidityProvisionActivity liquidityProvisionActivity = liquidityProvisionActivity();
        if (liquidityProvisionActivity == null) {
            builder.append(", liquidityProvisionActivity=").append(liquidityProvisionActivityRaw());
        }
        else {
            builder.append(", liquidityProvisionActivity=").append(liquidityProvisionActivity.name());
        }
        builder.append(", giveInMember=").append(giveInMember());
        builder.append(", firmMnemonic=").append(firmMnemonic());
        builder.append(", allocText=").append(allocText());
        LastCapacity lastCapacity = lastCapacity();
        if (lastCapacity == null) {
            builder.append(", lastCapacity=").append(lastCapacityRaw());
        }
        else {
            builder.append(", lastCapacity=").append(lastCapacity.name());
        }
        builder.append(", selfMatchPreventionId=").append(selfMatchPreventionId());
        AutomaticOrderFilterFlag automaticOrderFilterFlag = automaticOrderFilterFlag();
        if (automaticOrderFilterFlag == null) {
            builder.append(", automaticOrderFilterFlag=").append(automaticOrderFilterFlagRaw());
        }
        else {
            builder.append(", automaticOrderFilterFlag=").append(automaticOrderFilterFlag.name());
        }
        ReceivedDeptId receivedDeptId = receivedDeptId();
        if (receivedDeptId == null) {
            builder.append(", receivedDeptId=").append(receivedDeptIdRaw());
        }
        else {
            builder.append(", receivedDeptId=").append(receivedDeptId.name());
        }
        Persistence persistence = persistence();
        if (persistence == null) {
            builder.append(", persistence=").append(persistenceRaw());
        }
        else {
            builder.append(", persistence=").append(persistence.name());
        }
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        SelfMatchPreventionType selfMatchPreventionType = selfMatchPreventionType();
        if (selfMatchPreventionType == null) {
            builder.append(", selfMatchPreventionType=").append(selfMatchPreventionTypeRaw());
        }
        else {
            builder.append(", selfMatchPreventionType=").append(selfMatchPreventionType.name());
        }
        builder.append(", clientDataReference=").append(clientDataReference());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
