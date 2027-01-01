package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.groups;

import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums.LegSide;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Codec;
import omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Legs Group.
 *
 * <p>
 * legs
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LegsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #matchId()} starts, from the entry's start.
     */
    public static final int MATCH_ID_OFFSET = 0;

    /**
     * Where {@link #fillId()} starts, from the entry's start.
     */
    public static final int FILL_ID_OFFSET = 8;

    /**
     * Where {@link #fillPrice()} starts, from the entry's start.
     */
    public static final int FILL_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #fillPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_PRICE_DECIMALS = 9;

    /**
     * Where {@link #mantissa()} starts, from the entry's start.
     */
    public static final int MANTISSA_OFFSET = 24;

    /**
     * Where {@link #exponent()} starts, from the entry's start.
     */
    public static final int EXPONENT_OFFSET = 32;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 33;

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
     * matchId
     *
     * @return the value
     */
    public long matchId() {
        return Codec.getLongLE(buffer, offset + MATCH_ID_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public long fillId() {
        return Codec.getLongLE(buffer, offset + FILL_ID_OFFSET);
    }

    /**
     * fillPrice
     *
     * @return the raw integer, the value times ten to the power of FILL_PRICE_DECIMALS
     */
    public long fillPrice() {
        return Codec.getLongLE(buffer, offset + FILL_PRICE_OFFSET);
    }

    /**
     * mantissa
     *
     * @return the value
     */
    public long mantissa() {
        return Codec.getLongLE(buffer, offset + MANTISSA_OFFSET);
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
     * legSide
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * legSide
     *
     * @return the value as it was sent
     */
    public byte legSideRaw() {
        return buffer.getByte(offset + LEG_SIDE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("matchId=").append(matchId());
        builder.append(", fillId=").append(fillId());
        builder.append(", fillPrice=").append(fillPrice());
        builder.append(", mantissa=").append(mantissa());
        builder.append(", exponent=").append(exponent());
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
