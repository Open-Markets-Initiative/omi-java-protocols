package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.AccountType;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.AlgorithmicTradeIndicator;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.AutomaticOrderFilterFlag;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.DeaFlag;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.LastCapacity;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.LiquidityProvisionActivity;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.Persistence;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.ReceivedDeptId;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.SelfMatchPreventionType;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums.Status;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the OrderAndQuoteClientDataParametersAckNackMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Sent by the server to confirm an Order and Quote Client Data Parameters message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAndQuoteClientDataParametersAckNackMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order And Quote Client Data Parameters Ack Nack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 102;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 4;

    /**
     * Where {@link #status()} starts, from the message's start.
     */
    public static final int STATUS_OFFSET = 8;

    /**
     * Where {@link #clientDataId()} starts, from the message's start.
     */
    public static final int CLIENT_DATA_ID_OFFSET = 9;

    /**
     * Where {@link #algorithmicTradeIndicator()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_TRADE_INDICATOR_OFFSET = 11;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 12;

    /**
     * Where {@link #accountBolsa()} starts, from the message's start.
     */
    public static final int ACCOUNT_BOLSA_OFFSET = 16;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 32;

    /**
     * Where {@link #deaFlag()} starts, from the message's start.
     */
    public static final int DEA_FLAG_OFFSET = 37;

    /**
     * Where {@link #decisorId()} starts, from the message's start.
     */
    public static final int DECISOR_ID_OFFSET = 38;

    /**
     * Where {@link #executorId()} starts, from the message's start.
     */
    public static final int EXECUTOR_ID_OFFSET = 42;

    /**
     * Where {@link #liquidityProvisionActivity()} starts, from the message's start.
     */
    public static final int LIQUIDITY_PROVISION_ACTIVITY_OFFSET = 46;

    /**
     * Where {@link #giveInMember()} starts, from the message's start.
     */
    public static final int GIVE_IN_MEMBER_OFFSET = 47;

    /**
     * Where {@link #firmMnemonic()} starts, from the message's start.
     */
    public static final int FIRM_MNEMONIC_OFFSET = 51;

    /**
     * Where {@link #allocText()} starts, from the message's start.
     */
    public static final int ALLOC_TEXT_OFFSET = 61;

    /**
     * Where {@link #lastCapacity()} starts, from the message's start.
     */
    public static final int LAST_CAPACITY_OFFSET = 79;

    /**
     * Where {@link #selfMatchPreventionId()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_ID_OFFSET = 80;

    /**
     * Where {@link #automaticOrderFilterFlag()} starts, from the message's start.
     */
    public static final int AUTOMATIC_ORDER_FILTER_FLAG_OFFSET = 82;

    /**
     * Where {@link #receivedDeptId()} starts, from the message's start.
     */
    public static final int RECEIVED_DEPT_ID_OFFSET = 83;

    /**
     * Where {@link #persistence()} starts, from the message's start.
     */
    public static final int PERSISTENCE_OFFSET = 84;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 85;

    /**
     * Where {@link #selfMatchPreventionType()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_TYPE_OFFSET = 86;

    /**
     * Where {@link #clientDataReference()} starts, from the message's start.
     */
    public static final int CLIENT_DATA_REFERENCE_OFFSET = 87;

    private final TextView accountBolsaView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView giveInMemberView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView firmMnemonicView = new TextView(10, (byte) '\u0000', false, true);

    private final TextView allocTextView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView clientDataReferenceView = new TextView(15, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAndQuoteClientDataParametersAckNackMessage() {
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
     * Message sequence number
     *
     * @return the value
     */
    public long sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET) & 0xFFFFFFFFL;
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
     * Request accepted or rejected
     *
     * @return the value, or null when the protocol declares none for {@link #statusRaw()}
     */
    public Status status() {
        return Status.get(statusRaw());
    }

    /**
     * Request accepted or rejected
     *
     * @return the value as it was sent
     */
    public short statusRaw() {
        return (short) (buffer.getByte(offset + STATUS_OFFSET) & 0xFF);
    }

    /**
     * Client Data ID (to be used as a shortcode in orders and quotes). Valid values: 1-65535 (in response messages, 0 means no ClientDataID used)
     *
     * @return the value
     */
    public int clientDataId() {
        return Codec.getShortLE(buffer, offset + CLIENT_DATA_ID_OFFSET) & 0xFFFF;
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
        builder.append("sequenceNumber=").append(sequenceNumber());
        builder.append(", requestId=").append(requestId());
        Status status = status();
        if (status == null) {
            builder.append(", status=").append(statusRaw());
        }
        else {
            builder.append(", status=").append(status.name());
        }
        builder.append(", clientDataId=").append(clientDataId());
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
