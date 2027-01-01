package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.messages.application;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.groups.QuoteRequestGroupEntry;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.groups.QuoteRequestGroupList;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.DecodeException;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Flyweight;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Message;

/**
 * Represents the MassQuoteRequestMessage message from the OrdersApi protocol.
 *
 * <p>
 * MassQuoteRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassQuoteRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Quote Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 37;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 0;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 8;

    /**
     * Where {@link #mmpGroupId()} starts, from the message's start.
     */
    public static final int MMP_GROUP_ID_OFFSET = 16;

    /**
     * Where {@link #selfMatchPreventionId()} starts, from the message's start.
     */
    public static final int SELF_MATCH_PREVENTION_ID_OFFSET = 24;

    /**
     * Where {@link #flagsMassQuoteFlags()} starts, from the message's start.
     */
    public static final int FLAGS_MASS_QUOTE_FLAGS_OFFSET = 32;

    /**
     * Where {@link #quoteRequestGroupsBlockLength()} starts, from the message's start.
     */
    public static final int QUOTE_REQUEST_GROUPS_BLOCK_LENGTH_OFFSET = 33;

    /**
     * Where {@link #quoteRequestGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int QUOTE_REQUEST_GROUPS_NUM_IN_GROUP_OFFSET = 35;

    /**
     * Where {@link #quoteRequestGroup()} starts, from the message's start.
     */
    public static final int QUOTE_REQUEST_GROUP_OFFSET = 37;

    private final QuoteRequestGroupList quoteRequestGroupList = new QuoteRequestGroupList();

    private int quoteRequestGroupStart;

    private int quoteRequestGroupCount;

    private int quoteRequestGroupStride;

    private int quoteRequestGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassQuoteRequestMessage() {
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

        at = QUOTE_REQUEST_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = quoteRequestGroupsNumInGroup();
        stride = quoteRequestGroupsBlockLength();
        if (stride < QuoteRequestGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mass Quote Request Message states its Quote Request Group entries are " + stride + " bytes, fewer than the " + QuoteRequestGroupEntry.BYTE_LENGTH + " this library reads");
        }
        quoteRequestGroupStart = (int) at;
        quoteRequestGroupCount = (int) count;
        quoteRequestGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quoteRequestGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * selfMatchPreventionId
     *
     * @return the value
     */
    public long selfMatchPreventionId() {
        return Codec.getLongLE(buffer, offset + SELF_MATCH_PREVENTION_ID_OFFSET);
    }

    /**
     * MassQuoteFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte flagsMassQuoteFlags() {
        return buffer.getByte(offset + FLAGS_MASS_QUOTE_FLAGS_OFFSET);
    }

    /**
     * resetMmp
     *
     * @return bit 0 of {@link #flagsMassQuoteFlags()}
     */
    public boolean flagsMassQuoteFlagsResetMmp() {
        return (flagsMassQuoteFlags() & 1L) != 0L;
    }

    /**
     * 7 reserved bits
     *
     * @return bits 1 through 7 of {@link #flagsMassQuoteFlags()}
     */
    public int flagsMassQuoteFlagsReserved2To() {
        return (int) ((flagsMassQuoteFlags() >>> 1) & 0x7FL);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int quoteRequestGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + QUOTE_REQUEST_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int quoteRequestGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + QUOTE_REQUEST_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * quotes
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteRequestGroupsNumInGroup()} counts
     */
    public QuoteRequestGroupList quoteRequestGroup() {
        return quoteRequestGroupList.wrap(buffer, offset + quoteRequestGroupStart, quoteRequestGroupCount, quoteRequestGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("quoteId=").append(quoteId());
        builder.append(", correlationId=").append(correlationId());
        builder.append(", mmpGroupId=").append(mmpGroupId());
        builder.append(", selfMatchPreventionId=").append(selfMatchPreventionId());
        builder.append(", flagsMassQuoteFlags=").append(flagsMassQuoteFlags());
        builder.append(", quoteRequestGroupsBlockLength=").append(quoteRequestGroupsBlockLength());
        builder.append(", quoteRequestGroupsNumInGroup=").append(quoteRequestGroupsNumInGroup());
        builder.append(", quoteRequestGroup=[");
        QuoteRequestGroupList entries = quoteRequestGroup();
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
