package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_31.messages.application;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_31.enums.LogOutReasonCode;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_31.types.Flyweight;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_31.types.Message;

/**
 * Represents the LogoutMessage message from the OrderEntryGateway protocol.
 *
 * <p>
 * LogoutMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogoutMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logout Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #logOutReasonCode()} starts, from the message's start.
     */
    public static final int LOG_OUT_REASON_CODE_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogoutMessage() {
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
     * logOutReasonCode
     *
     * @return the value, or null when the protocol declares none for {@link #logOutReasonCodeRaw()}
     */
    public LogOutReasonCode logOutReasonCode() {
        return LogOutReasonCode.get(logOutReasonCodeRaw());
    }

    /**
     * logOutReasonCode
     *
     * @return the value as it was sent
     */
    public short logOutReasonCodeRaw() {
        return (short) (buffer.getByte(offset + LOG_OUT_REASON_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        LogOutReasonCode logOutReasonCode = logOutReasonCode();
        if (logOutReasonCode == null) {
            builder.append("logOutReasonCode=").append(logOutReasonCodeRaw());
        }
        else {
            builder.append("logOutReasonCode=").append(logOutReasonCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
