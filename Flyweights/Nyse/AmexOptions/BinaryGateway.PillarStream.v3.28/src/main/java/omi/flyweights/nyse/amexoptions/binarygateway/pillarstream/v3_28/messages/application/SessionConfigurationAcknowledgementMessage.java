package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.messages.application;

import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.AckStatus;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.BoldDesignation;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.CancelOnDisconnect;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.OrderPriorityUpdateAckSubscription;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.SelfTradePrevention;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.SymbolEligibility;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.ThrottlePreference;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.UserSessionStatus;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums.UserSessionType;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Codec;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Flyweight;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.Message;
import omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.types.TextView;

/**
 * Represents the SessionConfigurationAcknowledgementMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Provides the current configured session settings and acknowledgement status for a session configuration request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SessionConfigurationAcknowledgementMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Session Configuration Acknowledgement Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 94;

    /**
     * Where {@link #transactTimeTimestamp()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #userSessionType()} starts, from the message's start.
     */
    public static final int USER_SESSION_TYPE_OFFSET = 8;

    /**
     * Where {@link #userSessionStatus()} starts, from the message's start.
     */
    public static final int USER_SESSION_STATUS_OFFSET = 9;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 10;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 26;

    /**
     * Where {@link #cancelOnDisconnect()} starts, from the message's start.
     */
    public static final int CANCEL_ON_DISCONNECT_OFFSET = 30;

    /**
     * Where {@link #throttlePreference()} starts, from the message's start.
     */
    public static final int THROTTLE_PREFERENCE_OFFSET = 31;

    /**
     * Where {@link #throttleWindow()} starts, from the message's start.
     */
    public static final int THROTTLE_WINDOW_OFFSET = 32;

    /**
     * Where {@link #throttleThreshold()} starts, from the message's start.
     */
    public static final int THROTTLE_THRESHOLD_OFFSET = 34;

    /**
     * Where {@link #symbolEligibility()} starts, from the message's start.
     */
    public static final int SYMBOL_ELIGIBILITY_OFFSET = 36;

    /**
     * Where {@link #maxOrderQuantity()} starts, from the message's start.
     */
    public static final int MAX_ORDER_QUANTITY_OFFSET = 37;

    /**
     * Where {@link #selfTradePrevention()} starts, from the message's start.
     */
    public static final int SELF_TRADE_PREVENTION_OFFSET = 41;

    /**
     * Where {@link #orderPriorityUpdateAckSubscription()} starts, from the message's start.
     */
    public static final int ORDER_PRIORITY_UPDATE_ACK_SUBSCRIPTION_OFFSET = 42;

    /**
     * Where {@link #ackStatus()} starts, from the message's start.
     */
    public static final int ACK_STATUS_OFFSET = 43;

    /**
     * Where {@link #boldDesignation()} starts, from the message's start.
     */
    public static final int BOLD_DESIGNATION_OFFSET = 44;

    private final TextView usernameView = new TextView(16, (byte) ' ', false, true);

    private final TextView micView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SessionConfigurationAcknowledgementMessage() {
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
     * Exchange application time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTimeTimestamp() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_TIMESTAMP_OFFSET);
    }

    /**
     * Permission type assigned to the gateway session
     *
     * @return the value, or null when the protocol declares none for {@link #userSessionTypeRaw()}
     */
    public UserSessionType userSessionType() {
        return UserSessionType.get(userSessionTypeRaw());
    }

    /**
     * Permission type assigned to the gateway session
     *
     * @return the value as it was sent
     */
    public short userSessionTypeRaw() {
        return (short) (buffer.getByte(offset + USER_SESSION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Status of the gateway session
     *
     * @return the value, or null when the protocol declares none for {@link #userSessionStatusRaw()}
     */
    public UserSessionStatus userSessionStatus() {
        return UserSessionStatus.get(userSessionStatusRaw());
    }

    /**
     * Status of the gateway session
     *
     * @return the value as it was sent
     */
    public short userSessionStatusRaw() {
        return (short) (buffer.getByte(offset + USER_SESSION_STATUS_OFFSET) & 0xFF);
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
     * Market Identifier Code of the connected market
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * Market Identifier Code of the connected market
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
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
     * Time window in milliseconds over which throttling is enforced
     *
     * @return the value
     */
    public int throttleWindow() {
        return Codec.getShortLE(buffer, offset + THROTTLE_WINDOW_OFFSET) & 0xFFFF;
    }

    /**
     * Maximum number of inbound messages allowed in the throttle window
     *
     * @return the value
     */
    public int throttleThreshold() {
        return Codec.getShortLE(buffer, offset + THROTTLE_THRESHOLD_OFFSET) & 0xFFFF;
    }

    /**
     * Session-level permission controlling eligible symbol types
     *
     * @return the value, or null when the protocol declares none for {@link #symbolEligibilityRaw()}
     */
    public SymbolEligibility symbolEligibility() {
        return SymbolEligibility.get(symbolEligibilityRaw());
    }

    /**
     * Session-level permission controlling eligible symbol types
     *
     * @return the value as it was sent
     */
    public short symbolEligibilityRaw() {
        return (short) (buffer.getByte(offset + SYMBOL_ELIGIBILITY_OFFSET) & 0xFF);
    }

    /**
     * Maximum allowable order quantity for the session
     *
     * @return the value
     */
    public long maxOrderQuantity() {
        return Codec.getIntLE(buffer, offset + MAX_ORDER_QUANTITY_OFFSET) & 0xFFFFFFFFL;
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
     * Status of the session configuration acknowledgement
     *
     * @return the value, or null when the protocol declares none for {@link #ackStatusRaw()}
     */
    public AckStatus ackStatus() {
        return AckStatus.get(ackStatusRaw());
    }

    /**
     * Status of the session configuration acknowledgement
     *
     * @return the value as it was sent
     */
    public short ackStatusRaw() {
        return (short) (buffer.getByte(offset + ACK_STATUS_OFFSET) & 0xFF);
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
        builder.append("transactTimeTimestamp=").append(transactTimeTimestamp());
        UserSessionType userSessionType = userSessionType();
        if (userSessionType == null) {
            builder.append(", userSessionType=").append(userSessionTypeRaw());
        }
        else {
            builder.append(", userSessionType=").append(userSessionType.name());
        }
        UserSessionStatus userSessionStatus = userSessionStatus();
        if (userSessionStatus == null) {
            builder.append(", userSessionStatus=").append(userSessionStatusRaw());
        }
        else {
            builder.append(", userSessionStatus=").append(userSessionStatus.name());
        }
        builder.append(", username=").append(username());
        builder.append(", mic=").append(mic());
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
        builder.append(", throttleWindow=").append(throttleWindow());
        builder.append(", throttleThreshold=").append(throttleThreshold());
        SymbolEligibility symbolEligibility = symbolEligibility();
        if (symbolEligibility == null) {
            builder.append(", symbolEligibility=").append(symbolEligibilityRaw());
        }
        else {
            builder.append(", symbolEligibility=").append(symbolEligibility.name());
        }
        builder.append(", maxOrderQuantity=").append(maxOrderQuantity());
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
        AckStatus ackStatus = ackStatus();
        if (ackStatus == null) {
            builder.append(", ackStatus=").append(ackStatusRaw());
        }
        else {
            builder.append(", ackStatus=").append(ackStatus.name());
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
