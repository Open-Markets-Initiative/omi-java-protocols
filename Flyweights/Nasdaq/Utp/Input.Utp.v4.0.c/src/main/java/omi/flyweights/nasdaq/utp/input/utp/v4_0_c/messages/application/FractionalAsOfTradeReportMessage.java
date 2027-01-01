package omi.flyweights.nasdaq.utp.input.utp.v4_0_c.messages.application;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.enums.Reversal;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.enums.Side;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.enums.TtExempt;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Flyweight;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.Message;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_c.types.TextView;

/**
 * Represents the FractionalAsOfTradeReportMessage message from the Input protocol.
 *
 * <p>
 * Fractional As/Of Trade Report Message (TQ).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalAsOfTradeReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional As Of Trade Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 74;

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
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 37;

    /**
     * Where {@link #ttExempt()} starts, from the message's start.
     */
    public static final int TT_EXEMPT_OFFSET = 41;

    /**
     * Where {@link #trcond()} starts, from the message's start.
     */
    public static final int TRCOND_OFFSET = 42;

    /**
     * Where {@link #ssday()} starts, from the message's start.
     */
    public static final int SSDAY_OFFSET = 46;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 48;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 49;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #volumeFractional()} starts, from the message's start.
     */
    public static final int VOLUME_FRACTIONAL_OFFSET = 57;

    /**
     * The decimal places of {@link #volumeFractional()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLUME_FRACTIONAL_DECIMALS = 6;

    /**
     * Where {@link #tradeTime()} starts, from the message's start.
     */
    public static final int TRADE_TIME_OFFSET = 65;

    /**
     * Where {@link #reversal()} starts, from the message's start.
     */
    public static final int REVERSAL_OFFSET = 73;

    private final TextView origView = new TextView(2, (byte) ' ', false, true);

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    private final TextView trcondView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalAsOfTradeReportMessage() {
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
     * Trade Identifier — per-symbol sequence starting at 1
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntBE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Through Exempt Flag
     *
     * @return the value, or null when the protocol declares none for {@link #ttExemptRaw()}
     */
    public TtExempt ttExempt() {
        return TtExempt.get(ttExemptRaw());
    }

    /**
     * Trade Through Exempt Flag
     *
     * @return the value as it was sent
     */
    public char ttExemptRaw() {
        return (char) (buffer.getByte(offset + TT_EXEMPT_OFFSET) & 0xFF);
    }

    /**
     * Sale Condition (4-byte positional)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView trcond() {
        return trcondView.wrap(buffer, offset + TRCOND_OFFSET);
    }

    /**
     * Sale Condition (4-byte positional)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long trcondRaw() {
        return (Codec.getIntBE(buffer, offset + TRCOND_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Seller Sales Day
     *
     * @return the value
     */
    public int ssday() {
        return Codec.getShortBE(buffer, offset + SSDAY_OFFSET) & 0xFFFF;
    }

    /**
     * Side of execution
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of execution
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Trade Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Trade Volume (implied 6 decimals)
     *
     * @return the raw integer, the value times ten to the power of VOLUME_FRACTIONAL_DECIMALS
     */
    public long volumeFractional() {
        return Codec.getLongBE(buffer, offset + VOLUME_FRACTIONAL_OFFSET);
    }

    /**
     * Time of trade (may be prior day, nanoseconds since Epoch)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradeTime() {
        return Codec.getLongBE(buffer, offset + TRADE_TIME_OFFSET);
    }

    /**
     * Reversal Indicator (Y/N)
     *
     * @return the value, or null when the protocol declares none for {@link #reversalRaw()}
     */
    public Reversal reversal() {
        return Reversal.get(reversalRaw());
    }

    /**
     * Reversal Indicator (Y/N)
     *
     * @return the value as it was sent
     */
    public char reversalRaw() {
        return (char) (buffer.getByte(offset + REVERSAL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orig=").append(orig());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", feedSequence=").append(Long.toUnsignedString(feedSequence()));
        builder.append(", partToken=").append(Long.toUnsignedString(partToken()));
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", tradeId=").append(tradeId());
        TtExempt ttExempt = ttExempt();
        if (ttExempt == null) {
            builder.append(", ttExempt=").append(ttExemptRaw());
        }
        else {
            builder.append(", ttExempt=").append(ttExempt.name());
        }
        builder.append(", trcond=").append(trcond());
        builder.append(", ssday=").append(ssday());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", volumeFractional=").append(Long.toUnsignedString(volumeFractional()));
        builder.append(", tradeTime=").append(tradeTime());
        Reversal reversal = reversal();
        if (reversal == null) {
            builder.append(", reversal=").append(reversalRaw());
        }
        else {
            builder.append(", reversal=").append(reversal.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
