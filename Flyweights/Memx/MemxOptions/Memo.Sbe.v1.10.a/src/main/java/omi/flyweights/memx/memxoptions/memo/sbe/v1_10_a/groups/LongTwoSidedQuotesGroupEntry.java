package omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.groups;

import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Codec;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.Flyweight;
import omi.flyweights.memx.memxoptions.memo.sbe.v1_10_a.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Long Two Sided Quotes Group.
 *
 * <p>
 * Quotes
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LongTwoSidedQuotesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #listSeqNo()} starts, from the entry's start.
     */
    public static final int LIST_SEQ_NO_OFFSET = 0;

    /**
     * Where {@link #optionsSecurityIdLongTwoSidedBulkQuoteOptionsSecurityId()} starts, from the entry's start.
     */
    public static final int OPTIONS_SECURITY_ID_LONG_TWO_SIDED_BULK_QUOTE_OPTIONS_SECURITY_ID_OFFSET = 1;

    /**
     * Where {@link #bidSizeUint()} starts, from the entry's start.
     */
    public static final int BID_SIZE_UINT_OFFSET = 9;

    /**
     * Where {@link #bidPxPriceType()} starts, from the entry's start.
     */
    public static final int BID_PX_PRICE_TYPE_OFFSET = 13;

    /**
     * The decimal places of {@link #bidPxPriceType()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_PRICE_TYPE_DECIMALS = 8;

    /**
     * Where {@link #offerSizeUint()} starts, from the entry's start.
     */
    public static final int OFFER_SIZE_UINT_OFFSET = 21;

    /**
     * Where {@link #offerPxPriceType()} starts, from the entry's start.
     */
    public static final int OFFER_PX_PRICE_TYPE_OFFSET = 25;

    /**
     * The decimal places of {@link #offerPxPriceType()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PX_PRICE_TYPE_DECIMALS = 8;

    private final TextView optionsSecurityIdLongTwoSidedBulkQuoteOptionsSecurityIdView = new TextView(8, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LongTwoSidedQuotesGroupEntry() {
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
    public TextView optionsSecurityIdLongTwoSidedBulkQuoteOptionsSecurityId() {
        return optionsSecurityIdLongTwoSidedBulkQuoteOptionsSecurityIdView.wrap(buffer, offset + OPTIONS_SECURITY_ID_LONG_TWO_SIDED_BULK_QUOTE_OPTIONS_SECURITY_ID_OFFSET);
    }

    /**
     * OptionsSecurityID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long optionsSecurityIdLongTwoSidedBulkQuoteOptionsSecurityIdRaw() {
        return Codec.getLongBE(buffer, offset + OPTIONS_SECURITY_ID_LONG_TWO_SIDED_BULK_QUOTE_OPTIONS_SECURITY_ID_OFFSET);
    }

    /**
     * BidSize
     *
     * @return the value
     */
    public long bidSizeUint() {
        return Codec.getIntBE(buffer, offset + BID_SIZE_UINT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * BidPx
     *
     * @return the raw integer, the value times ten to the power of BID_PX_PRICE_TYPE_DECIMALS
     */
    public long bidPxPriceType() {
        return Codec.getLongBE(buffer, offset + BID_PX_PRICE_TYPE_OFFSET);
    }

    /**
     * OfferSize
     *
     * @return the value
     */
    public long offerSizeUint() {
        return Codec.getIntBE(buffer, offset + OFFER_SIZE_UINT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * OfferPx
     *
     * @return the raw integer, the value times ten to the power of OFFER_PX_PRICE_TYPE_DECIMALS
     */
    public long offerPxPriceType() {
        return Codec.getLongBE(buffer, offset + OFFER_PX_PRICE_TYPE_OFFSET);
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
        builder.append(", optionsSecurityIdLongTwoSidedBulkQuoteOptionsSecurityId=").append(optionsSecurityIdLongTwoSidedBulkQuoteOptionsSecurityId());
        builder.append(", bidSizeUint=").append(bidSizeUint());
        builder.append(", bidPxPriceType=").append(Long.toUnsignedString(bidPxPriceType()));
        builder.append(", offerSizeUint=").append(offerSizeUint());
        builder.append(", offerPxPriceType=").append(Long.toUnsignedString(offerPxPriceType()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
