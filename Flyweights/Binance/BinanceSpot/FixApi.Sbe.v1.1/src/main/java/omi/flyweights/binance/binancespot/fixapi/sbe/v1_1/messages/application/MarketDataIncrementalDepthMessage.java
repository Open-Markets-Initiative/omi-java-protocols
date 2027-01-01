package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.groups.DepthMdEntriesAsksGroupEntry;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.groups.DepthMdEntriesAsksGroupList;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.groups.DepthMdEntriesBidsGroupEntry;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.groups.DepthMdEntriesBidsGroupList;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.TextView;

/**
 * Represents the MarketDataIncrementalDepthMessage message from the FixApi protocol.
 *
 * <p>
 * MarketDataIncrementalDepthMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketDataIncrementalDepthMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Data Incremental Depth Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 25;

    /**
     * Where {@link #firstBookUpdateId()} starts, from the message's start.
     */
    public static final int FIRST_BOOK_UPDATE_ID_OFFSET = 0;

    /**
     * Where {@link #lastBookUpdateId()} starts, from the message's start.
     */
    public static final int LAST_BOOK_UPDATE_ID_OFFSET = 8;

    /**
     * Where {@link #priceExponent()} starts, from the message's start.
     */
    public static final int PRICE_EXPONENT_OFFSET = 16;

    /**
     * Where {@link #qtyExponent()} starts, from the message's start.
     */
    public static final int QTY_EXPONENT_OFFSET = 17;

    /**
     * Where {@link #depthMdEntriesBidsGroupsBlockLengthUint()} starts, from the message's start.
     */
    public static final int DEPTH_MD_ENTRIES_BIDS_GROUPS_BLOCK_LENGTH_UINT_OFFSET = 18;

    /**
     * Where {@link #depthMdEntriesBidsGroupsNumInGroupUint()} starts, from the message's start.
     */
    public static final int DEPTH_MD_ENTRIES_BIDS_GROUPS_NUM_IN_GROUP_UINT_OFFSET = 19;

    /**
     * Where {@link #depthMdEntriesBidsGroup()} starts, from the message's start.
     */
    public static final int DEPTH_MD_ENTRIES_BIDS_GROUP_OFFSET = 21;

    private final TextView symbolDataView = new TextView(0, (byte) ' ', false, false);

    private final DepthMdEntriesBidsGroupList depthMdEntriesBidsGroupList = new DepthMdEntriesBidsGroupList();

    private final DepthMdEntriesAsksGroupList depthMdEntriesAsksGroupList = new DepthMdEntriesAsksGroupList();

    private int depthMdEntriesBidsGroupStart;

    private int depthMdEntriesBidsGroupCount;

    private int depthMdEntriesBidsGroupStride;

    private int depthMdEntriesBidsGroupEnd;

    private int depthMdEntriesAsksGroupStart;

    private int depthMdEntriesAsksGroupCount;

    private int depthMdEntriesAsksGroupStride;

    private int depthMdEntriesAsksGroupEnd;

    private int symbolDataStart;

    private int symbolDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketDataIncrementalDepthMessage() {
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

        at = DEPTH_MD_ENTRIES_BIDS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = depthMdEntriesBidsGroupsNumInGroupUint();
        stride = depthMdEntriesBidsGroupsBlockLengthUint();
        if (stride < DepthMdEntriesBidsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Market Data Incremental Depth Message states its Depth Md Entries Bids Group entries are " + stride + " bytes, fewer than the " + DepthMdEntriesBidsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        depthMdEntriesBidsGroupStart = (int) at;
        depthMdEntriesBidsGroupCount = (int) count;
        depthMdEntriesBidsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        depthMdEntriesBidsGroupEnd = (int) at;

        at = depthMdEntriesBidsGroupEnd + 3;
        if (end - offset < at) {
            return (int) at;
        }
        count = depthMdEntriesAsksGroupsNumInGroupUint();
        stride = depthMdEntriesAsksGroupsBlockLengthUint();
        if (stride < DepthMdEntriesAsksGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Market Data Incremental Depth Message states its Depth Md Entries Asks Group entries are " + stride + " bytes, fewer than the " + DepthMdEntriesAsksGroupEntry.BYTE_LENGTH + " this library reads");
        }
        depthMdEntriesAsksGroupStart = (int) at;
        depthMdEntriesAsksGroupCount = (int) count;
        depthMdEntriesAsksGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        depthMdEntriesAsksGroupEnd = (int) at;

        at = depthMdEntriesAsksGroupEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = symbolSymbolLength();
        if (count < 0) {
            throw new DecodeException("Market Data Incremental Depth Message states a Symbol Data of " + count + " bytes");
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
     * FirstBookUpdateID
     *
     * @return the value
     */
    public long firstBookUpdateId() {
        return Codec.getLongLE(buffer, offset + FIRST_BOOK_UPDATE_ID_OFFSET);
    }

    /**
     * LastBookUpdateID
     *
     * @return the value
     */
    public long lastBookUpdateId() {
        return Codec.getLongLE(buffer, offset + LAST_BOOK_UPDATE_ID_OFFSET);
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
    public short depthMdEntriesBidsGroupsBlockLengthUint() {
        return (short) (buffer.getByte(offset + DEPTH_MD_ENTRIES_BIDS_GROUPS_BLOCK_LENGTH_UINT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int depthMdEntriesBidsGroupsNumInGroupUint() {
        return Codec.getShortLE(buffer, offset + DEPTH_MD_ENTRIES_BIDS_GROUPS_NUM_IN_GROUP_UINT_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short depthMdEntriesAsksGroupsBlockLengthUint() {
        return (short) (buffer.getByte(offset + offsetOfDepthMdEntriesAsksGroupsBlockLengthUint()) & 0xFF);
    }

    private int offsetOfDepthMdEntriesAsksGroupsBlockLengthUint() {
        return depthMdEntriesBidsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int depthMdEntriesAsksGroupsNumInGroupUint() {
        return Codec.getShortLE(buffer, offset + offsetOfDepthMdEntriesAsksGroupsNumInGroupUint()) & 0xFFFF;
    }

    private int offsetOfDepthMdEntriesAsksGroupsNumInGroupUint() {
        return depthMdEntriesBidsGroupEnd + 1;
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
        return depthMdEntriesAsksGroupEnd;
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
        return depthMdEntriesAsksGroupEnd + 1;
    }

    /**
     * MDEntriesBids
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #depthMdEntriesBidsGroupsNumInGroupUint()} counts
     */
    public DepthMdEntriesBidsGroupList depthMdEntriesBidsGroup() {
        return depthMdEntriesBidsGroupList.wrap(buffer, offset + depthMdEntriesBidsGroupStart, depthMdEntriesBidsGroupCount, depthMdEntriesBidsGroupStride);
    }

    /**
     * MDEntriesAsks
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #depthMdEntriesAsksGroupsNumInGroupUint()} counts
     */
    public DepthMdEntriesAsksGroupList depthMdEntriesAsksGroup() {
        return depthMdEntriesAsksGroupList.wrap(buffer, offset + depthMdEntriesAsksGroupStart, depthMdEntriesAsksGroupCount, depthMdEntriesAsksGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("firstBookUpdateId=").append(firstBookUpdateId());
        builder.append(", lastBookUpdateId=").append(lastBookUpdateId());
        builder.append(", priceExponent=").append(priceExponent());
        builder.append(", qtyExponent=").append(qtyExponent());
        builder.append(", depthMdEntriesBidsGroupsBlockLengthUint=").append(depthMdEntriesBidsGroupsBlockLengthUint());
        builder.append(", depthMdEntriesBidsGroupsNumInGroupUint=").append(depthMdEntriesBidsGroupsNumInGroupUint());
        builder.append(", depthMdEntriesAsksGroupsBlockLengthUint=").append(depthMdEntriesAsksGroupsBlockLengthUint());
        builder.append(", depthMdEntriesAsksGroupsNumInGroupUint=").append(depthMdEntriesAsksGroupsNumInGroupUint());
        builder.append(", symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolData=").append(symbolData());
        builder.append(", depthMdEntriesBidsGroup=[");
        DepthMdEntriesBidsGroupList entries = depthMdEntriesBidsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", depthMdEntriesAsksGroup=[");
        DepthMdEntriesAsksGroupList entries1 = depthMdEntriesAsksGroup();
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
