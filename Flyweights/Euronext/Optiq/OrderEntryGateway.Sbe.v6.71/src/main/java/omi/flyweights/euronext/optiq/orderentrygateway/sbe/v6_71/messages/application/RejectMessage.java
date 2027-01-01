package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.enums.EmmOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.enums.RejectionOrigin;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.groups.CollarFieldsGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.groups.CollarFieldsGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.groups.MifidFieldsGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.groups.MifidFieldsGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_71.types.TextView;

/**
 * Represents the RejectMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * RejectMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reject Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 100;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmIdOptional()} starts, from the message's start.
     */
    public static final int FIRM_ID_OPTIONAL_OFFSET = 4;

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
     * Where {@link #orderIdOptional()} starts, from the message's start.
     */
    public static final int ORDER_ID_OPTIONAL_OFFSET = 76;

    /**
     * Where {@link #symbolIndexOptional()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OPTIONAL_OFFSET = 84;

    /**
     * Where {@link #emmOptional()} starts, from the message's start.
     */
    public static final int EMM_OPTIONAL_OFFSET = 88;

    /**
     * Where {@link #rejectedMessage()} starts, from the message's start.
     */
    public static final int REJECTED_MESSAGE_OFFSET = 89;

    /**
     * Where {@link #errorCode()} starts, from the message's start.
     */
    public static final int ERROR_CODE_OFFSET = 90;

    /**
     * Where {@link #rejectedMessageId()} starts, from the message's start.
     */
    public static final int REJECTED_MESSAGE_ID_OFFSET = 92;

    /**
     * Where {@link #ackQualifiersOptional()} starts, from the message's start.
     */
    public static final int ACK_QUALIFIERS_OPTIONAL_OFFSET = 94;

    /**
     * Where {@link #rejectionOrigin()} starts, from the message's start.
     */
    public static final int REJECTION_ORIGIN_OFFSET = 95;

    /**
     * Where {@link #collarFieldsGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int COLLAR_FIELDS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 96;

    /**
     * Where {@link #collarFieldsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int COLLAR_FIELDS_GROUPS_NUM_IN_GROUP_OFFSET = 97;

    /**
     * Where {@link #collarFieldsGroup()} starts, from the message's start.
     */
    public static final int COLLAR_FIELDS_GROUP_OFFSET = 98;

    private final TextView firmIdOptionalView = new TextView(8, (byte) '\u0000', false, true);

    private final CollarFieldsGroupList collarFieldsGroupList = new CollarFieldsGroupList();

    private final MifidFieldsGroupList mifidFieldsGroupList = new MifidFieldsGroupList();

    private int collarFieldsGroupStart;

    private int collarFieldsGroupCount;

    private int collarFieldsGroupStride;

    private int collarFieldsGroupEnd;

    private int mifidFieldsGroupStart;

    private int mifidFieldsGroupCount;

    private int mifidFieldsGroupStride;

    private int mifidFieldsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RejectMessage() {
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

        at = COLLAR_FIELDS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = collarFieldsGroupsNumInGroup();
        stride = collarFieldsGroupsBlockLengthShort();
        if (stride < CollarFieldsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Reject Message states its Collar Fields Group entries are " + stride + " bytes, fewer than the " + CollarFieldsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        collarFieldsGroupStart = (int) at;
        collarFieldsGroupCount = (int) count;
        collarFieldsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        collarFieldsGroupEnd = (int) at;

        at = collarFieldsGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = mifidFieldsGroupsNumInGroup();
        stride = mifidFieldsGroupsBlockLengthShort();
        if (stride < MifidFieldsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Reject Message states its Mifid Fields Group entries are " + stride + " bytes, fewer than the " + MifidFieldsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        mifidFieldsGroupStart = (int) at;
        mifidFieldsGroupCount = (int) count;
        mifidFieldsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        mifidFieldsGroupEnd = (int) at;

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
    public TextView firmIdOptional() {
        return firmIdOptionalView.wrap(buffer, offset + FIRM_ID_OPTIONAL_OFFSET);
    }

    /**
     * firmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdOptionalRaw() {
        return Codec.getLongBE(buffer, offset + FIRM_ID_OPTIONAL_OFFSET);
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
     * orderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderIdOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OPTIONAL_OFFSET);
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
     * rejectedMessage
     *
     * @return the value
     */
    public short rejectedMessage() {
        return (short) (buffer.getByte(offset + REJECTED_MESSAGE_OFFSET) & 0xFF);
    }

    /**
     * errorCode
     *
     * @return the value
     */
    public int errorCode() {
        return Codec.getShortLE(buffer, offset + ERROR_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * rejectedMessageID
     *
     * @return the value
     */
    public int rejectedMessageId() {
        return Codec.getShortLE(buffer, offset + REJECTED_MESSAGE_ID_OFFSET) & 0xFFFF;
    }

    /**
     * AckQualifiers_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte ackQualifiersOptional() {
        return buffer.getByte(offset + ACK_QUALIFIERS_OPTIONAL_OFFSET);
    }

    /**
     * DarkIndicator
     *
     * @return bit 0 of {@link #ackQualifiersOptional()}
     */
    public boolean ackQualifiersOptionalDarkIndicator() {
        return (ackQualifiersOptional() & 1L) != 0L;
    }

    /**
     * QueueIndicator
     *
     * @return bit 1 of {@link #ackQualifiersOptional()}
     */
    public boolean ackQualifiersOptionalQueueIndicator() {
        return ((ackQualifiersOptional() >>> 1) & 1L) != 0L;
    }

    /**
     * RequestWithClientOrderID
     *
     * @return bit 2 of {@link #ackQualifiersOptional()}
     */
    public boolean ackQualifiersOptionalRequestWithClientOrderId() {
        return ((ackQualifiersOptional() >>> 2) & 1L) != 0L;
    }

    /**
     * UseOfCrossPartition
     *
     * @return bit 3 of {@link #ackQualifiersOptional()}
     */
    public boolean ackQualifiersOptionalUseOfCrossPartition() {
        return ((ackQualifiersOptional() >>> 3) & 1L) != 0L;
    }

    /**
     * Internal1
     *
     * @return bit 4 of {@link #ackQualifiersOptional()}
     */
    public boolean ackQualifiersOptionalInternal1() {
        return ((ackQualifiersOptional() >>> 4) & 1L) != 0L;
    }

    /**
     * Internal2
     *
     * @return bit 5 of {@link #ackQualifiersOptional()}
     */
    public boolean ackQualifiersOptionalInternal2() {
        return ((ackQualifiersOptional() >>> 5) & 1L) != 0L;
    }

    /**
     * ExecutionUponEntryFlagEnabled
     *
     * @return bit 6 of {@link #ackQualifiersOptional()}
     */
    public boolean ackQualifiersOptionalExecutionUponEntryFlagEnabled() {
        return ((ackQualifiersOptional() >>> 6) & 1L) != 0L;
    }

    /**
     * ExecutedUponEntryFlag
     *
     * @return bit 7 of {@link #ackQualifiersOptional()}
     */
    public boolean ackQualifiersOptionalExecutedUponEntryFlag() {
        return ((ackQualifiersOptional() >>> 7) & 1L) != 0L;
    }

    /**
     * rejectionOrigin
     *
     * @return the value, or null when the protocol declares none for {@link #rejectionOriginRaw()}
     */
    public RejectionOrigin rejectionOrigin() {
        return RejectionOrigin.get(rejectionOriginRaw());
    }

    /**
     * rejectionOrigin
     *
     * @return the value as it was sent
     */
    public short rejectionOriginRaw() {
        return (short) (buffer.getByte(offset + REJECTION_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short collarFieldsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + COLLAR_FIELDS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short collarFieldsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + COLLAR_FIELDS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short mifidFieldsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfMifidFieldsGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfMifidFieldsGroupsBlockLengthShort() {
        return collarFieldsGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short mifidFieldsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfMifidFieldsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfMifidFieldsGroupsNumInGroup() {
        return collarFieldsGroupEnd + 1;
    }

    /**
     * CollarFields
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #collarFieldsGroupsNumInGroup()} counts
     */
    public CollarFieldsGroupList collarFieldsGroup() {
        return collarFieldsGroupList.wrap(buffer, offset + collarFieldsGroupStart, collarFieldsGroupCount, collarFieldsGroupStride);
    }

    /**
     * MiFIDFields
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #mifidFieldsGroupsNumInGroup()} counts
     */
    public MifidFieldsGroupList mifidFieldsGroup() {
        return mifidFieldsGroupList.wrap(buffer, offset + mifidFieldsGroupStart, mifidFieldsGroupCount, mifidFieldsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmIdOptional=").append(firmIdOptional());
        builder.append(", sendingTimeOptional=").append(sendingTimeOptional());
        builder.append(", oegInFromMember=").append(oegInFromMember());
        builder.append(", oegOutTimeToMe=").append(oegOutTimeToMe());
        builder.append(", bookInOptional=").append(bookInOptional());
        builder.append(", bookOutTimeOptional=").append(bookOutTimeOptional());
        builder.append(", oegInFromMeOptional=").append(oegInFromMeOptional());
        builder.append(", oegOutToMemberOptional=").append(oegOutToMemberOptional());
        builder.append(", clientOrderIdOptional=").append(clientOrderIdOptional());
        builder.append(", orderIdOptional=").append(Long.toUnsignedString(orderIdOptional()));
        builder.append(", symbolIndexOptional=").append(symbolIndexOptional());
        EmmOptional emmOptional = emmOptional();
        if (emmOptional == null) {
            builder.append(", emmOptional=").append(emmOptionalRaw());
        }
        else {
            builder.append(", emmOptional=").append(emmOptional.name());
        }
        builder.append(", rejectedMessage=").append(rejectedMessage());
        builder.append(", errorCode=").append(errorCode());
        builder.append(", rejectedMessageId=").append(rejectedMessageId());
        builder.append(", ackQualifiersOptional=").append(ackQualifiersOptional());
        RejectionOrigin rejectionOrigin = rejectionOrigin();
        if (rejectionOrigin == null) {
            builder.append(", rejectionOrigin=").append(rejectionOriginRaw());
        }
        else {
            builder.append(", rejectionOrigin=").append(rejectionOrigin.name());
        }
        builder.append(", collarFieldsGroupsBlockLengthShort=").append(collarFieldsGroupsBlockLengthShort());
        builder.append(", collarFieldsGroupsNumInGroup=").append(collarFieldsGroupsNumInGroup());
        builder.append(", mifidFieldsGroupsBlockLengthShort=").append(mifidFieldsGroupsBlockLengthShort());
        builder.append(", mifidFieldsGroupsNumInGroup=").append(mifidFieldsGroupsNumInGroup());
        builder.append(", collarFieldsGroup=[");
        CollarFieldsGroupList entries = collarFieldsGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", mifidFieldsGroup=[");
        MifidFieldsGroupList entries1 = mifidFieldsGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
