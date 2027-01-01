package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums.KeepAlive;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.groups.SubSessionsGroupEntry;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.groups.SubSessionsGroupList;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.DecodeException;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.types.Message;

/**
 * Represents the GatewayHeartbeatMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * GatewayHeartbeatMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class GatewayHeartbeatMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Gateway Heartbeat Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 3;

    /**
     * Where {@link #keepAlive()} starts, from the message's start.
     */
    public static final int KEEP_ALIVE_OFFSET = 0;

    /**
     * Where {@link #subSessionsGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int SUB_SESSIONS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 1;

    /**
     * Where {@link #subSessionsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int SUB_SESSIONS_GROUPS_NUM_IN_GROUP_OFFSET = 2;

    /**
     * Where {@link #subSessionsGroup()} starts, from the message's start.
     */
    public static final int SUB_SESSIONS_GROUP_OFFSET = 3;

    private final SubSessionsGroupList subSessionsGroupList = new SubSessionsGroupList();

    private int subSessionsGroupStart;

    private int subSessionsGroupCount;

    private int subSessionsGroupStride;

    private int subSessionsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public GatewayHeartbeatMessage() {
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

        at = SUB_SESSIONS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = subSessionsGroupsNumInGroup();
        stride = subSessionsGroupsBlockLengthShort();
        if (stride < SubSessionsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Gateway Heartbeat Message states its Sub Sessions Group entries are " + stride + " bytes, fewer than the " + SubSessionsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        subSessionsGroupStart = (int) at;
        subSessionsGroupCount = (int) count;
        subSessionsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        subSessionsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * keepAlive
     *
     * @return the value, or null when the protocol declares none for {@link #keepAliveRaw()}
     */
    public KeepAlive keepAlive() {
        return KeepAlive.get(keepAliveRaw());
    }

    /**
     * keepAlive
     *
     * @return the value as it was sent
     */
    public short keepAliveRaw() {
        return (short) (buffer.getByte(offset + KEEP_ALIVE_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short subSessionsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + SUB_SESSIONS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short subSessionsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + SUB_SESSIONS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * SubSessions
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #subSessionsGroupsNumInGroup()} counts
     */
    public SubSessionsGroupList subSessionsGroup() {
        return subSessionsGroupList.wrap(buffer, offset + subSessionsGroupStart, subSessionsGroupCount, subSessionsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        KeepAlive keepAlive = keepAlive();
        if (keepAlive == null) {
            builder.append("keepAlive=").append(keepAliveRaw());
        }
        else {
            builder.append("keepAlive=").append(keepAlive.name());
        }
        builder.append(", subSessionsGroupsBlockLengthShort=").append(subSessionsGroupsBlockLengthShort());
        builder.append(", subSessionsGroupsNumInGroup=").append(subSessionsGroupsNumInGroup());
        builder.append(", subSessionsGroup=[");
        SubSessionsGroupList entries = subSessionsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
