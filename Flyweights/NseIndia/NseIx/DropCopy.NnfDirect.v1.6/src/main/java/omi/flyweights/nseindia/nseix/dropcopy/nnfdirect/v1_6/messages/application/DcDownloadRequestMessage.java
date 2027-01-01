package omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application;

import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Codec;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Flyweight;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Message;

/**
 * Represents the DcDownloadRequestMessage message from the DropCopy protocol.
 *
 * <p>
 * Requests the trade download for one stream, named in the first byte of Alpha Char, from the time given in Sequence Number; only trade messages are sent
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcDownloadRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Download Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #sequenceNumber()} starts, from the message's start.
     */
    public static final int SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcDownloadRequestMessage() {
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
     * Time the last message was received by the user, taken from Time Stamp1 of the last trade confirmation's Message Header; zero to retrieve from the beginning of the trading day
     *
     * @return the whole number the double carries, or -1 when {@link #sequenceNumberRaw()} is no whole number from 0 to 2^53
     */
    public long sequenceNumber() {
        double carried = sequenceNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Time the last message was received by the user, taken from Time Stamp1 of the last trade confirmation's Message Header; zero to retrieve from the beginning of the trading day
     *
     * @return the double as it was sent
     */
    public double sequenceNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + SEQUENCE_NUMBER_OFFSET));
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        long sequenceNumber = sequenceNumber();
        if (sequenceNumber < 0) {
            builder.append("sequenceNumber=").append(sequenceNumberRaw());
        }
        else {
            builder.append("sequenceNumber=").append(sequenceNumber);
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
