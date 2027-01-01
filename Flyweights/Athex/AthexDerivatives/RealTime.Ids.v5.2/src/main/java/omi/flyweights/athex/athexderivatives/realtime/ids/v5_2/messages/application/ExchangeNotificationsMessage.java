package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Codec;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.DecodeException;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Flyweight;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Message;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.TextView;

/**
 * Represents the ExchangeNotificationsMessage message from the RealTime protocol.
 *
 * <p>
 * Transmitted with no predefined triggering event
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExchangeNotificationsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Exchange Notifications Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 154;

    /**
     * Where {@link #notificationHeadlineInEnglish()} starts, from the message's start.
     */
    public static final int NOTIFICATION_HEADLINE_IN_ENGLISH_OFFSET = 0;

    /**
     * Where {@link #notificationHeadlineInLocal()} starts, from the message's start.
     */
    public static final int NOTIFICATION_HEADLINE_IN_LOCAL_OFFSET = 72;

    /**
     * Where {@link #textSizeInEnglish()} starts, from the message's start.
     */
    public static final int TEXT_SIZE_IN_ENGLISH_OFFSET = 144;

    /**
     * Where {@link #textSizeInLocal()} starts, from the message's start.
     */
    public static final int TEXT_SIZE_IN_LOCAL_OFFSET = 149;

    /**
     * Where {@link #englishNotificationText()} starts, from the message's start.
     */
    public static final int ENGLISH_NOTIFICATION_TEXT_OFFSET = 154;

    private final TextView notificationHeadlineInEnglishView = new TextView(72, (byte) ' ', false, true);

    private final TextView notificationHeadlineInLocalView = new TextView(72, (byte) ' ', false, true);

    private final TextView englishNotificationTextView = new TextView(0, (byte) ' ', false, false);

    private final TextView localNotificationTextView = new TextView(0, (byte) ' ', false, false);

    private int englishNotificationTextStart;

    private int englishNotificationTextEnd;

    private int localNotificationTextStart;

    private int localNotificationTextEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExchangeNotificationsMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = ENGLISH_NOTIFICATION_TEXT_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = textSizeInEnglish();
        if (count < 0) {
            throw new DecodeException("Exchange Notifications Message states a English Notification Text of " + count + " bytes");
        }
        englishNotificationTextStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        englishNotificationTextEnd = (int) at;

        at = englishNotificationTextEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = textSizeInLocal();
        if (count < 0) {
            throw new DecodeException("Exchange Notifications Message states a Local Notification Text of " + count + " bytes");
        }
        localNotificationTextStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        localNotificationTextEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * The headline of the notification in the English language
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notificationHeadlineInEnglish() {
        return notificationHeadlineInEnglishView.wrap(buffer, offset + NOTIFICATION_HEADLINE_IN_ENGLISH_OFFSET);
    }

    /**
     * The headline of the notification in the Local language
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView notificationHeadlineInLocal() {
        return notificationHeadlineInLocalView.wrap(buffer, offset + NOTIFICATION_HEADLINE_IN_LOCAL_OFFSET);
    }

    /**
     * The size of the notification Text written in the English language
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long textSizeInEnglish() {
        return Codec.getDigits(buffer, offset + TEXT_SIZE_IN_ENGLISH_OFFSET, 5);
    }

    /**
     * The size of the notification Text written in the Local language
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long textSizeInLocal() {
        return Codec.getDigits(buffer, offset + TEXT_SIZE_IN_LOCAL_OFFSET, 5);
    }

    /**
     * The notification Text written in the English language
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView englishNotificationText() {
        return englishNotificationTextView.wrap(buffer, offset + ENGLISH_NOTIFICATION_TEXT_OFFSET, englishNotificationTextEnd - englishNotificationTextStart);
    }

    /**
     * The notification Text written in the Local language
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView localNotificationText() {
        return localNotificationTextView.wrap(buffer, offset + offsetOfLocalNotificationText(), localNotificationTextEnd - localNotificationTextStart);
    }

    private int offsetOfLocalNotificationText() {
        return englishNotificationTextEnd;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("notificationHeadlineInEnglish=").append(notificationHeadlineInEnglish());
        builder.append(", notificationHeadlineInLocal=").append(notificationHeadlineInLocal());
        builder.append(", textSizeInEnglish=");
        Codec.appendText(builder, buffer, offset + TEXT_SIZE_IN_ENGLISH_OFFSET, 5);
        builder.append(", textSizeInLocal=");
        Codec.appendText(builder, buffer, offset + TEXT_SIZE_IN_LOCAL_OFFSET, 5);
        builder.append(", englishNotificationText=").append(englishNotificationText());
        builder.append(", localNotificationText=").append(localNotificationText());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
