package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.application;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.CancelOnDisconnect;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.OrderPriorityUpdateAckSubscription;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.SelfTradePrevention;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.ThrottlePreference;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.TextView;

/**
 * Represents the SessionConfigurationRequestMessage message from the BinaryGateway protocol.
 *
 * <p>
 * This message may be sent by the firm to change their configuration settings for a given gateway session, as defined by its Username). If accepted by the gateway, the updated settings will be applied on a go forward basis only.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SessionConfigurationRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Session Configuration Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 70;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 0;

    /**
     * Where {@link #cancelOnDisconnect()} starts, from the message's start.
     */
    public static final int CANCEL_ON_DISCONNECT_OFFSET = 16;

    /**
     * Where {@link #throttlePreference()} starts, from the message's start.
     */
    public static final int THROTTLE_PREFERENCE_OFFSET = 17;

    /**
     * Where {@link #selfTradePrevention()} starts, from the message's start.
     */
    public static final int SELF_TRADE_PREVENTION_OFFSET = 18;

    /**
     * Where {@link #orderPriorityUpdateAckSubscription()} starts, from the message's start.
     */
    public static final int ORDER_PRIORITY_UPDATE_ACK_SUBSCRIPTION_OFFSET = 19;

    /**
     * Where {@link #boldDesignation()} starts, from the message's start.
     */
    public static final int BOLD_DESIGNATION_OFFSET = 20;

    private final TextView usernameView = new TextView(16, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SessionConfigurationRequestMessage() {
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
     * Unique identifier of the gateway session – SenderCompID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * CancelOnDisconnect enum
     *
     * @return the value, or null when the protocol declares none for {@link #cancelOnDisconnectRaw()}
     */
    public CancelOnDisconnect cancelOnDisconnect() {
        return CancelOnDisconnect.get(cancelOnDisconnectRaw());
    }

    /**
     * CancelOnDisconnect enum
     *
     * @return the value as it was sent
     */
    public short cancelOnDisconnectRaw() {
        return (short) (buffer.getByte(offset + CANCEL_ON_DISCONNECT_OFFSET) & 0xFF);
    }

    /**
     * ThrottlePreference enum
     *
     * @return the value, or null when the protocol declares none for {@link #throttlePreferenceRaw()}
     */
    public ThrottlePreference throttlePreference() {
        return ThrottlePreference.get(throttlePreferenceRaw());
    }

    /**
     * ThrottlePreference enum
     *
     * @return the value as it was sent
     */
    public short throttlePreferenceRaw() {
        return (short) (buffer.getByte(offset + THROTTLE_PREFERENCE_OFFSET) & 0xFF);
    }

    /**
     * SelfTradePrevention enum
     *
     * @return the value, or null when the protocol declares none for {@link #selfTradePreventionRaw()}
     */
    public SelfTradePrevention selfTradePrevention() {
        return SelfTradePrevention.get(selfTradePreventionRaw());
    }

    /**
     * SelfTradePrevention enum
     *
     * @return the value as it was sent
     */
    public short selfTradePreventionRaw() {
        return (short) (buffer.getByte(offset + SELF_TRADE_PREVENTION_OFFSET) & 0xFF);
    }

    /**
     * OrderPriorityUpdateAckSubscription enum
     *
     * @return the value, or null when the protocol declares none for {@link #orderPriorityUpdateAckSubscriptionRaw()}
     */
    public OrderPriorityUpdateAckSubscription orderPriorityUpdateAckSubscription() {
        return OrderPriorityUpdateAckSubscription.get(orderPriorityUpdateAckSubscriptionRaw());
    }

    /**
     * OrderPriorityUpdateAckSubscription enum
     *
     * @return the value as it was sent
     */
    public short orderPriorityUpdateAckSubscriptionRaw() {
        return (short) (buffer.getByte(offset + ORDER_PRIORITY_UPDATE_ACK_SUBSCRIPTION_OFFSET) & 0xFF);
    }

    /**
     * NYSE American Options - Session level default for the BOLD setting on all Order and Cancel/Replace requests entered on the session. For all other markets - this field will be treated as filler. Any value specified will not be processed
     *
     * @return the value
     */
    public short boldDesignation() {
        return (short) (buffer.getByte(offset + BOLD_DESIGNATION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("username=").append(username());
        CancelOnDisconnect cancelOnDisconnect = cancelOnDisconnect();
        if (cancelOnDisconnect == null) {
            builder.append(", cancelOnDisconnect=").append(cancelOnDisconnectRaw());
        }
        else {
            builder.append(", cancelOnDisconnect=").append(cancelOnDisconnect.name());
        }
        ThrottlePreference throttlePreference = throttlePreference();
        if (throttlePreference == null) {
            builder.append(", throttlePreference=").append(throttlePreferenceRaw());
        }
        else {
            builder.append(", throttlePreference=").append(throttlePreference.name());
        }
        SelfTradePrevention selfTradePrevention = selfTradePrevention();
        if (selfTradePrevention == null) {
            builder.append(", selfTradePrevention=").append(selfTradePreventionRaw());
        }
        else {
            builder.append(", selfTradePrevention=").append(selfTradePrevention.name());
        }
        OrderPriorityUpdateAckSubscription orderPriorityUpdateAckSubscription = orderPriorityUpdateAckSubscription();
        if (orderPriorityUpdateAckSubscription == null) {
            builder.append(", orderPriorityUpdateAckSubscription=").append(orderPriorityUpdateAckSubscriptionRaw());
        }
        else {
            builder.append(", orderPriorityUpdateAckSubscription=").append(orderPriorityUpdateAckSubscription.name());
        }
        builder.append(", boldDesignation=").append(boldDesignation());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
