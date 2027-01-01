package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Fills Group.
 *
 * <p>
 * Specifies the number of fill reasons included in this Execution Report
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class FillsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 15;

    /**
     * Where {@link #fillPx()} starts, from the entry's start.
     */
    public static final int FILL_PX_OFFSET = 0;

    /**
     * The decimal places of {@link #fillPx()}: its raw integer is the value times ten to this power.
     */
    public static final int FILL_PX_DECIMALS = 9;

    /**
     * Where {@link #fillQty()} starts, from the entry's start.
     */
    public static final int FILL_QTY_OFFSET = 8;

    /**
     * Where {@link #fillExecId()} starts, from the entry's start.
     */
    public static final int FILL_EXEC_ID_OFFSET = 12;

    /**
     * Where {@link #fillYieldType()} starts, from the entry's start.
     */
    public static final int FILL_YIELD_TYPE_OFFSET = 14;

    private final TextView fillExecIdView = new TextView(2, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public FillsGroupEntry() {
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
     * Price of this fill reason or allocation. Required if NoFills (1362) is not 0. Same as LastPx (31)
     *
     * @return the raw integer, the value times ten to the power of FILL_PX_DECIMALS
     */
    public long fillPx() {
        return Codec.getLongLE(buffer, offset + FILL_PX_OFFSET);
    }

    /**
     * Quantity bought or sold for this fill reason
     *
     * @return the value
     */
    public long fillQty() {
        return Codec.getIntLE(buffer, offset + FILL_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Used as an identifier for each fill reason or allocation reported in single Execution Report. Required if NoFills (1362) is greater than 0. Append FillExecID with ExecID to derive unique identifier for each fill reason or allocation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fillExecId() {
        return fillExecIdView.wrap(buffer, offset + FILL_EXEC_ID_OFFSET);
    }

    /**
     * Used as an identifier for each fill reason or allocation reported in single Execution Report. Required if NoFills (1362) is greater than 0. Append FillExecID with ExecID to derive unique identifier for each fill reason or allocation
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long fillExecIdRaw() {
        return (Codec.getShortBE(buffer, offset + FILL_EXEC_ID_OFFSET) & 0xFFFFL);
    }

    /**
     * Enumeration of the Fill Reason field using Integer. This identifies the type of match algorithm
     *
     * @return the value
     */
    public short fillYieldType() {
        return (short) (buffer.getByte(offset + FILL_YIELD_TYPE_OFFSET) & 0xFF);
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
        builder.append(", fillExecId=").append(fillExecId());
        builder.append(", fillYieldType=").append(fillYieldType());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
