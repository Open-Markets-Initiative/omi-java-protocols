package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.LoginResult;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;

/**
 * Represents the LoginResponse message from the OrderEntry protocol.
 *
 * <p>
 * The login response message. The result field describes the login status, indicating whether the login was successful or not (i.e. successful login)
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #loginResult()} starts, from the message's start.
     */
    public static final int LOGIN_RESULT_OFFSET = 0;

    /**
     * Where {@link #nextExpectedSeqNum()} starts, from the message's start.
     */
    public static final int NEXT_EXPECTED_SEQ_NUM_OFFSET = 1;

    /**
     * Where {@link #lastReplaySeqNum()} starts, from the message's start.
     */
    public static final int LAST_REPLAY_SEQ_NUM_OFFSET = 5;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginResponse() {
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
     * Login response status code
     *
     * @return the value, or null when the protocol declares none for {@link #loginResultRaw()}
     */
    public LoginResult loginResult() {
        return LoginResult.get(loginResultRaw());
    }

    /**
     * Login response status code
     *
     * @return the value as it was sent
     */
    public short loginResultRaw() {
        return (short) (buffer.getByte(offset + LOGIN_RESULT_OFFSET) & 0xFF);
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
     * Last replay sequence number
     *
     * @return the value
     */
    public long lastReplaySeqNum() {
        return Codec.getIntLE(buffer, offset + LAST_REPLAY_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * ID of the session
     *
     * @return the value
     */
    public int sessionId() {
        return Codec.getShortLE(buffer, offset + SESSION_ID_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        LoginResult loginResult = loginResult();
        if (loginResult == null) {
            builder.append("loginResult=").append(loginResultRaw());
        }
        else {
            builder.append("loginResult=").append(loginResult.name());
        }
        builder.append(", nextExpectedSeqNum=").append(nextExpectedSeqNum());
        builder.append(", lastReplaySeqNum=").append(lastReplaySeqNum());
        builder.append(", sessionId=").append(sessionId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
