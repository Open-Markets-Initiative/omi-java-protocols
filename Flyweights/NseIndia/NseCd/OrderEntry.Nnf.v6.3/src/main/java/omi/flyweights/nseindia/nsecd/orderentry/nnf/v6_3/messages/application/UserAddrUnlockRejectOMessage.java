package omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.messages.application;

import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.Codec;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.Flyweight;
import omi.flyweights.nseindia.nsecd.orderentry.nnf.v6_3.types.Message;

/**
 * Represents the UserAddrUnlockRejectOMessage message from the OrderEntry protocol.
 *
 * <p>
 * 5484 USER_ADDR_UNLOCK_APPROVE 76 I, carried in the USER_ADDR_UNLOCK_APPROVE_FO structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UserAddrUnlockRejectOMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "User Addr Unlock Reject O Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UserAddrUnlockRejectOMessage() {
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userId=").append(userId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
