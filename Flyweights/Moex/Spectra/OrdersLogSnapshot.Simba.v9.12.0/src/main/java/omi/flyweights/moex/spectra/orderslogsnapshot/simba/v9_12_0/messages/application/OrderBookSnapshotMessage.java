package omi.flyweights.moex.spectra.orderslogsnapshot.simba.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.orderslogsnapshot.simba.v9_12_0.groups.OrderBookSnapshotMdEntriesGroupEntry;
import omi.flyweights.moex.spectra.orderslogsnapshot.simba.v9_12_0.groups.OrderBookSnapshotMdEntriesGroupList;
import omi.flyweights.moex.spectra.orderslogsnapshot.simba.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.orderslogsnapshot.simba.v9_12_0.types.DecodeException;
import omi.flyweights.moex.spectra.orderslogsnapshot.simba.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.orderslogsnapshot.simba.v9_12_0.types.Message;

/**
 * Represents the OrderBookSnapshotMessage message from the OrdersLogSnapshot protocol.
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
    public static final int MINIMUM_BYTE_LENGTH = 19;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #lastMsgSeqNumProcessed()} starts, from the message's start.
     */
    public static final int LAST_MSG_SEQ_NUM_PROCESSED_OFFSET = 4;

    /**
     * Where {@link #rptSeq()} starts, from the message's start.
     */
    public static final int RPT_SEQ_OFFSET = 8;

    /**
     * Where {@link #exchangeTradingSessionId()} starts, from the message's start.
     */
    public static final int EXCHANGE_TRADING_SESSION_ID_OFFSET = 12;

    /**
     * Where {@link #orderBookSnapshotMdEntriesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_SNAPSHOT_MD_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET = 16;

    /**
     * Where {@link #orderBookSnapshotMdEntriesGroupsNumInGroupUint()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_SNAPSHOT_MD_ENTRIES_GROUPS_NUM_IN_GROUP_UINT_OFFSET = 18;

    /**
     * Where {@link #orderBookSnapshotMdEntriesGroup()} starts, from the message's start.
     */
    public static final int ORDER_BOOK_SNAPSHOT_MD_ENTRIES_GROUP_OFFSET = 19;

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
        count = orderBookSnapshotMdEntriesGroupsNumInGroupUint();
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
     * SecurityID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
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
     * ExchangeTradingSessionID
     *
     * @return the value
     */
    public long exchangeTradingSessionId() {
        return Codec.getIntLE(buffer, offset + EXCHANGE_TRADING_SESSION_ID_OFFSET) & 0xFFFFFFFFL;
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
    public short orderBookSnapshotMdEntriesGroupsNumInGroupUint() {
        return (short) (buffer.getByte(offset + ORDER_BOOK_SNAPSHOT_MD_ENTRIES_GROUPS_NUM_IN_GROUP_UINT_OFFSET) & 0xFF);
    }

    /**
     * NoMDEntries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #orderBookSnapshotMdEntriesGroupsNumInGroupUint()} counts
     */
    public OrderBookSnapshotMdEntriesGroupList orderBookSnapshotMdEntriesGroup() {
        return orderBookSnapshotMdEntriesGroupList.wrap(buffer, offset + orderBookSnapshotMdEntriesGroupStart, orderBookSnapshotMdEntriesGroupCount, orderBookSnapshotMdEntriesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", lastMsgSeqNumProcessed=").append(lastMsgSeqNumProcessed());
        builder.append(", rptSeq=").append(rptSeq());
        builder.append(", exchangeTradingSessionId=").append(exchangeTradingSessionId());
        builder.append(", orderBookSnapshotMdEntriesGroupsBlockLength=").append(orderBookSnapshotMdEntriesGroupsBlockLength());
        builder.append(", orderBookSnapshotMdEntriesGroupsNumInGroupUint=").append(orderBookSnapshotMdEntriesGroupsNumInGroupUint());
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
