package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.QuoteCancelType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.QuoteEntriesGroupEntry;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups.QuoteEntriesGroupList;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.DecodeException;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;

/**
 * Represents the QuoteCancelRequestMessage message from the Bgw protocol.
 *
 * <p>
 * QuoteCancelRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteCancelRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Cancel Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 33;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 0;

    /**
     * Where {@link #quoteCancelType()} starts, from the message's start.
     */
    public static final int QUOTE_CANCEL_TYPE_OFFSET = 8;

    /**
     * Where {@link #originatorUserId()} starts, from the message's start.
     */
    public static final int ORIGINATOR_USER_ID_OFFSET = 9;

    /**
     * Where {@link #quoteEntriesGroupsBlockLength()} starts, from the message's start.
     */
    public static final int QUOTE_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET = 29;

    /**
     * Where {@link #quoteEntriesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int QUOTE_ENTRIES_GROUPS_NUM_IN_GROUP_OFFSET = 31;

    /**
     * Where {@link #quoteEntriesGroup()} starts, from the message's start.
     */
    public static final int QUOTE_ENTRIES_GROUP_OFFSET = 33;

    private final TextView originatorUserIdView = new TextView(20, (byte) '\u0000', false, true);

    private final QuoteEntriesGroupList quoteEntriesGroupList = new QuoteEntriesGroupList();

    private int quoteEntriesGroupStart;

    private int quoteEntriesGroupCount;

    private int quoteEntriesGroupStride;

    private int quoteEntriesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteCancelRequestMessage() {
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

        at = QUOTE_ENTRIES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = quoteEntriesGroupsNumInGroup();
        stride = quoteEntriesGroupsBlockLength();
        if (stride < QuoteEntriesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Quote Cancel Request Message states its Quote Entries Group entries are " + stride + " bytes, fewer than the " + QuoteEntriesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        quoteEntriesGroupStart = (int) at;
        quoteEntriesGroupCount = (int) count;
        quoteEntriesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quoteEntriesGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * quoteID
     *
     * @return the value
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
    }

    /**
     * quoteCancelType
     *
     * @return the value, or null when the protocol declares none for {@link #quoteCancelTypeRaw()}
     */
    public QuoteCancelType quoteCancelType() {
        return QuoteCancelType.get(quoteCancelTypeRaw());
    }

    /**
     * quoteCancelType
     *
     * @return the value as it was sent
     */
    public short quoteCancelTypeRaw() {
        return (short) (buffer.getByte(offset + QUOTE_CANCEL_TYPE_OFFSET) & 0xFF);
    }

    /**
     * originatorUserID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView originatorUserId() {
        return originatorUserIdView.wrap(buffer, offset + ORIGINATOR_USER_ID_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public int quoteEntriesGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + QUOTE_ENTRIES_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public int quoteEntriesGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + QUOTE_ENTRIES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * noQuoteEntries
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteEntriesGroupsNumInGroup()} counts
     */
    public QuoteEntriesGroupList quoteEntriesGroup() {
        return quoteEntriesGroupList.wrap(buffer, offset + quoteEntriesGroupStart, quoteEntriesGroupCount, quoteEntriesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("quoteId=").append(quoteId());
        QuoteCancelType quoteCancelType = quoteCancelType();
        if (quoteCancelType == null) {
            builder.append(", quoteCancelType=").append(quoteCancelTypeRaw());
        }
        else {
            builder.append(", quoteCancelType=").append(quoteCancelType.name());
        }
        builder.append(", originatorUserId=").append(originatorUserId());
        builder.append(", quoteEntriesGroupsBlockLength=").append(quoteEntriesGroupsBlockLength());
        builder.append(", quoteEntriesGroupsNumInGroup=").append(quoteEntriesGroupsNumInGroup());
        builder.append(", quoteEntriesGroup=[");
        QuoteEntriesGroupList entries = quoteEntriesGroup();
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
