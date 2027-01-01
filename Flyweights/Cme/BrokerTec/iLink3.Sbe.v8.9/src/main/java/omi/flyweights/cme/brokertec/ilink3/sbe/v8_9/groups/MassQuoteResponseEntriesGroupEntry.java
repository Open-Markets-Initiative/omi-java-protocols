package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums.QuoteSide;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Mass Quote Response Entries Group.
 *
 * <p>
 * The number of quote entries. Acknowledged or modified quotes contain order id value
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class MassQuoteResponseEntriesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #orderIdOptional()} starts, from the entry's start.
     */
    public static final int ORDER_ID_OPTIONAL_OFFSET = 0;

    /**
     * Where {@link #quoteEntryId()} starts, from the entry's start.
     */
    public static final int QUOTE_ENTRY_ID_OFFSET = 8;

    /**
     * Where {@link #quoteSetId()} starts, from the entry's start.
     */
    public static final int QUOTE_SET_ID_OFFSET = 12;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 14;

    /**
     * Where {@link #quoteSide()} starts, from the entry's start.
     */
    public static final int QUOTE_SIDE_OFFSET = 18;

    /**
     * Where {@link #quoteEntryRejectReasonOptional()} starts, from the entry's start.
     */
    public static final int QUOTE_ENTRY_REJECT_REASON_OPTIONAL_OFFSET = 19;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public MassQuoteResponseEntriesGroupEntry() {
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
     * Unique identifier for order as assigned by the exchange. Uniqueness is guaranteed within a single trading day across all instruments.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderIdOptional() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OPTIONAL_OFFSET);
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
     * Unique id for the Quote Set
     *
     * @return the value
     */
    public int quoteSetId() {
        return Codec.getShortLE(buffer, offset + QUOTE_SET_ID_OFFSET) & 0xFFFF;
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
     * Quote side
     *
     * @return the value, or null when the protocol declares none for {@link #quoteSideRaw()}
     */
    public QuoteSide quoteSide() {
        return QuoteSide.get(quoteSideRaw());
    }

    /**
     * Quote side
     *
     * @return the value as it was sent
     */
    public short quoteSideRaw() {
        return (short) (buffer.getByte(offset + QUOTE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Reason provided for requested quote entries that are rejected
     *
     * @return the value
     */
    public short quoteEntryRejectReasonOptional() {
        return (short) (buffer.getByte(offset + QUOTE_ENTRY_REJECT_REASON_OPTIONAL_OFFSET) & 0xFF);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("orderIdOptional=").append(Long.toUnsignedString(orderIdOptional()));
        builder.append(", quoteEntryId=").append(quoteEntryId());
        builder.append(", quoteSetId=").append(quoteSetId());
        builder.append(", securityId=").append(securityId());
        QuoteSide quoteSide = quoteSide();
        if (quoteSide == null) {
            builder.append(", quoteSide=").append(quoteSideRaw());
        }
        else {
            builder.append(", quoteSide=").append(quoteSide.name());
        }
        builder.append(", quoteEntryRejectReasonOptional=").append(quoteEntryRejectReasonOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
