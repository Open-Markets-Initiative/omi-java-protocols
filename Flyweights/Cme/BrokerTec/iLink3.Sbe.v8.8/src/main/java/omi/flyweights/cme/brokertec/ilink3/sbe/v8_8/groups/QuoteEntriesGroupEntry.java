package omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.groups;

import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Codec;
import omi.flyweights.cme.brokertec.ilink3.sbe.v8_8.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Quote Entries Group.
 *
 * <p>
 * The number of quoute entries for a quote set
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteEntriesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #bidPx()} starts, from the entry's start.
     */
    public static final int BID_PX_OFFSET = 0;

    /**
     * The decimal places of {@link #bidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_DECIMALS = 9;

    /**
     * Where {@link #offerPx()} starts, from the entry's start.
     */
    public static final int OFFER_PX_OFFSET = 8;

    /**
     * The decimal places of {@link #offerPx()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PX_DECIMALS = 9;

    /**
     * Where {@link #quoteEntryId()} starts, from the entry's start.
     */
    public static final int QUOTE_ENTRY_ID_OFFSET = 16;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 20;

    /**
     * Where {@link #bidSize()} starts, from the entry's start.
     */
    public static final int BID_SIZE_OFFSET = 24;

    /**
     * Where {@link #offerSize()} starts, from the entry's start.
     */
    public static final int OFFER_SIZE_OFFSET = 28;

    /**
     * Where {@link #underlyingSecurityId()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SECURITY_ID_OFFSET = 32;

    /**
     * Where {@link #quoteSetId()} starts, from the entry's start.
     */
    public static final int QUOTE_SET_ID_OFFSET = 36;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteEntriesGroupEntry() {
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
     * Bid price/rate. This goes together with bid size (tag 134). Note that either BidPx, OfferPx or both must be specified for a new quote. Resting quote can be cancelled by not providing either of these four parameters.
     *
     * @return the raw integer, the value times ten to the power of BID_PX_DECIMALS
     */
    public long bidPx() {
        return Codec.getLongLE(buffer, offset + BID_PX_OFFSET);
    }

    /**
     * Offer price/rate. This goes together with offer size (tag 135). Note that either BidPx, OfferPx or both must be specified for a new quote. Resting quote can be cancelled by not providing either of these four parameters.
     *
     * @return the raw integer, the value times ten to the power of OFFER_PX_DECIMALS
     */
    public long offerPx() {
        return Codec.getLongLE(buffer, offset + OFFER_PX_OFFSET);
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
     * Underlying Security ID. This value will be the same as that contained in Security Definition Tag 48-SecurityID of the underlying instrument
     *
     * @return the value
     */
    public int underlyingSecurityId() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_SECURITY_ID_OFFSET);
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
        builder.append("bidPx=").append(bidPx());
        builder.append(", offerPx=").append(offerPx());
        builder.append(", quoteEntryId=").append(quoteEntryId());
        builder.append(", securityId=").append(securityId());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", offerSize=").append(offerSize());
        builder.append(", underlyingSecurityId=").append(underlyingSecurityId());
        builder.append(", quoteSetId=").append(quoteSetId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
