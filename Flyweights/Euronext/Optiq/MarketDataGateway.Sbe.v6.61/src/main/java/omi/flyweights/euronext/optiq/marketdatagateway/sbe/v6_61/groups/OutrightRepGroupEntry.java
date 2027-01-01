package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_61.groups;

import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_61.enums.Emm;
import omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_61.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Outright Rep Group.
 *
 * <p>
 * OutrightRep
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OutrightRepGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 1;

    /**
     * Where {@link #emm()} starts, from the entry's start.
     */
    public static final int EMM_OFFSET = 0;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OutrightRepGroupEntry() {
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
     * eMM
     *
     * @return the value, or null when the protocol declares none for {@link #emmRaw()}
     */
    public Emm emm() {
        return Emm.get(emmRaw());
    }

    /**
     * eMM
     *
     * @return the value as it was sent
     */
    public short emmRaw() {
        return (short) (buffer.getByte(offset + EMM_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        Emm emm = emm();
        if (emm == null) {
            builder.append("emm=").append(emmRaw());
        }
        else {
            builder.append("emm=").append(emm.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
