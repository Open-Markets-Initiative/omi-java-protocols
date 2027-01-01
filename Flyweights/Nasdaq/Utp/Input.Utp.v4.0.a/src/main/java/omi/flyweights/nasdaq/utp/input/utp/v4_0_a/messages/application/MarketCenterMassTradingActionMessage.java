package omi.flyweights.nasdaq.utp.input.utp.v4_0_a.messages.application;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.enums.Action;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Flyweight;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.Message;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_a.types.TextView;

/**
 * Represents the MarketCenterMassTradingActionMessage message from the Input protocol.
 *
 * <p>
 * Market Center Mass Trading Action Message (AU). Applies action across a range of securities. No acknowledgement is returned.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketCenterMassTradingActionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Center Mass Trading Action Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 57;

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
     * Where {@link #firstSecurity()} starts, from the message's start.
     */
    public static final int FIRST_SECURITY_OFFSET = 26;

    /**
     * Where {@link #lastSecurity()} starts, from the message's start.
     */
    public static final int LAST_SECURITY_OFFSET = 37;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 48;

    /**
     * Where {@link #actionTime()} starts, from the message's start.
     */
    public static final int ACTION_TIME_OFFSET = 49;

    private final TextView origView = new TextView(2, (byte) ' ', false, true);

    private final TextView firstSecurityView = new TextView(11, (byte) ' ', false, true);

    private final TextView lastSecurityView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketCenterMassTradingActionMessage() {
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
     * First Security symbol in range
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firstSecurity() {
        return firstSecurityView.wrap(buffer, offset + FIRST_SECURITY_OFFSET);
    }

    /**
     * Last Security symbol in range
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView lastSecurity() {
        return lastSecurityView.wrap(buffer, offset + LAST_SECURITY_OFFSET);
    }

    /**
     * Trading Action Code (H/Q/T/P)
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * Trading Action Code (H/Q/T/P)
     *
     * @return the value as it was sent
     */
    public char actionRaw() {
        return (char) (buffer.getByte(offset + ACTION_OFFSET) & 0xFF);
    }

    /**
     * Time Action occurred (may be prior day)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long actionTime() {
        return Codec.getLongBE(buffer, offset + ACTION_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orig=").append(orig());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", feedSequence=").append(Long.toUnsignedString(feedSequence()));
        builder.append(", partToken=").append(Long.toUnsignedString(partToken()));
        builder.append(", firstSecurity=").append(firstSecurity());
        builder.append(", lastSecurity=").append(lastSecurity());
        Action action = action();
        if (action == null) {
            builder.append(", action=").append(actionRaw());
        }
        else {
            builder.append(", action=").append(action.name());
        }
        builder.append(", actionTime=").append(actionTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
