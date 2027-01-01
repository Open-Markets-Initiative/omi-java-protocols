package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.groups.RfqCounterpartsGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.groups.RfqCounterpartsGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_16.types.TextView;

/**
 * Represents the RfqAuditMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * RFQAuditMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RfqAuditMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rfq Audit Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 59;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 4;

    /**
     * Where {@link #bookIn()} starts, from the message's start.
     */
    public static final int BOOK_IN_OFFSET = 12;

    /**
     * Where {@link #bookOutTime()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OFFSET = 20;

    /**
     * Where {@link #oegInFromMe()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_ME_OFFSET = 28;

    /**
     * Where {@link #oegOutToMember()} starts, from the message's start.
     */
    public static final int OEG_OUT_TO_MEMBER_OFFSET = 36;

    /**
     * Where {@link #quoteReqId()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_OFFSET = 44;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 52;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 56;

    /**
     * Where {@link #rfqCounterpartsGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int RFQ_COUNTERPARTS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 57;

    /**
     * Where {@link #rfqCounterpartsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int RFQ_COUNTERPARTS_GROUPS_NUM_IN_GROUP_OFFSET = 58;

    /**
     * Where {@link #rfqCounterpartsGroup()} starts, from the message's start.
     */
    public static final int RFQ_COUNTERPARTS_GROUP_OFFSET = 59;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final RfqCounterpartsGroupList rfqCounterpartsGroupList = new RfqCounterpartsGroupList();

    private int rfqCounterpartsGroupStart;

    private int rfqCounterpartsGroupCount;

    private int rfqCounterpartsGroupStride;

    private int rfqCounterpartsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RfqAuditMessage() {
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

        at = RFQ_COUNTERPARTS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = rfqCounterpartsGroupsNumInGroup();
        stride = rfqCounterpartsGroupsBlockLengthShort();
        if (stride < RfqCounterpartsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Rfq Audit Message states its Rfq Counterparts Group entries are " + stride + " bytes, fewer than the " + RfqCounterpartsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        rfqCounterpartsGroupStart = (int) at;
        rfqCounterpartsGroupCount = (int) count;
        rfqCounterpartsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        rfqCounterpartsGroupEnd = (int) at;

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
     * bookIn
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookIn() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_OFFSET);
    }

    /**
     * bookOUTTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long bookOutTime() {
        return Codec.getLongLE(buffer, offset + BOOK_OUT_TIME_OFFSET);
    }

    /**
     * oEGINFromME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegInFromMe() {
        return Codec.getLongLE(buffer, offset + OEG_IN_FROM_ME_OFFSET);
    }

    /**
     * oEGOUTToMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegOutToMember() {
        return Codec.getLongLE(buffer, offset + OEG_OUT_TO_MEMBER_OFFSET);
    }

    /**
     * quoteReqID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteReqId() {
        return Codec.getLongLE(buffer, offset + QUOTE_REQ_ID_OFFSET);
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
    public short rfqCounterpartsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + RFQ_COUNTERPARTS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short rfqCounterpartsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + RFQ_COUNTERPARTS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * RFQCounterparts
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #rfqCounterpartsGroupsNumInGroup()} counts
     */
    public RfqCounterpartsGroupList rfqCounterpartsGroup() {
        return rfqCounterpartsGroupList.wrap(buffer, offset + rfqCounterpartsGroupStart, rfqCounterpartsGroupCount, rfqCounterpartsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", bookIn=").append(bookIn());
        builder.append(", bookOutTime=").append(bookOutTime());
        builder.append(", oegInFromMe=").append(oegInFromMe());
        builder.append(", oegOutToMember=").append(oegOutToMember());
        builder.append(", quoteReqId=").append(Long.toUnsignedString(quoteReqId()));
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", rfqCounterpartsGroupsBlockLengthShort=").append(rfqCounterpartsGroupsBlockLengthShort());
        builder.append(", rfqCounterpartsGroupsNumInGroup=").append(rfqCounterpartsGroupsNumInGroup());
        builder.append(", rfqCounterpartsGroup=[");
        RfqCounterpartsGroupList entries = rfqCounterpartsGroup();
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
