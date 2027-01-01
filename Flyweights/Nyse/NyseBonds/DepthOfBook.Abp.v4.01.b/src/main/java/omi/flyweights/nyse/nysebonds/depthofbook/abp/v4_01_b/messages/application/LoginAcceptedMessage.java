package omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.messages.application;

import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Codec;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Flyweight;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.Message;
import omi.flyweights.nyse.nysebonds.depthofbook.abp.v4_01_b.types.TextView;

/**
 * Represents the LoginAcceptedMessage message from the DepthOfBook protocol.
 *
 * <p>
 * Sent to indicate a successful login. Carries the current version of the Nyse ArcaBook protocol.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginAcceptedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Accepted Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #versionId()} starts, from the message's start.
     */
    public static final int VERSION_ID_OFFSET = 0;

    /**
     * Where {@link #paddingAscii()} starts, from the message's start.
     */
    public static final int PADDING_ASCII_OFFSET = 5;

    private final TextView versionIdView = new TextView(5, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginAcceptedMessage() {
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
     * Version of the Nyse ArcaBook protocol, formatted vv.vv.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView versionId() {
        return versionIdView.wrap(buffer, offset + VERSION_ID_OFFSET);
    }

    /**
     * Version of the Nyse ArcaBook protocol, formatted vv.vv.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long versionIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + VERSION_ID_OFFSET);
    }

    /**
     * Not used.
     *
     * @return the character
     */
    public char paddingAscii() {
        return (char) (buffer.getByte(offset + PADDING_ASCII_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("versionId=").append(versionId());
        builder.append(", paddingAscii=").append(paddingAscii());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
