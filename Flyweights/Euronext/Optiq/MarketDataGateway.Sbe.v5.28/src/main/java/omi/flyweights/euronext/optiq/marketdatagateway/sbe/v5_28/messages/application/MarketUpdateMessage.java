package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.enums.Emm;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.groups.MarketUpdatesGroupEntry;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.groups.MarketUpdatesGroupList;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.types.DecodeException;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_28.types.Message;

/**
 * Represents the MarketUpdateMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * MarketUpdateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Update Message";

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
     * Where {@link #marketUpdatesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int MARKET_UPDATES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 18;

    /**
     * Where {@link #marketUpdatesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int MARKET_UPDATES_GROUPS_NUM_IN_GROUP_OFFSET = 19;

    /**
     * Where {@link #marketUpdatesGroup()} starts, from the message's start.
     */
    public static final int MARKET_UPDATES_GROUP_OFFSET = 20;

    private final MarketUpdatesGroupList marketUpdatesGroupList = new MarketUpdatesGroupList();

    private int marketUpdatesGroupStart;

    private int marketUpdatesGroupCount;

    private int marketUpdatesGroupStride;

    private int marketUpdatesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketUpdateMessage() {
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

        at = MARKET_UPDATES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = marketUpdatesGroupsNumInGroup();
        stride = marketUpdatesGroupsBlockLengthShort();
        if (stride < MarketUpdatesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Market Update Message states its Market Updates Group entries are " + stride + " bytes, fewer than the " + MarketUpdatesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        marketUpdatesGroupStart = (int) at;
        marketUpdatesGroupCount = (int) count;
        marketUpdatesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        marketUpdatesGroupEnd = (int) at;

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
    public short marketUpdatesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + MARKET_UPDATES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short marketUpdatesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + MARKET_UPDATES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Updates
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #marketUpdatesGroupsNumInGroup()} counts
     */
    public MarketUpdatesGroupList marketUpdatesGroup() {
        return marketUpdatesGroupList.wrap(buffer, offset + marketUpdatesGroupStart, marketUpdatesGroupCount, marketUpdatesGroupStride);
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
        builder.append(", marketUpdatesGroupsBlockLengthShort=").append(marketUpdatesGroupsBlockLengthShort());
        builder.append(", marketUpdatesGroupsNumInGroup=").append(marketUpdatesGroupsNumInGroup());
        builder.append(", marketUpdatesGroup=[");
        MarketUpdatesGroupList entries = marketUpdatesGroup();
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
