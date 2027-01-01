package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_36.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_36.enums.EmmOptional;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_36.groups.TimetablesGroupEntry;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_36.groups.TimetablesGroupList;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_36.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_36.types.DecodeException;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_36.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_36.types.Message;

/**
 * Represents the TimetableMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * TimetableMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TimetableMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Timetable Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 18;

    /**
     * Where {@link #mdSeqNum()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #emmOptional()} starts, from the message's start.
     */
    public static final int EMM_OPTIONAL_OFFSET = 9;

    /**
     * Where {@link #patternId()} starts, from the message's start.
     */
    public static final int PATTERN_ID_OFFSET = 10;

    /**
     * Where {@link #symbolIndexOptional()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OPTIONAL_OFFSET = 12;

    /**
     * Where {@link #timetablesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int TIMETABLES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 16;

    /**
     * Where {@link #timetablesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int TIMETABLES_GROUPS_NUM_IN_GROUP_OFFSET = 17;

    /**
     * Where {@link #timetablesGroup()} starts, from the message's start.
     */
    public static final int TIMETABLES_GROUP_OFFSET = 18;

    private final TimetablesGroupList timetablesGroupList = new TimetablesGroupList();

    private int timetablesGroupStart;

    private int timetablesGroupCount;

    private int timetablesGroupStride;

    private int timetablesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TimetableMessage() {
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

        at = TIMETABLES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = timetablesGroupsNumInGroup();
        stride = timetablesGroupsBlockLengthShort();
        if (stride < TimetablesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Timetable Message states its Timetables Group entries are " + stride + " bytes, fewer than the " + TimetablesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        timetablesGroupStart = (int) at;
        timetablesGroupCount = (int) count;
        timetablesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        timetablesGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * mDSeqNum
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mdSeqNum() {
        return Codec.getLongLE(buffer, offset + MD_SEQ_NUM_OFFSET);
    }

    /**
     * rebroadcastIndicator
     *
     * @return the value
     */
    public short rebroadcastIndicator() {
        return (short) (buffer.getByte(offset + REBROADCAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmOptionalRaw()}
     */
    public EmmOptional emmOptional() {
        return EmmOptional.get(emmOptionalRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmOptionalRaw() {
        return (short) (buffer.getByte(offset + EMM_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * patternID
     *
     * @return the value
     */
    public int patternId() {
        return Codec.getShortLE(buffer, offset + PATTERN_ID_OFFSET) & 0xFFFF;
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndexOptional() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short timetablesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + TIMETABLES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short timetablesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + TIMETABLES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Timetables
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #timetablesGroupsNumInGroup()} counts
     */
    public TimetablesGroupList timetablesGroup() {
        return timetablesGroupList.wrap(buffer, offset + timetablesGroupStart, timetablesGroupCount, timetablesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNum=").append(Long.toUnsignedString(mdSeqNum()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        EmmOptional emmOptional = emmOptional();
        if (emmOptional == null) {
            builder.append(", emmOptional=").append(emmOptionalRaw());
        }
        else {
            builder.append(", emmOptional=").append(emmOptional.name());
        }
        builder.append(", patternId=").append(patternId());
        builder.append(", symbolIndexOptional=").append(symbolIndexOptional());
        builder.append(", timetablesGroupsBlockLengthShort=").append(timetablesGroupsBlockLengthShort());
        builder.append(", timetablesGroupsNumInGroup=").append(timetablesGroupsNumInGroup());
        builder.append(", timetablesGroup=[");
        TimetablesGroupList entries = timetablesGroup();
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
