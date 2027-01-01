package omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.messages.session;

import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.enums.MsgType;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Codec;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Flyweight;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.Message;
import omi.flyweights.nyse.nationalequities.binarygateway.pillarstream.v5_17.types.TextView;

/**
 * Represents the LoginMessage message from the BinaryGateway protocol.
 *
 * <p>
 * Client must send Login before any other message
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
    public static final int BYTE_LENGTH = 76;

    /**
     * Where {@link #msgType()} starts, from the message's start.
     */
    public static final int MSG_TYPE_OFFSET = 0;

    /**
     * Where {@link #msgLength()} starts, from the message's start.
     */
    public static final int MSG_LENGTH_OFFSET = 2;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 4;

    /**
     * Where {@link #password()} starts, from the message's start.
     */
    public static final int PASSWORD_OFFSET = 20;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 52;

    /**
     * Where {@link #version()} starts, from the message's start.
     */
    public static final int VERSION_OFFSET = 56;

    private final TextView usernameView = new TextView(16, (byte) ' ', false, true);

    private final TextView passwordView = new TextView(32, (byte) '\u0000', false, true);

    private final TextView micView = new TextView(4, (byte) ' ', false, true);

    private final TextView versionView = new TextView(20, (byte) '\u0000', false, true);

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
     * Pillar stream message type
     *
     * @return the value, or null when the protocol declares none for {@link #msgTypeRaw()}
     */
    public MsgType msgType() {
        return MsgType.get(msgTypeRaw());
    }

    /**
     * Pillar stream message type
     *
     * @return the value as it was sent
     */
    public int msgTypeRaw() {
        return Codec.getShortLE(buffer, offset + MSG_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Total message length, including this header
     *
     * @return the value
     */
    public int msgLength() {
        return Codec.getShortLE(buffer, offset + MSG_LENGTH_OFFSET) & 0xFFFF;
    }

    /**
     * Unique identifier of the gateway session – SenderCompID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * User password in plain text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView password() {
        return passwordView.wrap(buffer, offset + PASSWORD_OFFSET);
    }

    /**
     * Market Identifier Code of the connected market.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * Market Identifier Code of the connected market.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Protocol version, should be 1.1
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView version() {
        return versionView.wrap(buffer, offset + VERSION_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MsgType msgType = msgType();
        if (msgType == null) {
            builder.append("msgType=").append(msgTypeRaw());
        }
        else {
            builder.append("msgType=").append(msgType.name());
        }
        builder.append(", msgLength=").append(msgLength());
        builder.append(", username=").append(username());
        builder.append(", password=").append(password());
        builder.append(", mic=").append(mic());
        builder.append(", version=").append(version());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
