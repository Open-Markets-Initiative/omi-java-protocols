package omi.flyweights.cme.globex.mdp3.sbe.v1_8.messages.application;

import omi.flyweights.cme.globex.mdp3.sbe.v1_8.groups.SnapshotFullRefreshOrderBookGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_8.groups.SnapshotFullRefreshOrderBookGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_8.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_8.types.DecodeException;
import omi.flyweights.cme.globex.mdp3.sbe.v1_8.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_8.types.Message;

/**
 * Represents the SnapshotFullRefreshOrderBook message from the Mdp3 protocol.
 *
 * <p>
 * SnapshotFullRefreshOrderBook
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SnapshotFullRefreshOrderBook extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Snapshot Full Refresh Order Book";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 31;

    /**
     * Where {@link #lastMsgSeqNumProcessed()} starts, from the message's start.
     */
    public static final int LAST_MSG_SEQ_NUM_PROCESSED_OFFSET = 0;

    /**
     * Where {@link #totNumReports()} starts, from the message's start.
     */
    public static final int TOT_NUM_REPORTS_OFFSET = 4;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #noChunks()} starts, from the message's start.
     */
    public static final int NO_CHUNKS_OFFSET = 12;

    /**
     * Where {@link #currentChunk()} starts, from the message's start.
     */
    public static final int CURRENT_CHUNK_OFFSET = 16;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 20;

    /**
     * Where {@link #snapshotFullRefreshOrderBookGroupsBlockLength()} starts, from the message's start.
     */
    public static final int SNAPSHOT_FULL_REFRESH_ORDER_BOOK_GROUPS_BLOCK_LENGTH_OFFSET = 28;

    /**
     * Where {@link #snapshotFullRefreshOrderBookGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int SNAPSHOT_FULL_REFRESH_ORDER_BOOK_GROUPS_NUM_IN_GROUP_OFFSET = 30;

    /**
     * Where {@link #snapshotFullRefreshOrderBookGroup()} starts, from the message's start.
     */
    public static final int SNAPSHOT_FULL_REFRESH_ORDER_BOOK_GROUP_OFFSET = 31;

    private final SnapshotFullRefreshOrderBookGroupList snapshotFullRefreshOrderBookGroupList = new SnapshotFullRefreshOrderBookGroupList();

    private int snapshotFullRefreshOrderBookGroupStart;

    private int snapshotFullRefreshOrderBookGroupCount;

    private int snapshotFullRefreshOrderBookGroupStride;

    private int snapshotFullRefreshOrderBookGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SnapshotFullRefreshOrderBook() {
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

        at = SNAPSHOT_FULL_REFRESH_ORDER_BOOK_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = snapshotFullRefreshOrderBookGroupsNumInGroup();
        stride = snapshotFullRefreshOrderBookGroupsBlockLength();
        if (stride < SnapshotFullRefreshOrderBookGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Snapshot Full Refresh Order Book states its Snapshot Full Refresh Order Book Group entries are " + stride + " bytes, fewer than the " + SnapshotFullRefreshOrderBookGroupEntry.BYTE_LENGTH + " this library reads");
        }
        snapshotFullRefreshOrderBookGroupStart = (int) at;
        snapshotFullRefreshOrderBookGroupCount = (int) count;
        snapshotFullRefreshOrderBookGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        snapshotFullRefreshOrderBookGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Sequence number of the last Incremental feed packet processed. This value is used to synchronize the snapshot loop with the real-time feed
     *
     * @return the value
     */
    public long lastMsgSeqNumProcessed() {
        return Codec.getIntLE(buffer, offset + LAST_MSG_SEQ_NUM_PROCESSED_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total number of messages replayed in the loop
     *
     * @return the value
     */
    public long totNumReports() {
        return Codec.getIntLE(buffer, offset + TOT_NUM_REPORTS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique instrument ID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Total number of packets that constitutes a single instrument order book
     *
     * @return the value
     */
    public long noChunks() {
        return Codec.getIntLE(buffer, offset + NO_CHUNKS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Chunk sequence
     *
     * @return the value
     */
    public long currentChunk() {
        return Codec.getIntLE(buffer, offset + CURRENT_CHUNK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Start of event processing time in number of nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int snapshotFullRefreshOrderBookGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + SNAPSHOT_FULL_REFRESH_ORDER_BOOK_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short snapshotFullRefreshOrderBookGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + SNAPSHOT_FULL_REFRESH_ORDER_BOOK_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Number of entries in Market Data message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #snapshotFullRefreshOrderBookGroupsNumInGroup()} counts
     */
    public SnapshotFullRefreshOrderBookGroupList snapshotFullRefreshOrderBookGroup() {
        return snapshotFullRefreshOrderBookGroupList.wrap(buffer, offset + snapshotFullRefreshOrderBookGroupStart, snapshotFullRefreshOrderBookGroupCount, snapshotFullRefreshOrderBookGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastMsgSeqNumProcessed=").append(lastMsgSeqNumProcessed());
        builder.append(", totNumReports=").append(totNumReports());
        builder.append(", securityId=").append(securityId());
        builder.append(", noChunks=").append(noChunks());
        builder.append(", currentChunk=").append(currentChunk());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", snapshotFullRefreshOrderBookGroupsBlockLength=").append(snapshotFullRefreshOrderBookGroupsBlockLength());
        builder.append(", snapshotFullRefreshOrderBookGroupsNumInGroup=").append(snapshotFullRefreshOrderBookGroupsNumInGroup());
        builder.append(", snapshotFullRefreshOrderBookGroup=[");
        SnapshotFullRefreshOrderBookGroupList entries = snapshotFullRefreshOrderBookGroup();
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
