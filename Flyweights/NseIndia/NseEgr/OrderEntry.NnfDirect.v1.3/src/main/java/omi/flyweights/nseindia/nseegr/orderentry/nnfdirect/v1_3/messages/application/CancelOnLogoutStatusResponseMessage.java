package omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.messages.application;

import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Codec;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Flyweight;
import omi.flyweights.nseindia.nseegr.orderentry.nnfdirect.v1_3.types.Message;

/**
 * Represents the CancelOnLogoutStatusResponseMessage message from the OrderEntry protocol.
 *
 * <p>
 * Sent as COL_USER_STATUS_CHANGE _OUT
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CancelOnLogoutStatusResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cancel On Logout Status Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 0;

    /**
     * Where {@link #coloUserBit()} starts, from the message's start.
     */
    public static final int COLO_USER_BIT_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CancelOnLogoutStatusResponseMessage() {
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
     * This field should contain User ID of user/broker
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
    public char coloUserBit() {
        return (char) (buffer.getByte(offset + COLO_USER_BIT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userId=").append(userId());
        builder.append(", coloUserBit=").append(coloUserBit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
