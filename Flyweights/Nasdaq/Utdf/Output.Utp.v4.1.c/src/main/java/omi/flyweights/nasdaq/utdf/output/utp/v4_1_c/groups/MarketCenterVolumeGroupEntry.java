package omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.groups;

import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.types.Codec;
import omi.flyweights.nasdaq.utdf.output.utp.v4_1_c.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Market Center Volume Group.
 *
 * <p>
 * Market Center Volume attachment following the Total Consolidated and Market Center Volume Message. Repeats Number of Market Center Attachments times.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MarketCenterVolumeGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 9;

    /**
     * Where {@link #marketCenterIdentifier()} starts, from the entry's start.
     */
    public static final int MARKET_CENTER_IDENTIFIER_OFFSET = 0;

    /**
     * Where {@link #marketCenterVolume()} starts, from the entry's start.
     */
    public static final int MARKET_CENTER_VOLUME_OFFSET = 1;

    /**
     * The decimal places of {@link #marketCenterVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int MARKET_CENTER_VOLUME_DECIMALS = 6;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MarketCenterVolumeGroupEntry() {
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
     * Market Center Identifier
     *
     * @return the character
     */
    public char marketCenterIdentifier() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_IDENTIFIER_OFFSET) & 0xFF);
    }

    /**
     * Market Center Volume
     *
     * @return the raw integer, the value times ten to the power of MARKET_CENTER_VOLUME_DECIMALS
     */
    public long marketCenterVolume() {
        return Codec.getLongBE(buffer, offset + MARKET_CENTER_VOLUME_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("marketCenterIdentifier=").append(marketCenterIdentifier());
        builder.append(", marketCenterVolume=").append(Long.toUnsignedString(marketCenterVolume()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
