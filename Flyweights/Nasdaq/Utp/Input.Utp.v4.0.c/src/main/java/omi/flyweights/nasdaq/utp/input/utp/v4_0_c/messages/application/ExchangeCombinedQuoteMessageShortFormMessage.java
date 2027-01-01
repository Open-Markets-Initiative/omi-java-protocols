package omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.enums.Cond;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.enums.Rii;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.groups.OddLotAskShortFormAttachmentEntry;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.groups.OddLotAskShortFormAttachmentList;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.groups.OddLotBidShortFormAttachmentEntry;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.groups.OddLotBidShortFormAttachmentList;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Flyweight;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Message;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.TextView;

/**
 * Represents the ExchangeCombinedQuoteMessageShortFormMessage message from the Input protocol.
 *
 * <p>
 * Short-format Exchange Combined Quotation Message (QP).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExchangeCombinedQuoteMessageShortFormMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Exchange Combined Quote Message Short Form Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 45;

    /**
     * Where {@link #orig()} starts, from the message's start.
     */
    public static final int ORIG_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #feedSequence()} starts, from the message's start.
     */
    public static final int FEED_SEQUENCE_OFFSET = 10;

    /**
     * Where {@link #partToken()} starts, from the message's start.
     */
    public static final int PART_TOKEN_OFFSET = 18;

    /**
     * Where {@link #symbolShort()} starts, from the message's start.
     */
    public static final int SYMBOL_SHORT_OFFSET = 26;

    /**
     * Where {@link #bidShort()} starts, from the message's start.
     */
    public static final int BID_SHORT_OFFSET = 31;

    /**
     * The decimal places of {@link #bidShort()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_SHORT_DECIMALS = 2;

    /**
     * Where {@link #bidSizeShort()} starts, from the message's start.
     */
    public static final int BID_SIZE_SHORT_OFFSET = 33;

    /**
     * Where {@link #askShort()} starts, from the message's start.
     */
    public static final int ASK_SHORT_OFFSET = 35;

    /**
     * The decimal places of {@link #askShort()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_SHORT_DECIMALS = 2;

    /**
     * Where {@link #askSizeShort()} starts, from the message's start.
     */
    public static final int ASK_SIZE_SHORT_OFFSET = 37;

    /**
     * Where {@link #cond()} starts, from the message's start.
     */
    public static final int COND_OFFSET = 39;

    /**
     * Where {@link #rii()} starts, from the message's start.
     */
    public static final int RII_OFFSET = 40;

    /**
     * Where {@link #olBidLevelCount()} starts, from the message's start.
     */
    public static final int OL_BID_LEVEL_COUNT_OFFSET = 41;

    /**
     * Where {@link #olAskLevelCount()} starts, from the message's start.
     */
    public static final int OL_ASK_LEVEL_COUNT_OFFSET = 43;

    /**
     * Where {@link #oddLotBidShortFormAttachment()} starts, from the message's start.
     */
    public static final int ODD_LOT_BID_SHORT_FORM_ATTACHMENT_OFFSET = 45;

    private final TextView origView = new TextView(2, (byte) ' ', false, true);

    private final TextView symbolShortView = new TextView(5, (byte) ' ', false, true);

    private final OddLotBidShortFormAttachmentList oddLotBidShortFormAttachmentList = new OddLotBidShortFormAttachmentList();

    private final OddLotAskShortFormAttachmentList oddLotAskShortFormAttachmentList = new OddLotAskShortFormAttachmentList();

    private int oddLotBidShortFormAttachmentStart;

    private int oddLotBidShortFormAttachmentCount;

    private int oddLotBidShortFormAttachmentStride;

    private int oddLotBidShortFormAttachmentEnd;

    private int oddLotAskShortFormAttachmentStart;

    private int oddLotAskShortFormAttachmentCount;

    private int oddLotAskShortFormAttachmentStride;

    private int oddLotAskShortFormAttachmentEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExchangeCombinedQuoteMessageShortFormMessage() {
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

        at = ODD_LOT_BID_SHORT_FORM_ATTACHMENT_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = olBidLevelCount();
        stride = OddLotBidShortFormAttachmentEntry.BYTE_LENGTH;
        oddLotBidShortFormAttachmentStart = (int) at;
        oddLotBidShortFormAttachmentCount = (int) count;
        oddLotBidShortFormAttachmentStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oddLotBidShortFormAttachmentEnd = (int) at;

        at = oddLotBidShortFormAttachmentEnd + 0;
        if (end - offset < at) {
            return (int) at;
        }
        count = olAskLevelCount();
        stride = OddLotAskShortFormAttachmentEntry.BYTE_LENGTH;
        oddLotAskShortFormAttachmentStart = (int) at;
        oddLotAskShortFormAttachmentCount = (int) count;
        oddLotAskShortFormAttachmentStride = (int) stride;
        at += count * stride;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        oddLotAskShortFormAttachmentEnd = (int) at;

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
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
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
     * Security Identifier (short form, 5 chars)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolShort() {
        return symbolShortView.wrap(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Security Identifier (short form, 5 chars)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolShortRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Bid Price (short form, implied 2 decimal precision)
     *
     * @return the raw integer, the value times ten to the power of BID_SHORT_DECIMALS
     */
    public int bidShort() {
        return Codec.getShortBE(buffer, offset + BID_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Bid Size (short form)
     *
     * @return the value
     */
    public int bidSizeShort() {
        return Codec.getShortBE(buffer, offset + BID_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Ask Price (short form, implied 2 decimal precision)
     *
     * @return the raw integer, the value times ten to the power of ASK_SHORT_DECIMALS
     */
    public int askShort() {
        return Codec.getShortBE(buffer, offset + ASK_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Ask Size (short form)
     *
     * @return the value
     */
    public int askSizeShort() {
        return Codec.getShortBE(buffer, offset + ASK_SIZE_SHORT_OFFSET) & 0xFFFF;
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
     * Short-form Odd Lot Quote Attachment for the bid side. Repeats olBidLevelCount times.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #olBidLevelCount()} counts
     */
    public OddLotBidShortFormAttachmentList oddLotBidShortFormAttachment() {
        return oddLotBidShortFormAttachmentList.wrap(buffer, offset + oddLotBidShortFormAttachmentStart, oddLotBidShortFormAttachmentCount);
    }

    /**
     * Short-form Odd Lot Quote Attachment for the ask side. Repeats olAskLevelCount times.
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #olAskLevelCount()} counts
     */
    public OddLotAskShortFormAttachmentList oddLotAskShortFormAttachment() {
        return oddLotAskShortFormAttachmentList.wrap(buffer, offset + oddLotAskShortFormAttachmentStart, oddLotAskShortFormAttachmentCount);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orig=").append(orig());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", feedSequence=").append(Long.toUnsignedString(feedSequence()));
        builder.append(", partToken=").append(Long.toUnsignedString(partToken()));
        builder.append(", symbolShort=").append(symbolShort());
        builder.append(", bidShort=").append(bidShort());
        builder.append(", bidSizeShort=").append(bidSizeShort());
        builder.append(", askShort=").append(askShort());
        builder.append(", askSizeShort=").append(askSizeShort());
        Cond cond = cond();
        if (cond == null) {
            builder.append(", cond=").append(condRaw());
        }
        else {
            builder.append(", cond=").append(cond.name());
        }
        Rii rii = rii();
        if (rii == null) {
            builder.append(", rii=").append(riiRaw());
        }
        else {
            builder.append(", rii=").append(rii.name());
        }
        builder.append(", olBidLevelCount=").append(olBidLevelCount());
        builder.append(", olAskLevelCount=").append(olAskLevelCount());
        builder.append(", oddLotBidShortFormAttachment=[");
        OddLotBidShortFormAttachmentList entries = oddLotBidShortFormAttachment();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        builder.append(", oddLotAskShortFormAttachment=[");
        OddLotAskShortFormAttachmentList entries1 = oddLotAskShortFormAttachment();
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
