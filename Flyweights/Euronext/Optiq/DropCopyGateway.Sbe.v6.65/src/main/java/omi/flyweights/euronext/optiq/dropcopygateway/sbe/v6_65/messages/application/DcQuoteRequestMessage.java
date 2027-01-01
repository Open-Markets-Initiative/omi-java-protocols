package omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.messages.application;

import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.Emm;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.OrderSideOptional;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.RfqStatus;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.enums.RfqType;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.groups.NonModifiableShortCodesGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.groups.NonModifiableShortCodesGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.groups.RfqOptionalFieldsGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.groups.RfqOptionalFieldsGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.groups.ShortCodesDetailsNonModifiableGroupEntry;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.groups.ShortCodesDetailsNonModifiableGroupList;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.types.Codec;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.types.DecodeException;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.types.Flyweight;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.types.Message;
import omi.flyweights.euronext.optiq.dropcopygateway.sbe.v6_65.types.TextView;

/**
 * Represents the DcQuoteRequestMessage message from the DropCopyGateway protocol.
 *
 * <p>
 * DCQuoteRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcQuoteRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Quote Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 143;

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
     * Where {@link #eventId()} starts, from the message's start.
     */
    public static final int EVENT_ID_OFFSET = 20;

    /**
     * Where {@link #bookIn()} starts, from the message's start.
     */
    public static final int BOOK_IN_OFFSET = 28;

    /**
     * Where {@link #bookOutTime()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OFFSET = 36;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 44;

    /**
     * Where {@link #darkExecutionInstruction()} starts, from the message's start.
     */
    public static final int DARK_EXECUTION_INSTRUCTION_OFFSET = 52;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 53;

    /**
     * Where {@link #endClient()} starts, from the message's start.
     */
    public static final int END_CLIENT_OFFSET = 54;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 65;

    /**
     * Where {@link #firmIdPublication()} starts, from the message's start.
     */
    public static final int FIRM_ID_PUBLICATION_OFFSET = 73;

    /**
     * Where {@link #oeSessionId()} starts, from the message's start.
     */
    public static final int OE_SESSION_ID_OFFSET = 74;

    /**
     * Where {@link #oeginFromMember()} starts, from the message's start.
     */
    public static final int OEGIN_FROM_MEMBER_OFFSET = 82;

    /**
     * Where {@link #oegoutTimeToMe()} starts, from the message's start.
     */
    public static final int OEGOUT_TIME_TO_ME_OFFSET = 90;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 98;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 106;

    /**
     * Where {@link #orderSideOptional()} starts, from the message's start.
     */
    public static final int ORDER_SIDE_OPTIONAL_OFFSET = 114;

    /**
     * Where {@link #rfqStatus()} starts, from the message's start.
     */
    public static final int RFQ_STATUS_OFFSET = 115;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 116;

    /**
     * Where {@link #minOrderQty()} starts, from the message's start.
     */
    public static final int MIN_ORDER_QTY_OFFSET = 120;

    /**
     * Where {@link #sequenceTime()} starts, from the message's start.
     */
    public static final int SEQUENCE_TIME_OFFSET = 128;

    /**
     * Where {@link #rfqType()} starts, from the message's start.
     */
    public static final int RFQ_TYPE_OFFSET = 136;

    /**
     * Where {@link #nonModifiableShortCodesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int NON_MODIFIABLE_SHORT_CODES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 137;

    /**
     * Where {@link #nonModifiableShortCodesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int NON_MODIFIABLE_SHORT_CODES_GROUPS_NUM_IN_GROUP_OFFSET = 138;

    /**
     * Where {@link #nonModifiableShortCodesGroup()} starts, from the message's start.
     */
    public static final int NON_MODIFIABLE_SHORT_CODES_GROUP_OFFSET = 139;

    private final TextView endClientView = new TextView(11, (byte) '\u0000', false, true);

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final NonModifiableShortCodesGroupList nonModifiableShortCodesGroupList = new NonModifiableShortCodesGroupList();

    private final ShortCodesDetailsNonModifiableGroupList shortCodesDetailsNonModifiableGroupList = new ShortCodesDetailsNonModifiableGroupList();

    private final RfqOptionalFieldsGroupList rfqOptionalFieldsGroupList = new RfqOptionalFieldsGroupList();

    private int nonModifiableShortCodesGroupStart;

    private int nonModifiableShortCodesGroupCount;

    private int nonModifiableShortCodesGroupStride;

    private int nonModifiableShortCodesGroupEnd;

    private int shortCodesDetailsNonModifiableGroupStart;

    private int shortCodesDetailsNonModifiableGroupCount;

    private int shortCodesDetailsNonModifiableGroupStride;

    private int shortCodesDetailsNonModifiableGroupEnd;

    private int rfqOptionalFieldsGroupStart;

    private int rfqOptionalFieldsGroupCount;

    private int rfqOptionalFieldsGroupStride;

    private int rfqOptionalFieldsGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcQuoteRequestMessage() {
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

        at = NON_MODIFIABLE_SHORT_CODES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = nonModifiableShortCodesGroupsNumInGroup();
        stride = nonModifiableShortCodesGroupsBlockLengthShort();
        if (stride < NonModifiableShortCodesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Dc Quote Request Message states its Non Modifiable Short Codes Group entries are " + stride + " bytes, fewer than the " + NonModifiableShortCodesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        nonModifiableShortCodesGroupStart = (int) at;
        nonModifiableShortCodesGroupCount = (int) count;
        nonModifiableShortCodesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        nonModifiableShortCodesGroupEnd = (int) at;

        at = nonModifiableShortCodesGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = shortCodesDetailsNonModifiableGroupsNumInGroup();
        stride = shortCodesDetailsNonModifiableGroupsBlockLengthShort();
        if (stride < ShortCodesDetailsNonModifiableGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Dc Quote Request Message states its Short Codes Details Non Modifiable Group entries are " + stride + " bytes, fewer than the " + ShortCodesDetailsNonModifiableGroupEntry.BYTE_LENGTH + " this library reads");
        }
        shortCodesDetailsNonModifiableGroupStart = (int) at;
        shortCodesDetailsNonModifiableGroupCount = (int) count;
        shortCodesDetailsNonModifiableGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        shortCodesDetailsNonModifiableGroupEnd = (int) at;

        at = shortCodesDetailsNonModifiableGroupEnd + 2;
        if (end - offset < at) {
            return (int) at;
        }
        count = rfqOptionalFieldsGroupsNumInGroup();
        stride = rfqOptionalFieldsGroupsBlockLengthShort();
        if (stride < RfqOptionalFieldsGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Dc Quote Request Message states its Rfq Optional Fields Group entries are " + stride + " bytes, fewer than the " + RfqOptionalFieldsGroupEntry.BYTE_LENGTH + " this library reads");
        }
        rfqOptionalFieldsGroupStart = (int) at;
        rfqOptionalFieldsGroupCount = (int) count;
        rfqOptionalFieldsGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        rfqOptionalFieldsGroupEnd = (int) at;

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
     * eventId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long eventId() {
        return Codec.getLongLE(buffer, offset + EVENT_ID_OFFSET);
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
     * clientOrderID
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * DarkExecutionInstruction_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte darkExecutionInstruction() {
        return buffer.getByte(offset + DARK_EXECUTION_INSTRUCTION_OFFSET);
    }

    /**
     * DarkIndicator
     *
     * @return bit 0 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDarkIndicator() {
        return (darkExecutionInstruction() & 1L) != 0L;
    }

    /**
     * DeferredTradeIndicator
     *
     * @return bit 1 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDeferredTradeIndicator() {
        return ((darkExecutionInstruction() >>> 1) & 1L) != 0L;
    }

    /**
     * DisplayedOrderInteraction
     *
     * @return bit 2 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDisplayedOrderInteraction() {
        return ((darkExecutionInstruction() >>> 2) & 1L) != 0L;
    }

    /**
     * SweepOrderIndicator
     *
     * @return bit 3 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionSweepOrderIndicator() {
        return ((darkExecutionInstruction() >>> 3) & 1L) != 0L;
    }

    /**
     * MinimumQuantityType
     *
     * @return bit 4 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionMinimumQuantityType() {
        return ((darkExecutionInstruction() >>> 4) & 1L) != 0L;
    }

    /**
     * DarkSTPIndicator
     *
     * @return bit 5 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDarkStpIndicator() {
        return ((darkExecutionInstruction() >>> 5) & 1L) != 0L;
    }

    /**
     * DarkPassiveOrderIndicator
     *
     * @return bit 6 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionDarkPassiveOrderIndicator() {
        return ((darkExecutionInstruction() >>> 6) & 1L) != 0L;
    }

    /**
     * 1 reserved bit
     *
     * @return bit 7 of {@link #darkExecutionInstruction()}
     */
    public boolean darkExecutionInstructionReserved() {
        return ((darkExecutionInstruction() >>> 7) & 1L) != 0L;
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
     * endClient
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView endClient() {
        return endClientView.wrap(buffer, offset + END_CLIENT_OFFSET);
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
     * firmIDPublication
     *
     * @return the value
     */
    public short firmIdPublication() {
        return (short) (buffer.getByte(offset + FIRM_ID_PUBLICATION_OFFSET) & 0xFF);
    }

    /**
     * oESessionID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long oeSessionId() {
        return Codec.getLongLE(buffer, offset + OE_SESSION_ID_OFFSET);
    }

    /**
     * oEGINFromMember
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oeginFromMember() {
        return Codec.getLongLE(buffer, offset + OEGIN_FROM_MEMBER_OFFSET);
    }

    /**
     * oEGOUTTimeToME
     *
     * @return nanoseconds since the Unix epoch
     */
    public long oegoutTimeToMe() {
        return Codec.getLongLE(buffer, offset + OEGOUT_TIME_TO_ME_OFFSET);
    }

    /**
     * orderID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * orderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * orderSide
     *
     * @return the value, or null when the protocol declares none for {@link #orderSideOptionalRaw()}
     */
    public OrderSideOptional orderSideOptional() {
        return OrderSideOptional.get(orderSideOptionalRaw());
    }

    /**
     * orderSide
     *
     * @return the value as it was sent
     */
    public short orderSideOptionalRaw() {
        return (short) (buffer.getByte(offset + ORDER_SIDE_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * rFQStatus
     *
     * @return the value, or null when the protocol declares none for {@link #rfqStatusRaw()}
     */
    public RfqStatus rfqStatus() {
        return RfqStatus.get(rfqStatusRaw());
    }

    /**
     * rFQStatus
     *
     * @return the value as it was sent
     */
    public short rfqStatusRaw() {
        return (short) (buffer.getByte(offset + RFQ_STATUS_OFFSET) & 0xFF);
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
     * minOrderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minOrderQty() {
        return Codec.getLongLE(buffer, offset + MIN_ORDER_QTY_OFFSET);
    }

    /**
     * sequenceTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sequenceTime() {
        return Codec.getLongLE(buffer, offset + SEQUENCE_TIME_OFFSET);
    }

    /**
     * rFQType
     *
     * @return the value, or null when the protocol declares none for {@link #rfqTypeRaw()}
     */
    public RfqType rfqType() {
        return RfqType.get(rfqTypeRaw());
    }

    /**
     * rFQType
     *
     * @return the value as it was sent
     */
    public short rfqTypeRaw() {
        return (short) (buffer.getByte(offset + RFQ_TYPE_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short nonModifiableShortCodesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + NON_MODIFIABLE_SHORT_CODES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short nonModifiableShortCodesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + NON_MODIFIABLE_SHORT_CODES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short shortCodesDetailsNonModifiableGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfShortCodesDetailsNonModifiableGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfShortCodesDetailsNonModifiableGroupsBlockLengthShort() {
        return nonModifiableShortCodesGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short shortCodesDetailsNonModifiableGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfShortCodesDetailsNonModifiableGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfShortCodesDetailsNonModifiableGroupsNumInGroup() {
        return nonModifiableShortCodesGroupEnd + 1;
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short rfqOptionalFieldsGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + offsetOfRfqOptionalFieldsGroupsBlockLengthShort()) & 0xFF);
    }

    private int offsetOfRfqOptionalFieldsGroupsBlockLengthShort() {
        return shortCodesDetailsNonModifiableGroupEnd;
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short rfqOptionalFieldsGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + offsetOfRfqOptionalFieldsGroupsNumInGroup()) & 0xFF);
    }

    private int offsetOfRfqOptionalFieldsGroupsNumInGroup() {
        return shortCodesDetailsNonModifiableGroupEnd + 1;
    }

    /**
     * NonModifiableShortCodes
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #nonModifiableShortCodesGroupsNumInGroup()} counts
     */
    public NonModifiableShortCodesGroupList nonModifiableShortCodesGroup() {
        return nonModifiableShortCodesGroupList.wrap(buffer, offset + nonModifiableShortCodesGroupStart, nonModifiableShortCodesGroupCount, nonModifiableShortCodesGroupStride);
    }

    /**
     * ShortCodesDetailsNonModifiable
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #shortCodesDetailsNonModifiableGroupsNumInGroup()} counts
     */
    public ShortCodesDetailsNonModifiableGroupList shortCodesDetailsNonModifiableGroup() {
        return shortCodesDetailsNonModifiableGroupList.wrap(buffer, offset + shortCodesDetailsNonModifiableGroupStart, shortCodesDetailsNonModifiableGroupCount, shortCodesDetailsNonModifiableGroupStride);
    }

    /**
     * RFQOptionalFields
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #rfqOptionalFieldsGroupsNumInGroup()} counts
     */
    public RfqOptionalFieldsGroupList rfqOptionalFieldsGroup() {
        return rfqOptionalFieldsGroupList.wrap(buffer, offset + rfqOptionalFieldsGroupStart, rfqOptionalFieldsGroupCount, rfqOptionalFieldsGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", produceTime=").append(produceTime());
        builder.append(", consumeTime=").append(consumeTime());
        builder.append(", eventId=").append(Long.toUnsignedString(eventId()));
        builder.append(", bookIn=").append(bookIn());
        builder.append(", bookOutTime=").append(bookOutTime());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", darkExecutionInstruction=").append(darkExecutionInstruction());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", endClient=").append(endClient());
        builder.append(", firmId=").append(firmId());
        builder.append(", firmIdPublication=").append(firmIdPublication());
        builder.append(", oeSessionId=").append(Long.toUnsignedString(oeSessionId()));
        builder.append(", oeginFromMember=").append(oeginFromMember());
        builder.append(", oegoutTimeToMe=").append(oegoutTimeToMe());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", orderQty=").append(Long.toUnsignedString(orderQty()));
        OrderSideOptional orderSideOptional = orderSideOptional();
        if (orderSideOptional == null) {
            builder.append(", orderSideOptional=").append(orderSideOptionalRaw());
        }
        else {
            builder.append(", orderSideOptional=").append(orderSideOptional.name());
        }
        RfqStatus rfqStatus = rfqStatus();
        if (rfqStatus == null) {
            builder.append(", rfqStatus=").append(rfqStatusRaw());
        }
        else {
            builder.append(", rfqStatus=").append(rfqStatus.name());
        }
        builder.append(", symbolIndex=").append(symbolIndex());
        builder.append(", minOrderQty=").append(Long.toUnsignedString(minOrderQty()));
        builder.append(", sequenceTime=").append(sequenceTime());
        RfqType rfqType = rfqType();
        if (rfqType == null) {
            builder.append(", rfqType=").append(rfqTypeRaw());
        }
        else {
            builder.append(", rfqType=").append(rfqType.name());
        }
        builder.append(", nonModifiableShortCodesGroupsBlockLengthShort=").append(nonModifiableShortCodesGroupsBlockLengthShort());
        builder.append(", nonModifiableShortCodesGroupsNumInGroup=").append(nonModifiableShortCodesGroupsNumInGroup());
        builder.append(", shortCodesDetailsNonModifiableGroupsBlockLengthShort=").append(shortCodesDetailsNonModifiableGroupsBlockLengthShort());
        builder.append(", shortCodesDetailsNonModifiableGroupsNumInGroup=").append(shortCodesDetailsNonModifiableGroupsNumInGroup());
        builder.append(", rfqOptionalFieldsGroupsBlockLengthShort=").append(rfqOptionalFieldsGroupsBlockLengthShort());
        builder.append(", rfqOptionalFieldsGroupsNumInGroup=").append(rfqOptionalFieldsGroupsNumInGroup());
        builder.append(", nonModifiableShortCodesGroup=[");
        NonModifiableShortCodesGroupList entries = nonModifiableShortCodesGroup();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", shortCodesDetailsNonModifiableGroup=[");
        ShortCodesDetailsNonModifiableGroupList entries1 = shortCodesDetailsNonModifiableGroup();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", rfqOptionalFieldsGroup=[");
        RfqOptionalFieldsGroupList entries2 = rfqOptionalFieldsGroup();
        for (int index = 0; index < entries2.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries2.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
