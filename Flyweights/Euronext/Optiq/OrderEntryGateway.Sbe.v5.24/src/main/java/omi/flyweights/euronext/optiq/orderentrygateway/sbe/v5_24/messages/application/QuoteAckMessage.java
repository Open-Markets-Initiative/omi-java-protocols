package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.enums.AccountType;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.enums.LpRole;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.groups.QuoteAcksGroupEntry;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.groups.QuoteAcksGroupList;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.types.DecodeException;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.types.Message;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_24.types.TextView;

/**
 * Represents the QuoteAckMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * QuoteAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class QuoteAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Quote Ack Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 85;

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
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 68;

    /**
     * Where {@link #accountType()} starts, from the message's start.
     */
    public static final int ACCOUNT_TYPE_OFFSET = 76;

    /**
     * Where {@link #lpRole()} starts, from the message's start.
     */
    public static final int LP_ROLE_OFFSET = 77;

    /**
     * Where {@link #executionWithinFirmShortCodeOptional()} starts, from the message's start.
     */
    public static final int EXECUTION_WITHIN_FIRM_SHORT_CODE_OPTIONAL_OFFSET = 78;

    /**
     * Where {@link #ackQualifiersOptional()} starts, from the message's start.
     */
    public static final int ACK_QUALIFIERS_OPTIONAL_OFFSET = 82;

    /**
     * Where {@link #quoteAcksGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int QUOTE_ACKS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 83;

    /**
     * Where {@link #quoteAcksGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int QUOTE_ACKS_GROUPS_NUM_IN_GROUP_OFFSET = 84;

    /**
     * Where {@link #quoteAcksGroup()} starts, from the message's start.
     */
    public static final int QUOTE_ACKS_GROUP_OFFSET = 85;

    private final TextView firmIdView = new TextView(8, (byte) '\u0000', false, true);

    private final QuoteAcksGroupList quoteAcksGroupList = new QuoteAcksGroupList();

    private int quoteAcksGroupStart;

    private int quoteAcksGroupCount;

    private int quoteAcksGroupStride;

    private int quoteAcksGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public QuoteAckMessage() {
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

        at = QUOTE_ACKS_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = quoteAcksGroupsNumInGroup();
        stride = quoteAcksGroupsBlockLengthShort();
        if (stride < QuoteAcksGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("Quote Ack Message states its Quote Acks Group entries are " + stride + " bytes, fewer than the " + QuoteAcksGroupEntry.BYTE_LENGTH + " this library reads");
        }
        quoteAcksGroupStart = (int) at;
        quoteAcksGroupCount = (int) count;
        quoteAcksGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quoteAcksGroupEnd = (int) at;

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
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * accountType
     *
     * @return the value, or null when the protocol declares none for {@link #accountTypeRaw()}
     */
    public AccountType accountType() {
        return AccountType.get(accountTypeRaw());
    }

    /**
     * accountType
     *
     * @return the value as it was sent
     */
    public short accountTypeRaw() {
        return (short) (buffer.getByte(offset + ACCOUNT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * lPRole
     *
     * @return the value, or null when the protocol declares none for {@link #lpRoleRaw()}
     */
    public LpRole lpRole() {
        return LpRole.get(lpRoleRaw());
    }

    /**
     * lPRole
     *
     * @return the value as it was sent
     */
    public short lpRoleRaw() {
        return (short) (buffer.getByte(offset + LP_ROLE_OFFSET) & 0xFF);
    }

    /**
     * executionWithinFirmShortCode
     *
     * @return the value
     */
    public int executionWithinFirmShortCodeOptional() {
        return Codec.getIntLE(buffer, offset + EXECUTION_WITHIN_FIRM_SHORT_CODE_OPTIONAL_OFFSET);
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
     * blockLength
     *
     * @return the value
     */
    public short quoteAcksGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + QUOTE_ACKS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short quoteAcksGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + QUOTE_ACKS_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * QuoteAcks
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteAcksGroupsNumInGroup()} counts
     */
    public QuoteAcksGroupList quoteAcksGroup() {
        return quoteAcksGroupList.wrap(buffer, offset + quoteAcksGroupStart, quoteAcksGroupCount, quoteAcksGroupStride);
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
        builder.append(", clientOrderId=").append(clientOrderId());
        AccountType accountType = accountType();
        if (accountType == null) {
            builder.append(", accountType=").append(accountTypeRaw());
        }
        else {
            builder.append(", accountType=").append(accountType.name());
        }
        LpRole lpRole = lpRole();
        if (lpRole == null) {
            builder.append(", lpRole=").append(lpRoleRaw());
        }
        else {
            builder.append(", lpRole=").append(lpRole.name());
        }
        builder.append(", executionWithinFirmShortCodeOptional=").append(executionWithinFirmShortCodeOptional());
        builder.append(", ackQualifiersOptional=").append(ackQualifiersOptional());
        builder.append(", quoteAcksGroupsBlockLengthShort=").append(quoteAcksGroupsBlockLengthShort());
        builder.append(", quoteAcksGroupsNumInGroup=").append(quoteAcksGroupsNumInGroup());
        builder.append(", quoteAcksGroup=[");
        QuoteAcksGroupList entries = quoteAcksGroup();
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
