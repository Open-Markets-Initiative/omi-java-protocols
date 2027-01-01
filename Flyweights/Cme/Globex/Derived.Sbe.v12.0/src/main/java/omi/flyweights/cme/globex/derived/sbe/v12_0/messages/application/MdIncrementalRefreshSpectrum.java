package omi.flyweights.cme.globex.derived.sbe.v12_0.messages.application;

import omi.flyweights.cme.globex.derived.sbe.v12_0.groups.IncrementalRefreshSpectrumGroupEntry;
import omi.flyweights.cme.globex.derived.sbe.v12_0.groups.IncrementalRefreshSpectrumGroupList;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.Codec;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.DecodeException;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.Flyweight;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.Message;

/**
 * Represents the MdIncrementalRefreshSpectrum message from the Derived protocol.
 *
 * <p>
 * MDIncrementalRefreshSpectrum
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdIncrementalRefreshSpectrum extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Incremental Refresh Spectrum";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 12;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #incrementalRefreshSpectrumGroupsBlockLength()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_SPECTRUM_GROUPS_BLOCK_LENGTH_OFFSET = 9;

    /**
     * Where {@link #incrementalRefreshSpectrumGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_SPECTRUM_GROUPS_NUM_IN_GROUP_OFFSET = 11;

    /**
     * Where {@link #incrementalRefreshSpectrumGroup()} starts, from the message's start.
     */
    public static final int INCREMENTAL_REFRESH_SPECTRUM_GROUP_OFFSET = 12;

    private final IncrementalRefreshSpectrumGroupList incrementalRefreshSpectrumGroupList = new IncrementalRefreshSpectrumGroupList();

    private int incrementalRefreshSpectrumGroupStart;

    private int incrementalRefreshSpectrumGroupCount;

    private int incrementalRefreshSpectrumGroupStride;

    private int incrementalRefreshSpectrumGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdIncrementalRefreshSpectrum() {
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

        at = INCREMENTAL_REFRESH_SPECTRUM_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = incrementalRefreshSpectrumGroupsNumInGroup();
        stride = incrementalRefreshSpectrumGroupsBlockLength();
        if (stride < IncrementalRefreshSpectrumGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Incremental Refresh Spectrum states its Incremental Refresh Spectrum Group entries are " + stride + " bytes, fewer than the " + IncrementalRefreshSpectrumGroupEntry.BYTE_LENGTH + " this library reads");
        }
        incrementalRefreshSpectrumGroupStart = (int) at;
        incrementalRefreshSpectrumGroupCount = (int) count;
        incrementalRefreshSpectrumGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        incrementalRefreshSpectrumGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Publication event time, sent in number of nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * EventIndicator bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte matchEventIndicator() {
        return buffer.getByte(offset + MATCH_EVENT_INDICATOR_OFFSET);
    }

    /**
     * 6 unused bits
     *
     * @return bits 0 through 5 of {@link #matchEventIndicator()}
     */
    public int matchEventIndicatorUnusedBits1To() {
        return (int) (matchEventIndicator() & 0x3FL);
    }

    /**
     * RecoveryMessage
     *
     * @return bit 6 of {@link #matchEventIndicator()}
     */
    public boolean matchEventIndicatorRecoveryMessage() {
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
    public int incrementalRefreshSpectrumGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + INCREMENTAL_REFRESH_SPECTRUM_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short incrementalRefreshSpectrumGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + INCREMENTAL_REFRESH_SPECTRUM_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Number of entries in Market Data message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #incrementalRefreshSpectrumGroupsNumInGroup()} counts
     */
    public IncrementalRefreshSpectrumGroupList incrementalRefreshSpectrumGroup() {
        return incrementalRefreshSpectrumGroupList.wrap(buffer, offset + incrementalRefreshSpectrumGroupStart, incrementalRefreshSpectrumGroupCount, incrementalRefreshSpectrumGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        builder.append(", incrementalRefreshSpectrumGroupsBlockLength=").append(incrementalRefreshSpectrumGroupsBlockLength());
        builder.append(", incrementalRefreshSpectrumGroupsNumInGroup=").append(incrementalRefreshSpectrumGroupsNumInGroup());
        builder.append(", incrementalRefreshSpectrumGroup=[");
        IncrementalRefreshSpectrumGroupList entries = incrementalRefreshSpectrumGroup();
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
