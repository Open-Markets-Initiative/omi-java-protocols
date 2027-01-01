package omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.messages.application;

import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.Message;
import omi.flyweights.nasdaq.gemxoptions.quoting.sqf.v9_0.types.TextView;

/**
 * Represents the NotificationSubscriptionRequestMessage message from the Quoting protocol.
 *
 * <p>
 * Modifies the set of optional notification types delivered on the current session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NotificationSubscriptionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Notification Subscription Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #badge()} starts, from the message's start.
     */
    public static final int BADGE_OFFSET = 0;

    /**
     * Where {@link #messageId()} starts, from the message's start.
     */
    public static final int MESSAGE_ID_OFFSET = 4;

    /**
     * Where {@link #subscription()} starts, from the message's start.
     */
    public static final int SUBSCRIPTION_OFFSET = 12;

    private final TextView badgeView = new TextView(4, (byte) ' ', false, true);

    private final TextView subscriptionView = new TextView(24, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NotificationSubscriptionRequestMessage() {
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
     * Participant identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView badge() {
        return badgeView.wrap(buffer, offset + BADGE_OFFSET);
    }

    /**
     * Participant identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long badgeRaw() {
        return (Codec.getIntBE(buffer, offset + BADGE_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Message ID. Binary data type: any combination of bits.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long messageId() {
        return Codec.getLongBE(buffer, offset + MESSAGE_ID_OFFSET);
    }

    /**
     * A list of notification types to be included in the current session, 0 or more types padded with spaces on the right: U=Underlying Permission Notification, M=Opening Spread Multiplier Notification, F=MM Parameter Definition Notification, f=ActiveQP/Self-Replenishment Parameter Definition Notification, R=Rapid-Fire Configuration Notification (to be deprecated), H=Simple Instrument Trading Action, h=Complex Instrument Trading Action, A=Auction Notification, Z=Underlying and Instrument Purge Notifications (NU/ND), E=Market Reentry Notification, Q=Simple Quote Execution Notification, q=Complex Quote Execution Notification, e=Complex Quote Leg Execution Notification, O=Simple MSAR Notification, o=Complex MSAR Notification, L=Complex MSAR Leg Notification, I=Order Exposure Notification (Auction Notification for Order Exposure only)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView subscription() {
        return subscriptionView.wrap(buffer, offset + SUBSCRIPTION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("badge=").append(badge());
        builder.append(", messageId=").append(Long.toUnsignedString(messageId()));
        builder.append(", subscription=").append(subscription());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
