package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.messages.application;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.BoldDesignation;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.CancelOnDisconnect;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.OrderPriorityUpdateAckSubscription;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.SelfTradePrevention;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.enums.ThrottlePreference;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Flyweight;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_27.types.TextView;

/**
 * Represents the SessionConfigurationRequestMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Request to update gateway session configuration settings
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
     * Gateway session identifier (SenderCompID)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * Cancel on disconnect behavior for the session
     *
     * @return the value, or null when the protocol declares none for {@link #cancelOnDisconnectRaw()}
     */
    public CancelOnDisconnect cancelOnDisconnect() {
        return CancelOnDisconnect.get(cancelOnDisconnectRaw());
    }

    /**
     * Cancel on disconnect behavior for the session
     *
     * @return the value as it was sent
     */
    public short cancelOnDisconnectRaw() {
        return (short) (buffer.getByte(offset + CANCEL_ON_DISCONNECT_OFFSET) & 0xFF);
    }

    /**
     * Queue or reject orders when throttled
     *
     * @return the value, or null when the protocol declares none for {@link #throttlePreferenceRaw()}
     */
    public ThrottlePreference throttlePreference() {
        return ThrottlePreference.get(throttlePreferenceRaw());
    }

    /**
     * Queue or reject orders when throttled
     *
     * @return the value as it was sent
     */
    public short throttlePreferenceRaw() {
        return (short) (buffer.getByte(offset + THROTTLE_PREFERENCE_OFFSET) & 0xFF);
    }

    /**
     * Session-level default self-trade prevention setting
     *
     * @return the value, or null when the protocol declares none for {@link #selfTradePreventionRaw()}
     */
    public SelfTradePrevention selfTradePrevention() {
        return SelfTradePrevention.get(selfTradePreventionRaw());
    }

    /**
     * Session-level default self-trade prevention setting
     *
     * @return the value as it was sent
     */
    public short selfTradePreventionRaw() {
        return (short) (buffer.getByte(offset + SELF_TRADE_PREVENTION_OFFSET) & 0xFF);
    }

    /**
     * Subscription for unsolicited order priority update and repricing acknowledgements
     *
     * @return the value, or null when the protocol declares none for {@link #orderPriorityUpdateAckSubscriptionRaw()}
     */
    public OrderPriorityUpdateAckSubscription orderPriorityUpdateAckSubscription() {
        return OrderPriorityUpdateAckSubscription.get(orderPriorityUpdateAckSubscriptionRaw());
    }

    /**
     * Subscription for unsolicited order priority update and repricing acknowledgements
     *
     * @return the value as it was sent
     */
    public short orderPriorityUpdateAckSubscriptionRaw() {
        return (short) (buffer.getByte(offset + ORDER_PRIORITY_UPDATE_ACK_SUBSCRIPTION_OFFSET) & 0xFF);
    }

    /**
     * Session-level default BOLD designation
     *
     * @return the value, or null when the protocol declares none for {@link #boldDesignationRaw()}
     */
    public BoldDesignation boldDesignation() {
        return BoldDesignation.get(boldDesignationRaw());
    }

    /**
     * Session-level default BOLD designation
     *
     * @return the value as it was sent
     */
    public short boldDesignationRaw() {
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
        BoldDesignation boldDesignation = boldDesignation();
        if (boldDesignation == null) {
            builder.append(", boldDesignation=").append(boldDesignationRaw());
        }
        else {
            builder.append(", boldDesignation=").append(boldDesignation.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
