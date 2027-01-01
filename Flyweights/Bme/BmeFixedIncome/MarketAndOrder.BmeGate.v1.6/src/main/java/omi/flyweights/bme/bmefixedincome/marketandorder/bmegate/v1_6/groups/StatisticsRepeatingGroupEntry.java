package omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.groups;

import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.enums.DataCode;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Codec;
import omi.flyweights.bme.bmefixedincome.marketandorder.bmegate.v1_6.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Statistics Repeating Group.
 *
 * <p>
 * Repeating group of the Statistics message, one entry per data value, DataCount entries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class StatisticsRepeatingGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #dataCode()} starts, from the entry's start.
     */
    public static final int DATA_CODE_OFFSET = 0;

    /**
     * Where {@link #dataValue()} starts, from the entry's start.
     */
    public static final int DATA_VALUE_OFFSET = 1;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public StatisticsRepeatingGroupEntry() {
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
     * Data field code
     *
     * @return the value, or null when the protocol declares none for {@link #dataCodeRaw()}
     */
    public DataCode dataCode() {
        return DataCode.get(dataCodeRaw());
    }

    /**
     * Data field code
     *
     * @return the value as it was sent
     */
    public char dataCodeRaw() {
        return (char) (buffer.getByte(offset + DATA_CODE_OFFSET) & 0xFF);
    }

    /**
     * Data field value. Its type follows DataCode: P (price, 6 implicit decimals) for D, d, G, H, h, M, Q, Z, z, j, k and n; V (volume, 6 implicit decimals) for J, V, v and W; A (amount, 4 implicit decimals) for E and e; R (rate, 4 implicit decimals) for l, m and R; U (unsigned integer) for f (0 if not end of session) and N
     *
     * @return the value
     */
    public long dataValue() {
        return Codec.getLongLE(buffer, offset + DATA_VALUE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        DataCode dataCode = dataCode();
        if (dataCode == null) {
            builder.append("dataCode=").append(dataCodeRaw());
        }
        else {
            builder.append("dataCode=").append(dataCode.name());
        }
        builder.append(", dataValue=").append(dataValue());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
