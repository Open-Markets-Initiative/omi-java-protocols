package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.groups;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.enums.Side;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Codec;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Long One Sided Quotes Group.
 *
 * <p>
 * Quotes
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LongOneSidedQuotesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #listSeqNo()} starts, from the entry's start.
     */
    public static final int LIST_SEQ_NO_OFFSET = 0;

    /**
     * Where {@link #optionsSecurityIdLongOneSidedBulkQuoteOptionsSecurityId()} starts, from the entry's start.
     */
    public static final int OPTIONS_SECURITY_ID_LONG_ONE_SIDED_BULK_QUOTE_OPTIONS_SECURITY_ID_OFFSET = 1;

    /**
     * Where {@link #side()} starts, from the entry's start.
     */
    public static final int SIDE_OFFSET = 9;

    /**
     * Where {@link #quantityLong()} starts, from the entry's start.
     */
    public static final int QUANTITY_LONG_OFFSET = 10;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 8;

    private final TextView optionsSecurityIdLongOneSidedBulkQuoteOptionsSecurityIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LongOneSidedQuotesGroupEntry() {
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
     * Unique identifier for a single Quote within the collection. Note the ListSeqNo must be continuous starting with a value of 1 for the quote group.
     *
     * @return the value
     */
    public short listSeqNo() {
        return (short) (buffer.getByte(offset + LIST_SEQ_NO_OFFSET) & 0xFF);
    }

    /**
     * OptionsSecurityID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView optionsSecurityIdLongOneSidedBulkQuoteOptionsSecurityId() {
        return optionsSecurityIdLongOneSidedBulkQuoteOptionsSecurityIdView.wrap(buffer, offset + OPTIONS_SECURITY_ID_LONG_ONE_SIDED_BULK_QUOTE_OPTIONS_SECURITY_ID_OFFSET);
    }

    /**
     * OptionsSecurityID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long optionsSecurityIdLongOneSidedBulkQuoteOptionsSecurityIdRaw() {
        return Codec.getLongBE(buffer, offset + OPTIONS_SECURITY_ID_LONG_ONE_SIDED_BULK_QUOTE_OPTIONS_SECURITY_ID_OFFSET);
    }

    /**
     * Side of the quote.
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the quote.
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Quantity
     *
     * @return the value
     */
    public long quantityLong() {
        return Codec.getIntBE(buffer, offset + QUANTITY_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("listSeqNo=").append(listSeqNo());
        builder.append(", optionsSecurityIdLongOneSidedBulkQuoteOptionsSecurityId=").append(optionsSecurityIdLongOneSidedBulkQuoteOptionsSecurityId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", quantityLong=").append(quantityLong());
        builder.append(", price=").append(Long.toUnsignedString(price()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
