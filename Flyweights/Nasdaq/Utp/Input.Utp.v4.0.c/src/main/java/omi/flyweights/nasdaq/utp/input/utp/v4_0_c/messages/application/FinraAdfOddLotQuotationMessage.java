package omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.groups.OddLotAskAdfFormAttachmentEntry;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.groups.OddLotAskAdfFormAttachmentList;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.groups.OddLotBidAdfFormAttachmentEntry;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.groups.OddLotBidAdfFormAttachmentList;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Flyweight;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Message;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.TextView;

/**
 * Represents the FinraAdfOddLotQuotationMessage message from the Input protocol.
 *
 * <p>
 * ADF Odd Lot Quotation Message (QH).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FinraAdfOddLotQuotationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Finra Adf Odd Lot Quotation Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 49;

    /**
     * Where {@link #orig()} starts, from the message's start.
     */
    public static final int ORIG_OFFSET = 0;

    /**
     * Where {@link #timestamp1()} starts, from the message's start.
     */
    public static final int TIMESTAMP_1_OFFSET = 2;

    /**
     * Where {@link #feedSequence()} starts, from the message's start.
     */
    public static final int FEED_SEQUENCE_OFFSET = 10;

    /**
     * Where {@link #partToken()} starts, from the message's start.
     */
    public static final int PART_TOKEN_OFFSET = 18;

    /**
     * Where {@link #timestamp2()} starts, from the message's start.
     */
    public static final int TIMESTAMP_2_OFFSET = 26;

    /**
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 34;

    /**
     * Where {@link #olBidLevelCount()} starts, from the message's start.
     */
    public static final int OL_BID_LEVEL_COUNT_OFFSET = 45;

    /**
     * Where {@link #olAskLevelCount()} starts, from the message's start.
     */
    public static final int OL_ASK_LEVEL_COUNT_OFFSET = 47;

    /**
     * Where {@link #oddLotBidAdfFormAttachment()} starts, from the message's start.
     */
    public static final int ODD_LOT_BID_ADF_FORM_ATTACHMENT_OFFSET = 49;

    private final TextView origView = new TextView(2, (byte) ' ', false, true);

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    private final OddLotBidAdfFormAttachmentList oddLotBidAdfFormAttachmentList = new OddLotBidAdfFormAttachmentList();

    private final OddLotAskAdfFormAttachmentList oddLotAskAdfFormAttachmentList = new OddLotAskAdfFormAttachmentList();

    private int oddLotBidAdfFormAttachmentStart;

    private int oddLotBidAdfFormAttachmentCount;

    private int oddLotBidAdfFormAttachmentStride;

    private int oddLotBidAdfFormAttachmentEnd;

    private int oddLotAskAdfFormAttachmentStart;

    private int oddLotAskAdfFormAttachmentCount;

    private int oddLotAskAdfFormAttachmentStride;

    private int oddLotAskAdfFormAttachmentEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FinraAdfOddLotQuotationMessage() {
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

        at = ODD_LOT_BID_ADF_FORM_ATTACHMENT_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = olBidLevelCount();
        stride = OddLotBidAdfFormAttachmentEntry.BYTE_LENGTH;
        oddLotBidAdfFormAttachmentStart = (int) at;
        oddLotBidAdfFormAttachmentCount = (int) count;
        oddLotBidAdfFormAttachmentStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oddLotBidAdfFormAttachmentEnd = (int) at;

        at = oddLotBidAdfFormAttachmentEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = olAskLevelCount();
        stride = OddLotAskAdfFormAttachmentEntry.BYTE_LENGTH;
        oddLotAskAdfFormAttachmentStart = (int) at;
        oddLotAskAdfFormAttachmentCount = (int) count;
        oddLotAskAdfFormAttachmentStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oddLotAskAdfFormAttachmentEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Originating Participant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orig() {
        return origView.wrap(buffer, offset + ORIG_OFFSET);
    }

    /**
     * Originating Participant
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long origRaw() {
        return (Codec.getShortBE(buffer, offset + ORIG_OFFSET) & 0xFFFFL);
    }

    /**
     * Participant-provided timestamp, nanoseconds since Epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp1() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_1_OFFSET);
    }

    /**
     * Message Sequence Number, consecutive positive integers starting at 1
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long feedSequence() {
        return Codec.getLongBE(buffer, offset + FEED_SEQUENCE_OFFSET);
    }

    /**
     * Participant Token, pass-through value
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partToken() {
        return Codec.getLongBE(buffer, offset + PART_TOKEN_OFFSET);
    }

    /**
     * FINRA-provided timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp2() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_2_OFFSET);
    }

    /**
     * Security Identifier (long form)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolLong() {
        return symbolLongView.wrap(buffer, offset + SYMBOL_LONG_OFFSET);
    }

    /**
     * Number of Odd Lot Bid Levels Attached
     *
     * @return the value
     */
    public int olBidLevelCount() {
        return Codec.getShortBE(buffer, offset + OL_BID_LEVEL_COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of Odd Lot Ask Levels Attached
     *
     * @return the value
     */
    public int olAskLevelCount() {
        return Codec.getShortBE(buffer, offset + OL_ASK_LEVEL_COUNT_OFFSET) & 0xFFFF;
    }

    /**
     * ADF-form Odd Lot Quote Attachment for the bid side, including FINRA mpid attribution. Repeats olBidLevelCount times.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #olBidLevelCount()} counts
     */
    public OddLotBidAdfFormAttachmentList oddLotBidAdfFormAttachment() {
        return oddLotBidAdfFormAttachmentList.wrap(buffer, offset + oddLotBidAdfFormAttachmentStart, oddLotBidAdfFormAttachmentCount);
    }

    /**
     * ADF-form Odd Lot Quote Attachment for the ask side, including FINRA mpid attribution. Repeats olAskLevelCount times.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #olAskLevelCount()} counts
     */
    public OddLotAskAdfFormAttachmentList oddLotAskAdfFormAttachment() {
        return oddLotAskAdfFormAttachmentList.wrap(buffer, offset + oddLotAskAdfFormAttachmentStart, oddLotAskAdfFormAttachmentCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orig=").append(orig());
        builder.append(", timestamp1=").append(timestamp1());
        builder.append(", feedSequence=").append(Long.toUnsignedString(feedSequence()));
        builder.append(", partToken=").append(Long.toUnsignedString(partToken()));
        builder.append(", timestamp2=").append(timestamp2());
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", olBidLevelCount=").append(olBidLevelCount());
        builder.append(", olAskLevelCount=").append(olAskLevelCount());
        builder.append(", oddLotBidAdfFormAttachment=[");
        OddLotBidAdfFormAttachmentList entries = oddLotBidAdfFormAttachment();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", oddLotAskAdfFormAttachment=[");
        OddLotAskAdfFormAttachmentList entries1 = oddLotAskAdfFormAttachment();
        for (int index = 0; index < entries1.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries1.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
