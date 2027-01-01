package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.messages.application;

import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.InstrumentTradingStatus;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.groups.SnapshotOrdersGroupEntry;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.groups.SnapshotOrdersGroupList;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Codec;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.DecodeException;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Flyweight;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Message;

/**
 * Represents the OrderBookSnapshotMessage message from the OrderBookFeed protocol.
 *
 * <p>
 * Reflects a snapshot of instrument order book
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
    public static final int MINIMUM_BYTE_LENGTH = 40;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentMessageNo()} starts, from the message's start.
     */
    public static final int INSTRUMENT_MESSAGE_NO_OFFSET = 4;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 12;

    /**
     * Where {@link #tradingSessionDate()} starts, from the message's start.
     */
    public static final int TRADING_SESSION_DATE_OFFSET = 20;

    /**
     * Where {@link #instrumentTradingStatus()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TRADING_STATUS_OFFSET = 22;

    /**
     * Where {@link #snapshotMessageInstructions()} starts, from the message's start.
     */
    public static final int SNAPSHOT_MESSAGE_INSTRUCTIONS_OFFSET = 23;

    /**
     * Where {@link #snapshotInstrumentsCount()} starts, from the message's start.
     */
    public static final int SNAPSHOT_INSTRUMENTS_COUNT_OFFSET = 25;

    /**
     * Where {@link #lastIncrementalMessageSeq()} starts, from the message's start.
     */
    public static final int LAST_INCREMENTAL_MESSAGE_SEQ_OFFSET = 29;

    /**
     * Where {@link #snapshotOrdersGroupsBlockLength()} starts, from the message's start.
     */
    public static final int SNAPSHOT_ORDERS_GROUPS_BLOCK_LENGTH_OFFSET = 37;

    /**
     * Where {@link #snapshotOrdersGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int SNAPSHOT_ORDERS_GROUPS_NUM_IN_GROUP_OFFSET = 39;

    /**
     * Where {@link #snapshotOrdersGroup()} starts, from the message's start.
     */
    public static final int SNAPSHOT_ORDERS_GROUP_OFFSET = 40;

    private final SnapshotOrdersGroupList snapshotOrdersGroupList = new SnapshotOrdersGroupList();

    private int snapshotOrdersGroupStart;

    private int snapshotOrdersGroupCount;

    private int snapshotOrdersGroupStride;

    private int snapshotOrdersGroupEnd;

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

        at = SNAPSHOT_ORDERS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = snapshotOrdersGroupsNumInGroup();
        stride = snapshotOrdersGroupsBlockLength();
        if (stride < SnapshotOrdersGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Order Book Snapshot Message states its Snapshot Orders Group entries are " + stride + " bytes, fewer than the " + SnapshotOrdersGroupEntry.BYTE_LENGTH + " this library reads");
        }
        snapshotOrdersGroupStart = (int) at;
        snapshotOrdersGroupCount = (int) count;
        snapshotOrdersGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        snapshotOrdersGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Unique numeric identifier of the instrument, or of the index in the Index Snapshot Message
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Number of incremental message for the instrument. Starts with 1 on instrument creation and monotonically increases with each message sent for the instrument. In snapshot messages, the number of the instrument incremental message the snapshot reflects the instrument data for
     *
     * @return the value
     */
    public long instrumentMessageNo() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_MESSAGE_NO_OFFSET);
    }

    /**
     * Message event timestamp; in snapshot messages, the last instrument incremental message event timestamp; in the Index Snapshot Message, the index value calculation time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Trading session business date
     *
     * @return the value
     */
    public int tradingSessionDate() {
        return Codec.getShortLE(buffer, offset + TRADING_SESSION_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Trading session status of the instrument
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTradingStatusRaw()}
     */
    public InstrumentTradingStatus instrumentTradingStatus() {
        return InstrumentTradingStatus.get(instrumentTradingStatusRaw());
    }

    /**
     * Trading session status of the instrument
     *
     * @return the value as it was sent
     */
    public char instrumentTradingStatusRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Bit set of snapshot line message flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short snapshotMessageInstructions() {
        return Codec.getShortLE(buffer, offset + SNAPSHOT_MESSAGE_INSTRUCTIONS_OFFSET);
    }

    /**
     * 2 unused bits
     *
     * @return bits 0 through 1 of {@link #snapshotMessageInstructions()}
     */
    public int snapshotMessageInstructionsUnusedBits1To() {
        return (int) (snapshotMessageInstructions() & 0x3L);
    }

    /**
     * Set in the first message of an instrument within a single transaction or snapshot replay
     *
     * @return bit 2 of {@link #snapshotMessageInstructions()}
     */
    public boolean snapshotMessageInstructionsInstrumentBegin() {
        return ((snapshotMessageInstructions() >>> 2) & 1L) != 0L;
    }

    /**
     * Set in the last message of an instrument within a single transaction or snapshot replay
     *
     * @return bit 3 of {@link #snapshotMessageInstructions()}
     */
    public boolean snapshotMessageInstructionsInstrumentEnd() {
        return ((snapshotMessageInstructions() >>> 3) & 1L) != 0L;
    }

    /**
     * Set in the first Order Book Incremental or Order Book Snapshot message of an instrument
     *
     * @return bit 4 of {@link #snapshotMessageInstructions()}
     */
    public boolean snapshotMessageInstructionsBookBegin() {
        return ((snapshotMessageInstructions() >>> 4) & 1L) != 0L;
    }

    /**
     * Set in the last Order Book Incremental or Order Book Snapshot message of an instrument
     *
     * @return bit 5 of {@link #snapshotMessageInstructions()}
     */
    public boolean snapshotMessageInstructionsBookEnd() {
        return ((snapshotMessageInstructions() >>> 5) & 1L) != 0L;
    }

    /**
     * 1 unused bit
     *
     * @return bit 6 of {@link #snapshotMessageInstructions()}
     */
    public boolean snapshotMessageInstructionsUnusedBit() {
        return ((snapshotMessageInstructions() >>> 6) & 1L) != 0L;
    }

    /**
     * Marks the first message of a single snapshot replay in a line
     *
     * @return bit 7 of {@link #snapshotMessageInstructions()}
     */
    public boolean snapshotMessageInstructionsSnapshotBegin() {
        return ((snapshotMessageInstructions() >>> 7) & 1L) != 0L;
    }

    /**
     * Marks the last message of a single snapshot replay in a line
     *
     * @return bit 8 of {@link #snapshotMessageInstructions()}
     */
    public boolean snapshotMessageInstructionsSnapshotEnd() {
        return ((snapshotMessageInstructions() >>> 8) & 1L) != 0L;
    }

    /**
     * 7 reserved bits
     *
     * @return bits 9 through 15 of {@link #snapshotMessageInstructions()}
     */
    public int snapshotMessageInstructionsReserved10To() {
        return (int) ((snapshotMessageInstructions() >>> 9) & 0x7FL);
    }

    /**
     * Total number of instruments in the Snapshot line publishing cycle. The number may increase within a single publishing cycle in case any instruments are created
     *
     * @return the value
     */
    public int snapshotInstrumentsCount() {
        return Codec.getIntLE(buffer, offset + SNAPSHOT_INSTRUMENTS_COUNT_OFFSET);
    }

    /**
     * Last incremental message sequence in this incarnation related to this instrument
     *
     * @return the value
     */
    public long lastIncrementalMessageSeq() {
        return Codec.getLongLE(buffer, offset + LAST_INCREMENTAL_MESSAGE_SEQ_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int snapshotOrdersGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + SNAPSHOT_ORDERS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short snapshotOrdersGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + SNAPSHOT_ORDERS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * NoOrders
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #snapshotOrdersGroupsNumInGroup()} counts
     */
    public SnapshotOrdersGroupList snapshotOrdersGroup() {
        return snapshotOrdersGroupList.wrap(buffer, offset + snapshotOrdersGroupStart, snapshotOrdersGroupCount, snapshotOrdersGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", instrumentMessageNo=").append(instrumentMessageNo());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", tradingSessionDate=").append(tradingSessionDate());
        InstrumentTradingStatus instrumentTradingStatus = instrumentTradingStatus();
        if (instrumentTradingStatus == null) {
            builder.append(", instrumentTradingStatus=").append(instrumentTradingStatusRaw());
        }
        else {
            builder.append(", instrumentTradingStatus=").append(instrumentTradingStatus.name());
        }
        builder.append(", snapshotMessageInstructions=").append(snapshotMessageInstructions());
        builder.append(", snapshotInstrumentsCount=").append(snapshotInstrumentsCount());
        builder.append(", lastIncrementalMessageSeq=").append(lastIncrementalMessageSeq());
        builder.append(", snapshotOrdersGroupsBlockLength=").append(snapshotOrdersGroupsBlockLength());
        builder.append(", snapshotOrdersGroupsNumInGroup=").append(snapshotOrdersGroupsNumInGroup());
        builder.append(", snapshotOrdersGroup=[");
        SnapshotOrdersGroupList entries = snapshotOrdersGroup();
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
