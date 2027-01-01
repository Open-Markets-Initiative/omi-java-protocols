package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.groups;

import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.types.Codec;
import omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_3_a.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Deprecated Instrument Leg.
 *
 * <p>
 * Complex Strategy Number of Legs
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class DeprecatedInstrumentLegEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #instrumentId()} starts, from the entry's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #legRatioAndSide()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_AND_SIDE_OFFSET = 4;

    /**
     * Where {@link #maturityDate()} starts, from the entry's start.
     */
    public static final int MATURITY_DATE_OFFSET = 12;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public DeprecatedInstrumentLegEntry() {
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
     * Unique numeric ID assigned by MIAX Futures Onyx for a Simple instrument and is permanent for the life of a Simple instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Leg ratio for the specified instrument Positive indicates Buy Negative indicates Sell
     *
     * @return the value
     */
    public int legRatioAndSide() {
        return Codec.getIntLE(buffer, offset + LEG_RATIO_AND_SIDE_OFFSET);
    }

    /**
     * Maturity Date is the expiration date of a Simple Instrument
     *
     * @return the value
     */
    public int maturityDate() {
        return Codec.getShortLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("instrumentId=").append(instrumentId());
        builder.append(", legRatioAndSide=").append(legRatioAndSide());
        builder.append(", maturityDate=").append(maturityDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
