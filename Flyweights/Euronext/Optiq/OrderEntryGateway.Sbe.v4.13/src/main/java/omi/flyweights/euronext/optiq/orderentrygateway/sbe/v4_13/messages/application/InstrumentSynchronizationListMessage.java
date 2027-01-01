package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v4_13.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v4_13.groups.InstrumentSynchronizationGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v4_13.groups.InstrumentSynchronizationGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v4_13.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v4_13.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v4_13.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v4_13.types.Message;

/**
 * Represents the InstrumentSynchronizationListMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * InstrumentSynchronizationListMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentSynchronizationListMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Synchronization List Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 16;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #oegOutToMemberOptional()} starts, from the message's start.
     */
    public static final int OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET = 4;

    /**
     * Where {@link #resynchronizationId()} starts, from the message's start.
     */
    public static final int RESYNCHRONIZATION_ID_OFFSET = 12;

    /**
     * Where {@link #instrumentSynchronizationGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int INSTRUMENT_SYNCHRONIZATION_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 14;

    /**
     * Where {@link #instrumentSynchronizationGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int INSTRUMENT_SYNCHRONIZATION_GROUPS_NUM_IN_GROUP_OFFSET = 15;

    /**
     * Where {@link #instrumentSynchronizationGroup()} starts, from the message's start.
     */
    public static final int INSTRUMENT_SYNCHRONIZATION_GROUP_OFFSET = 16;

    private final InstrumentSynchronizationGroupList instrumentSynchronizationGroupList = new InstrumentSynchronizationGroupList();

    private int instrumentSynchronizationGroupStart;

    private int instrumentSynchronizationGroupCount;

    private int instrumentSynchronizationGroupStride;

    private int instrumentSynchronizationGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentSynchronizationListMessage() {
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

        at = INSTRUMENT_SYNCHRONIZATION_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = instrumentSynchronizationGroupsNumInGroup();
        stride = instrumentSynchronizationGroupsBlockLengthShort();
        if (stride < InstrumentSynchronizationGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Instrument Synchronization List Message states its Instrument Synchronization Group entries are " + stride + " bytes, fewer than the " + InstrumentSynchronizationGroupEntry.BYTE_LENGTH + " this library reads");
        }
        instrumentSynchronizationGroupStart = (int) at;
        instrumentSynchronizationGroupCount = (int) count;
        instrumentSynchronizationGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        instrumentSynchronizationGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * msgSeqNum
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * oEGOUTToMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegOutToMemberOptional() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET);
    }

    /**
     * resynchronizationID
     *
     * @return the value
     */
    public int resynchronizationId() {
        return Codec.getShortLE(buffer, offset + RESYNCHRONIZATION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short instrumentSynchronizationGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + INSTRUMENT_SYNCHRONIZATION_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short instrumentSynchronizationGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + INSTRUMENT_SYNCHRONIZATION_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * InstrumentSynchronizationSection
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #instrumentSynchronizationGroupsNumInGroup()} counts
     */
    public InstrumentSynchronizationGroupList instrumentSynchronizationGroup() {
        return instrumentSynchronizationGroupList.wrap(buffer, offset + instrumentSynchronizationGroupStart, instrumentSynchronizationGroupCount, instrumentSynchronizationGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", oegOutToMemberOptional=").append(oegOutToMemberOptional());
        builder.append(", resynchronizationId=").append(resynchronizationId());
        builder.append(", instrumentSynchronizationGroupsBlockLengthShort=").append(instrumentSynchronizationGroupsBlockLengthShort());
        builder.append(", instrumentSynchronizationGroupsNumInGroup=").append(instrumentSynchronizationGroupsNumInGroup());
        builder.append(", instrumentSynchronizationGroup=[");
        InstrumentSynchronizationGroupList entries = instrumentSynchronizationGroup();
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
