package omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.messages.application;

import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.enums.Urgency;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Codec;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Flyweight;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.Message;
import omi.flyweights.jse.itac.enhancednativetradingrecovery.ntgi.v4_04.types.TextView;

/**
 * Represents the NewsMessage message from the EnhancedNativeTradingRecovery protocol.
 *
 * <p>
 * Carries a market operations announcement.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "News Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1188;

    /**
     * Where {@link #partitionId()} starts, from the message's start.
     */
    public static final int PARTITION_ID_OFFSET = 0;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 1;

    /**
     * Where {@link #origTime()} starts, from the message's start.
     */
    public static final int ORIG_TIME_OFFSET = 5;

    /**
     * Where {@link #urgency()} starts, from the message's start.
     */
    public static final int URGENCY_OFFSET = 29;

    /**
     * Where {@link #headline()} starts, from the message's start.
     */
    public static final int HEADLINE_OFFSET = 30;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 130;

    /**
     * Where {@link #instruments()} starts, from the message's start.
     */
    public static final int INSTRUMENTS_OFFSET = 880;

    /**
     * Where {@link #underlyings()} starts, from the message's start.
     */
    public static final int UNDERLYINGS_OFFSET = 980;

    /**
     * Where {@link #firmList()} starts, from the message's start.
     */
    public static final int FIRM_LIST_OFFSET = 1080;

    /**
     * Where {@link #userList()} starts, from the message's start.
     */
    public static final int USER_LIST_OFFSET = 1134;

    private final TextView headlineView = new TextView(100, (byte) '\u0000', false, true);

    private final TextView textView = new TextView(750, (byte) '\u0000', false, true);

    private final TextView instrumentsView = new TextView(100, (byte) '\u0000', false, true);

    private final TextView underlyingsView = new TextView(100, (byte) '\u0000', false, true);

    private final TextView firmListView = new TextView(54, (byte) '\u0000', false, true);

    private final TextView userListView = new TextView(54, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewsMessage() {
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
     * Identity of the matching partition the request relates to
     *
     * @return the value
     */
    public short partitionId() {
        return (short) (buffer.getByte(offset + PARTITION_ID_OFFSET) & 0xFF);
    }

    /**
     * Sequence number immediately after that of the last message received from the partition
     *
     * @return the value
     */
    public int sequenceNumber() {
        return Codec.getIntLE(buffer, offset + SEQUENCE_NUMBER_OFFSET);
    }

    /**
     * Time the announcement was published which will be specified in UTC and in the YYYYMMDD-HH:MM:SS.uuuuuu format.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long origTime() {
        return Codec.getClock(buffer, offset + ORIG_TIME_OFFSET, 24, "yyyyoodd-hh:ii:ss.ffffff");
    }

    /**
     * Urgency of the announcement
     *
     * @return the value, or null when the protocol declares none for {@link #urgencyRaw()}
     */
    public Urgency urgency() {
        return Urgency.get(urgencyRaw());
    }

    /**
     * Urgency of the announcement
     *
     * @return the value as it was sent
     */
    public char urgencyRaw() {
        return (char) (buffer.getByte(offset + URGENCY_OFFSET) & 0xFF);
    }

    /**
     * Headline or subject of market operations announcement
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView headline() {
        return headlineView.wrap(buffer, offset + HEADLINE_OFFSET);
    }

    /**
     * Text of the market operations announcement
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    /**
     * Pipe separated list of symbols of the instruments the announcements relate to
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instruments() {
        return instrumentsView.wrap(buffer, offset + INSTRUMENTS_OFFSET);
    }

    /**
     * Pipe separated list of symbols of underlyings the instruments relate to
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyings() {
        return underlyingsView.wrap(buffer, offset + UNDERLYINGS_OFFSET);
    }

    /**
     * Pipe separated list of firms that the announcement should be sent to
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmList() {
        return firmListView.wrap(buffer, offset + FIRM_LIST_OFFSET);
    }

    /**
     * Pipe separated list of users that the announcement should be sent to
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userList() {
        return userListView.wrap(buffer, offset + USER_LIST_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("partitionId=").append(partitionId());
        builder.append(", sequenceNumber=").append(sequenceNumber());
        builder.append(", origTime=");
        Codec.appendText(builder, buffer, offset + ORIG_TIME_OFFSET, 24);
        Urgency urgency = urgency();
        if (urgency == null) {
            builder.append(", urgency=").append(urgencyRaw());
        }
        else {
            builder.append(", urgency=").append(urgency.name());
        }
        builder.append(", headline=").append(headline());
        builder.append(", text=").append(text());
        builder.append(", instruments=").append(instruments());
        builder.append(", underlyings=").append(underlyings());
        builder.append(", firmList=").append(firmList());
        builder.append(", userList=").append(userList());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
