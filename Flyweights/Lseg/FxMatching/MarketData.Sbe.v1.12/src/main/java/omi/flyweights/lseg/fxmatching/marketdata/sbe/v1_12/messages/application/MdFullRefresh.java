package omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.messages.application;

import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.enums.SecurityType;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.groups.FullRefreshGroupEntry;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.groups.FullRefreshGroupList;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Codec;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.DecodeException;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Flyweight;
import omi.flyweights.lseg.fxmatching.marketdata.sbe.v1_12.types.Message;

/**
 * Represents the MdFullRefresh message from the MarketData protocol.
 *
 * <p>
 * MDFullRefresh
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MdFullRefresh extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Md Full Refresh";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 37;

    /**
     * Where {@link #lastMsgSeqNumProcessed()} starts, from the message's start.
     */
    public static final int LAST_MSG_SEQ_NUM_PROCESSED_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 12;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 20;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 28;

    /**
     * Where {@link #globalSeqNum()} starts, from the message's start.
     */
    public static final int GLOBAL_SEQ_NUM_OFFSET = 29;

    /**
     * Where {@link #fullRefreshGroupsBlockLength()} starts, from the message's start.
     */
    public static final int FULL_REFRESH_GROUPS_BLOCK_LENGTH_OFFSET = 33;

    /**
     * Where {@link #fullRefreshGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int FULL_REFRESH_GROUPS_NUM_IN_GROUP_OFFSET = 35;

    /**
     * Where {@link #fullRefreshGroup()} starts, from the message's start.
     */
    public static final int FULL_REFRESH_GROUP_OFFSET = 37;

    private final FullRefreshGroupList fullRefreshGroupList = new FullRefreshGroupList();

    private int fullRefreshGroupStart;

    private int fullRefreshGroupCount;

    private int fullRefreshGroupStride;

    private int fullRefreshGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MdFullRefresh() {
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

        at = FULL_REFRESH_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = fullRefreshGroupsNumInGroup();
        stride = fullRefreshGroupsBlockLength();
        if (stride < FullRefreshGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Md Full Refresh states its Full Refresh Group entries are " + stride + " bytes, fewer than the " + FullRefreshGroupEntry.BYTE_LENGTH + " this library reads");
        }
        fullRefreshGroupStart = (int) at;
        fullRefreshGroupCount = (int) count;
        fullRefreshGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        fullRefreshGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * incremental refresh reference sequence number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastMsgSeqNumProcessed() {
        return Codec.getLongLE(buffer, offset + LAST_MSG_SEQ_NUM_PROCESSED_OFFSET);
    }

    /**
     * Instrument ID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Instrument sequence number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long sequenceNumber() {
        return Codec.getLongLE(buffer, offset + SEQUENCE_NUMBER_OFFSET);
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
     * Indicates type of security
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * Indicates type of security
     *
     * @return the value as it was sent
     */
    public byte securityTypeRaw() {
        return buffer.getByte(offset + SECURITY_TYPE_OFFSET);
    }

    /**
     * Global Seq Num
     *
     * @return the value
     */
    public int globalSeqNum() {
        return Codec.getIntLE(buffer, offset + GLOBAL_SEQ_NUM_OFFSET);
    }

    /**
     * Block Length
     *
     * @return the value
     */
    public int fullRefreshGroupsBlockLength() {
        return Codec.getShortLE(buffer, offset + FULL_REFRESH_GROUPS_BLOCK_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Num In Group
     *
     * @return the value
     */
    public int fullRefreshGroupsNumInGroup() {
        return Codec.getShortLE(buffer, offset + FULL_REFRESH_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFFFF;
    }

    /**
     * Number of entries in Market Data message
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #fullRefreshGroupsNumInGroup()} counts
     */
    public FullRefreshGroupList fullRefreshGroup() {
        return fullRefreshGroupList.wrap(buffer, offset + fullRefreshGroupStart, fullRefreshGroupCount, fullRefreshGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("lastMsgSeqNumProcessed=").append(Long.toUnsignedString(lastMsgSeqNumProcessed()));
        builder.append(", securityId=").append(securityId());
        builder.append(", sequenceNumber=").append(Long.toUnsignedString(sequenceNumber()));
        builder.append(", transactTime=").append(transactTime());
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        builder.append(", globalSeqNum=").append(globalSeqNum());
        builder.append(", fullRefreshGroupsBlockLength=").append(fullRefreshGroupsBlockLength());
        builder.append(", fullRefreshGroupsNumInGroup=").append(fullRefreshGroupsNumInGroup());
        builder.append(", fullRefreshGroup=[");
        FullRefreshGroupList entries = fullRefreshGroup();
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
