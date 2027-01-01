package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.messages.application;

import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.CancelInsteadOfSlideOptional;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.enums.TimeInForce;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.groups.QuoteUpdatesGroupEntry;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.groups.QuoteUpdatesGroupList;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Codec;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.DecodeException;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Flyweight;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.Message;
import omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_03.types.TextView;

/**
 * Represents the NewBulkQuoteMessage message from the BinaryOrderEntry protocol.
 *
 * <p>
 * NewBulkQuoteMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewBulkQuoteMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Bulk Quote Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 33;

    /**
     * Where {@link #marketParticipantIdOptional()} starts, from the message's start.
     */
    public static final int MARKET_PARTICIPANT_ID_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #customGroupIdOptional()} starts, from the message's start.
     */
    public static final int CUSTOM_GROUP_ID_OPTIONAL_OFFSET = 4;

    /**
     * Where {@link #clOrdId()} starts, from the message's start.
     */
    public static final int CL_ORD_ID_OFFSET = 6;

    /**
     * Where {@link #clearingAccountOptional()} starts, from the message's start.
     */
    public static final int CLEARING_ACCOUNT_OPTIONAL_OFFSET = 14;

    /**
     * Where {@link #cancelInsteadOfSlideOptional()} starts, from the message's start.
     */
    public static final int CANCEL_INSTEAD_OF_SLIDE_OPTIONAL_OFFSET = 18;

    /**
     * Where {@link #sendTime()} starts, from the message's start.
     */
    public static final int SEND_TIME_OFFSET = 19;

    /**
     * Where {@link #aiq()} starts, from the message's start.
     */
    public static final int AIQ_OFFSET = 27;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 30;

    /**
     * Where {@link #quoteUpdatesGroupsBlockLengthShort()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET = 31;

    /**
     * Where {@link #quoteUpdatesGroupsNumInGroup()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATES_GROUPS_NUM_IN_GROUP_OFFSET = 32;

    /**
     * Where {@link #quoteUpdatesGroup()} starts, from the message's start.
     */
    public static final int QUOTE_UPDATES_GROUP_OFFSET = 33;

    private final TextView marketParticipantIdOptionalView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView clearingAccountOptionalView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView aiqView = new TextView(3, (byte) '\u0000', false, true);

    private final QuoteUpdatesGroupList quoteUpdatesGroupList = new QuoteUpdatesGroupList();

    private int quoteUpdatesGroupStart;

    private int quoteUpdatesGroupCount;

    private int quoteUpdatesGroupStride;

    private int quoteUpdatesGroupEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewBulkQuoteMessage() {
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

        at = QUOTE_UPDATES_GROUP_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = quoteUpdatesGroupsNumInGroup();
        stride = quoteUpdatesGroupsBlockLengthShort();
        if (stride < QuoteUpdatesGroupEntry.BYTE_LENGTH) {
            throw new DecodeException("New Bulk Quote Message states its Quote Updates Group entries are " + stride + " bytes, fewer than the " + QuoteUpdatesGroupEntry.BYTE_LENGTH + " this library reads");
        }
        quoteUpdatesGroupStart = (int) at;
        quoteUpdatesGroupCount = (int) count;
        quoteUpdatesGroupStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        quoteUpdatesGroupEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * marketParticipantId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketParticipantIdOptional() {
        return marketParticipantIdOptionalView.wrap(buffer, offset + MARKET_PARTICIPANT_ID_OPTIONAL_OFFSET);
    }

    /**
     * marketParticipantId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketParticipantIdOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_PARTICIPANT_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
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
    public TextView clearingAccountOptional() {
        return clearingAccountOptionalView.wrap(buffer, offset + CLEARING_ACCOUNT_OPTIONAL_OFFSET);
    }

    /**
     * clearingAccount
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long clearingAccountOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + CLEARING_ACCOUNT_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * cancelInsteadOfSlide
     *
     * @return the value, or null when the protocol declares none for {@link #cancelInsteadOfSlideOptionalRaw()}
     */
    public CancelInsteadOfSlideOptional cancelInsteadOfSlideOptional() {
        return CancelInsteadOfSlideOptional.get(cancelInsteadOfSlideOptionalRaw());
    }

    /**
     * cancelInsteadOfSlide
     *
     * @return the value as it was sent
     */
    public byte cancelInsteadOfSlideOptionalRaw() {
        return buffer.getByte(offset + CANCEL_INSTEAD_OF_SLIDE_OPTIONAL_OFFSET);
    }

    /**
     * sendTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendTime() {
        return Codec.getLongLE(buffer, offset + SEND_TIME_OFFSET);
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
     * timeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * timeInForce
     *
     * @return the value as it was sent
     */
    public byte timeInForceRaw() {
        return buffer.getByte(offset + TIME_IN_FORCE_OFFSET);
    }

    /**
     * blockLength
     *
     * @return the value
     */
    public short quoteUpdatesGroupsBlockLengthShort() {
        return (short) (buffer.getByte(offset + QUOTE_UPDATES_GROUPS_BLOCK_LENGTH_SHORT_OFFSET) & 0xFF);
    }

    /**
     * numInGroup
     *
     * @return the value
     */
    public short quoteUpdatesGroupsNumInGroup() {
        return (short) (buffer.getByte(offset + QUOTE_UPDATES_GROUPS_NUM_IN_GROUP_OFFSET) & 0xFF);
    }

    /**
     * quoteUpdates
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #quoteUpdatesGroupsNumInGroup()} counts
     */
    public QuoteUpdatesGroupList quoteUpdatesGroup() {
        return quoteUpdatesGroupList.wrap(buffer, offset + quoteUpdatesGroupStart, quoteUpdatesGroupCount, quoteUpdatesGroupStride);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketParticipantIdOptional=").append(marketParticipantIdOptional());
        builder.append(", customGroupIdOptional=").append(customGroupIdOptional());
        builder.append(", clOrdId=").append(Long.toUnsignedString(clOrdId()));
        builder.append(", clearingAccountOptional=").append(clearingAccountOptional());
        CancelInsteadOfSlideOptional cancelInsteadOfSlideOptional = cancelInsteadOfSlideOptional();
        if (cancelInsteadOfSlideOptional == null) {
            builder.append(", cancelInsteadOfSlideOptional=").append(cancelInsteadOfSlideOptionalRaw());
        }
        else {
            builder.append(", cancelInsteadOfSlideOptional=").append(cancelInsteadOfSlideOptional.name());
        }
        builder.append(", sendTime=").append(sendTime());
        builder.append(", aiq=").append(aiq());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        builder.append(", quoteUpdatesGroupsBlockLengthShort=").append(quoteUpdatesGroupsBlockLengthShort());
        builder.append(", quoteUpdatesGroupsNumInGroup=").append(quoteUpdatesGroupsNumInGroup());
        builder.append(", quoteUpdatesGroup=[");
        QuoteUpdatesGroupList entries = quoteUpdatesGroup();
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
