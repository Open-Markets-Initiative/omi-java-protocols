package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.groups;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Codec;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Book Ticker Md Entries Asks Group.
 *
 * <p>
 * MDEntriesAsks
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class BookTickerMdEntriesAsksGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #mdEntryPx()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_PX_OFFSET = 0;

    /**
     * Where {@link #mdEntrySizeOptional()} starts, from the entry's start.
     */
    public static final int MD_ENTRY_SIZE_OPTIONAL_OFFSET = 8;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public BookTickerMdEntriesAsksGroupEntry() {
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
     * MDEntryPx
     *
     * @return the value
     */
    public long mdEntryPx() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_PX_OFFSET);
    }

    /**
     * MDEntrySize
     *
     * @return the value
     */
    public long mdEntrySizeOptional() {
        return Codec.getLongLE(buffer, offset + MD_ENTRY_SIZE_OPTIONAL_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("mdEntryPx=").append(mdEntryPx());
        builder.append(", mdEntrySizeOptional=").append(mdEntrySizeOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
