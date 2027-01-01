package omi.flyweights.cme.globex.mdp3.sbe.v1_13.messages.application;

import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.RelatedSymGroupEntry;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups.RelatedSymGroupList;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.DecodeException;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Flyweight;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Message;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.TextView;

/**
 * Represents the QuoteRequest message from the Mdp3 protocol.
 *
 * <p>
 * QuoteRequest
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Request";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 38;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #quoteReqId()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_OFFSET = 8;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 31;

    /**
     * Where {@link #relatedSymGroupsBlockLength()} starts, from the message's start.
     */
    public static final int RELATED_SYM_GROUPS_BLOCK_LENGTH_OFFSET = 35;

    /**
     * Where {@link #relatedSymGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int RELATED_SYM_GROUPS_NUM_IN_GROUP_OFFSET = 37;

    /**
     * Where {@link #relatedSymGroup()} starts, from the message's start.
     */
    public static final int RELATED_SYM_GROUP_OFFSET = 38;

    private final TextView quoteReqIdView = new TextView(23, (byte) '\u0000', false, true);

    private final RelatedSymGroupList relatedSymGroupList = new RelatedSymGroupList();

    private int relatedSymGroupStart;

    private int relatedSymGroupCount;

    private int relatedSymGroupStride;

    private int relatedSymGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteRequest() {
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

        at = RELATED_SYM_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = relatedSymGroupsNumInGroup();
        stride = relatedSymGroupsBlockLength();
        if (stride < RelatedSymGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Quote Request states its Related Sym Group entries are " + stride + " bytes, fewer than the " + RelatedSymGroupEntry.BYTE_LENGTH + " this library reads");
        }
        relatedSymGroupStart = (int) at;
        relatedSymGroupCount = (int) count;
        relatedSymGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        relatedSymGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Start of event processing time in number of nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Quote Request ID defined by the exchange
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quoteReqId() {
        return quoteReqIdView.wrap(buffer, offset + QUOTE_REQ_ID_OFFSET);
    }

    /**
     * MatchEventIndicator bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte matchEventIndicator() {
        return buffer.getByte(offset + MATCH_EVENT_INDICATOR_OFFSET);
    }

    /**
     * LastTradeMsg
     *
     * @return bit 0 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastTradeMsg() {
        return (matchEventIndicator() & 1L) != 0L;
    }

    /**
     * LastVolumeMsg
     *
     * @return bit 1 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastVolumeMsg() {
        return ((matchEventIndicator() >>> 1) & 1L) != 0L;
    }

    /**
     * LastQuoteMsg
     *
     * @return bit 2 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastQuoteMsg() {
        return ((matchEventIndicator() >>> 2) & 1L) != 0L;
    }

    /**
     * LastStatsMsg
     *
     * @return bit 3 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastStatsMsg() {
        return ((matchEventIndicator() >>> 3) & 1L) != 0L;
    }

    /**
     * LastImpliedMsg
     *
     * @return bit 4 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorLastImpliedMsg() {
        return ((matchEventIndicator() >>> 4) & 1L) != 0L;
    }

    /**
     * RecoveryMsg
     *
     * @return bit 5 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorRecoveryMsg() {
        return ((matchEventIndicator() >>> 5) & 1L) != 0L;
    }

    /**
     * 1 reserved bit
     *
     * @return bit 6 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorReserved() {
        return ((matchEventIndicator() >>> 6) & 1L) != 0L;
    }

    /**
     * EndOfEvent
     *
     * @return bit 7 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorEndOfEvent() {
        return ((matchEventIndicator() >>> 7) & 1L) != 0L;
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int relatedSymGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + RELATED_SYM_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short relatedSymGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + RELATED_SYM_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Indicates the number of repeating symbols specified
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #relatedSymGroupsNumInGroup()} counts
     */
    public RelatedSymGroupList relatedSymGroup() {
        return relatedSymGroupList.wrap(buffer, offset + relatedSymGroupStart, relatedSymGroupCount, relatedSymGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", quoteReqId=").append(quoteReqId());
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        builder.append(", relatedSymGroupsBlockLength=").append(relatedSymGroupsBlockLength());
        builder.append(", relatedSymGroupsNumInGroup=").append(relatedSymGroupsNumInGroup());
        builder.append(", relatedSymGroup=[");
        RelatedSymGroupList entries = relatedSymGroup();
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
