package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.ThrottleIndicator;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.groups.QuoteAcksGroupEntry;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.groups.QuoteAcksGroupList;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.DecodeException;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

/**
 * Represents the BulkQuoteAckMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * BulkQuoteAckMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BulkQuoteAckMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bulk Quote Ack Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 32;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 0;

    /**
     * Where {@link #marketParticipantId()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OFFSET = 8;

    /**
     * Where {@link #customGroupIdOptional()} starts, from the message's start.
     */
    public static final int CUSTOM_GROUP_ID_OPTIONAL_OFFSET = 12;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 14;

    /**
     * Where {@link #clearingAccount()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OFFSET = 22;

    /**
     * Where {@link #aiq()} starts, from the message's start.
     */
    public static final int AIQ_OFFSET = 26;

    /**
     * Where {@link #throttleIndicator()} starts, from the message's start.
     */
    public static final int THROTTLE_INDICATOR_OFFSET = 29;

    /**
     * Where {@link #quoteAcksGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int QUOTE_ACKS_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 30;

    /**
     * Where {@link #quoteAcksGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int QUOTE_ACKS_GROUPS_NUM_IN_GROUP_OFFSET = 31;

    /**
     * Where {@link #quoteAcksGroup()} starts, from the message's start.
     */
    public static final int QUOTE_ACKS_GROUP_OFFSET = 32;

    private final TextView marketParticipantIdView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView aiqView = new TextView(3, (byte) '\u0000', false, true);

    private final QuoteAcksGroupList quoteAcksGroupList = new QuoteAcksGroupList();

    private int quoteAcksGroupStart;

    private int quoteAcksGroupCount;

    private int quoteAcksGroupStride;

    private int quoteAcksGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BulkQuoteAckMessage() {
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
            throw new DecodeException("Bulk Quote Ack Message states its Quote Acks Group entries are " + stride + " bytes, fewer than the " + QuoteAcksGroupEntry.BYTE_LENGTH + " this library reads");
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
     * transactTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * marketParticipantId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketParticipantId() {
        return marketParticipantIdView.wrap(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET);
    }

    /**
     * marketParticipantId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantIdRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_PARTICIPANT_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * customGroupId
     *
     * @return the value
     */
    public int customGroupIdOptional() {
        return Codec.getShortLE(buffer, offset + CUSTOM_GROUP_ID_OPTIONAL_OFFSET) & 0xFFFF;
    }

    /**
     * clOrdId
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clOrdId() {
        return Codec.getLongLE(buffer, offset + CL_ORD_ID_OFFSET);
    }

    /**
     * clearingAccount
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clearingAccount() {
        return clearingAccountView.wrap(buffer, offset + CLEARING_ACCOUNT_OFFSET);
    }

    /**
     * clearingAccount
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * aiq
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aiq() {
        return aiqView.wrap(buffer, offset + AIQ_OFFSET);
    }

    /**
     * aiq
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long aiqRaw() {
        return Codec.getUnsigned3BE(buffer, offset + AIQ_OFFSET);
    }

    /**
     * throttleIndicator
     *
     * @return the value, or null when the protocol declares none for {@link #throttleIndicatorRaw()}
     */
    public ThrottleIndicator throttleIndicator() {
        return ThrottleIndicator.get(throttleIndicatorRaw());
    }

    /**
     * throttleIndicator
     *
     * @return the value as it was sent
     */
    public byte throttleIndicatorRaw() {
        return buffer.getByte(offset + THROTTLE_INDICATOR_OFFSET);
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
     * quoteAcks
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
        builder.append("transactTime=").append(transactTime());
        builder.append(", marketParticipantId=").append(marketParticipantId());
        builder.append(", customGroupIdOptional=").append(customGroupIdOptional());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", clearingAccount=").append(clearingAccount());
        builder.append(", aiq=").append(aiq());
        ThrottleIndicator throttleIndicator = throttleIndicator();
        if (throttleIndicator == null) {
            builder.append(", throttleIndicator=").append(throttleIndicatorRaw());
        }
        else {
            builder.append(", throttleIndicator=").append(throttleIndicator.name());
        }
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
