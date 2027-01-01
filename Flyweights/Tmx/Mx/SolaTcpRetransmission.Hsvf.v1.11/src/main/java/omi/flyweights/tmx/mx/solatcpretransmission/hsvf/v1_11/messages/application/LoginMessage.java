package omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.messages.application;

import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.Codec;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.Flyweight;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.Message;
import omi.flyweights.tmx.mx.solatcpretransmission.hsvf.v1_11.types.TextView;

/**
 * Represents the LoginMessage message from the SolaTcpRetransmission protocol.
 *
 * <p>
 * Login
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
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #user()} starts, from the message's start.
     */
    public static final int USER_OFFSET = 0;

    /**
     * Where {@link #pwd()} starts, from the message's start.
     */
    public static final int PWD_OFFSET = 16;

    /**
     * Where {@link #loginTimestamp()} starts, from the message's start.
     */
    public static final int LOGIN_TIMESTAMP_OFFSET = 32;

    /**
     * Where {@link #protocol()} starts, from the message's start.
     */
    public static final int PROTOCOL_OFFSET = 38;

    private final TextView userView = new TextView(16, (byte) '0', true, false);

    private final TextView pwdView = new TextView(16, (byte) '0', true, false);

    private final TextView protocolView = new TextView(2, (byte) '0', true, false);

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
     * Participant logging in. For future use
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView user() {
        return userView.wrap(buffer, offset + USER_OFFSET);
    }

    /**
     * Participant password. For future use
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView pwd() {
        return pwdView.wrap(buffer, offset + PWD_OFFSET);
    }

    /**
     * Time submitted
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long loginTimestamp() {
        return Codec.getDigits(buffer, offset + LOGIN_TIMESTAMP_OFFSET, 6);
    }

    /**
     * Value(s) supported: D4, D5. Refer to Protocol Version
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView protocol() {
        return protocolView.wrap(buffer, offset + PROTOCOL_OFFSET);
    }

    /**
     * Value(s) supported: D4, D5. Refer to Protocol Version
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long protocolRaw() {
        return (Codec.getShortBE(buffer, offset + PROTOCOL_OFFSET) & 0xFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("user=").append(user());
        builder.append(", pwd=").append(pwd());
        builder.append(", loginTimestamp=");
        Codec.appendText(builder, buffer, offset + LOGIN_TIMESTAMP_OFFSET, 6);
        builder.append(", protocol=").append(protocol());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
