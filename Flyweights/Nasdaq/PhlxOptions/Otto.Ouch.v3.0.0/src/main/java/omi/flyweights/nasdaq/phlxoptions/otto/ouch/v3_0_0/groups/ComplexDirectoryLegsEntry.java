package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.groups;

import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.LegSide;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums.LegType;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Complex Directory Legs.
 *
 * <p>
 * Leg Definitions (2-10) of Complex Instrument Directory
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class ComplexDirectoryLegsEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #legType()} starts, from the entry's start.
     */
    public static final int LEG_TYPE_OFFSET = 0;

    /**
     * Where {@link #legInstrumentId()} starts, from the entry's start.
     */
    public static final int LEG_INSTRUMENT_ID_OFFSET = 1;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 5;

    /**
     * Where {@link #legRatio()} starts, from the entry's start.
     */
    public static final int LEG_RATIO_OFFSET = 6;

    /**
     * Where {@link #legId()} starts, from the entry's start.
     */
    public static final int LEG_ID_OFFSET = 8;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public ComplexDirectoryLegsEntry() {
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
     * O=Option, S=Stock
     *
     * @return the value, or null when the protocol declares none for {@link #legTypeRaw()}
     */
    public LegType legType() {
        return LegType.get(legTypeRaw());
    }

    /**
     * O=Option, S=Stock
     *
     * @return the value as it was sent
     */
    public char legTypeRaw() {
        return (char) (buffer.getByte(offset + LEG_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Leg Instrument ID. Only populated for OrdExecType=C. Zero otherwise.
     *
     * @return the value
     */
    public long legInstrumentId() {
        return Codec.getIntBE(buffer, offset + LEG_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * B=Buy, S=Sell
     *
     * @return the value, or null when the protocol declares none for {@link #legSideRaw()}
     */
    public LegSide legSide() {
        return LegSide.get(legSideRaw());
    }

    /**
     * B=Buy, S=Sell
     *
     * @return the value as it was sent
     */
    public char legSideRaw() {
        return (char) (buffer.getByte(offset + LEG_SIDE_OFFSET) & 0xFF);
    }

    /**
     * 1 &lt;= n &lt;= 9,999
     *
     * @return the value
     */
    public int legRatio() {
        return Codec.getShortBE(buffer, offset + LEG_RATIO_OFFSET) & 0xFFFF;
    }

    /**
     * 0-based LegId within complex instrument identified by the InstrumentId field. Only meaningful for OrdExecType C or D.
     *
     * @return the value
     */
    public short legId() {
        return (short) (buffer.getByte(offset + LEG_ID_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        LegType legType = legType();
        if (legType == null) {
            builder.append("legType=").append(legTypeRaw());
        }
        else {
            builder.append("legType=").append(legType.name());
        }
        builder.append(", legInstrumentId=").append(legInstrumentId());
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        builder.append(", legRatio=").append(legRatio());
        builder.append(", legId=").append(legId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
