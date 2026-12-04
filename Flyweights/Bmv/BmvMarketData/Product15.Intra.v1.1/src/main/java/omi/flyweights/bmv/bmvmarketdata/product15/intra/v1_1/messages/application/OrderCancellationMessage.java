package omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.messages.application;

import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Codec;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Flyweight;
import omi.flyweights.bmv.bmvmarketdata.product15.intra.v1_1.types.Message;

/**
 * Represents the OrderCancellationMessage message from the Product15 protocol.
 *
 * <p>
 * This message fully eliminates the order from the trading floor.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderCancellationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Cancellation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #instrumentNumber()} starts, from the message's start.
     */
    public static final int INSTRUMENT_NUMBER_OFFSET = 0;

    /**
     * Where {@link #date()} starts, from the message's start.
     */
    public static final int DATE_OFFSET = 4;

    /**
     * Where {@link #number()} starts, from the message's start.
     */
    public static final int NUMBER_OFFSET = 12;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderCancellationMessage() {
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
     * Always zero
     *
     * @return the value
     */
    public int instrumentNumber() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_NUMBER_OFFSET);
    }

    /**
     * Date for the addition of order
     *
     * @return the value
     */
    public long date() {
        return Codec.getLongBE(buffer, offset + DATE_OFFSET);
    }

    /**
     * Virtual trade number
     *
     * @return the value
     */
    public int number() {
        return Codec.getIntBE(buffer, offset + NUMBER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentNumber=").append(instrumentNumber());
        builder.append(", date=").append(date());
        builder.append(", number=").append(number());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
