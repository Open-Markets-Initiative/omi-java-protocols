package omi.flyweights.nasdaq.utp.input.utp.v4_0_a.messages.application;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.enums.BboCond;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.enums.Cond;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.enums.Rii;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.groups.OddLotAskAdfFormAttachmentEntry;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.groups.OddLotAskAdfFormAttachmentList;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.groups.OddLotBidAdfFormAttachmentEntry;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.groups.OddLotBidAdfFormAttachmentList;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Flyweight;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Message;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.TextView;

/**
 * Represents the FinraAdfCombinedQuoteMessageWithBbo message from the Input protocol.
 *
 * <p>
 * FINRA ADF Combined Quote Message with BBO (QR).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FinraAdfCombinedQuoteMessageWithBbo extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Finra Adf Combined Quote Message With Bbo";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 112;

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
     * Where {@link #bidLong()} starts, from the message's start.
     */
    public static final int BID_LONG_OFFSET = 45;

    /**
     * The decimal places of {@link #bidLong()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_LONG_DECIMALS = 6;

    /**
     * Where {@link #bidSizeLong()} starts, from the message's start.
     */
    public static final int BID_SIZE_LONG_OFFSET = 53;

    /**
     * Where {@link #askLong()} starts, from the message's start.
     */
    public static final int ASK_LONG_OFFSET = 57;

    /**
     * The decimal places of {@link #askLong()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_LONG_DECIMALS = 6;

    /**
     * Where {@link #askSizeLong()} starts, from the message's start.
     */
    public static final int ASK_SIZE_LONG_OFFSET = 65;

    /**
     * Where {@link #cond()} starts, from the message's start.
     */
    public static final int COND_OFFSET = 69;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 70;

    /**
     * Where {@link #rii()} starts, from the message's start.
     */
    public static final int RII_OFFSET = 74;

    /**
     * Where {@link #bboBidPrice()} starts, from the message's start.
     */
    public static final int BBO_BID_PRICE_OFFSET = 75;

    /**
     * The decimal places of {@link #bboBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BBO_BID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #bboBidSize()} starts, from the message's start.
     */
    public static final int BBO_BID_SIZE_OFFSET = 83;

    /**
     * Where {@link #bboBidMpid()} starts, from the message's start.
     */
    public static final int BBO_BID_MPID_OFFSET = 87;

    /**
     * Where {@link #bboAskPrice()} starts, from the message's start.
     */
    public static final int BBO_ASK_PRICE_OFFSET = 91;

    /**
     * The decimal places of {@link #bboAskPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BBO_ASK_PRICE_DECIMALS = 6;

    /**
     * Where {@link #bboAskSize()} starts, from the message's start.
     */
    public static final int BBO_ASK_SIZE_OFFSET = 99;

    /**
     * Where {@link #bboAskMpid()} starts, from the message's start.
     */
    public static final int BBO_ASK_MPID_OFFSET = 103;

    /**
     * Where {@link #bboCond()} starts, from the message's start.
     */
    public static final int BBO_COND_OFFSET = 107;

    /**
     * Where {@link #olBidLevelCount()} starts, from the message's start.
     */
    public static final int OL_BID_LEVEL_COUNT_OFFSET = 108;

    /**
     * Where {@link #olAskLevelCount()} starts, from the message's start.
     */
    public static final int OL_ASK_LEVEL_COUNT_OFFSET = 110;

    /**
     * Where {@link #oddLotBidAdfFormAttachment()} starts, from the message's start.
     */
    public static final int ODD_LOT_BID_ADF_FORM_ATTACHMENT_OFFSET = 112;

    private final TextView origView = new TextView(2, (byte) ' ', false, true);

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView bboBidMpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView bboAskMpidView = new TextView(4, (byte) ' ', false, true);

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
    public FinraAdfCombinedQuoteMessageWithBbo() {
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
     * Bid Price (long form, implied 6 decimal precision)
     *
     * @return the raw integer, the value times ten to the power of BID_LONG_DECIMALS
     */
    public long bidLong() {
        return Codec.getLongBE(buffer, offset + BID_LONG_OFFSET);
    }

    /**
     * Bid Size (long form)
     *
     * @return the value
     */
    public long bidSizeLong() {
        return Codec.getIntBE(buffer, offset + BID_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Ask Price (long form, implied 6 decimal precision)
     *
     * @return the raw integer, the value times ten to the power of ASK_LONG_DECIMALS
     */
    public long askLong() {
        return Codec.getLongBE(buffer, offset + ASK_LONG_OFFSET);
    }

    /**
     * Ask Size (long form)
     *
     * @return the value
     */
    public long askSizeLong() {
        return Codec.getIntBE(buffer, offset + ASK_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quote Condition code
     *
     * @return the value, or null when the protocol declares none for {@link #condRaw()}
     */
    public Cond cond() {
        return Cond.get(condRaw());
    }

    /**
     * Quote Condition code
     *
     * @return the value as it was sent
     */
    public char condRaw() {
        return (char) (buffer.getByte(offset + COND_OFFSET) & 0xFF);
    }

    /**
     * FINRA Market Participant identifier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * FINRA Market Participant identifier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Retail Interest Indicator code
     *
     * @return the value, or null when the protocol declares none for {@link #riiRaw()}
     */
    public Rii rii() {
        return Rii.get(riiRaw());
    }

    /**
     * Retail Interest Indicator code
     *
     * @return the value as it was sent
     */
    public char riiRaw() {
        return (char) (buffer.getByte(offset + RII_OFFSET) & 0xFF);
    }

    /**
     * ADF Best Protected Bid Price
     *
     * @return the raw integer, the value times ten to the power of BBO_BID_PRICE_DECIMALS
     */
    public long bboBidPrice() {
        return Codec.getLongBE(buffer, offset + BBO_BID_PRICE_OFFSET);
    }

    /**
     * Best Bid Size
     *
     * @return the value
     */
    public long bboBidSize() {
        return Codec.getIntBE(buffer, offset + BBO_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best Bid Market Participant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bboBidMpid() {
        return bboBidMpidView.wrap(buffer, offset + BBO_BID_MPID_OFFSET);
    }

    /**
     * Best Bid Market Participant
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long bboBidMpidRaw() {
        return (Codec.getIntBE(buffer, offset + BBO_BID_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * ADF Best Protected Ask Price
     *
     * @return the raw integer, the value times ten to the power of BBO_ASK_PRICE_DECIMALS
     */
    public long bboAskPrice() {
        return Codec.getLongBE(buffer, offset + BBO_ASK_PRICE_OFFSET);
    }

    /**
     * Best Ask Size
     *
     * @return the value
     */
    public long bboAskSize() {
        return Codec.getIntBE(buffer, offset + BBO_ASK_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best Ask Market Participant
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView bboAskMpid() {
        return bboAskMpidView.wrap(buffer, offset + BBO_ASK_MPID_OFFSET);
    }

    /**
     * Best Ask Market Participant
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long bboAskMpidRaw() {
        return (Codec.getIntBE(buffer, offset + BBO_ASK_MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * BBO Quote Condition
     *
     * @return the value, or null when the protocol declares none for {@link #bboCondRaw()}
     */
    public BboCond bboCond() {
        return BboCond.get(bboCondRaw());
    }

    /**
     * BBO Quote Condition
     *
     * @return the value as it was sent
     */
    public char bboCondRaw() {
        return (char) (buffer.getByte(offset + BBO_COND_OFFSET) & 0xFF);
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
        builder.append(", bidLong=").append(Long.toUnsignedString(bidLong()));
        builder.append(", bidSizeLong=").append(bidSizeLong());
        builder.append(", askLong=").append(Long.toUnsignedString(askLong()));
        builder.append(", askSizeLong=").append(askSizeLong());
        Cond cond = cond();
        if (cond == null) {
            builder.append(", cond=").append(condRaw());
        }
        else {
            builder.append(", cond=").append(cond.name());
        }
        builder.append(", mpid=").append(mpid());
        Rii rii = rii();
        if (rii == null) {
            builder.append(", rii=").append(riiRaw());
        }
        else {
            builder.append(", rii=").append(rii.name());
        }
        builder.append(", bboBidPrice=").append(Long.toUnsignedString(bboBidPrice()));
        builder.append(", bboBidSize=").append(bboBidSize());
        builder.append(", bboBidMpid=").append(bboBidMpid());
        builder.append(", bboAskPrice=").append(Long.toUnsignedString(bboAskPrice()));
        builder.append(", bboAskSize=").append(bboAskSize());
        builder.append(", bboAskMpid=").append(bboAskMpid());
        BboCond bboCond = bboCond();
        if (bboCond == null) {
            builder.append(", bboCond=").append(bboCondRaw());
        }
        else {
            builder.append(", bboCond=").append(bboCond.name());
        }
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
