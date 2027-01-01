package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.TextView;

/**
 * Represents the Login message from the OrderEntry protocol.
 *
 * <p>
 * The login message authenticates a user establishing a connection to the trading port service. The login message must be the first message sent by the client application to request the initiation of a trading port session
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Login extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #version()} starts, from the message's start.
     */
    public static final int VERSION_OFFSET = 0;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 2;

    /**
     * Where {@link #connectionId()} starts, from the message's start.
     */
    public static final int CONNECTION_ID_OFFSET = 10;

    /**
     * Where {@link #nextExpectedSeqNum()} starts, from the message's start.
     */
    public static final int NEXT_EXPECTED_SEQ_NUM_OFFSET = 12;

    /**
     * Where {@link #lastSentSeqNum()} starts, from the message's start.
     */
    public static final int LAST_SENT_SEQ_NUM_OFFSET = 16;

    private final TextView tokenView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Login() {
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
     * Indicates the version of the protocol in which the message is defined
     *
     * @return the value
     */
    public int version() {
        return Codec.getShortLE(buffer, offset + VERSION_OFFSET) & 0xFFFF;
    }

    /**
     * The security data required for authentication, which is a token received by the exchange member during the registration process
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView token() {
        return tokenView.wrap(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * The security data required for authentication, which is a token received by the exchange member during the registration process
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long tokenRaw() {
        return Codec.getLongBE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * ID of the connection
     *
     * @return the value
     */
    public int connectionId() {
        return Codec.getShortLE(buffer, offset + CONNECTION_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Next expected message sequence number value to be received
     *
     * @return the value
     */
    public long nextExpectedSeqNum() {
        return Codec.getIntLE(buffer, offset + NEXT_EXPECTED_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last sent sequence number
     *
     * @return the value
     */
    public long lastSentSeqNum() {
        return Codec.getIntLE(buffer, offset + LAST_SENT_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("version=").append(version());
        builder.append(", token=").append(token());
        builder.append(", connectionId=").append(connectionId());
        builder.append(", nextExpectedSeqNum=").append(nextExpectedSeqNum());
        builder.append(", lastSentSeqNum=").append(lastSentSeqNum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
