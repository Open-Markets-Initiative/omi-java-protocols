package omi.flyweights.moex.asts.orderlistsnapshot.simba.v1_13.messages.application;

import omi.flyweights.moex.asts.orderlistsnapshot.simba.v1_13.groups.OrderBookSnapshotMdEntriesGroupEntry;
import omi.flyweights.moex.asts.orderlistsnapshot.simba.v1_13.groups.OrderBookSnapshotMdEntriesGroupList;
import omi.flyweights.moex.asts.orderlistsnapshot.simba.v1_13.types.Codec;
import omi.flyweights.moex.asts.orderlistsnapshot.simba.v1_13.types.DecodeException;
import omi.flyweights.moex.asts.orderlistsnapshot.simba.v1_13.types.Flyweight;
import omi.flyweights.moex.asts.orderlistsnapshot.simba.v1_13.types.Message;
import omi.flyweights.moex.asts.orderlistsnapshot.simba.v1_13.types.TextView;

/**
 * Represents the OrderBookSnapshotMessage message from the OrderListSnapshot protocol.
 *
 * <p>
 * OrderBookSnapshotMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderBookSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Book Snapshot Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 27;

    /**
     * Where {@link #lastMsgSeqNumProcessed()} starts, from the message's start.
     */
    public static final int LAST_MSG_SEQ_NUM_PROCESSED_OFFSET = 0;

    /**
     * Where {@link #rptSeq()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OFFSET = 4;

    /**
     * Where {@link #board()} starts, from the message's start.
     */
    public static final int BOARD_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 12;

    /**
     * Where {@link #orderBookSnapshotMdEntriesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_SNAPSHOT_MD_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET = 24;

    /**
     * Where {@link #orderBookSnapshotMdEntriesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_SNAPSHOT_MD_ENTRIES_GROUPS_NUM_IN_GROUP_OFFSET = 26;

    /**
     * Where {@link #orderBookSnapshotMdEntriesGroup()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_SNAPSHOT_MD_ENTRIES_GROUP_OFFSET = 27;

    private final TextView boardView = new TextView(4, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    private final OrderBookSnapshotMdEntriesGroupList orderBookSnapshotMdEntriesGroupList = new OrderBookSnapshotMdEntriesGroupList();

    private int orderBookSnapshotMdEntriesGroupStart;

    private int orderBookSnapshotMdEntriesGroupCount;

    private int orderBookSnapshotMdEntriesGroupStride;

    private int orderBookSnapshotMdEntriesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderBookSnapshotMessage() {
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

        at = ORDER_BOOK_SNAPSHOT_MD_ENTRIES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = orderBookSnapshotMdEntriesGroupsNumInGroup();
        stride = orderBookSnapshotMdEntriesGroupsBlockLength();
        if (stride < OrderBookSnapshotMdEntriesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Order Book Snapshot Message states its Order Book Snapshot Md Entries Group entries are " + stride + " bytes, fewer than the " + OrderBookSnapshotMdEntriesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        orderBookSnapshotMdEntriesGroupStart = (int) at;
        orderBookSnapshotMdEntriesGroupCount = (int) count;
        orderBookSnapshotMdEntriesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        orderBookSnapshotMdEntriesGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * LastMsgSeqNumProcessed
     *
     * @return the value
     */
    public long lastMsgSeqNumProcessed() {
        return Codec.getIntLE(buffer, offset + LAST_MSG_SEQ_NUM_PROCESSED_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * RptSeq
     *
     * @return the value
     */
    public long rptSeq() {
        return Codec.getIntLE(buffer, offset + RPT_SEQ_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Board
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView board() {
        return boardView.wrap(buffer, offset + BOARD_OFFSET);
    }

    /**
     * Board
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long boardRaw() {
        return (Codec.getIntBE(buffer, offset + BOARD_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int orderBookSnapshotMdEntriesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + ORDER_BOOK_SNAPSHOT_MD_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short orderBookSnapshotMdEntriesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_SNAPSHOT_MD_ENTRIES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * NoMDEntries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #orderBookSnapshotMdEntriesGroupsNumInGroup()} counts
     */
    public OrderBookSnapshotMdEntriesGroupList orderBookSnapshotMdEntriesGroup() {
        return orderBookSnapshotMdEntriesGroupList.wrap(buffer, offset + orderBookSnapshotMdEntriesGroupStart, orderBookSnapshotMdEntriesGroupCount, orderBookSnapshotMdEntriesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastMsgSeqNumProcessed=").append(lastMsgSeqNumProcessed());
        builder.append(", rptSeq=").append(rptSeq());
        builder.append(", board=").append(board());
        builder.append(", symbol=").append(symbol());
        builder.append(", orderBookSnapshotMdEntriesGroupsBlockLength=").append(orderBookSnapshotMdEntriesGroupsBlockLength());
        builder.append(", orderBookSnapshotMdEntriesGroupsNumInGroup=").append(orderBookSnapshotMdEntriesGroupsNumInGroup());
        builder.append(", orderBookSnapshotMdEntriesGroup=[");
        OrderBookSnapshotMdEntriesGroupList entries = orderBookSnapshotMdEntriesGroup();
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
