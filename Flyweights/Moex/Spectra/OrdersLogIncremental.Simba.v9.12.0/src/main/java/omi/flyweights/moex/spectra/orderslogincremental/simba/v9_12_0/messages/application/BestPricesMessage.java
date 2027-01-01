package omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.messages.application;

import omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.groups.BestPricesMdEntriesGroupEntry;
import omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.groups.BestPricesMdEntriesGroupList;
import omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.types.DecodeException;
import omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.types.Flyweight;
import omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.types.Message;

/**
 * Represents the BestPricesMessage message from the OrdersLogIncremental protocol.
 *
 * <p>
 * BestPricesMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestPricesMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Prices Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 3;

    /**
     * Where {@link #bestPricesMdEntriesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int BEST_PRICES_MD_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET = 0;

    /**
     * Where {@link #bestPricesMdEntriesGroupsNumInGroupUint()} starts, from the message's start.
     */
    public static final int BEST_PRICES_MD_ENTRIES_GROUPS_NUM_IN_GROUP_UINT_OFFSET = 2;

    /**
     * Where {@link #bestPricesMdEntriesGroup()} starts, from the message's start.
     */
    public static final int BEST_PRICES_MD_ENTRIES_GROUP_OFFSET = 3;

    private final BestPricesMdEntriesGroupList bestPricesMdEntriesGroupList = new BestPricesMdEntriesGroupList();

    private int bestPricesMdEntriesGroupStart;

    private int bestPricesMdEntriesGroupCount;

    private int bestPricesMdEntriesGroupStride;

    private int bestPricesMdEntriesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestPricesMessage() {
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

        at = BEST_PRICES_MD_ENTRIES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = bestPricesMdEntriesGroupsNumInGroupUint();
        stride = bestPricesMdEntriesGroupsBlockLength();
        if (stride < BestPricesMdEntriesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Best Prices Message states its Best Prices Md Entries Group entries are " + stride + " bytes, fewer than the " + BestPricesMdEntriesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        bestPricesMdEntriesGroupStart = (int) at;
        bestPricesMdEntriesGroupCount = (int) count;
        bestPricesMdEntriesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        bestPricesMdEntriesGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int bestPricesMdEntriesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + BEST_PRICES_MD_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short bestPricesMdEntriesGroupsNumInGroupUint() {
        return (short) (buffer.getByte(offset + BEST_PRICES_MD_ENTRIES_GROUPS_NUM_IN_GROUP_UINT_OFFSET) & 0xFF);
    }

    /**
     * NoMDEntries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #bestPricesMdEntriesGroupsNumInGroupUint()} counts
     */
    public BestPricesMdEntriesGroupList bestPricesMdEntriesGroup() {
        return bestPricesMdEntriesGroupList.wrap(buffer, offset + bestPricesMdEntriesGroupStart, bestPricesMdEntriesGroupCount, bestPricesMdEntriesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("bestPricesMdEntriesGroupsBlockLength=").append(bestPricesMdEntriesGroupsBlockLength());
        builder.append(", bestPricesMdEntriesGroupsNumInGroupUint=").append(bestPricesMdEntriesGroupsNumInGroupUint());
        builder.append(", bestPricesMdEntriesGroup=[");
        BestPricesMdEntriesGroupList entries = bestPricesMdEntriesGroup();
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
