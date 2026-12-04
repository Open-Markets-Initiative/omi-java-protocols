package omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.messages.session;

import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.enums.ReasonCode;
import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.Flyweight;
import omi.flyweights.imperative.intelligentcross.snapshot.aspen.v1_08.types.Message;

/**
 * Represents the LoginRejectMessage message from the Snapshot protocol.
 *
 * <p>
 * Sent by the server when the login is rejected
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginRejectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Reject Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #reasonCode()} starts, from the message's start.
     */
    public static final int REASON_CODE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginRejectMessage() {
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
     * Reject Reason
     *
     * @return the value, or null when the protocol declares none for {@link #reasonCodeRaw()}
     */
    public ReasonCode reasonCode() {
        return ReasonCode.get(reasonCodeRaw());
    }

    /**
     * Reject Reason
     *
     * @return the value as it was sent
     */
    public char reasonCodeRaw() {
        return (char) (buffer.getByte(offset + REASON_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ReasonCode reasonCode = reasonCode();
        if (reasonCode == null) {
            builder.append("reasonCode=").append(reasonCodeRaw());
        }
        else {
            builder.append("reasonCode=").append(reasonCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
