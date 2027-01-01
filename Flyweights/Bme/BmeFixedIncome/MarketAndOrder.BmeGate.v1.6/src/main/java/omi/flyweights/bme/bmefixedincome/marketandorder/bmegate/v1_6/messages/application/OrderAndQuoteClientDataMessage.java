package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.messages.application;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.AlgorithmicTradeIndicator;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.DeaFlag;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.LastCapacity;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.LiquidityProvisionActivity;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.Persistence;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.ReceivedDeptId;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Message;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.TextView;

/**
 * Represents the OrderAndQuoteClientDataMessage message from the MarketAndOrder protocol.
 *
 * <p>
 * Sent by the client to set default attributes for subsequent orders and quotes. Please note that in Fixed Income it is possible to enter orders on behalf of other members (AccountMember), based on the corresponding brokerage permissions
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderAndQuoteClientDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order And Quote Client Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 64;

    /**
     * Where {@link #requestId()} starts, from the message's start.
     */
    public static final int REQUEST_ID_OFFSET = 0;

    /**
     * Where {@link #clientDataId()} starts, from the message's start.
     */
    public static final int CLIENT_DATA_ID_OFFSET = 4;

    /**
     * Where {@link #algorithmicTradeIndicator()} starts, from the message's start.
     */
    public static final int ALGORITHMIC_TRADE_INDICATOR_OFFSET = 6;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 7;

    /**
     * Where {@link #accountBolsa()} starts, from the message's start.
     */
    public static final int ACCOUNT_BOLSA_OFFSET = 11;

    /**
     * Where {@link #account()} starts, from the message's start.
     */
    public static final int ACCOUNT_OFFSET = 27;

    /**
     * Where {@link #deaFlag()} starts, from the message's start.
     */
    public static final int DEA_FLAG_OFFSET = 32;

    /**
     * Where {@link #decisorId()} starts, from the message's start.
     */
    public static final int DECISOR_ID_OFFSET = 33;

    /**
     * Where {@link #executorId()} starts, from the message's start.
     */
    public static final int EXECUTOR_ID_OFFSET = 37;

    /**
     * Where {@link #liquidityProvisionActivity()} starts, from the message's start.
     */
    public static final int LIQUIDITY_PROVISION_ACTIVITY_OFFSET = 41;

    /**
     * Where {@link #accountMember()} starts, from the message's start.
     */
    public static final int ACCOUNT_MEMBER_OFFSET = 42;

    /**
     * Where {@link #lastCapacity()} starts, from the message's start.
     */
    public static final int LAST_CAPACITY_OFFSET = 46;

    /**
     * Where {@link #receivedDeptId()} starts, from the message's start.
     */
    public static final int RECEIVED_DEPT_ID_OFFSET = 47;

    /**
     * Where {@link #persistence()} starts, from the message's start.
     */
    public static final int PERSISTENCE_OFFSET = 48;

    /**
     * Where {@link #clientDataReference()} starts, from the message's start.
     */
    public static final int CLIENT_DATA_REFERENCE_OFFSET = 49;

    private final TextView accountBolsaView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView accountView = new TextView(5, (byte) '\u0000', false, true);

    private final TextView accountMemberView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clientDataReferenceView = new TextView(15, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderAndQuoteClientDataMessage() {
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
     * Account Member
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountMember() {
        return accountMemberView.wrap(buffer, offset + ACCOUNT_MEMBER_OFFSET);
    }

    /**
     * Account Member
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long accountMemberRaw() {
        return (Codec.getIntBE(buffer, offset + ACCOUNT_MEMBER_OFFSET) & 0xFFFFFFFFL);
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
        builder.append(", accountMember=").append(accountMember());
        LastCapacity lastCapacity = lastCapacity();
        if (lastCapacity == null) {
            builder.append(", lastCapacity=").append(lastCapacityRaw());
        }
        else {
            builder.append(", lastCapacity=").append(lastCapacity.name());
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
        builder.append(", clientDataReference=").append(clientDataReference());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
