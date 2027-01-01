package omi.flyweights.eurex.t7.eti.fbe.v13_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v13_0.enums.LegSide;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Leg Exec Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteLegExecGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #legSecurityId()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #legLastPx()} starts, from the entry's start.
     */
    public static final int LEG_LAST_PX_OFFSET = 8;

    /**
     * The decimal places of {@link #legLastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #legLastQty()} starts, from the entry's start.
     */
    public static final int LEG_LAST_QTY_OFFSET = 16;

    /**
     * The decimal places of {@link #legLastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_LAST_QTY_DECIMALS = 4;

    /**
     * Where {@link #legExecId()} starts, from the entry's start.
     */
    public static final int LEG_EXEC_ID_OFFSET = 24;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 28;

    /**
     * Where {@link #noQuoteEventsIndex()} starts, from the entry's start.
     */
    public static final int NO_QUOTE_EVENTS_INDEX_OFFSET = 29;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteLegExecGrpCompEntry() {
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
     * Leg Last Px
     *
     * @return the raw integer, the value times ten to the power of LEG_LAST_PX_DECIMALS
     */
    public long legLastPx() {
        return Codec.getLongLE(buffer, offset + LEG_LAST_PX_OFFSET);
    }

    /**
     * Leg Last Qty
     *
     * @return the raw integer, the value times ten to the power of LEG_LAST_QTY_DECIMALS
     */
    public long legLastQty() {
        return Codec.getLongLE(buffer, offset + LEG_LAST_QTY_OFFSET);
    }

    /**
     * Leg Exec Id
     *
     * @return the value
     */
    public int legExecId() {
        return Codec.getIntLE(buffer, offset + LEG_EXEC_ID_OFFSET);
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
     * No Quote Events Index
     *
     * @return the value
     */
    public short noQuoteEventsIndex() {
        return (short) (buffer.getByte(offset + NO_QUOTE_EVENTS_INDEX_OFFSET) & 0xFF);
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
        builder.append(", legLastPx=").append(legLastPx());
        builder.append(", legLastQty=").append(legLastQty());
        builder.append(", legExecId=").append(legExecId());
        LegSide legSide = legSide();
        if (legSide == null) {
            builder.append(", legSide=").append(legSideRaw());
        }
        else {
            builder.append(", legSide=").append(legSide.name());
        }
        builder.append(", noQuoteEventsIndex=").append(noQuoteEventsIndex());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
