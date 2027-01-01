package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.groups;

import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.enums.Emm;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.types.Codec;
import omi.flyweights.euronext.optiq.orderentrygateway.sbe.v5_51.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quotes Rep Group.
 *
 * <p>
 * QuotesRep
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuotesRepGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #bidSize()} starts, from the entry's start.
     */
    public static final int BID_SIZE_OFFSET = 0;

    /**
     * Where {@link #bidPx()} starts, from the entry's start.
     */
    public static final int BID_PX_OFFSET = 8;

    /**
     * Where {@link #offerSize()} starts, from the entry's start.
     */
    public static final int OFFER_SIZE_OFFSET = 16;

    /**
     * Where {@link #offerPx()} starts, from the entry's start.
     */
    public static final int OFFER_PX_OFFSET = 24;

    /**
     * Where {@link #symbolIndex()} starts, from the entry's start.
     */
    public static final int SYMBOL_INDEX_OFFSET = 32;

    /**
     * Where {@link #emm()} starts, from the entry's start.
     */
    public static final int EMM_OFFSET = 36;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuotesRepGroupEntry() {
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
     * bidSize
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidSize() {
        return Codec.getLongLE(buffer, offset + BID_SIZE_OFFSET);
    }

    /**
     * bidPx
     *
     * @return the value
     */
    public long bidPx() {
        return Codec.getLongLE(buffer, offset + BID_PX_OFFSET);
    }

    /**
     * offerSize
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long offerSize() {
        return Codec.getLongLE(buffer, offset + OFFER_SIZE_OFFSET);
    }

    /**
     * offerPx
     *
     * @return the value
     */
    public long offerPx() {
        return Codec.getLongLE(buffer, offset + OFFER_PX_OFFSET);
    }

    /**
     * symbolIndex
     *
     * @return the value
     */
    public long symbolIndex() {
        return Codec.getIntLE(buffer, offset + SYMBOL_INDEX_OFFSET) & 0xFFFFFFFFL;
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
        builder.append("bidSize=").append(Long.toUnsignedString(bidSize()));
        builder.append(", bidPx=").append(bidPx());
        builder.append(", offerSize=").append(Long.toUnsignedString(offerSize()));
        builder.append(", offerPx=").append(offerPx());
        builder.append(", symbolIndex=").append(symbolIndex());
        Emm emm = emm();
        if (emm == null) {
            builder.append(", emm=").append(emmRaw());
        }
        else {
            builder.append(", emm=").append(emm.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
