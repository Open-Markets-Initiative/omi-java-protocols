package omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.messages.session;

import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.Codec;
import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.Flyweight;
import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.Message;
import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.TextView;

/**
 * Represents the LoginMessage message from the Snapshot protocol.
 *
 * <p>
 * The client must login to the server before it will receive data
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 46;

    /**
     * Where {@link #user()} starts, from the message's start.
     */
    public static final int USER_OFFSET = 0;

    /**
     * Where {@link #pass()} starts, from the message's start.
     */
    public static final int PASS_OFFSET = 6;

    /**
     * Where {@link #marketDayIdentifier()} starts, from the message's start.
     */
    public static final int MARKET_DAY_IDENTIFIER_OFFSET = 16;

    /**
     * Where {@link #feedIdentifier()} starts, from the message's start.
     */
    public static final int FEED_IDENTIFIER_OFFSET = 25;

    /**
     * Where {@link #loginSequence()} starts, from the message's start.
     */
    public static final int LOGIN_SEQUENCE_OFFSET = 26;

    private final TextView userView = new TextView(6, (byte) ' ', false, true);

    private final TextView passView = new TextView(10, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginMessage() {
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
     * Username
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView user() {
        return userView.wrap(buffer, offset + USER_OFFSET);
    }

    /**
     * Username
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long userRaw() {
        return Codec.getUnsigned6BE(buffer, offset + USER_OFFSET);
    }

    /**
     * Password
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView pass() {
        return passView.wrap(buffer, offset + PASS_OFFSET);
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
        builder.append("user=").append(user());
        builder.append(", pass=").append(pass());
        builder.append(", marketDayIdentifier=");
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
