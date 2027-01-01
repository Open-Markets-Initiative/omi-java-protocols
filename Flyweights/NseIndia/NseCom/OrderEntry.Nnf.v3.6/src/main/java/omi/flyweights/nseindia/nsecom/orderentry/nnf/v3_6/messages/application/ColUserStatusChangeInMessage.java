package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application;

import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Codec;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Flyweight;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Message;

/**
 * Represents the ColUserStatusChangeInMessage message from the OrderEntry protocol.
 *
 * <p>
 * 5744 COL_USER_STATUS_CHANGE_ 52 I REQ, carried in the COL_USER_STATUS_CHANGE_REQ structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ColUserStatusChangeInMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Col User Status Change In Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 0;

    /**
     * Where {@link #colUserBit()} starts, from the message's start.
     */
    public static final int COL_USER_BIT_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ColUserStatusChangeInMessage() {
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
     * UserID
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * This field should contain user’s COL status to be set
     *
     * @return the character
     */
    public char colUserBit() {
        return (char) (buffer.getByte(offset + COL_USER_BIT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userId=").append(userId());
        builder.append(", colUserBit=").append(colUserBit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
