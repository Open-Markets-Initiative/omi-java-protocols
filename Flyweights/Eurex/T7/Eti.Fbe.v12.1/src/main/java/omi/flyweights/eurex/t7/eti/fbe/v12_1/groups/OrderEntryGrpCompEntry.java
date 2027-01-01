package omi.flyweights.eurex.t7.eti.fbe.v12_1.groups;

import omi.flyweights.eurex.t7.eti.fbe.v12_1.enums.ProductComplex;
import omi.flyweights.eurex.t7.eti.fbe.v12_1.enums.Side;
import omi.flyweights.eurex.t7.eti.fbe.v12_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v12_1.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Order Entry Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OrderEntryGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 0;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    /**
     * Where {@link #orderQty()} starts, from the entry's start.
     */
    public static final int ORDER_QTY_OFFSET = 8;

    /**
     * The decimal places of {@link #orderQty()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_QTY_DECIMALS = 4;

    /**
     * Where {@link #marketSegmentId()} starts, from the entry's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 16;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 24;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 32;

    /**
     * Where {@link #productComplex()} starts, from the entry's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 33;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OrderEntryGrpCompEntry() {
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
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Order Qty
     *
     * @return the raw integer, the value times ten to the power of ORDER_QTY_DECIMALS
     */
    public long orderQty() {
        return Codec.getLongLE(buffer, offset + ORDER_QTY_OFFSET);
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
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("price=").append(price());
        builder.append(", orderQty=").append(orderQty());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", securityId=").append(securityId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        ProductComplex productComplex = productComplex();
        if (productComplex == null) {
            builder.append(", productComplex=").append(productComplexRaw());
        }
        else {
            builder.append(", productComplex=").append(productComplex.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
