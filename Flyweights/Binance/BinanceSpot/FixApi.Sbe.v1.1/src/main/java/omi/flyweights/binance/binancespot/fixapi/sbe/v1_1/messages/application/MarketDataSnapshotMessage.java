package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.groups.SnapshotMdEntriesAsksGroupEntry;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.groups.SnapshotMdEntriesAsksGroupList;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.groups.SnapshotMdEntriesBidsGroupEntry;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.groups.SnapshotMdEntriesBidsGroupList;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.TextView;

/**
 * Represents the MarketDataSnapshotMessage message from the FixApi protocol.
 *
 * <p>
 * MarketDataSnapshotMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketDataSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Data Snapshot Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 17;

    /**
     * Where {@link #lastBookUpdateIdOptional()} starts, from the message's start.
     */
    public static final int LAST_BOOK_UPDATE_ID_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #priceExponent()} starts, from the message's start.
     */
    public static final int PRICE_EXPONENT_OFFSET = 8;

    /**
     * Where {@link #qtyExponent()} starts, from the message's start.
     */
    public static final int QTY_EXPONENT_OFFSET = 9;

    /**
     * Where {@link #snapshotMdEntriesBidsGroupsBlockLengthUint()} starts, from the message's start.
     */
    public static final int SNAPSHOT_MD_ENTRIES_BIDS_GROUPS_BLOCK_LENGTH_UINT_OFFSET = 10;

    /**
     * Where {@link #snapshotMdEntriesBidsGroupsNumInGroupUint()} starts, from the message's start.
     */
    public static final int SNAPSHOT_MD_ENTRIES_BIDS_GROUPS_NUM_IN_GROUP_UINT_OFFSET = 11;

    /**
     * Where {@link #snapshotMdEntriesBidsGroup()} starts, from the message's start.
     */
    public static final int SNAPSHOT_MD_ENTRIES_BIDS_GROUP_OFFSET = 13;

    private final TextView symbolDataView = new TextView(0, (byte) ' ', false, false);

    private final SnapshotMdEntriesBidsGroupList snapshotMdEntriesBidsGroupList = new SnapshotMdEntriesBidsGroupList();

    private final SnapshotMdEntriesAsksGroupList snapshotMdEntriesAsksGroupList = new SnapshotMdEntriesAsksGroupList();

    private int snapshotMdEntriesBidsGroupStart;

    private int snapshotMdEntriesBidsGroupCount;

    private int snapshotMdEntriesBidsGroupStride;

    private int snapshotMdEntriesBidsGroupEnd;

    private int snapshotMdEntriesAsksGroupStart;

    private int snapshotMdEntriesAsksGroupCount;

    private int snapshotMdEntriesAsksGroupStride;

    private int snapshotMdEntriesAsksGroupEnd;

    private int symbolDataStart;

    private int symbolDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketDataSnapshotMessage() {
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

        at = SNAPSHOT_MD_ENTRIES_BIDS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = snapshotMdEntriesBidsGroupsNumInGroupUint();
        stride = snapshotMdEntriesBidsGroupsBlockLengthUint();
        if (stride < SnapshotMdEntriesBidsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Market Data Snapshot Message states its Snapshot Md Entries Bids Group entries are " + stride + " bytes, fewer than the " + SnapshotMdEntriesBidsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        snapshotMdEntriesBidsGroupStart = (int) at;
        snapshotMdEntriesBidsGroupCount = (int) count;
        snapshotMdEntriesBidsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        snapshotMdEntriesBidsGroupEnd = (int) at;

        at = snapshotMdEntriesBidsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = snapshotMdEntriesAsksGroupsNumInGroupUint();
        stride = snapshotMdEntriesAsksGroupsBlockLengthUint();
        if (stride < SnapshotMdEntriesAsksGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Market Data Snapshot Message states its Snapshot Md Entries Asks Group entries are " + stride + " bytes, fewer than the " + SnapshotMdEntriesAsksGroupEntry.BYTE_LENGTH + " this library reads");
        }
        snapshotMdEntriesAsksGroupStart = (int) at;
        snapshotMdEntriesAsksGroupCount = (int) count;
        snapshotMdEntriesAsksGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        snapshotMdEntriesAsksGroupEnd = (int) at;

        at = snapshotMdEntriesAsksGroupEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = symbolSymbolLength();
        if (count < 0) {
            throw new DecodeException("Market Data Snapshot Message states a Symbol Data of " + count + " bytes");
        }
        symbolDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        symbolDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * LastBookUpdateID
     *
     * @return the value
     */
    public long lastBookUpdateIdOptional() {
        return Codec.getLongLE(buffer, offset + LAST_BOOK_UPDATE_ID_OPTIONAL_OFFSET);
    }

    /**
     * PriceExponent
     *
     * @return the value
     */
    public byte priceExponent() {
        return buffer.getByte(offset + PRICE_EXPONENT_OFFSET);
    }

    /**
     * QtyExponent
     *
     * @return the value
     */
    public byte qtyExponent() {
        return buffer.getByte(offset + QTY_EXPONENT_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short snapshotMdEntriesBidsGroupsBlockLengthUint() {
        return (short) (buffer.getByte(offset + SNAPSHOT_MD_ENTRIES_BIDS_GROUPS_BLOCK_LENGTH_UINT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int snapshotMdEntriesBidsGroupsNumInGroupUint() {
        return Codec.getShortLE(buffer, offset + SNAPSHOT_MD_ENTRIES_BIDS_GROUPS_NUM_IN_GROUP_UINT_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short snapshotMdEntriesAsksGroupsBlockLengthUint() {
        return (short) (buffer.getByte(offset + offsetOfSnapshotMdEntriesAsksGroupsBlockLengthUint()) & 0xFF);
    }

    private int offsetOfSnapshotMdEntriesAsksGroupsBlockLengthUint() {
        return snapshotMdEntriesBidsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int snapshotMdEntriesAsksGroupsNumInGroupUint() {
        return Codec.getShortLE(buffer, offset + offsetOfSnapshotMdEntriesAsksGroupsNumInGroupUint()) & 0xFFFF;
    }

    private int offsetOfSnapshotMdEntriesAsksGroupsNumInGroupUint() {
        return snapshotMdEntriesBidsGroupEnd + 1;
    }

    /**
     * Symbol Length
     *
     * @return the value
     */
    public short symbolSymbolLength() {
        return (short) (buffer.getByte(offset + offsetOfSymbolSymbolLength()) & 0xFF);
    }

    private int offsetOfSymbolSymbolLength() {
        return snapshotMdEntriesAsksGroupEnd;
    }

    /**
     * Symbol Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView symbolData() {
        return symbolDataView.wrap(buffer, offset + offsetOfSymbolData(), symbolDataEnd - symbolDataStart);
    }

    private int offsetOfSymbolData() {
        return snapshotMdEntriesAsksGroupEnd + 1;
    }

    /**
     * MDEntriesBids
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #snapshotMdEntriesBidsGroupsNumInGroupUint()} counts
     */
    public SnapshotMdEntriesBidsGroupList snapshotMdEntriesBidsGroup() {
        return snapshotMdEntriesBidsGroupList.wrap(buffer, offset + snapshotMdEntriesBidsGroupStart, snapshotMdEntriesBidsGroupCount, snapshotMdEntriesBidsGroupStride);
    }

    /**
     * MDEntriesAsks
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #snapshotMdEntriesAsksGroupsNumInGroupUint()} counts
     */
    public SnapshotMdEntriesAsksGroupList snapshotMdEntriesAsksGroup() {
        return snapshotMdEntriesAsksGroupList.wrap(buffer, offset + snapshotMdEntriesAsksGroupStart, snapshotMdEntriesAsksGroupCount, snapshotMdEntriesAsksGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastBookUpdateIdOptional=").append(lastBookUpdateIdOptional());
        builder.append(", priceExponent=").append(priceExponent());
        builder.append(", qtyExponent=").append(qtyExponent());
        builder.append(", snapshotMdEntriesBidsGroupsBlockLengthUint=").append(snapshotMdEntriesBidsGroupsBlockLengthUint());
        builder.append(", snapshotMdEntriesBidsGroupsNumInGroupUint=").append(snapshotMdEntriesBidsGroupsNumInGroupUint());
        builder.append(", snapshotMdEntriesAsksGroupsBlockLengthUint=").append(snapshotMdEntriesAsksGroupsBlockLengthUint());
        builder.append(", snapshotMdEntriesAsksGroupsNumInGroupUint=").append(snapshotMdEntriesAsksGroupsNumInGroupUint());
        builder.append(", symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolData=").append(symbolData());
        builder.append(", snapshotMdEntriesBidsGroup=[");
        SnapshotMdEntriesBidsGroupList entries = snapshotMdEntriesBidsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", snapshotMdEntriesAsksGroup=[");
        SnapshotMdEntriesAsksGroupList entries1 = snapshotMdEntriesAsksGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
