package omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.messages.application;

import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.Codec;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.Flyweight;
import omi.flyweights.nseindia.nsecom.orderentry.nnf.v3_5.types.Message;

/**
 * Represents the BcastAssetMstrChgMessage message from the OrderEntry protocol.
 *
 * <p>
 * Bcast Asset Mstr Chg, carried in the MS_DOWNLOAD_ASSET structure
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BcastAssetMstrChgMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Bcast Asset Mstr Chg Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 392;

    /**
     * Where {@link #noOfRecords()} starts, from the message's start.
     */
    public static final int NO_OF_RECORDS_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BcastAssetMstrChgMessage() {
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
     * This field contains the number of records sent for updation
     *
     * @return the value
     */
    public short noOfRecords() {
        return Codec.getShortBE(buffer, offset + NO_OF_RECORDS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("noOfRecords=").append(noOfRecords());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
