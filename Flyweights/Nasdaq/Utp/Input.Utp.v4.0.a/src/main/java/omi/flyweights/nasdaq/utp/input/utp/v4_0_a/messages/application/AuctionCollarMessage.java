package omi.flyweights.nasdaq.utp.input.utp.v4_0_a.messages.application;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Flyweight;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Message;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.TextView;

/**
 * Represents the AuctionCollarMessage message from the Input protocol.
 *
 * <p>
 * Auction Collar Message (AE). Listing market provides new Price Protection Limits used during LULD trading pauses (and during extended operational hours).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionCollarMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Collar Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 66;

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
     * Where {@link #actionSequence()} starts, from the message's start.
     */
    public static final int ACTION_SEQUENCE_OFFSET = 37;

    /**
     * Where {@link #collarReferencePrice()} starts, from the message's start.
     */
    public static final int COLLAR_REFERENCE_PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #collarReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int COLLAR_REFERENCE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #collarUpPrice()} starts, from the message's start.
     */
    public static final int COLLAR_UP_PRICE_OFFSET = 49;

    /**
     * The decimal places of {@link #collarUpPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int COLLAR_UP_PRICE_DECIMALS = 6;

    /**
     * Where {@link #collarDownPrice()} starts, from the message's start.
     */
    public static final int COLLAR_DOWN_PRICE_OFFSET = 57;

    /**
     * The decimal places of {@link #collarDownPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int COLLAR_DOWN_PRICE_DECIMALS = 6;

    /**
     * Where {@link #collarExtension()} starts, from the message's start.
     */
    public static final int COLLAR_EXTENSION_OFFSET = 65;

    private final TextView origView = new TextView(2, (byte) ' ', false, true);

    private final TextView symbolLongView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionCollarMessage() {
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
     * Trading Action Sequence Number — per-symbol sequence
     *
     * @return the value
     */
    public long actionSequence() {
        return Codec.getIntBE(buffer, offset + ACTION_SEQUENCE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reference price used to set collar
     *
     * @return the raw integer, the value times ten to the power of COLLAR_REFERENCE_PRICE_DECIMALS
     */
    public long collarReferencePrice() {
        return Codec.getLongBE(buffer, offset + COLLAR_REFERENCE_PRICE_OFFSET);
    }

    /**
     * Collar Up Price
     *
     * @return the raw integer, the value times ten to the power of COLLAR_UP_PRICE_DECIMALS
     */
    public long collarUpPrice() {
        return Codec.getLongBE(buffer, offset + COLLAR_UP_PRICE_OFFSET);
    }

    /**
     * Collar Down Price
     *
     * @return the raw integer, the value times ten to the power of COLLAR_DOWN_PRICE_DECIMALS
     */
    public long collarDownPrice() {
        return Codec.getLongBE(buffer, offset + COLLAR_DOWN_PRICE_OFFSET);
    }

    /**
     * Collar Extension Indicator
     *
     * @return the character
     */
    public char collarExtension() {
        return (char) (buffer.getByte(offset + COLLAR_EXTENSION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orig=").append(orig());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", feedSequence=").append(Long.toUnsignedString(feedSequence()));
        builder.append(", partToken=").append(Long.toUnsignedString(partToken()));
        builder.append(", symbolLong=").append(symbolLong());
        builder.append(", actionSequence=").append(actionSequence());
        builder.append(", collarReferencePrice=").append(Long.toUnsignedString(collarReferencePrice()));
        builder.append(", collarUpPrice=").append(Long.toUnsignedString(collarUpPrice()));
        builder.append(", collarDownPrice=").append(Long.toUnsignedString(collarDownPrice()));
        builder.append(", collarExtension=").append(collarExtension());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
