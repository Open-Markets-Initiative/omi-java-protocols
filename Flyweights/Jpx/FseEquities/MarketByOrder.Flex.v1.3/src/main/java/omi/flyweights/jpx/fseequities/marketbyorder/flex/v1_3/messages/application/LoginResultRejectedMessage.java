package omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.messages.application;

import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.enums.ResultCode;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.types.Flyweight;
import omi.flyweights.jpx.fseequities.marketbyorder.flex.v1_3.types.Message;

/**
 * Represents the LoginResultRejectedMessage message from the MarketByOrder protocol.
 *
 * <p>
 * Tcp login response rejecting the request. Same layout as the accepted response; Result Code carries the reason the request failed.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginResultRejectedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Result Rejected Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #multicastGroupNumber()} starts, from the message's start.
     */
    public static final int MULTICAST_GROUP_NUMBER_OFFSET = 0;

    /**
     * Where {@link #resultCode()} starts, from the message's start.
     */
    public static final int RESULT_CODE_OFFSET = 1;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginResultRejectedMessage() {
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
     * Multicast Group Number for the request target
     *
     * @return the value
     */
    public short multicastGroupNumber() {
        return (short) (buffer.getByte(offset + MULTICAST_GROUP_NUMBER_OFFSET) & 0xFF);
    }

    /**
     * Set to the result code of the login request
     *
     * @return the value, or null when the protocol declares none for {@link #resultCodeRaw()}
     */
    public ResultCode resultCode() {
        return ResultCode.get(resultCodeRaw());
    }

    /**
     * Set to the result code of the login request
     *
     * @return the value as it was sent
     */
    public char resultCodeRaw() {
        return (char) (buffer.getByte(offset + RESULT_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("multicastGroupNumber=").append(multicastGroupNumber());
        ResultCode resultCode = resultCode();
        if (resultCode == null) {
            builder.append(", resultCode=").append(resultCodeRaw());
        }
        else {
            builder.append(", resultCode=").append(resultCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
