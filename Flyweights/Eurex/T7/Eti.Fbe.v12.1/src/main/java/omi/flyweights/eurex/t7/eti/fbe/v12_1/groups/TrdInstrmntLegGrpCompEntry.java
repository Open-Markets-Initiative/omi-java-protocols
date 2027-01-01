package omi.flyweights.eurex.t7.eti.fbe.v12_1.groups;

import omi.flyweights.eurex.t7.eti.fbe.v12_1.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v12_1.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Trd Instrmnt Leg Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class TrdInstrmntLegGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 24;

    /**
     * Where {@link #legSecurityId()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #legPrice()} starts, from the entry's start.
     */
    public static final int LEG_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #legPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_PRICE_DECIMALS = 8;

    /**
     * Where {@link #legQty()} starts, from the entry's start.
     */
    public static final int LEG_QTY_OFFSET = 16;

    /**
     * The decimal places of {@link #legQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_QTY_DECIMALS = 4;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public TrdInstrmntLegGrpCompEntry() {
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
     * Leg Security Id
     *
     * @return the value
     */
    public long legSecurityId() {
        return Codec.getLongLE(buffer, offset + LEG_SECURITY_ID_OFFSET);
    }

    /**
     * Leg Price
     *
     * @return the raw integer, the value times ten to the power of LEG_PRICE_DECIMALS
     */
    public long legPrice() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_OFFSET);
    }

    /**
     * Leg Qty
     *
     * @return the raw integer, the value times ten to the power of LEG_QTY_DECIMALS
     */
    public long legQty() {
        return Codec.getLongLE(buffer, offset + LEG_QTY_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legSecurityId=").append(legSecurityId());
        builder.append(", legPrice=").append(legPrice());
        builder.append(", legQty=").append(legQty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
