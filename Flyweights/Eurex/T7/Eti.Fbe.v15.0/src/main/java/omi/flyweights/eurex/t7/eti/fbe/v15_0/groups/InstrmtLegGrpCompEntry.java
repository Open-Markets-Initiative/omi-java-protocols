package omi.flyweights.eurex.t7.eti.fbe.v15_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.LegSecurityType;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.LegSide;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Instrmt Leg Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class InstrmtLegGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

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
     * Where {@link #legSymbol()} starts, from the entry's start.
     */
    public static final int LEG_SYMBOL_OFFSET = 16;

    /**
     * Where {@link #legRatioQty()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_QTY_OFFSET = 20;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 24;

    /**
     * Where {@link #legSecurityType()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_TYPE_OFFSET = 25;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public InstrmtLegGrpCompEntry() {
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
     * Leg Symbol
     *
     * @return the value
     */
    public int legSymbol() {
        return Codec.getIntLE(buffer, offset + LEG_SYMBOL_OFFSET);
    }

    /**
     * Leg Ratio Qty
     *
     * @return the value
     */
    public long legRatioQty() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Leg Side
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * Leg Side
     *
     * @return the value as it was sent
     */
    public short legSideRaw() {
        return (short) (buffer.getByte(offset + LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Leg Security Type
     *
     * @return the value, or null when the protocol declares none for {@link #legSecurityTypeRaw()}
     */
    public LegSecurityType legSecurityType() {
        return LegSecurityType.get(legSecurityTypeRaw());
    }

    /**
     * Leg Security Type
     *
     * @return the value as it was sent
     */
    public short legSecurityTypeRaw() {
        return (short) (buffer.getByte(offset + LEG_SECURITY_TYPE_OFFSET) & 0xFF);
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
        builder.append(", legSymbol=").append(legSymbol());
        builder.append(", legRatioQty=").append(legRatioQty());
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        LegSecurityType legSecurityType = legSecurityType();
        if (legSecurityType == null) {
            builder.append(", legSecurityType=").append(legSecurityTypeRaw());
        }
        else {
            builder.append(", legSecurityType=").append(legSecurityType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
