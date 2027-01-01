package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.AckPhase;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.AckType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.SideOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.groups.MifidFieldsGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.groups.MifidFieldsGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.TextView;

/**
 * Represents the AckMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * AckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Ack Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 137;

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
     * Where {@link #bookIn()} starts, from the message's start.
     */
    public static final int BOOK_IN_OFFSET = 36;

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
     * Where {@link #origClientOrderId()} starts, from the message's start.
     */
    public static final int ORIG_CLIENT_ORDER_ID_OFFSET = 76;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 84;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 88;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 89;

    /**
     * Where {@link #ackType()} starts, from the message's start.
     */
    public static final int ACK_TYPE_OFFSET = 90;

    /**
     * Where {@link #ackPhase()} starts, from the message's start.
     */
    public static final int ACK_PHASE_OFFSET = 91;

    /**
     * Where {@link #orderIdOptional()} starts, from the message's start.
     */
    public static final int ORDER_ID_OPTIONAL_OFFSET = 92;

    /**
     * Where {@link #orderPriority()} starts, from the message's start.
     */
    public static final int ORDER_PRIORITY_OFFSET = 100;

    /**
     * Where {@link #orderPxOptional()} starts, from the message's start.
     */
    public static final int ORDER_PX_OPTIONAL_OFFSET = 108;

    /**
     * Where {@link #orderQtyOptional()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OPTIONAL_OFFSET = 116;

    /**
     * Where {@link #ackQualifiers()} starts, from the message's start.
     */
    public static final int ACK_QUALIFIERS_OFFSET = 124;

    /**
     * Where {@link #orderTolerablePrice()} starts, from the message's start.
     */
    public static final int ORDER_TOLERABLE_PRICE_OFFSET = 125;

    /**
     * Where {@link #orderQualifiersExtension()} starts, from the message's start.
     */
    public static final int ORDER_QUALIFIERS_EXTENSION_OFFSET = 133;

    /**
     * Where {@link #mifidFieldsGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int MIFID_FIELDS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 135;

    /**
     * Where {@link #mifidFieldsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int MIFID_FIELDS_GROUPS_NUM_IN_GROUP_OFFSET = 136;

    /**
     * Where {@link #mifidFieldsGroup()} starts, from the message's start.
     */
    public static final int MIFID_FIELDS_GROUP_OFFSET = 137;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final MifidFieldsGroupList mifidFieldsGroupList = new MifidFieldsGroupList();

    private int mifidFieldsGroupStart;

    private int mifidFieldsGroupCount;

    private int mifidFieldsGroupStride;

    private int mifidFieldsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AckMessage() {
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

        at = MIFID_FIELDS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = mifidFieldsGroupsNumInGroup();
        stride = mifidFieldsGroupsBlockLengthShort();
        if (stride < MifidFieldsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Ack Message states its Mifid Fields Group entries are " + stride + " bytes, fewer than the " + MifidFieldsGroupEntry.BYTE_LENGTH + " this library reads");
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
    public long bookIn() {
        return Codec.getLongLE(buffer, offset + BOOK_IN_OFFSET);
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
     * origClientOrderID
     *
     * @return the value
     */
    public long origClientOrderId() {
        return Codec.getLongLE(buffer, offset + ORIG_CLIENT_ORDER_ID_OFFSET);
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
     * side
     *
     * @return the value, or null when the protocol declares none for {@link #sideOptionalRaw()}
     */
    public SideOptional sideOptional() {
        return SideOptional.get(sideOptionalRaw());
    }

    /**
     * side
     *
     * @return the value as it was sent
     */
    public short sideOptionalRaw() {
        return (short) (buffer.getByte(offset + SIDE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * ackType
     *
     * @return the value, or null when the protocol declares none for {@link #ackTypeRaw()}
     */
    public AckType ackType() {
        return AckType.get(ackTypeRaw());
    }

    /**
     * ackType
     *
     * @return the value as it was sent
     */
    public short ackTypeRaw() {
        return (short) (buffer.getByte(offset + ACK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * ackPhase
     *
     * @return the value, or null when the protocol declares none for {@link #ackPhaseRaw()}
     */
    public AckPhase ackPhase() {
        return AckPhase.get(ackPhaseRaw());
    }

    /**
     * ackPhase
     *
     * @return the value as it was sent
     */
    public short ackPhaseRaw() {
        return (short) (buffer.getByte(offset + ACK_PHASE_OFFSET) & 0xFF);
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
     * orderPriority
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderPriority() {
        return Codec.getLongLE(buffer, offset + ORDER_PRIORITY_OFFSET);
    }

    /**
     * orderPx
     *
     * @return the value
     */
    public long orderPxOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_PX_OPTIONAL_OFFSET);
    }

    /**
     * orderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQtyOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OPTIONAL_OFFSET);
    }

    /**
     * AckQualifiers_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte ackQualifiers() {
        return buffer.getByte(offset + ACK_QUALIFIERS_OFFSET);
    }

    /**
     * DarkIndicator
     *
     * @return bit 0 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersDarkIndicator() {
        return (ackQualifiers() & 1L) != 0L;
    }

    /**
     * QueueIndicator
     *
     * @return bit 1 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersQueueIndicator() {
        return ((ackQualifiers() >>> 1) & 1L) != 0L;
    }

    /**
     * RequestWithClientOrderID
     *
     * @return bit 2 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersRequestWithClientOrderId() {
        return ((ackQualifiers() >>> 2) & 1L) != 0L;
    }

    /**
     * UseOfCrossPartition
     *
     * @return bit 3 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersUseOfCrossPartition() {
        return ((ackQualifiers() >>> 3) & 1L) != 0L;
    }

    /**
     * Internal1
     *
     * @return bit 4 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersInternal1() {
        return ((ackQualifiers() >>> 4) & 1L) != 0L;
    }

    /**
     * Internal2
     *
     * @return bit 5 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersInternal2() {
        return ((ackQualifiers() >>> 5) & 1L) != 0L;
    }

    /**
     * ExecutionUponEntryFlagEnabled
     *
     * @return bit 6 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersExecutionUponEntryFlagEnabled() {
        return ((ackQualifiers() >>> 6) & 1L) != 0L;
    }

    /**
     * ExecutedUponEntryFlag
     *
     * @return bit 7 of {@link #ackQualifiers()}
     */
    public boolean ackQualifiersExecutedUponEntryFlag() {
        return ((ackQualifiers() >>> 7) & 1L) != 0L;
    }

    /**
     * orderTolerablePrice
     *
     * @return the value
     */
    public long orderTolerablePrice() {
        return Codec.getLongLE(buffer, offset + ORDER_TOLERABLE_PRICE_OFFSET);
    }

    /**
     * OrderQualifiersExtension_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short orderQualifiersExtension() {
        return Codec.getShortLE(buffer, offset + ORDER_QUALIFIERS_EXTENSION_OFFSET);
    }

    /**
     * PLPQueued
     *
     * @return bit 0 of {@link #orderQualifiersExtension()}
     */
    public boolean orderQualifiersExtensionPlpQueued() {
        return (orderQualifiersExtension() & 1L) != 0L;
    }

    /**
     * 15 reserved bits
     *
     * @return bits 1 through 15 of {@link #orderQualifiersExtension()}
     */
    public int orderQualifiersExtensionReserved2To() {
        return (int) ((orderQualifiersExtension() >>> 1) & 0x7FFFL);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short mifidFieldsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + MIFID_FIELDS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short mifidFieldsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + MIFID_FIELDS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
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
        builder.append(", firmId=").append(firmId());
        builder.append(", sendingTimeOptional=").append(sendingTimeOptional());
        builder.append(", oegInFromMember=").append(oegInFromMember());
        builder.append(", oegOutTimeToMe=").append(oegOutTimeToMe());
        builder.append(", bookIn=").append(bookIn());
        builder.append(", bookOutTimeOptional=").append(bookOutTimeOptional());
        builder.append(", oegInFromMeOptional=").append(oegInFromMeOptional());
        builder.append(", oegOutToMemberOptional=").append(oegOutToMemberOptional());
        builder.append(", clientOrderIdOptional=").append(clientOrderIdOptional());
        builder.append(", origClientOrderId=").append(origClientOrderId());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        SideOptional sideOptional = sideOptional();
        if (sideOptional == null) {
            builder.append(", sideOptional=").append(sideOptionalRaw());
        }
        else {
            builder.append(", sideOptional=").append(sideOptional.name());
        }
        AckType ackType = ackType();
        if (ackType == null) {
            builder.append(", ackType=").append(ackTypeRaw());
        }
        else {
            builder.append(", ackType=").append(ackType.name());
        }
        AckPhase ackPhase = ackPhase();
        if (ackPhase == null) {
            builder.append(", ackPhase=").append(ackPhaseRaw());
        }
        else {
            builder.append(", ackPhase=").append(ackPhase.name());
        }
        builder.append(", orderIdOptional=").append(Long.toUnsignedString(orderIdOptional()));
        builder.append(", orderPriority=").append(Long.toUnsignedString(orderPriority()));
        builder.append(", orderPxOptional=").append(orderPxOptional());
        builder.append(", orderQtyOptional=").append(Long.toUnsignedString(orderQtyOptional()));
        builder.append(", ackQualifiers=").append(ackQualifiers());
        builder.append(", orderTolerablePrice=").append(orderTolerablePrice());
        builder.append(", orderQualifiersExtension=").append(orderQualifiersExtension());
        builder.append(", mifidFieldsGroupsBlockLengthShort=").append(mifidFieldsGroupsBlockLengthShort());
        builder.append(", mifidFieldsGroupsNumInGroup=").append(mifidFieldsGroupsNumInGroup());
        builder.append(", mifidFieldsGroup=[");
        MifidFieldsGroupList entries = mifidFieldsGroup();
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
