package omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.messages.application;

import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.BookType;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.enums.CounterOrderMktType;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Codec;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Flyweight;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.Message;
import omi.flyweights.nseindia.nseix.orderentry.nnfdirect.v1_12.types.TextView;

/**
 * Represents the NltOrderInquiryResponseMessage message from the OrderEntry protocol.
 *
 * <p>
 * One negotiated large trade counter order, in answer to the inquiry
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NltOrderInquiryResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Nlt Order Inquiry Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #tokenNo()} starts, from the message's start.
     */
    public static final int TOKEN_NO_OFFSET = 0;

    /**
     * Where {@link #counterOrderMktType()} starts, from the message's start.
     */
    public static final int COUNTER_ORDER_MKT_TYPE_OFFSET = 4;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 6;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 10;

    /**
     * Where {@link #bookType()} starts, from the message's start.
     */
    public static final int BOOK_TYPE_OFFSET = 14;

    /**
     * Where {@link #orderNumber()} starts, from the message's start.
     */
    public static final int ORDER_NUMBER_OFFSET = 24;

    /**
     * Where {@link #counterBrokerId()} starts, from the message's start.
     */
    public static final int COUNTER_BROKER_ID_OFFSET = 32;

    private final TextView counterBrokerIdView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NltOrderInquiryResponseMessage() {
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
     * Token number of the contract the order was placed on
     *
     * @return the value
     */
    public int tokenNo() {
        return Codec.getIntBE(buffer, offset + TOKEN_NO_OFFSET);
    }

    /**
     * Market of the counter order
     *
     * @return the value, or null when the protocol declares none for {@link #counterOrderMktTypeRaw()}
     */
    public CounterOrderMktType counterOrderMktType() {
        return CounterOrderMktType.get(counterOrderMktTypeRaw());
    }

    /**
     * Market of the counter order
     *
     * @return the value as it was sent
     */
    public short counterOrderMktTypeRaw() {
        return Codec.getShortBE(buffer, offset + COUNTER_ORDER_MKT_TYPE_OFFSET);
    }

    /**
     * New price of the order, zero to make it a market order
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Latest image of the order's volume
     *
     * @return the value
     */
    public int volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET);
    }

    /**
     * Book type of the counter order
     *
     * @return the value, or null when the protocol declares none for {@link #bookTypeRaw()}
     */
    public BookType bookType() {
        return BookType.get(bookTypeRaw());
    }

    /**
     * Book type of the counter order
     *
     * @return the value as it was sent
     */
    public short bookTypeRaw() {
        return Codec.getShortBE(buffer, offset + BOOK_TYPE_OFFSET);
    }

    /**
     * Order number of the order to be modified
     *
     * @return the whole number the double carries, or -1 when {@link #orderNumberRaw()} is no whole number from 0 to 2^53
     */
    public long orderNumber() {
        double carried = orderNumberRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Order number of the order to be modified
     *
     * @return the double as it was sent
     */
    public double orderNumberRaw() {
        return Double.longBitsToDouble(Codec.getLongBE(buffer, offset + ORDER_NUMBER_OFFSET));
    }

    /**
     * Trading member Id of the counter party
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterBrokerId() {
        return counterBrokerIdView.wrap(buffer, offset + COUNTER_BROKER_ID_OFFSET);
    }

    /**
     * Trading member Id of the counter party
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long counterBrokerIdRaw() {
        return Codec.getUnsigned5BE(buffer, offset + COUNTER_BROKER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tokenNo=").append(tokenNo());
        CounterOrderMktType counterOrderMktType = counterOrderMktType();
        if (counterOrderMktType == null) {
            builder.append(", counterOrderMktType=").append(counterOrderMktTypeRaw());
        }
        else {
            builder.append(", counterOrderMktType=").append(counterOrderMktType.name());
        }
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        BookType bookType = bookType();
        if (bookType == null) {
            builder.append(", bookType=").append(bookTypeRaw());
        }
        else {
            builder.append(", bookType=").append(bookType.name());
        }
        long orderNumber = orderNumber();
        if (orderNumber < 0) {
            builder.append(", orderNumber=").append(orderNumberRaw());
        }
        else {
            builder.append(", orderNumber=").append(orderNumber);
        }
        builder.append(", counterBrokerId=").append(counterBrokerId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
