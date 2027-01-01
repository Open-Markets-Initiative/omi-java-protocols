package omi.flyweights.nasdaq.utp.input.utp.v4_0_a.messages.application;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.enums.BboIndicator;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.enums.Cond;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Flyweight;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Message;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.TextView;

/**
 * Represents the FinraProtectedQuoteMessageWithoutBboInfoMessage message from the Input protocol.
 *
 * <p>
 * FINRA BBO Quote Message without BBO Info (QF).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FinraProtectedQuoteMessageWithoutBboInfoMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Finra Protected Quote Message Without Bbo Info Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 75;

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
     * Where {@link #bboIndicator()} starts, from the message's start.
     */
    public static final int BBO_INDICATOR_OFFSET = 74;

    private final TextView origView = new TextView(2, (byte) ' ', false, true);

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FinraProtectedQuoteMessageWithoutBboInfoMessage() {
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
     * FINRA BBO Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #bboIndicatorRaw()}
     */
    public BboIndicator bboIndicator() {
        return BboIndicator.get(bboIndicatorRaw());
    }

    /**
     * FINRA BBO Indicator
     *
     * @return the value as it was sent
     */
    public char bboIndicatorRaw() {
        return (char) (buffer.getByte(offset + BBO_INDICATOR_OFFSET) & 0xFF);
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
        BboIndicator bboIndicator = bboIndicator();
        if (bboIndicator == null) {
            builder.append(", bboIndicator=").append(bboIndicatorRaw());
        }
        else {
            builder.append(", bboIndicator=").append(bboIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
