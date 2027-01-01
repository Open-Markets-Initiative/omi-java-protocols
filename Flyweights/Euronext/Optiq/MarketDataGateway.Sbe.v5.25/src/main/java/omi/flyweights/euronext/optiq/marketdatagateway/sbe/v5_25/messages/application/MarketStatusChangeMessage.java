package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.messages.application;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.enums.Emm;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.groups.MarketStatesGroupEntry;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.groups.MarketStatesGroupList;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.types.DecodeException;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.types.Flyweight;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_25.types.Message;

/**
 * Represents the MarketStatusChangeMessage message from the MarketDataGateway protocol.
 *
 * <p>
 * MarketStatusChangeMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStatusChangeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Status Change Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 12;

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
     * Where {@link #marketStatesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int MARKET_STATES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 10;

    /**
     * Where {@link #marketStatesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int MARKET_STATES_GROUPS_NUM_IN_GROUP_OFFSET = 11;

    /**
     * Where {@link #marketStatesGroup()} starts, from the message's start.
     */
    public static final int MARKET_STATES_GROUP_OFFSET = 12;

    private final MarketStatesGroupList marketStatesGroupList = new MarketStatesGroupList();

    private int marketStatesGroupStart;

    private int marketStatesGroupCount;

    private int marketStatesGroupStride;

    private int marketStatesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStatusChangeMessage() {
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

        at = MARKET_STATES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = marketStatesGroupsNumInGroup();
        stride = marketStatesGroupsBlockLengthShort();
        if (stride < MarketStatesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Market Status Change Message states its Market States Group entries are " + stride + " bytes, fewer than the " + MarketStatesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        marketStatesGroupStart = (int) at;
        marketStatesGroupCount = (int) count;
        marketStatesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        marketStatesGroupEnd = (int) at;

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
     * blockLength
     *
     * @return the value
     */
    public short marketStatesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + MARKET_STATES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short marketStatesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + MARKET_STATES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * MarketStates
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #marketStatesGroupsNumInGroup()} counts
     */
    public MarketStatesGroupList marketStatesGroup() {
        return marketStatesGroupList.wrap(buffer, offset + marketStatesGroupStart, marketStatesGroupCount, marketStatesGroupStride);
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
        builder.append(", marketStatesGroupsBlockLengthShort=").append(marketStatesGroupsBlockLengthShort());
        builder.append(", marketStatesGroupsNumInGroup=").append(marketStatesGroupsNumInGroup());
        builder.append(", marketStatesGroup=[");
        MarketStatesGroupList entries = marketStatesGroup();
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
