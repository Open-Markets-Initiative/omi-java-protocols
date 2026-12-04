package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.Result;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the LoginResponse message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Response to a Login message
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
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #result()} starts, from the message's start.
     */
    public static final int RESULT_OFFSET = 0;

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
     * see the LoginResult description
     *
     * @return the value, or null when the protocol declares none for {@link #resultRaw()}
     */
    public Result result() {
        return Result.get(resultRaw());
    }

    /**
     * see the LoginResult description
     *
     * @return the value as it was sent
     */
    public short resultRaw() {
        return (short) (buffer.getByte(offset + RESULT_OFFSET) & 0xFF);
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
