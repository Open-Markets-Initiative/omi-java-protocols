package omi.flyweights.cme.globex.mdp3.sbe.v1_13.groups;

import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Codec;
import omi.flyweights.cme.globex.mdp3.sbe.v1_13.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Lot Type Rules Group.
 *
 * <p>
 * Number of entries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LotTypeRulesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 5;

    /**
     * Where {@link #lotType()} starts, from the entry's start.
     */
    public static final int LOT_TYPE_OFFSET = 0;

    /**
     * Where {@link #minLotSize()} starts, from the entry's start.
     */
    public static final int MIN_LOT_SIZE_OFFSET = 1;

    /**
     * The decimal places of {@link #minLotSize()}: its raw integer is the value times ten to this power.
     */
    public static final int MIN_LOT_SIZE_DECIMALS = 4;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LotTypeRulesGroupEntry() {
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
     * This tag is required to interpret the value in tag 1231-MinLotSize
     *
     * @return the value
     */
    public byte lotType() {
        return buffer.getByte(offset + LOT_TYPE_OFFSET);
    }

    /**
     * Minimum quantity accepted for order entry. If tag 1093-LotType=4, this value is the minimum quantity for order entry expressed in the applicable units, specified in tag 996-UnitOfMeasure, e.g. megawatts
     *
     * @return the raw integer, the value times ten to the power of MIN_LOT_SIZE_DECIMALS
     */
    public int minLotSize() {
        return Codec.getIntLE(buffer, offset + MIN_LOT_SIZE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("lotType=").append(lotType());
        builder.append(", minLotSize=").append(minLotSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
