package omi.flyweights.eurex.t7.xti.fbe.v11_1.groups;

import omi.flyweights.eurex.t7.xti.fbe.v11_1.enums.FillLiquidityInd;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v11_1.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Fills Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class FillsGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #fillPx()} starts, from the entry's start.
     */
    public static final int FILL_PX_OFFSET = 0;

    /**
     * The decimal places of {@link #fillPx()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_PX_DECIMALS = 8;

    /**
     * Where {@link #fillQty()} starts, from the entry's start.
     */
    public static final int FILL_QTY_OFFSET = 8;

    /**
     * The decimal places of {@link #fillQty()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_QTY_DECIMALS = 4;

    /**
     * Where {@link #fillMatchId()} starts, from the entry's start.
     */
    public static final int FILL_MATCH_ID_OFFSET = 16;

    /**
     * Where {@link #fillExecId()} starts, from the entry's start.
     */
    public static final int FILL_EXEC_ID_OFFSET = 20;

    /**
     * Where {@link #fillLiquidityInd()} starts, from the entry's start.
     */
    public static final int FILL_LIQUIDITY_IND_OFFSET = 24;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public FillsGrpCompEntry() {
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
     * Fill Px
     *
     * @return the raw integer, the value times ten to the power of FILL_PX_DECIMALS
     */
    public long fillPx() {
        return Codec.getLongLE(buffer, offset + FILL_PX_OFFSET);
    }

    /**
     * Fill Qty
     *
     * @return the raw integer, the value times ten to the power of FILL_QTY_DECIMALS
     */
    public long fillQty() {
        return Codec.getLongLE(buffer, offset + FILL_QTY_OFFSET);
    }

    /**
     * Fill Match Id
     *
     * @return the value
     */
    public long fillMatchId() {
        return Codec.getIntLE(buffer, offset + FILL_MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Fill Exec Id
     *
     * @return the value
     */
    public int fillExecId() {
        return Codec.getIntLE(buffer, offset + FILL_EXEC_ID_OFFSET);
    }

    /**
     * Fill Liquidity Ind
     *
     * @return the value, or null when the protocol declares none for {@link #fillLiquidityIndRaw()}
     */
    public FillLiquidityInd fillLiquidityInd() {
        return FillLiquidityInd.get(fillLiquidityIndRaw());
    }

    /**
     * Fill Liquidity Ind
     *
     * @return the value as it was sent
     */
    public short fillLiquidityIndRaw() {
        return (short) (buffer.getByte(offset + FILL_LIQUIDITY_IND_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("fillPx=").append(fillPx());
        builder.append(", fillQty=").append(fillQty());
        builder.append(", fillMatchId=").append(fillMatchId());
        builder.append(", fillExecId=").append(fillExecId());
        FillLiquidityInd fillLiquidityInd = fillLiquidityInd();
        if (fillLiquidityInd == null) {
            builder.append(", fillLiquidityInd=").append(fillLiquidityIndRaw());
        }
        else {
            builder.append(", fillLiquidityInd=").append(fillLiquidityInd.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
