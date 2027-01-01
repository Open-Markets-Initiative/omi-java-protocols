package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.groups;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.enums.StatsUpdateType;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.types.Codec;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v5_29.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of New Stats Group.
 *
 * <p>
 * NewStats
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class NewStatsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #statsUpdateType()} starts, from the entry's start.
     */
    public static final int STATS_UPDATE_TYPE_OFFSET = 0;

    /**
     * Where {@link #statsUpdateValue()} starts, from the entry's start.
     */
    public static final int STATS_UPDATE_VALUE_OFFSET = 1;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public NewStatsGroupEntry() {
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
     * statsUpdateType
     *
     * @return the value, or null when the protocol declares none for {@link #statsUpdateTypeRaw()}
     */
    public StatsUpdateType statsUpdateType() {
        return StatsUpdateType.get(statsUpdateTypeRaw());
    }

    /**
     * statsUpdateType
     *
     * @return the value as it was sent
     */
    public short statsUpdateTypeRaw() {
        return (short) (buffer.getByte(offset + STATS_UPDATE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * statsUpdateValue
     *
     * @return the value
     */
    public long statsUpdateValue() {
        return Codec.getLongLE(buffer, offset + STATS_UPDATE_VALUE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        StatsUpdateType statsUpdateType = statsUpdateType();
        if (statsUpdateType == null) {
            builder.append("statsUpdateType=").append(statsUpdateTypeRaw());
        }
        else {
            builder.append("statsUpdateType=").append(statsUpdateType.name());
        }
        builder.append(", statsUpdateValue=").append(statsUpdateValue());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
