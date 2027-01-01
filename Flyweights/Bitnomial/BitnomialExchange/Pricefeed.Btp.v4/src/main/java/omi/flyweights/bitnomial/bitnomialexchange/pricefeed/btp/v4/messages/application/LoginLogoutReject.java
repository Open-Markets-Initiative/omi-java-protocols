package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application;

import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.enums.RejectReason;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Flyweight;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Message;

/**
 * Represents the LoginLogoutReject message from the Pricefeed protocol.
 *
 * <p>
 * Login/out reply: the login or logout is rejected
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginLogoutReject extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Logout Reject";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #rejectReason()} starts, from the message's start.
     */
    public static final int REJECT_REASON_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginLogoutReject() {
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
     * See Login/out Reject Reason
     *
     * @return the value, or null when the protocol declares none for {@link #rejectReasonRaw()}
     */
    public RejectReason rejectReason() {
        return RejectReason.get(rejectReasonRaw());
    }

    /**
     * See Login/out Reject Reason
     *
     * @return the value as it was sent
     */
    public short rejectReasonRaw() {
        return (short) (buffer.getByte(offset + REJECT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        RejectReason rejectReason = rejectReason();
        if (rejectReason == null) {
            builder.append("rejectReason=").append(rejectReasonRaw());
        }
        else {
            builder.append("rejectReason=").append(rejectReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
