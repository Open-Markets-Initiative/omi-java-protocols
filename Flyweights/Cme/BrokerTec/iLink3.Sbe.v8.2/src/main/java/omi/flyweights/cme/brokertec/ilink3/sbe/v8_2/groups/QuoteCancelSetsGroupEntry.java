package omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_2.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Cancel Sets Group.
 *
 * <p>
 * The number of sets of quotes in the message. Conditionally required if 298=100
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteCancelSetsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #bidSize()} starts, from the entry's start.
     */
    public static final int BID_SIZE_OFFSET = 0;

    /**
     * Where {@link #offerSize()} starts, from the entry's start.
     */
    public static final int OFFER_SIZE_OFFSET = 4;

    /**
     * Where {@link #quoteSetId()} starts, from the entry's start.
     */
    public static final int QUOTE_SET_ID_OFFSET = 8;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteCancelSetsGroupEntry() {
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
     * Quantity of bid. This goes together with bid price (tag 132).
     *
     * @return the value
     */
    public long bidSize() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quantity of offer. This goes together with offer price (tag 133).
     *
     * @return the value
     */
    public long offerSize() {
        return Codec.getIntLE(buffer, offset + OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique id for the Quote Set
     *
     * @return the value
     */
    public int quoteSetId() {
        return Codec.getShortLE(buffer, offset + QUOTE_SET_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("bidSize=").append(bidSize());
        builder.append(", offerSize=").append(offerSize());
        builder.append(", quoteSetId=").append(quoteSetId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
