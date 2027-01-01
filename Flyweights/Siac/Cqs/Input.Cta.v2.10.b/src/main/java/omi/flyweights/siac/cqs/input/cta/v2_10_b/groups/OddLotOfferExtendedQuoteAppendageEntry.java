package omi.flyweights.siac.cqs.input.cta.v2_10_b.groups;

import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Codec;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Flyweight;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Odd Lot Offer Extended Quote Appendage.
 *
 * <p>
 * Repeating Odd Lot Extended Quote Appendage for the offer side, including FINRA Market Maker ID
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OddLotOfferExtendedQuoteAppendageEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 13;

    /**
     * Where {@link #oddLotQuotePrice()} starts, from the entry's start.
     */
    public static final int ODD_LOT_QUOTE_PRICE_OFFSET = 0;

    /**
     * The decimal places of {@link #oddLotQuotePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ODD_LOT_QUOTE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #oddLotQuoteSize()} starts, from the entry's start.
     */
    public static final int ODD_LOT_QUOTE_SIZE_OFFSET = 8;

    /**
     * Where {@link #oddLotFinraMarketMakerId()} starts, from the entry's start.
     */
    public static final int ODD_LOT_FINRA_MARKET_MAKER_ID_OFFSET = 9;

    private final TextView oddLotFinraMarketMakerIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OddLotOfferExtendedQuoteAppendageEntry() {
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
     * Price associated with an odd lot bid or offer. Implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of ODD_LOT_QUOTE_PRICE_DECIMALS
     */
    public long oddLotQuotePrice() {
        return Codec.getLongBE(buffer, offset + ODD_LOT_QUOTE_PRICE_OFFSET);
    }

    /**
     * Size associated with an odd lot bid or offer in shares. Set to zero indicates removal of a previously reported odd lot at this price
     *
     * @return the value
     */
    public short oddLotQuoteSize() {
        return (short) (buffer.getByte(offset + ODD_LOT_QUOTE_SIZE_OFFSET) & 0xFF);
    }

    /**
     * Identifier of the FINRA ADF Market Maker associated with the respective FINRA odd lot bid or offer. Left justified, space-filled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView oddLotFinraMarketMakerId() {
        return oddLotFinraMarketMakerIdView.wrap(buffer, offset + ODD_LOT_FINRA_MARKET_MAKER_ID_OFFSET);
    }

    /**
     * Identifier of the FINRA ADF Market Maker associated with the respective FINRA odd lot bid or offer. Left justified, space-filled
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long oddLotFinraMarketMakerIdRaw() {
        return (Codec.getIntBE(buffer, offset + ODD_LOT_FINRA_MARKET_MAKER_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("oddLotQuotePrice=").append(Long.toUnsignedString(oddLotQuotePrice()));
        builder.append(", oddLotQuoteSize=").append(oddLotQuoteSize());
        builder.append(", oddLotFinraMarketMakerId=").append(oddLotFinraMarketMakerId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
