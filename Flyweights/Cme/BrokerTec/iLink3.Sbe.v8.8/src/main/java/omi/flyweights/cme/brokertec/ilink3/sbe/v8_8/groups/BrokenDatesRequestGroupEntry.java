package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Broken Dates Request Group.
 *
 * <p>
 * Used to indicate the number of custom bespoke broken dates for user defined tailor made repo
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class BrokenDatesRequestGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #brokenDateStart()} starts, from the entry's start.
     */
    public static final int BROKEN_DATE_START_OFFSET = 0;

    /**
     * Where {@link #brokenDateEnd()} starts, from the entry's start.
     */
    public static final int BROKEN_DATE_END_OFFSET = 2;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public BrokenDatesRequestGroupEntry() {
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
     * Start date of a financing deal, i.e. the date the buyer pays the seller cash and takes control of the collateral
     *
     * @return the value
     */
    public int brokenDateStart() {
        return Codec.getShortLE(buffer, offset + BROKEN_DATE_START_OFFSET) & 0xFFFF;
    }

    /**
     * End date of a financing deal, i.e. the date the seller reimburses the buyer and takes back control of the collateral.
     *
     * @return the value
     */
    public int brokenDateEnd() {
        return Codec.getShortLE(buffer, offset + BROKEN_DATE_END_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("brokenDateStart=").append(brokenDateStart());
        builder.append(", brokenDateEnd=").append(brokenDateEnd());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
