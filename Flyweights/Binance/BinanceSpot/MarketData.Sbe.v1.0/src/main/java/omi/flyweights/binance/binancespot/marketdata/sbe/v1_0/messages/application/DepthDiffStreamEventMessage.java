package omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.messages.application;

import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.groups.AsksGroupEntry;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.groups.AsksGroupList;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.groups.BidsGroupEntry;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.groups.BidsGroupList;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.types.Codec;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.types.DecodeException;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.types.Flyweight;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.types.Message;
import omi.flyweights.binance.binancespot.marketdata.sbe.v1_0.types.TextView;

/**
 * Represents the DepthDiffStreamEventMessage message from the MarketData protocol.
 *
 * <p>
 * DepthDiffStreamEventMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DepthDiffStreamEventMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Depth Diff Stream Event Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 35;

    /**
     * Where {@link #eventTime()} starts, from the message's start.
     */
    public static final int EVENT_TIME_OFFSET = 0;

    /**
     * Where {@link #firstBookUpdateId()} starts, from the message's start.
     */
    public static final int FIRST_BOOK_UPDATE_ID_OFFSET = 8;

    /**
     * Where {@link #lastBookUpdateId()} starts, from the message's start.
     */
    public static final int LAST_BOOK_UPDATE_ID_OFFSET = 16;

    /**
     * Where {@link #priceExponent()} starts, from the message's start.
     */
    public static final int PRICE_EXPONENT_OFFSET = 24;

    /**
     * Where {@link #qtyExponent()} starts, from the message's start.
     */
    public static final int QTY_EXPONENT_OFFSET = 25;

    /**
     * Where {@link #bidsGroupsBlockLength()} starts, from the message's start.
     */
    public static final int BIDS_GROUPS_BLOCK_LENGTH_OFFSET = 26;

    /**
     * Where {@link #bidsGroupsNumInGroupUint()} starts, from the message's start.
     */
    public static final int BIDS_GROUPS_NUM_IN_GROUP_UINT_OFFSET = 28;

    /**
     * Where {@link #bidsGroup()} starts, from the message's start.
     */
    public static final int BIDS_GROUP_OFFSET = 30;

    private final TextView symbolDataView = new TextView(0, (byte) ' ', false, false);

    private final BidsGroupList bidsGroupList = new BidsGroupList();

    private final AsksGroupList asksGroupList = new AsksGroupList();

    private int bidsGroupStart;

    private int bidsGroupCount;

    private int bidsGroupStride;

    private int bidsGroupEnd;

    private int asksGroupStart;

    private int asksGroupCount;

    private int asksGroupStride;

    private int asksGroupEnd;

    private int symbolDataStart;

    private int symbolDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DepthDiffStreamEventMessage() {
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

        at = BIDS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = bidsGroupsNumInGroupUint();
        stride = bidsGroupsBlockLength();
        if (stride < BidsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Depth Diff Stream Event Message states its Bids Group entries are " + stride + " bytes, fewer than the " + BidsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        bidsGroupStart = (int) at;
        bidsGroupCount = (int) count;
        bidsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        bidsGroupEnd = (int) at;

        at = bidsGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = asksGroupsNumInGroupUint();
        stride = asksGroupsBlockLength();
        if (stride < AsksGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Depth Diff Stream Event Message states its Asks Group entries are " + stride + " bytes, fewer than the " + AsksGroupEntry.BYTE_LENGTH + " this library reads");
        }
        asksGroupStart = (int) at;
        asksGroupCount = (int) count;
        asksGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        asksGroupEnd = (int) at;

        at = asksGroupEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = symbolSymbolLength();
        if (count < 0) {
            throw new DecodeException("Depth Diff Stream Event Message states a Symbol Data of " + count + " bytes");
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
     * eventTime
     *
     * @return the value
     */
    public long eventTime() {
        return Codec.getLongLE(buffer, offset + EVENT_TIME_OFFSET);
    }

    /**
     * firstBookUpdateId
     *
     * @return the value
     */
    public long firstBookUpdateId() {
        return Codec.getLongLE(buffer, offset + FIRST_BOOK_UPDATE_ID_OFFSET);
    }

    /**
     * lastBookUpdateId
     *
     * @return the value
     */
    public long lastBookUpdateId() {
        return Codec.getLongLE(buffer, offset + LAST_BOOK_UPDATE_ID_OFFSET);
    }

    /**
     * priceExponent
     *
     * @return the value
     */
    public byte priceExponent() {
        return buffer.getByte(offset + PRICE_EXPONENT_OFFSET);
    }

    /**
     * qtyExponent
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
    public int bidsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + BIDS_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int bidsGroupsNumInGroupUint() {
        return Codec.getShortLE(buffer, offset + BIDS_GROUPS_NUM_IN_GROUP_UINT_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int asksGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfAsksGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfAsksGroupsBlockLength() {
        return bidsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int asksGroupsNumInGroupUint() {
        return Codec.getShortLE(buffer, offset + offsetOfAsksGroupsNumInGroupUint()) & 0xFFFF;
    }

    private int offsetOfAsksGroupsNumInGroupUint() {
        return bidsGroupEnd + 2;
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
        return asksGroupEnd;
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
        return asksGroupEnd + 1;
    }

    /**
     * bids
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #bidsGroupsNumInGroupUint()} counts
     */
    public BidsGroupList bidsGroup() {
        return bidsGroupList.wrap(buffer, offset + bidsGroupStart, bidsGroupCount, bidsGroupStride);
    }

    /**
     * asks
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #asksGroupsNumInGroupUint()} counts
     */
    public AsksGroupList asksGroup() {
        return asksGroupList.wrap(buffer, offset + asksGroupStart, asksGroupCount, asksGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("eventTime=").append(eventTime());
        builder.append(", firstBookUpdateId=").append(firstBookUpdateId());
        builder.append(", lastBookUpdateId=").append(lastBookUpdateId());
        builder.append(", priceExponent=").append(priceExponent());
        builder.append(", qtyExponent=").append(qtyExponent());
        builder.append(", bidsGroupsBlockLength=").append(bidsGroupsBlockLength());
        builder.append(", bidsGroupsNumInGroupUint=").append(bidsGroupsNumInGroupUint());
        builder.append(", asksGroupsBlockLength=").append(asksGroupsBlockLength());
        builder.append(", asksGroupsNumInGroupUint=").append(asksGroupsNumInGroupUint());
        builder.append(", symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolData=").append(symbolData());
        builder.append(", bidsGroup=[");
        BidsGroupList entries = bidsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", asksGroup=[");
        AsksGroupList entries1 = asksGroup();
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
