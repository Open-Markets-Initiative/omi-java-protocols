package omi.flyweights.cme.globex.mdp3.sbe.v1_9.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_9.enums.LegSide;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_9.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Legs Group.
 *
 * <p>
 * Number of Leg entries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LegsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #legSecurityId()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 4;

    /**
     * Where {@link #legRatioQty()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_QTY_OFFSET = 5;

    /**
     * Where {@link #legPriceEx()} starts, from the entry's start.
     */
    public static final int LEG_PRICE_EX_OFFSET = 6;

    /**
     * The decimal places of {@link #legPriceEx()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_PRICE_EX_DECIMALS = 9;

    /**
     * Where {@link #legOptionDelta()} starts, from the entry's start.
     */
    public static final int LEG_OPTION_DELTA_OFFSET = 14;

    /**
     * The decimal places of {@link #legOptionDelta()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_OPTION_DELTA_DECIMALS = 4;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LegsGroupEntry() {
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
     * Leg Security ID
     *
     * @return the value
     */
    public int legSecurityId() {
        return Codec.getIntLE(buffer, offset + LEG_SECURITY_ID_OFFSET);
    }

    /**
     * Leg side
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * Leg side
     *
     * @return the value as it was sent
     */
    public short legSideRaw() {
        return (short) (buffer.getByte(offset + LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Leg ratio of quantity for this individual leg relative to the entire multi-leg instrument
     *
     * @return the value
     */
    public byte legRatioQty() {
        return buffer.getByte(offset + LEG_RATIO_QTY_OFFSET);
    }

    /**
     * Price for the future leg of a UDS Covered instrument
     *
     * @return the raw integer, the value times ten to the power of LEG_PRICE_EX_DECIMALS
     */
    public long legPriceEx() {
        return Codec.getLongLE(buffer, offset + LEG_PRICE_EX_OFFSET);
    }

    /**
     * Delta used to calculate the quantity of futures used to cover the option or option strategy
     *
     * @return the raw integer, the value times ten to the power of LEG_OPTION_DELTA_DECIMALS
     */
    public int legOptionDelta() {
        return Codec.getIntLE(buffer, offset + LEG_OPTION_DELTA_OFFSET);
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
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        builder.append(", legRatioQty=").append(legRatioQty());
        builder.append(", legPriceEx=").append(legPriceEx());
        builder.append(", legOptionDelta=").append(legOptionDelta());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
