package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.IpRequestUsersGroupEntry;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.IpRequestUsersGroupList;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.DecodeException;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;

/**
 * Represents the IpRequestMessage message from the Bgw protocol.
 *
 * <p>
 * IPRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IpRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Ip Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 8;

    /**
     * Where {@link #clientId()} starts, from the message's start.
     */
    public static final int CLIENT_ID_OFFSET = 0;

    /**
     * Where {@link #ipRequestUsersGroupsBlockLength()} starts, from the message's start.
     */
    public static final int IP_REQUEST_USERS_GROUPS_BLOCK_LENGTH_OFFSET = 4;

    /**
     * Where {@link #ipRequestUsersGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int IP_REQUEST_USERS_GROUPS_NUM_IN_GROUP_OFFSET = 6;

    /**
     * Where {@link #ipRequestUsersGroup()} starts, from the message's start.
     */
    public static final int IP_REQUEST_USERS_GROUP_OFFSET = 8;

    private final IpRequestUsersGroupList ipRequestUsersGroupList = new IpRequestUsersGroupList();

    private int ipRequestUsersGroupStart;

    private int ipRequestUsersGroupCount;

    private int ipRequestUsersGroupStride;

    private int ipRequestUsersGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IpRequestMessage() {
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

        at = IP_REQUEST_USERS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = ipRequestUsersGroupsNumInGroup();
        stride = ipRequestUsersGroupsBlockLength();
        if (stride < IpRequestUsersGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Ip Request Message states its Ip Request Users Group entries are " + stride + " bytes, fewer than the " + IpRequestUsersGroupEntry.BYTE_LENGTH + " this library reads");
        }
        ipRequestUsersGroupStart = (int) at;
        ipRequestUsersGroupCount = (int) count;
        ipRequestUsersGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        ipRequestUsersGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * clientID
     *
     * @return the value
     */
    public int clientId() {
        return Codec.getIntLE(buffer, offset + CLIENT_ID_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int ipRequestUsersGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + IP_REQUEST_USERS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int ipRequestUsersGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + IP_REQUEST_USERS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * noUsers
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #ipRequestUsersGroupsNumInGroup()} counts
     */
    public IpRequestUsersGroupList ipRequestUsersGroup() {
        return ipRequestUsersGroupList.wrap(buffer, offset + ipRequestUsersGroupStart, ipRequestUsersGroupCount, ipRequestUsersGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientId=").append(clientId());
        builder.append(", ipRequestUsersGroupsBlockLength=").append(ipRequestUsersGroupsBlockLength());
        builder.append(", ipRequestUsersGroupsNumInGroup=").append(ipRequestUsersGroupsNumInGroup());
        builder.append(", ipRequestUsersGroup=[");
        IpRequestUsersGroupList entries = ipRequestUsersGroup();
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
