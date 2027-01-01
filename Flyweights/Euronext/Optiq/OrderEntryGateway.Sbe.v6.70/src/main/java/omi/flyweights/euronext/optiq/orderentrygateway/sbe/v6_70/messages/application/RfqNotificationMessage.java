package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.AccountTypeOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.RfqUpdateType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.enums.SideOptional;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_70.types.TextView;

/**
 * Represents the RfqNotificationMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * RFQNotificationMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RfqNotificationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rfq Notification Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 96;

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
     * Where {@link #bookOutTimeOptional()} starts, from the message's start.
     */
    public static final int BOOK_OUT_TIME_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #oegInFromMeOptional()} starts, from the message's start.
     */
    public static final int OEG_IN_FROM_ME_OPTIONAL_OFFSET = 28;

    /**
     * Where {@link #oegOutToMemberOptional()} starts, from the message's start.
     */
    public static final int OEG_OUT_TO_MEMBER_OPTIONAL_OFFSET = 36;

    /**
     * Where {@link #quoteReqId()} starts, from the message's start.
     */
    public static final int QUOTE_REQ_ID_OFFSET = 44;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 52;

    /**
     * Where {@link #counterpartFirmId()} starts, from the message's start.
     */
    public static final int COUNTERPART_FIRM_ID_OFFSET = 60;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 68;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 72;

    /**
     * Where {@link #rfqUpdateType()} starts, from the message's start.
     */
    public static final int RFQ_UPDATE_TYPE_OFFSET = 73;

    /**
     * Where {@link #sideOptional()} starts, from the message's start.
     */
    public static final int SIDE_OPTIONAL_OFFSET = 74;

    /**
     * Where {@link #endClient()} starts, from the message's start.
     */
    public static final int END_CLIENT_OFFSET = 75;

    /**
     * Where {@link #darkExecutionInstruction()} starts, from the message's start.
     */
    public static final int DARK_EXECUTION_INSTRUCTION_OFFSET = 86;

    /**
     * Where {@link #minOrderQty()} starts, from the message's start.
     */
    public static final int MIN_ORDER_QTY_OFFSET = 87;

    /**
     * Where {@link #accountTypeOptional()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OPTIONAL_OFFSET = 95;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView counterpartFirmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView endClientView = new TextView(11, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RfqNotificationMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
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
     * quoteReqID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteReqId() {
        return Codec.getLongLE(buffer, offset + QUOTE_REQ_ID_OFFSET);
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
     * counterpartFirmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterpartFirmId() {
        return counterpartFirmIdView.wrap(buffer, offset + COUNTERPART_FIRM_ID_OFFSET);
    }

    /**
     * counterpartFirmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long counterpartFirmIdRaw() {
        return Codec.getLongBE(buffer, offset + COUNTERPART_FIRM_ID_OFFSET);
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
     * rFQUpdateType
     *
     * @return the value, or null when the protocol declares none for {@link #rfqUpdateTypeRaw()}
     */
    public RfqUpdateType rfqUpdateType() {
        return RfqUpdateType.get(rfqUpdateTypeRaw());
    }

    /**
     * rFQUpdateType
     *
     * @return the value as it was sent
     */
    public short rfqUpdateTypeRaw() {
        return (short) (buffer.getByte(offset + RFQ_UPDATE_TYPE_OFFSET) & 0xFF);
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
     * minOrderQty
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long minOrderQty() {
        return Codec.getLongLE(buffer, offset + MIN_ORDER_QTY_OFFSET);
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("msgSeqNum=").append(msgSeqNum());
        builder.append(", firmId=").append(firmId());
        builder.append(", bookIn=").append(bookIn());
        builder.append(", bookOutTimeOptional=").append(bookOutTimeOptional());
        builder.append(", oegInFromMeOptional=").append(oegInFromMeOptional());
        builder.append(", oegOutToMemberOptional=").append(oegOutToMemberOptional());
        builder.append(", quoteReqId=").append(Long.toUnsignedString(quoteReqId()));
        builder.append(", orderQty=").append(Long.toUnsignedString(orderQty()));
        builder.append(", counterpartFirmId=").append(counterpartFirmId());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        RfqUpdateType rfqUpdateType = rfqUpdateType();
        if (rfqUpdateType == null) {
            builder.append(", rfqUpdateType=").append(rfqUpdateTypeRaw());
        }
        else {
            builder.append(", rfqUpdateType=").append(rfqUpdateType.name());
        }
        SideOptional sideOptional = sideOptional();
        if (sideOptional == null) {
            builder.append(", sideOptional=").append(sideOptionalRaw());
        }
        else {
            builder.append(", sideOptional=").append(sideOptional.name());
        }
        builder.append(", endClient=").append(endClient());
        builder.append(", darkExecutionInstruction=").append(darkExecutionInstruction());
        builder.append(", minOrderQty=").append(Long.toUnsignedString(minOrderQty()));
        AccountTypeOptional accountTypeOptional = accountTypeOptional();
        if (accountTypeOptional == null) {
            builder.append(", accountTypeOptional=").append(accountTypeOptionalRaw());
        }
        else {
            builder.append(", accountTypeOptional=").append(accountTypeOptional.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
