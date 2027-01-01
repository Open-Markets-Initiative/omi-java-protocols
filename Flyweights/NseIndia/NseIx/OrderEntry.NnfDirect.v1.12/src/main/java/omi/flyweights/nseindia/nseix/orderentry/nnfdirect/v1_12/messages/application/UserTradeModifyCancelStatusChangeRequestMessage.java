package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application;

import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.TrdModCxlBit;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Codec;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Flyweight;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Message;

/**
 * Represents the UserTradeModifyCancelStatusChangeRequestMessage message from the OrderEntry protocol.
 *
 * <p>
 * Enables or disables trade modification or, with Alpha Char TX, trade cancellation for a user
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UserTradeModifyCancelStatusChangeRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "User Trade Modify Cancel Status Change Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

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
    public UserTradeModifyCancelStatusChangeRequestMessage() {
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
     * Id of the user signing on, or of the user to reset
     *
     * @return the value
     */
    public int userId() {
        return Codec.getIntBE(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * Trade modification or cancellation status to be set
     *
     * @return the value, or null when the protocol declares none for {@link #trdModCxlBitRaw()}
     */
    public TrdModCxlBit trdModCxlBit() {
        return TrdModCxlBit.get(trdModCxlBitRaw());
    }

    /**
     * Trade modification or cancellation status to be set
     *
     * @return the value as it was sent
     */
    public char trdModCxlBitRaw() {
        return (char) (buffer.getByte(offset + TRD_MOD_CXL_BIT_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userId=").append(userId());
        TrdModCxlBit trdModCxlBit = trdModCxlBit();
        if (trdModCxlBit == null) {
            builder.append(", trdModCxlBit=").append(trdModCxlBitRaw());
        }
        else {
            builder.append(", trdModCxlBit=").append(trdModCxlBit.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
