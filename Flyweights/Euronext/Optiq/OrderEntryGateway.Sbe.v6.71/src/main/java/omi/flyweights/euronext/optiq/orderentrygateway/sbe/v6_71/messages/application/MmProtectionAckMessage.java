package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.groups.MmpAckGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.groups.MmpAckGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.TextView;

/**
 * Represents the MmProtectionAckMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * MMProtectionAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MmProtectionAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mm Protection Ack Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 88;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #sendingTimeOptional()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OPTIONAL_OFFSET = 12;

    /**
     * Where {@link #oegInFromMember()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_MEMBER_OFFSET = 20;

    /**
     * Where {@link #oegOutTimeToMe()} starts, from the message's start.
     */
    public static final int OEG_OUT_TIME_TO_ME_OFFSET = 28;

    /**
     * Where {@link #bookInOptional()} starts, from the message's start.
     */
    public static final int BOOK_IN_OPTIONAL_OFFSET = 36;

    /**
     * Where {@link #bookOutTimeOptional()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OPTIONAL_OFFSET = 44;

    /**
     * Where {@link #oegInFromMeOptional()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_ME_OPTIONAL_OFFSET = 52;

    /**
     * Where {@link #oegOutToMemberOptional()} starts, from the message's start.
     */
    public static final int OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET = 60;

    /**
     * Where {@link #clientOrderIdOptional()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OPTIONAL_OFFSET = 68;

    /**
     * Where {@link #executionWithinFirmShortCode()} starts, from the message's start.
     */
    public static final int EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET = 76;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 80;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 84;

    /**
     * Where {@link #mmpExecutionType()} starts, from the message's start.
     */
    public static final int MMP_EXECUTION_TYPE_OFFSET = 85;

    /**
     * Where {@link #mmpAckGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int MMP_ACK_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 86;

    /**
     * Where {@link #mmpAckGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int MMP_ACK_GROUPS_NUM_IN_GROUP_OFFSET = 87;

    /**
     * Where {@link #mmpAckGroup()} starts, from the message's start.
     */
    public static final int MMP_ACK_GROUP_OFFSET = 88;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final MmpAckGroupList mmpAckGroupList = new MmpAckGroupList();

    private int mmpAckGroupStart;

    private int mmpAckGroupCount;

    private int mmpAckGroupStride;

    private int mmpAckGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MmProtectionAckMessage() {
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

        at = MMP_ACK_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = mmpAckGroupsNumInGroup();
        stride = mmpAckGroupsBlockLengthShort();
        if (stride < MmpAckGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mm Protection Ack Message states its Mmp Ack Group entries are " + stride + " bytes, fewer than the " + MmpAckGroupEntry.BYTE_LENGTH + " this library reads");
        }
        mmpAckGroupStart = (int) at;
        mmpAckGroupCount = (int) count;
        mmpAckGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        mmpAckGroupEnd = (int) at;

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
     * firmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * sendingTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTimeOptional() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OPTIONAL_OFFSET);
    }

    /**
     * oEGINFromMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegInFromMember() {
        return Codec.getLongLE(buffer, offset + OEG_IN_FROM_MEMBER_OFFSET);
    }

    /**
     * oEGOUTTimeToME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegOutTimeToMe() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TIME_TO_ME_OFFSET);
    }

    /**
     * bookIn
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookInOptional() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_OPTIONAL_OFFSET);
    }

    /**
     * bookOUTTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookOutTimeOptional() {
        return Codec.getLongLE(buffer, offset + BOOK_OUT_TIME_OPTIONAL_OFFSET);
    }

    /**
     * oEGINFromME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegInFromMeOptional() {
        return Codec.getLongLE(buffer, offset + OEG_IN_FROM_ME_OPTIONAL_OFFSET);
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
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderIdOptional() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OPTIONAL_OFFSET);
    }

    /**
     * executionWithinFirmShortCode
     *
     * @return the value
     */
    public int executionWithinFirmShortCode() {
        return Codec.getIntLE(buffer, offset + EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET);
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
     * MMPExecutionType_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte mmpExecutionType() {
        return buffer.getByte(offset + MMP_EXECUTION_TYPE_OFFSET);
    }

    /**
     * Notification
     *
     * @return bit 0 of {@link #mmpExecutionType()}
     */
    public boolean mmpExecutionTypeNotification() {
        return (mmpExecutionType() & 1L) != 0L;
    }

    /**
     * Acknowledgement
     *
     * @return bit 1 of {@link #mmpExecutionType()}
     */
    public boolean mmpExecutionTypeAcknowledgement() {
        return ((mmpExecutionType() >>> 1) & 1L) != 0L;
    }

    /**
     * Pull
     *
     * @return bit 2 of {@link #mmpExecutionType()}
     */
    public boolean mmpExecutionTypePull() {
        return ((mmpExecutionType() >>> 2) & 1L) != 0L;
    }

    /**
     * 5 reserved bits
     *
     * @return bits 3 through 7 of {@link #mmpExecutionType()}
     */
    public int mmpExecutionTypeReserved4To() {
        return (int) ((mmpExecutionType() >>> 3) & 0x1FL);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short mmpAckGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + MMP_ACK_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short mmpAckGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + MMP_ACK_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * MMPSection2
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #mmpAckGroupsNumInGroup()} counts
     */
    public MmpAckGroupList mmpAckGroup() {
        return mmpAckGroupList.wrap(buffer, offset + mmpAckGroupStart, mmpAckGroupCount, mmpAckGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTimeOptional=").append(sendingTimeOptional());
        builder.append(", oegInFromMember=").append(oegInFromMember());
        builder.append(", oegOutTimeToMe=").append(oegOutTimeToMe());
        builder.append(", bookInOptional=").append(bookInOptional());
        builder.append(", bookOutTimeOptional=").append(bookOutTimeOptional());
        builder.append(", oegInFromMeOptional=").append(oegInFromMeOptional());
        builder.append(", oegOutToMemberOptional=").append(oegOutToMemberOptional());
        builder.append(", clientOrderIdOptional=").append(clientOrderIdOptional());
        builder.append(", executionWithinFirmShortCode=").append(executionWithinFirmShortCode());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", mmpExecutionType=").append(mmpExecutionType());
        builder.append(", mmpAckGroupsBlockLengthShort=").append(mmpAckGroupsBlockLengthShort());
        builder.append(", mmpAckGroupsNumInGroup=").append(mmpAckGroupsNumInGroup());
        builder.append(", mmpAckGroup=[");
        MmpAckGroupList entries = mmpAckGroup();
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
