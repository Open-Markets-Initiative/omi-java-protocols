package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.enums.Emm;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.groups.LongOrderUpdatesGroupEntry;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.groups.LongOrderUpdatesGroupList;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.types.DecodeException;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.types.Message;

/**
 * Represents the LongOrderUpdateMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * LongOrderUpdateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LongOrderUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Long Order Update Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 20;

    /**
     * Where {@link #mdSeqNum()} starts, from the message's start.
     */
    public static final int MD_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #rebroadcastIndicator()} starts, from the message's start.
     */
    public static final int REBROADCAST_INDICATOR_OFFSET = 8;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 9;

    /**
     * Where {@link #eventTime()} starts, from the message's start.
     */
    public static final int EVENT_TIME_OFFSET = 10;

    /**
     * Where {@link #longOrderUpdatesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int LONG_ORDER_UPDATES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 18;

    /**
     * Where {@link #longOrderUpdatesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int LONG_ORDER_UPDATES_GROUPS_NUM_IN_GROUP_OFFSET = 19;

    /**
     * Where {@link #longOrderUpdatesGroup()} starts, from the message's start.
     */
    public static final int LONG_ORDER_UPDATES_GROUP_OFFSET = 20;

    private final LongOrderUpdatesGroupList longOrderUpdatesGroupList = new LongOrderUpdatesGroupList();

    private int longOrderUpdatesGroupStart;

    private int longOrderUpdatesGroupCount;

    private int longOrderUpdatesGroupStride;

    private int longOrderUpdatesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LongOrderUpdateMessage() {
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

        at = LONG_ORDER_UPDATES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = longOrderUpdatesGroupsNumInGroup();
        stride = longOrderUpdatesGroupsBlockLengthShort();
        if (stride < LongOrderUpdatesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Long Order Update Message states its Long Order Updates Group entries are " + stride + " bytes, fewer than the " + LongOrderUpdatesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        longOrderUpdatesGroupStart = (int) at;
        longOrderUpdatesGroupCount = (int) count;
        longOrderUpdatesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        longOrderUpdatesGroupEnd = (int) at;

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
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * eventTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long eventTime() {
        return Codec.getLongLE(buffer, offset + EVENT_TIME_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short longOrderUpdatesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + LONG_ORDER_UPDATES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short longOrderUpdatesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + LONG_ORDER_UPDATES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Orders
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #longOrderUpdatesGroupsNumInGroup()} counts
     */
    public LongOrderUpdatesGroupList longOrderUpdatesGroup() {
        return longOrderUpdatesGroupList.wrap(buffer, offset + longOrderUpdatesGroupStart, longOrderUpdatesGroupCount, longOrderUpdatesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("mdSeqNum=").append(Long.toUnsignedString(mdSeqNum()));
        builder.append(", rebroadcastIndicator=").append(rebroadcastIndicator());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", eventTime=").append(eventTime());
        builder.append(", longOrderUpdatesGroupsBlockLengthShort=").append(longOrderUpdatesGroupsBlockLengthShort());
        builder.append(", longOrderUpdatesGroupsNumInGroup=").append(longOrderUpdatesGroupsNumInGroup());
        builder.append(", longOrderUpdatesGroup=[");
        LongOrderUpdatesGroupList entries = longOrderUpdatesGroup();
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
