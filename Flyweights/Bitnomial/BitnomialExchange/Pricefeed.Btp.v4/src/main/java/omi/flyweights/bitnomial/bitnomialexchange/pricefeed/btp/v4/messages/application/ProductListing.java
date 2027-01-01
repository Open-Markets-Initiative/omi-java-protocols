package omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.messages.application;

import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Codec;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Flyweight;
import omi.flyweights.bitnomial.bitnomialexchange.pricefeed.btp.v4.types.Message;

/**
 * Represents the ProductListing message from the Pricefeed protocol.
 *
 * <p>
 * Product Listing (BTP version 4 onward): one per available product in reply to a List Products request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ProductListing extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Product Listing";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #listProductsId()} starts, from the message's start.
     */
    public static final int LIST_PRODUCTS_ID_OFFSET = 0;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ProductListing() {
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

    /**
     * Product ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long productId() {
        return Codec.getLongLE(buffer, offset + PRODUCT_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("listProductsId=").append(Long.toUnsignedString(listProductsId()));
        builder.append(", productId=").append(Long.toUnsignedString(productId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
