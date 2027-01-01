package omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.messages.application;

import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.enums.Permitted;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.Message;
import omi.flyweights.nasdaq.phlxoptions.quoting.sqf.v9_0.types.TextView;

/**
 * Represents the UnderlyingPermissionNotificationMessage message from the Quoting protocol.
 *
 * <p>
 * Sent once per badge/underlying pair, typically right after the instrument directory messages, and intra-day when permissions change. Sequenced.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UnderlyingPermissionNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Underlying Permission Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #badge()} starts, from the message's start.
     */
    public static final int BADGE_OFFSET = 8;

    /**
     * Where {@link #underlying()} starts, from the message's start.
     */
    public static final int UNDERLYING_OFFSET = 12;

    /**
     * Where {@link #permitted()} starts, from the message's start.
     */
    public static final int PERMITTED_OFFSET = 25;

    private final TextView badgeView = new TextView(4, (byte) ' ', false, true);

    private final TextView underlyingView = new TextView(13, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UnderlyingPermissionNotificationMessage() {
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
     * Seconds portion of the timestamp: whole seconds after midnight, US Eastern Time (0 to 86399)
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of the timestamp (0 to 999999999)
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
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
     * Underlying Stock Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlying() {
        return underlyingView.wrap(buffer, offset + UNDERLYING_OFFSET);
    }

    /**
     * Y=Permitted, N=Not Permitted
     *
     * @return the value, or null when the protocol declares none for {@link #permittedRaw()}
     */
    public Permitted permitted() {
        return Permitted.get(permittedRaw());
    }

    /**
     * Y=Permitted, N=Not Permitted
     *
     * @return the value as it was sent
     */
    public char permittedRaw() {
        return (char) (buffer.getByte(offset + PERMITTED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", badge=").append(badge());
        builder.append(", underlying=").append(underlying());
        Permitted permitted = permitted();
        if (permitted == null) {
            builder.append(", permitted=").append(permittedRaw());
        }
        else {
            builder.append(", permitted=").append(permitted.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
