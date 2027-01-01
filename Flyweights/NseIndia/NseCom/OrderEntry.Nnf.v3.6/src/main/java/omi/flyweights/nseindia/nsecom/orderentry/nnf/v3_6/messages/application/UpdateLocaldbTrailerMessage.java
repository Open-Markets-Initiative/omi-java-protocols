package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.messages.application;

import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Flyweight;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_6.types.Message;

/**
 * Represents the UpdateLocaldbTrailerMessage message from the OrderEntry protocol.
 *
 * <p>
 * 7308 UPDATE_LDB_HEADER 42 I, carried in the UPDATE_LOCAL_DB_TRAILER structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class UpdateLocaldbTrailerMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Update Localdb Trailer Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public UpdateLocaldbTrailerMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
