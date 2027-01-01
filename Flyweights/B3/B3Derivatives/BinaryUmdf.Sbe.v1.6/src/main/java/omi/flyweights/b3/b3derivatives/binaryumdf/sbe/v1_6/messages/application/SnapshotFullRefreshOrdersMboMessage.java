package omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.messages.application;

import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.groups.MdEntriesGroupEntry;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.groups.MdEntriesGroupList;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.types.Codec;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.types.DecodeException;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.types.Flyweight;
import omi.flyweights.b3.b3derivatives.binaryumdf.sbe.v1_6.types.Message;

/**
 * Represents the SnapshotFullRefreshOrdersMboMessage message from the BinaryUmdf protocol.
 *
 * <p>
 * SnapshotFullRefresh_Orders_MBO_71Message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotFullRefreshOrdersMboMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Full Refresh Orders Mbo Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 11;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #mdEntriesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int MD_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET = 8;

    /**
     * Where {@link #mdEntriesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int MD_ENTRIES_GROUPS_NUM_IN_GROUP_OFFSET = 10;

    /**
     * Where {@link #mdEntriesGroup()} starts, from the message's start.
     */
    public static final int MD_ENTRIES_GROUP_OFFSET = 11;

    private final MdEntriesGroupList mdEntriesGroupList = new MdEntriesGroupList();

    private int mdEntriesGroupStart;

    private int mdEntriesGroupCount;

    private int mdEntriesGroupStride;

    private int mdEntriesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotFullRefreshOrdersMboMessage() {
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

        at = MD_ENTRIES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = mdEntriesGroupsNumInGroup();
        stride = mdEntriesGroupsBlockLength();
        if (stride < MdEntriesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Snapshot Full Refresh Orders Mbo Message states its Md Entries Group entries are " + stride + " bytes, fewer than the " + MdEntriesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        mdEntriesGroupStart = (int) at;
        mdEntriesGroupCount = (int) count;
        mdEntriesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        mdEntriesGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * securityID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int mdEntriesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + MD_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short mdEntriesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + MD_ENTRIES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * noMDEntries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #mdEntriesGroupsNumInGroup()} counts
     */
    public MdEntriesGroupList mdEntriesGroup() {
        return mdEntriesGroupList.wrap(buffer, offset + mdEntriesGroupStart, mdEntriesGroupCount, mdEntriesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(Long.toUnsignedString(securityId()));
        builder.append(", mdEntriesGroupsBlockLength=").append(mdEntriesGroupsBlockLength());
        builder.append(", mdEntriesGroupsNumInGroup=").append(mdEntriesGroupsNumInGroup());
        builder.append(", mdEntriesGroup=[");
        MdEntriesGroupList entries = mdEntriesGroup();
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
