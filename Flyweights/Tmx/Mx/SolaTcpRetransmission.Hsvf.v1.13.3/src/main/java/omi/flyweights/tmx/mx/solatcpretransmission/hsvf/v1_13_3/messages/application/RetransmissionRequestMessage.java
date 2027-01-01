package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_13_3.messages.application;

import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_13_3.types.Codec;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_13_3.types.Flyweight;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_13_3.types.Message;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_13_3.types.TextView;

/**
 * Represents the RetransmissionRequestMessage message from the SolaTcpRetransmission protocol.
 *
 * <p>
 * Retransmission Request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class RetransmissionRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Retransmission Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #line()} starts, from the message's start.
     */
    public static final int LINE_OFFSET = 0;

    /**
     * Where {@link #start()} starts, from the message's start.
     */
    public static final int START_OFFSET = 2;

    /**
     * Where {@link #end()} starts, from the message's start.
     */
    public static final int END_OFFSET = 12;

    private final TextView lineView = new TextView(2, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public RetransmissionRequestMessage() {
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
     * Specific address and port on which market is disseminated based on a list of CPUs and Market Depth Setting. Refer to Line Definitions
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView line() {
        return lineView.wrap(buffer, offset + LINE_OFFSET);
    }

    /**
     * Specific address and port on which market is disseminated based on a list of CPUs and Market Depth Setting. Refer to Line Definitions
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long lineRaw() {
        return (Codec.getShortBE(buffer, offset + LINE_OFFSET) & 0xFFFFL);
    }

    /**
     * Starting message number
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long start() {
        return Codec.getDigits(buffer, offset + START_OFFSET, 10);
    }

    /**
     * Ending message number
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long end() {
        return Codec.getDigits(buffer, offset + END_OFFSET, 10);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("line=").append(line());
        builder.append(", start=");
        Codec.appendText(builder, buffer, offset + START_OFFSET, 10);
        builder.append(", end=");
        Codec.appendText(builder, buffer, offset + END_OFFSET, 10);
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
