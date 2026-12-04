package omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.messages.application;

import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.enums.ResultCode;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Codec;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Flyweight;
import omi.flyweights.asianext.asianextderivatives.tradingprotocol.atp.v1_2.types.Message;

/**
 * Represents the LoginResponseMessage message from the TradingProtocol protocol.
 *
 * <p>
 * The Login Response message is sent by AsiaNext to acknowledge a Login request, and either accept or reject it.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #resultCode()} starts, from the message's start.
     */
    public static final int RESULT_CODE_OFFSET = 0;

    /**
     * Where {@link #clientSeqNo()} starts, from the message's start.
     */
    public static final int CLIENT_SEQ_NO_OFFSET = 1;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginResponseMessage() {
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
     * Set to 0 for successful login
     *
     * @return the value, or null when the protocol declares none for {@link #resultCodeRaw()}
     */
    public ResultCode resultCode() {
        return ResultCode.get(resultCodeRaw());
    }

    /**
     * Set to 0 for successful login
     *
     * @return the value as it was sent
     */
    public short resultCodeRaw() {
        return (short) (buffer.getByte(offset + RESULT_CODE_OFFSET) & 0xFF);
    }

    /**
     * Next sequence number AsiaNext expects to receive
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long clientSeqNo() {
        return Codec.getLongLE(buffer, offset + CLIENT_SEQ_NO_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ResultCode resultCode = resultCode();
        if (resultCode == null) {
            builder.append("resultCode=").append(resultCodeRaw());
        }
        else {
            builder.append("resultCode=").append(resultCode.name());
        }
        builder.append(", clientSeqNo=").append(Long.toUnsignedString(clientSeqNo()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
