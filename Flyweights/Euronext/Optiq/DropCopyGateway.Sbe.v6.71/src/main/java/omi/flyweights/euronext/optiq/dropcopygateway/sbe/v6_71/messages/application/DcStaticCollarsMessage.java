package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.StaticCollarsRepGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.groups.StaticCollarsRepGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.DecodeException;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_71.types.Message;

/**
 * Represents the DcStaticCollarsMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCStaticCollarsMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcStaticCollarsMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Static Collars Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 27;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #produceTime()} starts, from the message's start.
     */
    public static final int PRODUCE_TIME_OFFSET = 4;

    /**
     * Where {@link #consumeTime()} starts, from the message's start.
     */
    public static final int CONSUME_TIME_OFFSET = 12;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 20;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 24;

    /**
     * Where {@link #staticCollarsRepGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int STATIC_COLLARS_REP_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 25;

    /**
     * Where {@link #staticCollarsRepGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int STATIC_COLLARS_REP_GROUPS_NUM_IN_GROUP_OFFSET = 26;

    /**
     * Where {@link #staticCollarsRepGroup()} starts, from the message's start.
     */
    public static final int STATIC_COLLARS_REP_GROUP_OFFSET = 27;

    private final StaticCollarsRepGroupList staticCollarsRepGroupList = new StaticCollarsRepGroupList();

    private int staticCollarsRepGroupStart;

    private int staticCollarsRepGroupCount;

    private int staticCollarsRepGroupStride;

    private int staticCollarsRepGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcStaticCollarsMessage() {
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

        at = STATIC_COLLARS_REP_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = staticCollarsRepGroupsNumInGroup();
        stride = staticCollarsRepGroupsBlockLengthShort();
        if (stride < StaticCollarsRepGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Dc Static Collars Message states its Static Collars Rep Group entries are " + stride + " bytes, fewer than the " + StaticCollarsRepGroupEntry.BYTE_LENGTH + " this library reads");
        }
        staticCollarsRepGroupStart = (int) at;
        staticCollarsRepGroupCount = (int) count;
        staticCollarsRepGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        staticCollarsRepGroupEnd = (int) at;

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
     * produceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long produceTime() {
        return Codec.getLongLE(buffer, offset + PRODUCE_TIME_OFFSET);
    }

    /**
     * consumeTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long consumeTime() {
        return Codec.getLongLE(buffer, offset + CONSUME_TIME_OFFSET);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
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
    public short staticCollarsRepGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + STATIC_COLLARS_REP_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short staticCollarsRepGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + STATIC_COLLARS_REP_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * StaticCollarsrep
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #staticCollarsRepGroupsNumInGroup()} counts
     */
    public StaticCollarsRepGroupList staticCollarsRepGroup() {
        return staticCollarsRepGroupList.wrap(buffer, offset + staticCollarsRepGroupStart, staticCollarsRepGroupCount, staticCollarsRepGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", produceTime=").append(produceTime());
        builder.append(", consumeTime=").append(consumeTime());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", staticCollarsRepGroupsBlockLengthShort=").append(staticCollarsRepGroupsBlockLengthShort());
        builder.append(", staticCollarsRepGroupsNumInGroup=").append(staticCollarsRepGroupsNumInGroup());
        builder.append(", staticCollarsRepGroup=[");
        StaticCollarsRepGroupList entries = staticCollarsRepGroup();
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
