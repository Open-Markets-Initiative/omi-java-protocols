package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.GroupState;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the GroupStateChange message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GroupStateChange extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Group State Change";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 3;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 0;

    /**
     * Where {@link #groupState()} starts, from the message's start.
     */
    public static final int GROUP_STATE_OFFSET = 2;

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GroupStateChange() {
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
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * This parameter indicates the new status of the group. For message type NG, it contains one of the following values: B: Post session C: Consultation Start F: Consultation End I: Prohibited M: Mini-batch N: Market Operation Center Intervention O: Opening P: Pre-opening S: Continuous Trading Session Z: Interrupted
     *
     * @return the value, or null when the protocol declares none for {@link #groupStateRaw()}
     */
    public GroupState groupState() {
        return GroupState.get(groupStateRaw());
    }

    /**
     * This parameter indicates the new status of the group. For message type NG, it contains one of the following values: B: Post session C: Consultation Start F: Consultation End I: Prohibited M: Mini-batch N: Market Operation Center Intervention O: Opening P: Pre-opening S: Continuous Trading Session Z: Interrupted
     *
     * @return the value as it was sent
     */
    public char groupStateRaw() {
        return (char) (buffer.getByte(offset + GROUP_STATE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("group=").append(group());
        GroupState groupState = groupState();
        if (groupState == null) {
            builder.append(", groupState=").append(groupStateRaw());
        }
        else {
            builder.append(", groupState=").append(groupState.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
