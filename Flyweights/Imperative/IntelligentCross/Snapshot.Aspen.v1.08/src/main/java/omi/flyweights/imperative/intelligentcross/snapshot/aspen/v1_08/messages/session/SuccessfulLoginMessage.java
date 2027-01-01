package omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.messages.session;

import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.Codec;
import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.Flyweight;
import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.Message;

/**
 * Represents the SuccessfulLoginMessage message from the Snapshot protocol.
 *
 * <p>
 * Sent by the server when the login succeeds
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SuccessfulLoginMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Successful Login Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #marketDayIdentifier()} starts, from the message's start.
     */
    public static final int MARKET_DAY_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #feedIdentifier()} starts, from the message's start.
     */
    public static final int FEED_IDENTIFIER_OFFSET = 9;

    /**
     * Where {@link #loginSequence()} starts, from the message's start.
     */
    public static final int LOGIN_SEQUENCE_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SuccessfulLoginMessage() {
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
     * Unique identifier for trading day
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long marketDayIdentifier() {
        return Codec.getDigits(buffer, offset + MARKET_DAY_IDENTIFIER_OFFSET, 9);
    }

    /**
     * Unique code for feed
     *
     * @return the character
     */
    public char feedIdentifier() {
        return (char) (buffer.getByte(offset + FEED_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * Requested starting sequence, or with Successful Login the sequence number of the next Binary Data message, in ASCII; 0 starts at the latest message and a snapshot connection must specify 1
     *
     * @return the number the digits spell, or -1 when the characters are blank, not digits, or a number past {@code Long.MAX_VALUE}
     */
    public long loginSequence() {
        return Codec.getDigits(buffer, offset + LOGIN_SEQUENCE_OFFSET, 20);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketDayIdentifier=");
        Codec.appendText(builder, buffer, offset + MARKET_DAY_IDENTIFIER_OFFSET, 9);
        builder.append(", feedIdentifier=").append(feedIdentifier());
        builder.append(", loginSequence=");
        Codec.appendText(builder, buffer, offset + LOGIN_SEQUENCE_OFFSET, 20);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
