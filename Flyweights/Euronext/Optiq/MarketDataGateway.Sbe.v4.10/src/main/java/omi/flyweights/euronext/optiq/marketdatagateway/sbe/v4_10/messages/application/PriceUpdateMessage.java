package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_10.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_10.enums.Emm;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_10.groups.PriceUpdatesGroupEntry;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_10.groups.PriceUpdatesGroupList;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_10.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_10.types.DecodeException;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_10.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v4_10.types.Message;

/**
 * Represents the PriceUpdateMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * PriceUpdateMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PriceUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Price Update Message";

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
     * Where {@link #priceUpdatesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int PRICE_UPDATES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 18;

    /**
     * Where {@link #priceUpdatesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int PRICE_UPDATES_GROUPS_NUM_IN_GROUP_OFFSET = 19;

    /**
     * Where {@link #priceUpdatesGroup()} starts, from the message's start.
     */
    public static final int PRICE_UPDATES_GROUP_OFFSET = 20;

    private final PriceUpdatesGroupList priceUpdatesGroupList = new PriceUpdatesGroupList();

    private int priceUpdatesGroupStart;

    private int priceUpdatesGroupCount;

    private int priceUpdatesGroupStride;

    private int priceUpdatesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PriceUpdateMessage() {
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

        at = PRICE_UPDATES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = priceUpdatesGroupsNumInGroup();
        stride = priceUpdatesGroupsBlockLengthShort();
        if (stride < PriceUpdatesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Price Update Message states its Price Updates Group entries are " + stride + " bytes, fewer than the " + PriceUpdatesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        priceUpdatesGroupStart = (int) at;
        priceUpdatesGroupCount = (int) count;
        priceUpdatesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        priceUpdatesGroupEnd = (int) at;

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
    public short priceUpdatesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + PRICE_UPDATES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short priceUpdatesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + PRICE_UPDATES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * Prices
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #priceUpdatesGroupsNumInGroup()} counts
     */
    public PriceUpdatesGroupList priceUpdatesGroup() {
        return priceUpdatesGroupList.wrap(buffer, offset + priceUpdatesGroupStart, priceUpdatesGroupCount, priceUpdatesGroupStride);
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
        builder.append(", priceUpdatesGroupsBlockLengthShort=").append(priceUpdatesGroupsBlockLengthShort());
        builder.append(", priceUpdatesGroupsNumInGroup=").append(priceUpdatesGroupsNumInGroup());
        builder.append(", priceUpdatesGroup=[");
        PriceUpdatesGroupList entries = priceUpdatesGroup();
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
