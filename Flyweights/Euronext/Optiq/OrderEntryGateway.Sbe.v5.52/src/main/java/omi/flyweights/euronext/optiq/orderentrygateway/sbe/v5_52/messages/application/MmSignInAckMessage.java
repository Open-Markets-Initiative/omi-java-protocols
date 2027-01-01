package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_52.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_52.enums.ClearingInstruction;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_52.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_52.enums.TechnicalOrigin;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_52.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_52.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_52.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_52.types.TextView;

/**
 * Represents the MmSignInAckMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * MMSignInAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MmSignInAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mm Sign In Ack Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 150;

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
     * Where {@link #logicalAccessId()} starts, from the message's start.
     */
    public static final int LOGICAL_ACCESS_ID_OFFSET = 68;

    /**
     * Where {@link #oePartitionId()} starts, from the message's start.
     */
    public static final int OE_PARTITION_ID_OFFSET = 72;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 74;

    /**
     * Where {@link #symbolIndex()} starts, from the message's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 82;

    /**
     * Where {@link #emm()} starts, from the message's start.
     */
    public static final int EMM_OFFSET = 86;

    /**
     * Where {@link #executionWithinFirmShortCode()} starts, from the message's start.
     */
    public static final int EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET = 87;

    /**
     * Where {@link #clearingFirmId()} starts, from the message's start.
     */
    public static final int CLEARING_FIRM_ID_OFFSET = 91;

    /**
     * Where {@link #accountNumber()} starts, from the message's start.
     */
    public static final int ACCOUNT_NUMBER_OFFSET = 99;

    /**
     * Where {@link #technicalOrigin()} starts, from the message's start.
     */
    public static final int TECHNICAL_ORIGIN_OFFSET = 111;

    /**
     * Where {@link #openClose()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_OFFSET = 112;

    /**
     * Where {@link #clearingInstruction()} starts, from the message's start.
     */
    public static final int CLEARING_INSTRUCTION_OFFSET = 114;

    /**
     * Where {@link #freeText()} starts, from the message's start.
     */
    public static final int FREE_TEXT_OFFSET = 116;

    /**
     * Where {@link #longClientId()} starts, from the message's start.
     */
    public static final int LONG_CLIENT_ID_OFFSET = 134;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView clearingFirmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final TextView accountNumberView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView freeTextView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView longClientIdView = new TextView(16, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MmSignInAckMessage() {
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
     * logicalAccessID
     *
     * @return the value
     */
    public long logicalAccessId() {
        return Codec.getIntLE(buffer, offset + LOGICAL_ACCESS_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * oEPartitionID
     *
     * @return the value
     */
    public int oePartitionId() {
        return Codec.getShortLE(buffer, offset + OE_PARTITION_ID_OFFSET) & 0xFFFF;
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
     * executionWithinFirmShortCode
     *
     * @return the value
     */
    public int executionWithinFirmShortCode() {
        return Codec.getIntLE(buffer, offset + EXECUTION_WITHIN_FIRM_SHORT_CODE_OFFSET);
    }

    /**
     * clearingFirmID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingFirmId() {
        return clearingFirmIdView.wrap(buffer, offset + CLEARING_FIRM_ID_OFFSET);
    }

    /**
     * clearingFirmID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingFirmIdRaw() {
        return Codec.getLongBE(buffer, offset + CLEARING_FIRM_ID_OFFSET);
    }

    /**
     * accountNumber
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView accountNumber() {
        return accountNumberView.wrap(buffer, offset + ACCOUNT_NUMBER_OFFSET);
    }

    /**
     * technicalOrigin
     *
     * @return the value, or null when the protocol declares none for {@link #technicalOriginRaw()}
     */
    public TechnicalOrigin technicalOrigin() {
        return TechnicalOrigin.get(technicalOriginRaw());
    }

    /**
     * technicalOrigin
     *
     * @return the value as it was sent
     */
    public short technicalOriginRaw() {
        return (short) (buffer.getByte(offset + TECHNICAL_ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * OpenClose_set bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short openClose() {
        return Codec.getShortLE(buffer, offset + OPEN_CLOSE_OFFSET);
    }

    /**
     * FieldActivelyUsed
     *
     * @return bit 0 of {@link #openClose()}
     */
    public boolean openCloseFieldActivelyUsed() {
        return (openClose() & 1L) != 0L;
    }

    /**
     * Leg1
     *
     * @return bit 1 of {@link #openClose()}
     */
    public boolean openCloseLeg1() {
        return ((openClose() >>> 1) & 1L) != 0L;
    }

    /**
     * Leg2
     *
     * @return bit 2 of {@link #openClose()}
     */
    public boolean openCloseLeg2() {
        return ((openClose() >>> 2) & 1L) != 0L;
    }

    /**
     * Leg3
     *
     * @return bit 3 of {@link #openClose()}
     */
    public boolean openCloseLeg3() {
        return ((openClose() >>> 3) & 1L) != 0L;
    }

    /**
     * Leg4
     *
     * @return bit 4 of {@link #openClose()}
     */
    public boolean openCloseLeg4() {
        return ((openClose() >>> 4) & 1L) != 0L;
    }

    /**
     * Leg5
     *
     * @return bit 5 of {@link #openClose()}
     */
    public boolean openCloseLeg5() {
        return ((openClose() >>> 5) & 1L) != 0L;
    }

    /**
     * Leg6
     *
     * @return bit 6 of {@link #openClose()}
     */
    public boolean openCloseLeg6() {
        return ((openClose() >>> 6) & 1L) != 0L;
    }

    /**
     * Leg7
     *
     * @return bit 7 of {@link #openClose()}
     */
    public boolean openCloseLeg7() {
        return ((openClose() >>> 7) & 1L) != 0L;
    }

    /**
     * Leg8
     *
     * @return bit 8 of {@link #openClose()}
     */
    public boolean openCloseLeg8() {
        return ((openClose() >>> 8) & 1L) != 0L;
    }

    /**
     * Leg9
     *
     * @return bit 9 of {@link #openClose()}
     */
    public boolean openCloseLeg9() {
        return ((openClose() >>> 9) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 10 through 15 of {@link #openClose()}
     */
    public int openCloseReserved11To() {
        return (int) ((openClose() >>> 10) & 0x3FL);
    }

    /**
     * clearingInstruction
     *
     * @return the value, or null when the protocol declares none for {@link #clearingInstructionRaw()}
     */
    public ClearingInstruction clearingInstruction() {
        return ClearingInstruction.get(clearingInstructionRaw());
    }

    /**
     * clearingInstruction
     *
     * @return the value as it was sent
     */
    public int clearingInstructionRaw() {
        return Codec.getShortLE(buffer, offset + CLEARING_INSTRUCTION_OFFSET) & 0xFFFF;
    }

    /**
     * freeText
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView freeText() {
        return freeTextView.wrap(buffer, offset + FREE_TEXT_OFFSET);
    }

    /**
     * longClientID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView longClientId() {
        return longClientIdView.wrap(buffer, offset + LONG_CLIENT_ID_OFFSET);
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
        builder.append(", logicalAccessId=").append(logicalAccessId());
        builder.append(", oePartitionId=").append(oePartitionId());
        builder.append(", clientOrderId=").append(clientOrderId());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        builder.append(", executionWithinFirmShortCode=").append(executionWithinFirmShortCode());
        builder.append(", clearingFirmId=").append(clearingFirmId());
        builder.append(", accountNumber=").append(accountNumber());
        TechnicalOrigin technicalOrigin = technicalOrigin();
        if (technicalOrigin == null) {
            builder.append(", technicalOrigin=").append(technicalOriginRaw());
        }
        else {
            builder.append(", technicalOrigin=").append(technicalOrigin.name());
        }
        builder.append(", openClose=").append(openClose());
        ClearingInstruction clearingInstruction = clearingInstruction();
        if (clearingInstruction == null) {
            builder.append(", clearingInstruction=").append(clearingInstructionRaw());
        }
        else {
            builder.append(", clearingInstruction=").append(clearingInstruction.name());
        }
        builder.append(", freeText=").append(freeText());
        builder.append(", longClientId=").append(longClientId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
