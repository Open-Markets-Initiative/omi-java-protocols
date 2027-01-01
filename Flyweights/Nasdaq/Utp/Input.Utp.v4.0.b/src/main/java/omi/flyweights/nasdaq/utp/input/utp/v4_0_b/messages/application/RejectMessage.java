package omi.flyweights.nasdaq.utp.input.utp.v4_0_b.messages.application;

import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.enums.RejectCode;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.enums.SyntaxViolation;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.Codec;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.Flyweight;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.Message;
import omi.flyweights.nasdaq.utp.input.utp.v4_0_b.types.TextView;

/**
 * Represents the RejectMessage message from the Input protocol.
 *
 * <p>
 * Reject Message (aR). SIP returns this message when an inbound message is rejected. syntaxViolation 'Y' indicates a syntax error and the port will be disconnected.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 29;

    /**
     * Where {@link #orig()} starts, from the message's start.
     */
    public static final int ORIG_OFFSET = 0;

    /**
     * Where {@link #sipTime()} starts, from the message's start.
     */
    public static final int SIP_TIME_OFFSET = 2;

    /**
     * Where {@link #feedSequence()} starts, from the message's start.
     */
    public static final int FEED_SEQUENCE_OFFSET = 10;

    /**
     * Where {@link #partToken()} starts, from the message's start.
     */
    public static final int PART_TOKEN_OFFSET = 18;

    /**
     * Where {@link #rejectCode()} starts, from the message's start.
     */
    public static final int REJECT_CODE_OFFSET = 26;

    /**
     * Where {@link #syntaxViolation()} starts, from the message's start.
     */
    public static final int SYNTAX_VIOLATION_OFFSET = 28;

    private final TextView origView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RejectMessage() {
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
     * SIP Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sipTime() {
        return Codec.getLongBE(buffer, offset + SIP_TIME_OFFSET);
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
     * Error Code for the First Diagnosed Error
     *
     * @return the value, or null when the protocol declares none for {@link #rejectCodeRaw()}
     */
    public RejectCode rejectCode() {
        return RejectCode.get(rejectCodeRaw());
    }

    /**
     * Error Code for the First Diagnosed Error
     *
     * @return the value as it was sent
     */
    public int rejectCodeRaw() {
        return Codec.getShortBE(buffer, offset + REJECT_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Syntax Violation Flag (Y/N)
     *
     * @return the value, or null when the protocol declares none for {@link #syntaxViolationRaw()}
     */
    public SyntaxViolation syntaxViolation() {
        return SyntaxViolation.get(syntaxViolationRaw());
    }

    /**
     * Syntax Violation Flag (Y/N)
     *
     * @return the value as it was sent
     */
    public char syntaxViolationRaw() {
        return (char) (buffer.getByte(offset + SYNTAX_VIOLATION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orig=").append(orig());
        builder.append(", sipTime=").append(sipTime());
        builder.append(", feedSequence=").append(Long.toUnsignedString(feedSequence()));
        builder.append(", partToken=").append(Long.toUnsignedString(partToken()));
        RejectCode rejectCode = rejectCode();
        if (rejectCode == null) {
            builder.append(", rejectCode=").append(rejectCodeRaw());
        }
        else {
            builder.append(", rejectCode=").append(rejectCode.name());
        }
        SyntaxViolation syntaxViolation = syntaxViolation();
        if (syntaxViolation == null) {
            builder.append(", syntaxViolation=").append(syntaxViolationRaw());
        }
        else {
            builder.append(", syntaxViolation=").append(syntaxViolation.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
