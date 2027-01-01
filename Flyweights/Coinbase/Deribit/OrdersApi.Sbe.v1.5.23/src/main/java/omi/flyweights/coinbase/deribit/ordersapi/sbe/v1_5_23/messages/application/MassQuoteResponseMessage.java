package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.AskFillsGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.AskFillsGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.BidFillsGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.BidFillsGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.LegsGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.LegsGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.QuoteResponseGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.groups.QuoteResponseGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.DecodeException;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_23.types.Message;

/**
 * Represents the MassQuoteResponseMessage message from the OrdersApi protocol.
 *
 * <p>
 * MassQuoteResponseMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassQuoteResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Quote Response Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 64;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #execId()} starts, from the message's start.
     */
    public static final int EXEC_ID_OFFSET = 8;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 16;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 24;

    /**
     * Where {@link #mmpGroupId()} starts, from the message's start.
     */
    public static final int MMP_GROUP_ID_OFFSET = 32;

    /**
     * Where {@link #receiveTime()} starts, from the message's start.
     */
    public static final int RECEIVE_TIME_OFFSET = 40;

    /**
     * Where {@link #quoteResponseGroupsBlockLength()} starts, from the message's start.
     */
    public static final int QUOTE_RESPONSE_GROUPS_BLOCK_LENGTH_OFFSET = 48;

    /**
     * Where {@link #quoteResponseGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int QUOTE_RESPONSE_GROUPS_NUM_IN_GROUP_OFFSET = 50;

    /**
     * Where {@link #quoteResponseGroup()} starts, from the message's start.
     */
    public static final int QUOTE_RESPONSE_GROUP_OFFSET = 52;

    private final QuoteResponseGroupList quoteResponseGroupList = new QuoteResponseGroupList();

    private final BidFillsGroupList bidFillsGroupList = new BidFillsGroupList();

    private final AskFillsGroupList askFillsGroupList = new AskFillsGroupList();

    private final LegsGroupList legsGroupList = new LegsGroupList();

    private int quoteResponseGroupStart;

    private int quoteResponseGroupCount;

    private int quoteResponseGroupStride;

    private int quoteResponseGroupEnd;

    private int bidFillsGroupStart;

    private int bidFillsGroupCount;

    private int bidFillsGroupStride;

    private int bidFillsGroupEnd;

    private int askFillsGroupStart;

    private int askFillsGroupCount;

    private int askFillsGroupStride;

    private int askFillsGroupEnd;

    private int legsGroupStart;

    private int legsGroupCount;

    private int legsGroupStride;

    private int legsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassQuoteResponseMessage() {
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

        at = QUOTE_RESPONSE_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = quoteResponseGroupsNumInGroup();
        stride = quoteResponseGroupsBlockLength();
        if (stride < QuoteResponseGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote Response Message states its Quote Response Group entries are " + stride + " bytes, fewer than the " + QuoteResponseGroupEntry.BYTE_LENGTH + " this library reads");
        }
        quoteResponseGroupStart = (int) at;
        quoteResponseGroupCount = (int) count;
        quoteResponseGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quoteResponseGroupEnd = (int) at;

        at = quoteResponseGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = bidFillsGroupsNumInGroup();
        stride = bidFillsGroupsBlockLength();
        if (stride < BidFillsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote Response Message states its Bid Fills Group entries are " + stride + " bytes, fewer than the " + BidFillsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        bidFillsGroupStart = (int) at;
        bidFillsGroupCount = (int) count;
        bidFillsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        bidFillsGroupEnd = (int) at;

        at = bidFillsGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = askFillsGroupsNumInGroup();
        stride = askFillsGroupsBlockLength();
        if (stride < AskFillsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote Response Message states its Ask Fills Group entries are " + stride + " bytes, fewer than the " + AskFillsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        askFillsGroupStart = (int) at;
        askFillsGroupCount = (int) count;
        askFillsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        askFillsGroupEnd = (int) at;

        at = askFillsGroupEnd + 4;
        if (end - offset < at) {
            return (int) at;
        }
        count = legsGroupsNumInGroup();
        stride = legsGroupsBlockLength();
        if (stride < LegsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote Response Message states its Legs Group entries are " + stride + " bytes, fewer than the " + LegsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        legsGroupStart = (int) at;
        legsGroupCount = (int) count;
        legsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        legsGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * execId
     *
     * @return the value
     */
    public long execId() {
        return Codec.getLongLE(buffer, offset + EXEC_ID_OFFSET);
    }

    /**
     * quoteId
     *
     * @return the value
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * mmpGroupId
     *
     * @return the value
     */
    public long mmpGroupId() {
        return Codec.getLongLE(buffer, offset + MMP_GROUP_ID_OFFSET);
    }

    /**
     * receiveTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long receiveTime() {
        return Codec.getLongLE(buffer, offset + RECEIVE_TIME_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int quoteResponseGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + QUOTE_RESPONSE_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int quoteResponseGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + QUOTE_RESPONSE_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int bidFillsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfBidFillsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfBidFillsGroupsBlockLength() {
        return quoteResponseGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int bidFillsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + offsetOfBidFillsGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfBidFillsGroupsNumInGroup() {
        return quoteResponseGroupEnd + 2;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int askFillsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfAskFillsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfAskFillsGroupsBlockLength() {
        return bidFillsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int askFillsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + offsetOfAskFillsGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfAskFillsGroupsNumInGroup() {
        return bidFillsGroupEnd + 2;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int legsGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + offsetOfLegsGroupsBlockLength()) & 0xFFFF;
    }

    private int offsetOfLegsGroupsBlockLength() {
        return askFillsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int legsGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + offsetOfLegsGroupsNumInGroup()) & 0xFFFF;
    }

    private int offsetOfLegsGroupsNumInGroup() {
        return askFillsGroupEnd + 2;
    }

    /**
     * quotes
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteResponseGroupsNumInGroup()} counts
     */
    public QuoteResponseGroupList quoteResponseGroup() {
        return quoteResponseGroupList.wrap(buffer, offset + quoteResponseGroupStart, quoteResponseGroupCount, quoteResponseGroupStride);
    }

    /**
     * bidFills
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #bidFillsGroupsNumInGroup()} counts
     */
    public BidFillsGroupList bidFillsGroup() {
        return bidFillsGroupList.wrap(buffer, offset + bidFillsGroupStart, bidFillsGroupCount, bidFillsGroupStride);
    }

    /**
     * askFills
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #askFillsGroupsNumInGroup()} counts
     */
    public AskFillsGroupList askFillsGroup() {
        return askFillsGroupList.wrap(buffer, offset + askFillsGroupStart, askFillsGroupCount, askFillsGroupStride);
    }

    /**
     * legs
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #legsGroupsNumInGroup()} counts
     */
    public LegsGroupList legsGroup() {
        return legsGroupList.wrap(buffer, offset + legsGroupStart, legsGroupCount, legsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", execId=").append(execId());
        builder.append(", quoteId=").append(quoteId());
        builder.append(", correlationId=").append(correlationId());
        builder.append(", mmpGroupId=").append(mmpGroupId());
        builder.append(", receiveTime=").append(receiveTime());
        builder.append(", quoteResponseGroupsBlockLength=").append(quoteResponseGroupsBlockLength());
        builder.append(", quoteResponseGroupsNumInGroup=").append(quoteResponseGroupsNumInGroup());
        builder.append(", bidFillsGroupsBlockLength=").append(bidFillsGroupsBlockLength());
        builder.append(", bidFillsGroupsNumInGroup=").append(bidFillsGroupsNumInGroup());
        builder.append(", askFillsGroupsBlockLength=").append(askFillsGroupsBlockLength());
        builder.append(", askFillsGroupsNumInGroup=").append(askFillsGroupsNumInGroup());
        builder.append(", legsGroupsBlockLength=").append(legsGroupsBlockLength());
        builder.append(", legsGroupsNumInGroup=").append(legsGroupsNumInGroup());
        builder.append(", quoteResponseGroup=[");
        QuoteResponseGroupList entries = quoteResponseGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", bidFillsGroup=[");
        BidFillsGroupList entries1 = bidFillsGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", askFillsGroup=[");
        AskFillsGroupList entries2 = askFillsGroup();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", legsGroup=[");
        LegsGroupList entries3 = legsGroup();
        for (int index = 0; index < entries3.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries3.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
