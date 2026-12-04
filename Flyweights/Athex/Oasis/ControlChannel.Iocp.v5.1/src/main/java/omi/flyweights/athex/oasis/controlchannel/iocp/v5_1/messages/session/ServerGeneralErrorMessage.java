package omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.messages.session;

import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums.Errorid;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.enums.Errortype;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Codec;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Flyweight;
import omi.flyweights.athex.oasis.controlchannel.iocp.v5_1.types.Message;

/**
 * Represents the ServerGeneralErrorMessage message from the ControlChannel protocol.
 *
 * <p>
 * Sent by the Iocp when a systemic or transaction error occurs
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ServerGeneralErrorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Server General Error Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 7;

    /**
     * Where {@link #snum()} starts, from the message's start.
     */
    public static final int SNUM_OFFSET = 0;

    /**
     * Where {@link #errortype()} starts, from the message's start.
     */
    public static final int ERRORTYPE_OFFSET = 4;

    /**
     * Where {@link #errorid()} starts, from the message's start.
     */
    public static final int ERRORID_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ServerGeneralErrorMessage() {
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
     * Packet's Serial number, for future use
     *
     * @return the value
     */
    public int snum() {
        return Codec.getIntLE(buffer, offset + SNUM_OFFSET);
    }

    /**
     * The error type
     *
     * @return the value, or null when the protocol declares none for {@link #errortypeRaw()}
     */
    public Errortype errortype() {
        return Errortype.get(errortypeRaw());
    }

    /**
     * The error type
     *
     * @return the value as it was sent
     */
    public char errortypeRaw() {
        return (char) (buffer.getByte(offset + ERRORTYPE_OFFSET) & 0xFF);
    }

    /**
     * The error ID
     *
     * @return the value, or null when the protocol declares none for {@link #erroridRaw()}
     */
    public Errorid errorid() {
        return Errorid.get(erroridRaw());
    }

    /**
     * The error ID
     *
     * @return the value as it was sent
     */
    public short erroridRaw() {
        return Codec.getShortLE(buffer, offset + ERRORID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("snum=").append(snum());
        Errortype errortype = errortype();
        if (errortype == null) {
            builder.append(", errortype=").append(errortypeRaw());
        }
        else {
            builder.append(", errortype=").append(errortype.name());
        }
        Errorid errorid = errorid();
        if (errorid == null) {
            builder.append(", errorid=").append(erroridRaw());
        }
        else {
            builder.append(", errorid=").append(errorid.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
