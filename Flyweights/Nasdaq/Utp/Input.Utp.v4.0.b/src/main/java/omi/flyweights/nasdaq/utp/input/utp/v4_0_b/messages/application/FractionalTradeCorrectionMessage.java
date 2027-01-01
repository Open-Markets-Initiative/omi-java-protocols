package omi.flyweights.nasdaq.utp.input.utp.v4_0_b.messages.application;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.enums.Side;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.Flyweight;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.Message;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.TextView;

/**
 * Represents the FractionalTradeCorrectionMessage message from the Input protocol.
 *
 * <p>
 * Fractional Trade Correction Message (TP).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalTradeCorrectionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Trade Correction Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 100;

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
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 45;

    /**
     * Where {@link #origTradeId()} starts, from the message's start.
     */
    public static final int ORIG_TRADE_ID_OFFSET = 49;

    /**
     * Where {@link #origTtExempt()} starts, from the message's start.
     */
    public static final int ORIG_TT_EXEMPT_OFFSET = 53;

    /**
     * Where {@link #origTrcond()} starts, from the message's start.
     */
    public static final int ORIG_TRCOND_OFFSET = 54;

    /**
     * Where {@link #origSsday()} starts, from the message's start.
     */
    public static final int ORIG_SSDAY_OFFSET = 58;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 60;

    /**
     * Where {@link #origPrice()} starts, from the message's start.
     */
    public static final int ORIG_PRICE_OFFSET = 61;

    /**
     * The decimal places of {@link #origPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIG_PRICE_DECIMALS = 6;

    /**
     * Where {@link #origVolumeFractional()} starts, from the message's start.
     */
    public static final int ORIG_VOLUME_FRACTIONAL_OFFSET = 69;

    /**
     * The decimal places of {@link #origVolumeFractional()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIG_VOLUME_FRACTIONAL_DECIMALS = 6;

    /**
     * Where {@link #newTtExempt()} starts, from the message's start.
     */
    public static final int NEW_TT_EXEMPT_OFFSET = 77;

    /**
     * Where {@link #newTrcond()} starts, from the message's start.
     */
    public static final int NEW_TRCOND_OFFSET = 78;

    /**
     * Where {@link #newSsday()} starts, from the message's start.
     */
    public static final int NEW_SSDAY_OFFSET = 82;

    /**
     * Where {@link #newPrice()} starts, from the message's start.
     */
    public static final int NEW_PRICE_OFFSET = 84;

    /**
     * The decimal places of {@link #newPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #newVolumeFractional()} starts, from the message's start.
     */
    public static final int NEW_VOLUME_FRACTIONAL_OFFSET = 92;

    /**
     * The decimal places of {@link #newVolumeFractional()}: its raw integer is the value times ten to this power.
     */
    public static final int NEW_VOLUME_FRACTIONAL_DECIMALS = 6;

    private final TextView origView = new TextView(2, (byte) ' ', false, true);

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    private final TextView origTrcondView = new TextView(4, (byte) ' ', false, true);

    private final TextView newTrcondView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalTradeCorrectionMessage() {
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
     * Trade Identifier — per-symbol sequence starting at 1
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntBE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Original Trade Id of trade being acted on
     *
     * @return the value
     */
    public long origTradeId() {
        return Codec.getIntBE(buffer, offset + ORIG_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Original Trade Through Exempt Flag
     *
     * @return the character
     */
    public char origTtExempt() {
        return (char) (buffer.getByte(offset + ORIG_TT_EXEMPT_OFFSET) & 0xFF);
    }

    /**
     * Original Sale Condition
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView origTrcond() {
        return origTrcondView.wrap(buffer, offset + ORIG_TRCOND_OFFSET);
    }

    /**
     * Original Sale Condition
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long origTrcondRaw() {
        return (Codec.getIntBE(buffer, offset + ORIG_TRCOND_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Original Seller Sales Day
     *
     * @return the value
     */
    public int origSsday() {
        return Codec.getShortBE(buffer, offset + ORIG_SSDAY_OFFSET) & 0xFFFF;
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
     * Original Trade Price
     *
     * @return the raw integer, the value times ten to the power of ORIG_PRICE_DECIMALS
     */
    public long origPrice() {
        return Codec.getLongBE(buffer, offset + ORIG_PRICE_OFFSET);
    }

    /**
     * Original Trade Volume (implied 6 decimals)
     *
     * @return the raw integer, the value times ten to the power of ORIG_VOLUME_FRACTIONAL_DECIMALS
     */
    public long origVolumeFractional() {
        return Codec.getLongBE(buffer, offset + ORIG_VOLUME_FRACTIONAL_OFFSET);
    }

    /**
     * Trade Through Exempt Flag (new)
     *
     * @return the character
     */
    public char newTtExempt() {
        return (char) (buffer.getByte(offset + NEW_TT_EXEMPT_OFFSET) & 0xFF);
    }

    /**
     * Sale Condition (new)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView newTrcond() {
        return newTrcondView.wrap(buffer, offset + NEW_TRCOND_OFFSET);
    }

    /**
     * Sale Condition (new)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long newTrcondRaw() {
        return (Codec.getIntBE(buffer, offset + NEW_TRCOND_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Seller Sales Day (new)
     *
     * @return the value
     */
    public int newSsday() {
        return Codec.getShortBE(buffer, offset + NEW_SSDAY_OFFSET) & 0xFFFF;
    }

    /**
     * Trade Price (new)
     *
     * @return the raw integer, the value times ten to the power of NEW_PRICE_DECIMALS
     */
    public long newPrice() {
        return Codec.getLongBE(buffer, offset + NEW_PRICE_OFFSET);
    }

    /**
     * Corrected Trade volume (implied 6 decimals)
     *
     * @return the raw integer, the value times ten to the power of NEW_VOLUME_FRACTIONAL_DECIMALS
     */
    public long newVolumeFractional() {
        return Codec.getLongBE(buffer, offset + NEW_VOLUME_FRACTIONAL_OFFSET);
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
        builder.append(", tradeId=").append(tradeId());
        builder.append(", origTradeId=").append(origTradeId());
        builder.append(", origTtExempt=").append(origTtExempt());
        builder.append(", origTrcond=").append(origTrcond());
        builder.append(", origSsday=").append(origSsday());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", origPrice=").append(Long.toUnsignedString(origPrice()));
        builder.append(", origVolumeFractional=").append(Long.toUnsignedString(origVolumeFractional()));
        builder.append(", newTtExempt=").append(newTtExempt());
        builder.append(", newTrcond=").append(newTrcond());
        builder.append(", newSsday=").append(newSsday());
        builder.append(", newPrice=").append(Long.toUnsignedString(newPrice()));
        builder.append(", newVolumeFractional=").append(Long.toUnsignedString(newVolumeFractional()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
