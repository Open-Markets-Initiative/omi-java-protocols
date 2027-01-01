package omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Ack Entries Group.
 *
 * <p>
 * The number of quoute entries for a quote set.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteAckEntriesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #quoteEntryId()} starts, from the entry's start.
     */
    public static final int QUOTE_ENTRY_ID_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 4;

    /**
     * Where {@link #quoteSetId()} starts, from the entry's start.
     */
    public static final int QUOTE_SET_ID_OFFSET = 8;

    /**
     * Where {@link #quoteEntryRejectReason()} starts, from the entry's start.
     */
    public static final int QUOTE_ENTRY_REJECT_REASON_OFFSET = 10;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteAckEntriesGroupEntry() {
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
     * Unique identifier for a quote. The QuoteEntryID stays with the quote as a static identifier even if the quote is updated. For fills this value is transposed into client order ID (tag 11)
     *
     * @return the value
     */
    public long quoteEntryId() {
        return Codec.getIntLE(buffer, offset + QUOTE_ENTRY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Security ID as defined by CME. For the security ID list, see the security definition messages
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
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
     * Reason (error code) quote has been rejected
     *
     * @return the value
     */
    public short quoteEntryRejectReason() {
        return (short) (buffer.getByte(offset + QUOTE_ENTRY_REJECT_REASON_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("quoteEntryId=").append(quoteEntryId());
        builder.append(", securityId=").append(securityId());
        builder.append(", quoteSetId=").append(quoteSetId());
        builder.append(", quoteEntryRejectReason=").append(quoteEntryRejectReason());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
