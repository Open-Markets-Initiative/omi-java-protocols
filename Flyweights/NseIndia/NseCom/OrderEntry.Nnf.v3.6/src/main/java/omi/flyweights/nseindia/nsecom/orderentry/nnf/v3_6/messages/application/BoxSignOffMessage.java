package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application;

import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Codec;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Flyweight;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Message;

/**
 * Represents the BoxSignOffMessage message from the OrderEntry protocol.
 *
 * <p>
 * 20322 MS_BOX_SIGN_OFF 42 I * I/B - Interactive/Broadcast List of Transaction Codes Containing Timestamp in Nanoseconds The trascation codes that will contain timestamp in nanoseconds from 01-Jan-1980 00:00:00 are listed in following table, carried in the MS_BOX_SIGN_OFF structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BoxSignOffMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Box Sign Off Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #boxId()} starts, from the message's start.
     */
    public static final int BOX_ID_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BoxSignOffMessage() {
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
     * Exchange provided Box ID to be used for this connection
     *
     * @return the value
     */
    public short boxId() {
        return Codec.getShortBE(buffer, offset + BOX_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("boxId=").append(boxId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
