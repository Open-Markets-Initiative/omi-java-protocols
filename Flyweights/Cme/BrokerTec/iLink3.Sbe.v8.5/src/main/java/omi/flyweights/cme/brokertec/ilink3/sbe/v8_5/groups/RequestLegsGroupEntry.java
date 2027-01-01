package omi.flyweights.cme.brokertec.ilink3.sbe.v8_5.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_5.enums.LegSide;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_5.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_5.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Request Legs Group.
 *
 * <p>
 * Up to 26 legs (i.e., repeating groups) supported for UDS for options. Up to 40 legs (i.e., repeating groups) supported for UDS for futures. Will be set to 0 for REPO
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RequestLegsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #legPrice()} starts, from the entry's start.
     */
    public static final int LEG_PRICE_OFFSET = 0;

    /**
     * The decimal places of {@link #legPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_PRICE_DECIMALS = 9;

    /**
     * Where {@link #legSecurityId()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #mantissa()} starts, from the entry's start.
     */
    public static final int MANTISSA_OFFSET = 12;

    /**
     * Where {@link #exponent()} starts, from the entry's start.
     */
    public static final int EXPONENT_OFFSET = 16;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 17;

    /**
     * Where {@link #legRatioQty()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_QTY_OFFSET = 18;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RequestLegsGroupEntry() {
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
     * Price of the futures contract as part of UDS Covered
     *
     * @return the raw integer, the value times ten to the power of LEG_PRICE_DECIMALS
     */
    public long legPrice() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_OFFSET);
    }

    /**
     * Multileg instrument's individual security's SecurityID
     *
     * @return the value
     */
    public int legSecurityId() {
        return Codec.getIntLE(buffer, offset + LEG_SECURITY_ID_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public int mantissa() {
        return Codec.getIntLE(buffer, offset + MANTISSA_OFFSET);
    }

    /**
     * exponent
     *
     * @return the value
     */
    public byte exponent() {
        return buffer.getByte(offset + EXPONENT_OFFSET);
    }

    /**
     * The side of this individual leg of a multileg security
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * The side of this individual leg of a multileg security
     *
     * @return the value as it was sent
     */
    public short legSideRaw() {
        return (short) (buffer.getByte(offset + LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Specifies ratio for the instrument defined in this repeating group. Required for any UDS options leg. Optional for Covereds leg
     *
     * @return the value
     */
    public short legRatioQty() {
        return (short) (buffer.getByte(offset + LEG_RATIO_QTY_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legPrice=").append(legPrice());
        builder.append(", legSecurityId=").append(legSecurityId());
        builder.append(", mantissa=").append(mantissa());
        builder.append(", exponent=").append(exponent());
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        builder.append(", legRatioQty=").append(legRatioQty());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
