package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.enums.RequestType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.groups.MmpRequestGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.groups.MmpRequestGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_19.types.TextView;

/**
 * Represents the MmProtectionRequestMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * MMProtectionRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MmProtectionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mm Protection Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 40;

    /**
     * Where {@link #clMsgSeqNum()} starts, from the message's start.
     */
    public static final int CL_MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 12;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 20;

    /**
     * Where {@link #executionWithinFirmShortCode()} starts, from the message's start.
     */
    public static final int EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET = 28;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 32;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 36;

    /**
     * Where {@link #requestType()} starts, from the message's start.
     */
    public static final int REQUEST_TYPE_OFFSET = 37;

    /**
     * Where {@link #mmpRequestGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int MMP_REQUEST_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 38;

    /**
     * Where {@link #mmpRequestGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int MMP_REQUEST_GROUPS_NUM_IN_GROUP_OFFSET = 39;

    /**
     * Where {@link #mmpRequestGroup()} starts, from the message's start.
     */
    public static final int MMP_REQUEST_GROUP_OFFSET = 40;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final MmpRequestGroupList mmpRequestGroupList = new MmpRequestGroupList();

    private int mmpRequestGroupStart;

    private int mmpRequestGroupCount;

    private int mmpRequestGroupStride;

    private int mmpRequestGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MmProtectionRequestMessage() {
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

        at = MMP_REQUEST_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = mmpRequestGroupsNumInGroup();
        stride = mmpRequestGroupsBlockLengthShort();
        if (stride < MmpRequestGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Mm Protection Request Message states its Mmp Request Group entries are " + stride + " bytes, fewer than the " + MmpRequestGroupEntry.BYTE_LENGTH + " this library reads");
        }
        mmpRequestGroupStart = (int) at;
        mmpRequestGroupCount = (int) count;
        mmpRequestGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        mmpRequestGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * clMsgSeqNum
     *
     * @return the value
     */
    public long clMsgSeqNum() {
        return Codec.getIntLE(buffer, offset + CL_MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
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
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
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
     * requestType
     *
     * @return the value, or null when the protocol declares none for {@link #requestTypeRaw()}
     */
    public RequestType requestType() {
        return RequestType.get(requestTypeRaw());
    }

    /**
     * requestType
     *
     * @return the value as it was sent
     */
    public short requestTypeRaw() {
        return (short) (buffer.getByte(offset + REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short mmpRequestGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + MMP_REQUEST_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short mmpRequestGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + MMP_REQUEST_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * MMPSection
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #mmpRequestGroupsNumInGroup()} counts
     */
    public MmpRequestGroupList mmpRequestGroup() {
        return mmpRequestGroupList.wrap(buffer, offset + mmpRequestGroupStart, mmpRequestGroupCount, mmpRequestGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clMsgSeqNum=").append(clMsgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", executionWithinFirmShortCode=").append(executionWithinFirmShortCode());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        RequestType requestType = requestType();
        if (requestType == null) {
            builder.append(", requestType=").append(requestTypeRaw());
        }
        else {
            builder.append(", requestType=").append(requestType.name());
        }
        builder.append(", mmpRequestGroupsBlockLengthShort=").append(mmpRequestGroupsBlockLengthShort());
        builder.append(", mmpRequestGroupsNumInGroup=").append(mmpRequestGroupsNumInGroup());
        builder.append(", mmpRequestGroup=[");
        MmpRequestGroupList entries = mmpRequestGroup();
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
