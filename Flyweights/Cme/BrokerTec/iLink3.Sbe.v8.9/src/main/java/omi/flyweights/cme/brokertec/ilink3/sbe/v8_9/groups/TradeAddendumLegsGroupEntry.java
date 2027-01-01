package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.LegSide;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Trade Addendum Legs Group.
 *
 * <p>
 * Number of legs (repeating groups).
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class TradeAddendumLegsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #legExecId()} starts, from the entry's start.
     */
    public static final int LEG_EXEC_ID_OFFSET = 0;

    /**
     * Where {@link #legLastPx()} starts, from the entry's start.
     */
    public static final int LEG_LAST_PX_OFFSET = 8;

    /**
     * The decimal places of {@link #legLastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_LAST_PX_DECIMALS = 9;

    /**
     * Where {@link #legExecRefId()} starts, from the entry's start.
     */
    public static final int LEG_EXEC_REF_ID_OFFSET = 16;

    /**
     * Where {@link #legTradeId()} starts, from the entry's start.
     */
    public static final int LEG_TRADE_ID_OFFSET = 24;

    /**
     * Where {@link #legTradeRefId()} starts, from the entry's start.
     */
    public static final int LEG_TRADE_REF_ID_OFFSET = 28;

    /**
     * Where {@link #legSecurityId()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_ID_OFFSET = 32;

    /**
     * Where {@link #legLastQty()} starts, from the entry's start.
     */
    public static final int LEG_LAST_QTY_OFFSET = 36;

    /**
     * Where {@link #legSide()} starts, from the entry's start.
     */
    public static final int LEG_SIDE_OFFSET = 40;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public TradeAddendumLegsGroupEntry() {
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
     * The ExecID (17) value corresponding to a trade leg.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long legExecId() {
        return Codec.getLongLE(buffer, offset + LEG_EXEC_ID_OFFSET);
    }

    /**
     * Execution price assigned to a leg of a multileg instrument
     *
     * @return the raw integer, the value times ten to the power of LEG_LAST_PX_DECIMALS
     */
    public long legLastPx() {
        return Codec.getLongLE(buffer, offset + LEG_LAST_PX_OFFSET);
    }

    /**
     * The original ExecID(17) value corresponding to trade leg which is being corrected
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long legExecRefId() {
        return Codec.getLongLE(buffer, offset + LEG_EXEC_REF_ID_OFFSET);
    }

    /**
     * The TradeID value corresponding to a trade leg
     *
     * @return the value
     */
    public long legTradeId() {
        return Codec.getIntLE(buffer, offset + LEG_TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Refers to the original LegTradeID of the leg trade being corrected
     *
     * @return the value
     */
    public long legTradeRefId() {
        return Codec.getIntLE(buffer, offset + LEG_TRADE_REF_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Fill quantity for the leg instrument
     *
     * @return the value
     */
    public long legLastQty() {
        return Codec.getIntLE(buffer, offset + LEG_LAST_QTY_OFFSET) & 0xFFFFFFFFL;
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
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legExecId=").append(Long.toUnsignedString(legExecId()));
        builder.append(", legLastPx=").append(legLastPx());
        builder.append(", legExecRefId=").append(Long.toUnsignedString(legExecRefId()));
        builder.append(", legTradeId=").append(legTradeId());
        builder.append(", legTradeRefId=").append(legTradeRefId());
        builder.append(", legSecurityId=").append(legSecurityId());
        builder.append(", legLastQty=").append(legLastQty());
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
