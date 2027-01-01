package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.AccountTypeOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.EmmOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.OptionType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.OrderCategory;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.SideOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.groups.MifidFieldsGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.groups.MifidFieldsGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.TextView;

/**
 * Represents the MassCancelAckMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * MassCancelAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Ack Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 118;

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
     * Where {@link #bookOutTime()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OFFSET = 44;

    /**
     * Where {@link #oegInFromMe()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_ME_OFFSET = 52;

    /**
     * Where {@link #oegOutToMember()} starts, from the message's start.
     */
    public static final int OEG_OUT_TO_MEMBER_OFFSET = 60;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 68;

    /**
     * Where {@link #totalAffectedOrders()} starts, from the message's start.
     */
    public static final int TOTAL_AFFECTED_ORDERS_OFFSET = 76;

    /**
     * Where {@link #symbolIndexOptional()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OPTIONAL_OFFSET = 80;

    /**
     * Where {@link #emmOptional()} starts, from the message's start.
     */
    public static final int EMM_OPTIONAL_OFFSET = 84;

    /**
     * Where {@link #instrumentGroupCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_GROUP_CODE_OFFSET = 85;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 87;

    /**
     * Where {@link #logicalAccessIdOptional()} starts, from the message's start.
     */
    public static final int LOGICAL_ACCESS_ID_OPTIONAL_OFFSET = 88;

    /**
     * Where {@link #oePartitionIdOptional()} starts, from the message's start.
     */
    public static final int OE_PARTITION_ID_OPTIONAL_OFFSET = 92;

    /**
     * Where {@link #contractId()} starts, from the message's start.
     */
    public static final int CONTRACT_ID_OFFSET = 94;

    /**
     * Where {@link #maturity()} starts, from the message's start.
     */
    public static final int MATURITY_OFFSET = 98;

    /**
     * Where {@link #accountTypeOptional()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OPTIONAL_OFFSET = 106;

    /**
     * Where {@link #optionType()} starts, from the message's start.
     */
    public static final int OPTION_TYPE_OFFSET = 107;

    /**
     * Where {@link #orderCategory()} starts, from the message's start.
     */
    public static final int ORDER_CATEGORY_OFFSET = 108;

    /**
     * Where {@link #ackQualifiersOptional()} starts, from the message's start.
     */
    public static final int ACK_QUALIFIERS_OPTIONAL_OFFSET = 109;

    /**
     * Where {@link #targetExecutionWithinFirmShortCode()} starts, from the message's start.
     */
    public static final int TARGET_EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET = 110;

    /**
     * Where {@link #behaviourInstruction()} starts, from the message's start.
     */
    public static final int BEHAVIOUR_INSTRUCTION_OFFSET = 114;

    /**
     * Where {@link #mifidFieldsGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int MIFID_FIELDS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 116;

    /**
     * Where {@link #mifidFieldsGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int MIFID_FIELDS_GROUPS_NUM_IN_GROUP_OFFSET = 117;

    /**
     * Where {@link #mifidFieldsGroup()} starts, from the message's start.
     */
    public static final int MIFID_FIELDS_GROUP_OFFSET = 118;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView instrumentGroupCodeView = new TextView(2, (byte) '\u0000', false, true);

    private final TextView maturityView = new TextView(8, (byte) '\u0000', false, true);

    private final MifidFieldsGroupList mifidFieldsGroupList = new MifidFieldsGroupList();

    private int mifidFieldsGroupStart;

    private int mifidFieldsGroupCount;

    private int mifidFieldsGroupStride;

    private int mifidFieldsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelAckMessage() {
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
            throw new DecodeException("Mass Cancel Ack Message states its Mifid Fields Group entries are " + stride + " bytes, fewer than the " + MifidFieldsGroupEntry.BYTE_LENGTH + " this library reads");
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
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * totalAffectedOrders
     *
     * @return the value
     */
    public int totalAffectedOrders() {
        return Codec.getIntLE(buffer, offset + TOTAL_AFFECTED_ORDERS_OFFSET);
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
     * instrumentGroupCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentGroupCode() {
        return instrumentGroupCodeView.wrap(buffer, offset + INSTRUMENT_GROUP_CODE_OFFSET);
    }

    /**
     * instrumentGroupCode
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long instrumentGroupCodeRaw() {
        return (Codec.getShortBE(buffer, offset + INSTRUMENT_GROUP_CODE_OFFSET) & 0xFFFFL);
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
     * logicalAccessID
     *
     * @return the value
     */
    public long logicalAccessIdOptional() {
        return Codec.getIntLE(buffer, offset + LOGICAL_ACCESS_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * oEPartitionID
     *
     * @return the value
     */
    public int oePartitionIdOptional() {
        return Codec.getShortLE(buffer, offset + OE_PARTITION_ID_OPTIONAL_OFFSET) & 0xFFFF;
    }

    /**
     * contractID
     *
     * @return the value
     */
    public long contractId() {
        return Codec.getIntLE(buffer, offset + CONTRACT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * maturity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView maturity() {
        return maturityView.wrap(buffer, offset + MATURITY_OFFSET);
    }

    /**
     * maturity
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long maturityRaw() {
        return Codec.getLongBE(buffer, offset + MATURITY_OFFSET);
    }

    /**
     * accountType
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeOptionalRaw()}
     */
    public AccountTypeOptional accountTypeOptional() {
        return AccountTypeOptional.get(accountTypeOptionalRaw());
    }

    /**
     * accountType
     *
     * @return the value as it was sent
     */
    public short accountTypeOptionalRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * optionType
     *
     * @return the value, or null when the protocol declares none for {@link #optionTypeRaw()}
     */
    public OptionType optionType() {
        return OptionType.get(optionTypeRaw());
    }

    /**
     * optionType
     *
     * @return the value as it was sent
     */
    public short optionTypeRaw() {
        return (short) (buffer.getByte(offset + OPTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * orderCategory
     *
     * @return the value, or null when the protocol declares none for {@link #orderCategoryRaw()}
     */
    public OrderCategory orderCategory() {
        return OrderCategory.get(orderCategoryRaw());
    }

    /**
     * orderCategory
     *
     * @return the value as it was sent
     */
    public short orderCategoryRaw() {
        return (short) (buffer.getByte(offset + ORDER_CATEGORY_OFFSET) & 0xFF);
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
     * targetExecutionWithinFirmShortCode
     *
     * @return the value
     */
    public int targetExecutionWithinFirmShortCode() {
        return Codec.getIntLE(buffer, offset + TARGET_EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * BehaviourInstruction_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short behaviourInstruction() {
        return Codec.getShortLE(buffer, offset + BEHAVIOUR_INSTRUCTION_OFFSET);
    }

    /**
     * DisableIndividualNotifications
     *
     * @return bit 0 of {@link #behaviourInstruction()}
     */
    public boolean behaviourInstructionDisableIndividualNotifications() {
        return (behaviourInstruction() & 1L) != 0L;
    }

    /**
     * 15 reserved bits
     *
     * @return bits 1 through 15 of {@link #behaviourInstruction()}
     */
    public int behaviourInstructionReserved2To() {
        return (int) ((behaviourInstruction() >>> 1) & 0x7FFFL);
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
        builder.append(", bookOutTime=").append(bookOutTime());
        builder.append(", oegInFromMe=").append(oegInFromMe());
        builder.append(", oegOutToMember=").append(oegOutToMember());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", totalAffectedOrders=").append(totalAffectedOrders());
        builder.append(", symbolIndexOptional=").append(symbolIndexOptional());
        EmmOptional emmOptional = emmOptional();
        if (emmOptional == null) {
            builder.append(", emmOptional=").append(emmOptionalRaw());
        }
        else {
            builder.append(", emmOptional=").append(emmOptional.name());
        }
        builder.append(", instrumentGroupCode=").append(instrumentGroupCode());
        SideOptional sideOptional = sideOptional();
        if (sideOptional == null) {
            builder.append(", sideOptional=").append(sideOptionalRaw());
        }
        else {
            builder.append(", sideOptional=").append(sideOptional.name());
        }
        builder.append(", logicalAccessIdOptional=").append(logicalAccessIdOptional());
        builder.append(", oePartitionIdOptional=").append(oePartitionIdOptional());
        builder.append(", contractId=").append(contractId());
        builder.append(", maturity=").append(maturity());
        AccountTypeOptional accountTypeOptional = accountTypeOptional();
        if (accountTypeOptional == null) {
            builder.append(", accountTypeOptional=").append(accountTypeOptionalRaw());
        }
        else {
            builder.append(", accountTypeOptional=").append(accountTypeOptional.name());
        }
        OptionType optionType = optionType();
        if (optionType == null) {
            builder.append(", optionType=").append(optionTypeRaw());
        }
        else {
            builder.append(", optionType=").append(optionType.name());
        }
        OrderCategory orderCategory = orderCategory();
        if (orderCategory == null) {
            builder.append(", orderCategory=").append(orderCategoryRaw());
        }
        else {
            builder.append(", orderCategory=").append(orderCategory.name());
        }
        builder.append(", ackQualifiersOptional=").append(ackQualifiersOptional());
        builder.append(", targetExecutionWithinFirmShortCode=").append(targetExecutionWithinFirmShortCode());
        builder.append(", behaviourInstruction=").append(behaviourInstruction());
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
