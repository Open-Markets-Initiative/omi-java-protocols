package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.OrdType;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.ProductComplex;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.Side;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Multi Leg Ord Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MultiLegOrdGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #maxPricePercentage()} starts, from the entry's start.
     */
    public static final int MAX_PRICE_PERCENTAGE_OFFSET = 16;

    /**
     * The decimal places of {@link #maxPricePercentage()}: its raw integer is the value times ten to this power.
     */
    public static final int MAX_PRICE_PERCENTAGE_DECIMALS = 8;

    /**
     * Where {@link #messageTag()} starts, from the entry's start.
     */
    public static final int MESSAGE_TAG_OFFSET = 24;

    /**
     * Where {@link #marketSegmentId()} starts, from the entry's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 28;

    /**
     * Where {@link #orderQty()} starts, from the entry's start.
     */
    public static final int ORDER_QTY_OFFSET = 32;

    /**
     * Where {@link #productComplex()} starts, from the entry's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 36;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 37;

    /**
     * Where {@link #ordType()} starts, from the entry's start.
     */
    public static final int ORD_TYPE_OFFSET = 38;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MultiLegOrdGrpCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Max Price Percentage
     *
     * @return the raw integer, the value times ten to the power of MAX_PRICE_PERCENTAGE_DECIMALS
     */
    public long maxPricePercentage() {
        return Codec.getLongLE(buffer, offset + MAX_PRICE_PERCENTAGE_OFFSET);
    }

    /**
     * Message Tag
     *
     * @return the value
     */
    public int messageTag() {
        return Codec.getIntLE(buffer, offset + MESSAGE_TAG_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Order Qty
     *
     * @return the value
     */
    public int orderQty() {
        return Codec.getIntLE(buffer, offset + ORDER_QTY_OFFSET);
    }

    /**
     * Product Complex
     *
     * @return the value, or null when the protocol declares none for {@link #productComplexRaw()}
     */
    public ProductComplex productComplex() {
        return ProductComplex.get(productComplexRaw());
    }

    /**
     * Product Complex
     *
     * @return the value as it was sent
     */
    public short productComplexRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_COMPLEX_OFFSET) & 0xFF);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Ord Type
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * Ord Type
     *
     * @return the value as it was sent
     */
    public short ordTypeRaw() {
        return (short) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", price=").append(price());
        builder.append(", maxPricePercentage=").append(maxPricePercentage());
        builder.append(", messageTag=").append(messageTag());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", orderQty=").append(orderQty());
        ProductComplex productComplex = productComplex();
        if (productComplex == null) {
            builder.append(", productComplex=").append(productComplexRaw());
        }
        else {
            builder.append(", productComplex=").append(productComplex.name());
        }
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
