package omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_2.messages.application;

import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_2.enums.GroupStatus;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_2.types.Codec;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_2.types.Flyweight;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_2.types.Message;
import omi.flyweights.box.boxoptions.solamulticast.hsvf.v2_2.types.TextView;

/**
 * Represents the GroupOpeningTimeMessage message from the SolaMulticast protocol.
 *
 * <p>
 * Group Opening Time
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GroupOpeningTimeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Group Opening Time Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 14;

    /**
     * Where {@link #exchangeId()} starts, from the message's start.
     */
    public static final int EXCHANGE_ID_OFFSET = 0;

    /**
     * Where {@link #rootSymbol()} starts, from the message's start.
     */
    public static final int ROOT_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #groupStatus()} starts, from the message's start.
     */
    public static final int GROUP_STATUS_OFFSET = 7;

    /**
     * Where {@link #scheduledTime()} starts, from the message's start.
     */
    public static final int SCHEDULED_TIME_OFFSET = 8;

    private final TextView rootSymbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GroupOpeningTimeMessage() {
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
     * Q by default
     *
     * @return the character
     */
    public char exchangeId() {
        return (char) (buffer.getByte(offset + EXCHANGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Root of the instrument group
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView rootSymbol() {
        return rootSymbolView.wrap(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Root of the instrument group
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long rootSymbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + ROOT_SYMBOL_OFFSET);
    }

    /**
     * Value is O
     *
     * @return the value, or null when the protocol declares none for {@link #groupStatusRaw()}
     */
    public GroupStatus groupStatus() {
        return GroupStatus.get(groupStatusRaw());
    }

    /**
     * Value is O
     *
     * @return the value as it was sent
     */
    public char groupStatusRaw() {
        return (char) (buffer.getByte(offset + GROUP_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Opening time of the instrument group (HHMMSS)
     *
     * @return nanoseconds since midnight, as {@code LocalTime.ofNanoOfDay} reads them, or {@link Codec#NOT_SPELLED} when the characters are not a valid time of day
     */
    public long scheduledTime() {
        return Codec.getClock(buffer, offset + SCHEDULED_TIME_OFFSET, 6, "hhiiss");
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("exchangeId=").append(exchangeId());
        builder.append(", rootSymbol=").append(rootSymbol());
        GroupStatus groupStatus = groupStatus();
        if (groupStatus == null) {
            builder.append(", groupStatus=").append(groupStatusRaw());
        }
        else {
            builder.append(", groupStatus=").append(groupStatus.name());
        }
        builder.append(", scheduledTime=");
        Codec.appendText(builder, buffer, offset + SCHEDULED_TIME_OFFSET, 6);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
