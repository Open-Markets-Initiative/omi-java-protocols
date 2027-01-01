package omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.messages.application;

import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Codec;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Flyweight;
import omi.flyweights.nseindia.nseix.dropcopy.nnfdirect.v1_6.types.Message;

/**
 * Represents the DcOrdTrdRequestMessage message from the DropCopy protocol.
 *
 * <p>
 * Requests the order and trade download for one stream, named in the first byte of Alpha Char, from the time given in Sequence Number; orders are sent first, then trades, then live messages
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class DcOrdTrdRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Dc Ord Trd Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #orderTradeSequenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_TRADE_SEQUENCE_NUMBER_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public DcOrdTrdRequestMessage() {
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
     * Time the last message was received by the user, taken from Time Stamp1 of the last order or trade confirmation's Message Header; zero to retrieve from the beginning of the trading day
     *
     * @return the whole number the double carries, or -1 when {@link #orderTradeSequenceNumberRaw()} is no whole number from 0 to 2^53
     */
    public long orderTradeSequenceNumber() {
        double carried = orderTradeSequenceNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Time the last message was received by the user, taken from Time Stamp1 of the last order or trade confirmation's Message Header; zero to retrieve from the beginning of the trading day
     *
     * @return the double as it was sent
     */
    public double orderTradeSequenceNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + ORDER_TRADE_SEQUENCE_NUMBER_OFFSET));
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        long orderTradeSequenceNumber = orderTradeSequenceNumber();
        if (orderTradeSequenceNumber < 0) {
            builder.append("orderTradeSequenceNumber=").append(orderTradeSequenceNumberRaw());
        }
        else {
            builder.append("orderTradeSequenceNumber=").append(orderTradeSequenceNumber);
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
