package omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.messages.session;

import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums.Result;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Codec;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Flyweight;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Message;

/**
 * Represents the ServerLoginMessage message from the ControlChannel protocol.
 *
 * <p>
 * Sent by the Iocp in reply to a client's 'CL' request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ServerLoginMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Server Login Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #result()} starts, from the message's start.
     */
    public static final int RESULT_OFFSET = 0;

    /**
     * Where {@link #snum()} starts, from the message's start.
     */
    public static final int SNUM_OFFSET = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ServerLoginMessage() {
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
     * The result of the server's reply: 0 for success, otherwise an error code of Appendix II
     *
     * @return the value, or null when the protocol declares none for {@link #resultRaw()}
     */
    public Result result() {
        return Result.get(resultRaw());
    }

    /**
     * The result of the server's reply: 0 for success, otherwise an error code of Appendix II
     *
     * @return the value as it was sent
     */
    public short resultRaw() {
        return Codec.getShortLE(buffer, offset + RESULT_OFFSET);
    }

    /**
     * Packet's Serial number, for future use
     *
     * @return the value
     */
    public int snum() {
        return Codec.getIntLE(buffer, offset + SNUM_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        Result result = result();
        if (result == null) {
            builder.append("result=").append(resultRaw());
        }
        else {
            builder.append("result=").append(result.name());
        }
        builder.append(", snum=").append(snum());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
