package omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.messages.application;

import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.enums.Urgency;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Codec;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Flyweight;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.Message;
import omi.flyweights.nsekenya.nairobiequities.realtime.mitch.v1_22.types.TextView;

/**
 * Represents the NewsMessage message from the RealTime protocol.
 *
 * <p>
 * Sent to disseminate an announcement.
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
    public static final int BYTE_LENGTH = 1063;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 4;

    /**
     * Where {@link #urgency()} starts, from the message's start.
     */
    public static final int URGENCY_OFFSET = 12;

    /**
     * Where {@link #headline()} starts, from the message's start.
     */
    public static final int HEADLINE_OFFSET = 13;

    /**
     * Where {@link #text()} starts, from the message's start.
     */
    public static final int TEXT_OFFSET = 113;

    /**
     * Where {@link #instruments()} starts, from the message's start.
     */
    public static final int INSTRUMENTS_OFFSET = 863;

    /**
     * Where {@link #underlyings()} starts, from the message's start.
     */
    public static final int UNDERLYINGS_OFFSET = 963;

    private final TextView headlineView = new TextView(100, (byte) ' ', false, true);

    private final TextView textView = new TextView(750, (byte) ' ', false, true);

    private final TextView instrumentsView = new TextView(100, (byte) ' ', false, true);

    private final TextView underlyingsView = new TextView(100, (byte) ' ', false, true);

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
     * Nanoseconds offset from the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time the announcement was published. The time is specified in terms of the local time for the server (i.e. not UTC).
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long time() {
        return Codec.getClock(buffer, offset + TIME_OFFSET, 8, "hh:ii:ss");
    }

    /**
     * Urgency of the announcement.
     *
     * @return the value, or null when the protocol declares none for {@link #urgencyRaw()}
     */
    public Urgency urgency() {
        return Urgency.get(urgencyRaw());
    }

    /**
     * Urgency of the announcement.
     *
     * @return the value as it was sent
     */
    public char urgencyRaw() {
        return (char) (buffer.getByte(offset + URGENCY_OFFSET) & 0xFF);
    }

    /**
     * Headline or subject of announcement.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView headline() {
        return headlineView.wrap(buffer, offset + HEADLINE_OFFSET);
    }

    /**
     * Text of the announcement.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView text() {
        return textView.wrap(buffer, offset + TEXT_OFFSET);
    }

    /**
     * Pipe separated list of symbols of the instruments announcement relates to.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instruments() {
        return instrumentsView.wrap(buffer, offset + INSTRUMENTS_OFFSET);
    }

    /**
     * Pipe separated list of symbols of the underlyings announcement relates to.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyings() {
        return underlyingsView.wrap(buffer, offset + UNDERLYINGS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", time=");
        Codec.appendText(builder, buffer, offset + TIME_OFFSET, 8);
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
