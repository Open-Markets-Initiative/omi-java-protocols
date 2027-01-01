package omi.flyweights.nasdaq.utp.input.utp.v4_0_b.messages.application;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.enums.Cond;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.enums.Rii;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.Flyweight;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.Message;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.TextView;

/**
 * Represents the ProtectedExchangeQuoteMessageLongFormMessage message from the Input protocol.
 *
 * <p>
 * Long-format Exchange Quotation Message (QL).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ProtectedExchangeQuoteMessageLongFormMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Protected Exchange Quote Message Long Form Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 63;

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
     * Where {@link #symbolLong()} starts, from the message's start.
     */
    public static final int SYMBOL_LONG_OFFSET = 26;

    /**
     * Where {@link #bidLong()} starts, from the message's start.
     */
    public static final int BID_LONG_OFFSET = 37;

    /**
     * The decimal places of {@link #bidLong()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_LONG_DECIMALS = 6;

    /**
     * Where {@link #bidSizeLong()} starts, from the message's start.
     */
    public static final int BID_SIZE_LONG_OFFSET = 45;

    /**
     * Where {@link #askLong()} starts, from the message's start.
     */
    public static final int ASK_LONG_OFFSET = 49;

    /**
     * The decimal places of {@link #askLong()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_LONG_DECIMALS = 6;

    /**
     * Where {@link #askSizeLong()} starts, from the message's start.
     */
    public static final int ASK_SIZE_LONG_OFFSET = 57;

    /**
     * Where {@link #cond()} starts, from the message's start.
     */
    public static final int COND_OFFSET = 61;

    /**
     * Where {@link #rii()} starts, from the message's start.
     */
    public static final int RII_OFFSET = 62;

    private final TextView origView = new TextView(2, (byte) ' ', false, true);

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ProtectedExchangeQuoteMessageLongFormMessage() {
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orig=").append(orig());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", feedSequence=").append(Long.toUnsignedString(feedSequence()));
        builder.append(", partToken=").append(Long.toUnsignedString(partToken()));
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
        Rii rii = rii();
        if (rii == null) {
            builder.append(", rii=").append(riiRaw());
        }
        else {
            builder.append(", rii=").append(rii.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
