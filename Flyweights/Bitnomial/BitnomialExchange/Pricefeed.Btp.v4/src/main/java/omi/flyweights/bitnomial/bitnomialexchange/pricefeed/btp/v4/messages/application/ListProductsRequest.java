package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application;

import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Codec;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Flyweight;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Message;

/**
 * Represents the ListProductsRequest message from the Pricefeed protocol.
 *
 * <p>
 * List Products request (BTP version 4 onward): asks for the products currently available for subscription, answered with one Product Listing per product and a Product Listing End
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ListProductsRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "List Products Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #listProductsId()} starts, from the message's start.
     */
    public static final int LIST_PRODUCTS_ID_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ListProductsRequest() {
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
     * Listing ID from customer, echoed on every reply message
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long listProductsId() {
        return Codec.getLongLE(buffer, offset + LIST_PRODUCTS_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("listProductsId=").append(Long.toUnsignedString(listProductsId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
