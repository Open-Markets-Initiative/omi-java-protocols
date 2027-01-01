package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Cancel Ack Sets Group.
 *
 * <p>
 * The number of sets of quotes in the message. Will be populated only for enumerated rejects for Cancel By Quote Set
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteCancelAckSetsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 4;

    /**
     * Where {@link #quoteSetId()} starts, from the entry's start.
     */
    public static final int QUOTE_SET_ID_OFFSET = 0;

    /**
     * Where {@link #quoteErrorCode()} starts, from the entry's start.
     */
    public static final int QUOTE_ERROR_CODE_OFFSET = 2;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteCancelAckSetsGroupEntry() {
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
     * Unique id for the Quote Set
     *
     * @return the value
     */
    public int quoteSetId() {
        return Codec.getShortLE(buffer, offset + QUOTE_SET_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Reason (error code) quote set cancel has been rejected.
     *
     * @return the value
     */
    public int quoteErrorCode() {
        return Codec.getShortLE(buffer, offset + QUOTE_ERROR_CODE_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("quoteSetId=").append(quoteSetId());
        builder.append(", quoteErrorCode=").append(quoteErrorCode());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
