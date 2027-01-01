package omi.flyweights.cme.globex.derived.sbe.v12_0.messages.application;

import omi.flyweights.cme.globex.derived.sbe.v12_0.groups.SnapshotRefreshSpectrumGroupEntry;
import omi.flyweights.cme.globex.derived.sbe.v12_0.groups.SnapshotRefreshSpectrumGroupList;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.Codec;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.DecodeException;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.Flyweight;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.Message;
import omi.flyweights.cme.globex.derived.sbe.v12_0.types.TextView;

/**
 * Represents the MdSnapshotRefreshSpectrum message from the Derived protocol.
 *
 * <p>
 * MDSnapshotRefreshSpectrum
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdSnapshotRefreshSpectrum extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Snapshot Refresh Spectrum";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 79;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #matchEventIndicator()} starts, from the message's start.
     */
    public static final int MATCH_EVENT_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #financialInstrumentFullName()} starts, from the message's start.
     */
    public static final int FINANCIAL_INSTRUMENT_FULL_NAME_OFFSET = 9;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 44;

    /**
     * Where {@link #instrumentGuid()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GUID_OFFSET = 64;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 72;

    /**
     * Where {@link #snapshotRefreshSpectrumGroupsBlockLength()} starts, from the message's start.
     */
    public static final int SNAPSHOT_REFRESH_SPECTRUM_GROUPS_BLOCK_LENGTH_OFFSET = 76;

    /**
     * Where {@link #snapshotRefreshSpectrumGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int SNAPSHOT_REFRESH_SPECTRUM_GROUPS_NUM_IN_GROUP_OFFSET = 78;

    /**
     * Where {@link #snapshotRefreshSpectrumGroup()} starts, from the message's start.
     */
    public static final int SNAPSHOT_REFRESH_SPECTRUM_GROUP_OFFSET = 79;

    private final TextView financialInstrumentFullNameView = new TextView(35, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(20, (byte) '\u0000', false, true);

    private final SnapshotRefreshSpectrumGroupList snapshotRefreshSpectrumGroupList = new SnapshotRefreshSpectrumGroupList();

    private int snapshotRefreshSpectrumGroupStart;

    private int snapshotRefreshSpectrumGroupCount;

    private int snapshotRefreshSpectrumGroupStride;

    private int snapshotRefreshSpectrumGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdSnapshotRefreshSpectrum() {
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

        at = SNAPSHOT_REFRESH_SPECTRUM_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = snapshotRefreshSpectrumGroupsNumInGroup();
        stride = snapshotRefreshSpectrumGroupsBlockLength();
        if (stride < SnapshotRefreshSpectrumGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Snapshot Refresh Spectrum states its Snapshot Refresh Spectrum Group entries are " + stride + " bytes, fewer than the " + SnapshotRefreshSpectrumGroupEntry.BYTE_LENGTH + " this library reads");
        }
        snapshotRefreshSpectrumGroupStart = (int) at;
        snapshotRefreshSpectrumGroupCount = (int) count;
        snapshotRefreshSpectrumGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        snapshotRefreshSpectrumGroupEnd = (int) at;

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
     * Financial instrument long name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView financialInstrumentFullName() {
        return financialInstrumentFullNameView.wrap(buffer, offset + FINANCIAL_INSTRUMENT_FULL_NAME_OFFSET);
    }

    /**
     * Unique instrument symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * External unique instrument ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrumentGuid() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_GUID_OFFSET);
    }

    /**
     * SecurityID as referenced in MDP3 and Ilink3 protocols
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int snapshotRefreshSpectrumGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + SNAPSHOT_REFRESH_SPECTRUM_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public short snapshotRefreshSpectrumGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + SNAPSHOT_REFRESH_SPECTRUM_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Number of entries in Market Data message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #snapshotRefreshSpectrumGroupsNumInGroup()} counts
     */
    public SnapshotRefreshSpectrumGroupList snapshotRefreshSpectrumGroup() {
        return snapshotRefreshSpectrumGroupList.wrap(buffer, offset + snapshotRefreshSpectrumGroupStart, snapshotRefreshSpectrumGroupCount, snapshotRefreshSpectrumGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactTime=").append(transactTime());
        builder.append(", matchEventIndicator=").append(matchEventIndicator());
        builder.append(", financialInstrumentFullName=").append(financialInstrumentFullName());
        builder.append(", symbol=").append(symbol());
        builder.append(", instrumentGuid=").append(Long.toUnsignedString(instrumentGuid()));
        builder.append(", securityId=").append(securityId());
        builder.append(", snapshotRefreshSpectrumGroupsBlockLength=").append(snapshotRefreshSpectrumGroupsBlockLength());
        builder.append(", snapshotRefreshSpectrumGroupsNumInGroup=").append(snapshotRefreshSpectrumGroupsNumInGroup());
        builder.append(", snapshotRefreshSpectrumGroup=[");
        SnapshotRefreshSpectrumGroupList entries = snapshotRefreshSpectrumGroup();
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
