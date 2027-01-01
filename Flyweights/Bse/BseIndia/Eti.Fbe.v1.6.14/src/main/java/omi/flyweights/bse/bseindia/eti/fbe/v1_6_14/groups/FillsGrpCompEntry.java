package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.groups;

import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums.FillLiquidityInd;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Codec;
import omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.types.Flyweight;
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
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #fillPx()} starts, from the entry's start.
     */
    public static final int FILL_PX_OFFSET = 0;

    /**
     * The decimal places of {@link #fillPx()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_PX_DECIMALS = 8;

    /**
     * Where {@link #fillYield()} starts, from the entry's start.
     */
    public static final int FILL_YIELD_OFFSET = 8;

    /**
     * The decimal places of {@link #fillYield()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_YIELD_DECIMALS = 8;

    /**
     * Where {@link #fillDirtyPx()} starts, from the entry's start.
     */
    public static final int FILL_DIRTY_PX_OFFSET = 16;

    /**
     * The decimal places of {@link #fillDirtyPx()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_DIRTY_PX_DECIMALS = 8;

    /**
     * Where {@link #fillQty()} starts, from the entry's start.
     */
    public static final int FILL_QTY_OFFSET = 24;

    /**
     * Where {@link #fillMatchId()} starts, from the entry's start.
     */
    public static final int FILL_MATCH_ID_OFFSET = 28;

    /**
     * Where {@link #fillExecId()} starts, from the entry's start.
     */
    public static final int FILL_EXEC_ID_OFFSET = 32;

    /**
     * Where {@link #fillLiquidityInd()} starts, from the entry's start.
     */
    public static final int FILL_LIQUIDITY_IND_OFFSET = 36;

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
     * Fill Yield
     *
     * @return the raw integer, the value times ten to the power of FILL_YIELD_DECIMALS
     */
    public long fillYield() {
        return Codec.getLongLE(buffer, offset + FILL_YIELD_OFFSET);
    }

    /**
     * Fill Dirty Px
     *
     * @return the raw integer, the value times ten to the power of FILL_DIRTY_PX_DECIMALS
     */
    public long fillDirtyPx() {
        return Codec.getLongLE(buffer, offset + FILL_DIRTY_PX_OFFSET);
    }

    /**
     * Fill Qty
     *
     * @return the value
     */
    public int fillQty() {
        return Codec.getIntLE(buffer, offset + FILL_QTY_OFFSET);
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
    public long fillExecId() {
        return Codec.getIntLE(buffer, offset + FILL_EXEC_ID_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", fillYield=").append(fillYield());
        builder.append(", fillDirtyPx=").append(fillDirtyPx());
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
