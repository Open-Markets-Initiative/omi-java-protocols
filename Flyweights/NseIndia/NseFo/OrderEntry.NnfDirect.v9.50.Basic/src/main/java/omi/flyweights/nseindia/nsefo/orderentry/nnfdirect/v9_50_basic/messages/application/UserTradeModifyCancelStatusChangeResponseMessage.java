package omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.messages.application;

import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Codec;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Flyweight;
import omi.flyweights.nseindia.nsefo.orderentry.nnfdirect.v9_50_basic.types.Message;

/**
 * Represents the UserTradeModifyCancelStatusChangeResponseMessage message from the OrderEntry protocol.
 *
 * <p>
 * Confirms the trade modify and cancel permission change
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UserTradeModifyCancelStatusChangeResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "User Trade Modify Cancel Status Change Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 6;

    /**
     * Where {@link #userId()} starts, from the message's start.
     */
    public static final int USER_ID_OFFSET = 0;

    /**
     * Where {@link #trdModCxlBit()} starts, from the message's start.
     */
    public static final int TRD_MOD_CXL_BIT_OFFSET = 4;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UserTradeModifyCancelStatusChangeResponseMessage() {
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
     * Id of the user signing on
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Trade modify and cancel permission
     *
     * @return the character
     */
    public char trdModCxlBit() {
        return (char) (buffer.getByte(offset + TRD_MOD_CXL_BIT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userId=").append(userId());
        builder.append(", trdModCxlBit=").append(trdModCxlBit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
