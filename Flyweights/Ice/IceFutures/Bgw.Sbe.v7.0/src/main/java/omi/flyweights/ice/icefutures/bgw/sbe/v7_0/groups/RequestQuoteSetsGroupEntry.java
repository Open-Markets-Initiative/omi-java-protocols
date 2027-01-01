package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Request Quote Sets Group.
 *
 * <p>
 * noQuoteSets
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class RequestQuoteSetsGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #quoteSetId()} starts, from the entry's start.
     */
    public static final int QUOTE_SET_ID_OFFSET = 0;

    /**
     * Where {@link #underlyingSymbol()} starts, from the entry's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 4;

    /**
     * Where {@link #quoteEntryId()} starts, from the entry's start.
     */
    public static final int QUOTE_ENTRY_ID_OFFSET = 8;

    /**
     * Where {@link #symbol()} starts, from the entry's start.
     */
    public static final int SYMBOL_OFFSET = 12;

    /**
     * Where {@link #bidPx()} starts, from the entry's start.
     */
    public static final int BID_PX_OFFSET = 16;

    /**
     * The decimal places of {@link #bidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_DECIMALS = 9;

    /**
     * Where {@link #offerPx()} starts, from the entry's start.
     */
    public static final int OFFER_PX_OFFSET = 24;

    /**
     * The decimal places of {@link #offerPx()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PX_DECIMALS = 9;

    /**
     * Where {@link #bidSz()} starts, from the entry's start.
     */
    public static final int BID_SZ_OFFSET = 32;

    /**
     * The decimal places of {@link #bidSz()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_SZ_DECIMALS = 9;

    /**
     * Where {@link #offerSz()} starts, from the entry's start.
     */
    public static final int OFFER_SZ_OFFSET = 40;

    /**
     * The decimal places of {@link #offerSz()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_SZ_DECIMALS = 9;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public RequestQuoteSetsGroupEntry() {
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
     * quoteSetID
     *
     * @return the value
     */
    public int quoteSetId() {
        return Codec.getIntLE(buffer, offset + QUOTE_SET_ID_OFFSET);
    }

    /**
     * underlyingSymbol
     *
     * @return the value
     */
    public int underlyingSymbol() {
        return Codec.getIntLE(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * quoteEntryID
     *
     * @return the value
     */
    public int quoteEntryId() {
        return Codec.getIntLE(buffer, offset + QUOTE_ENTRY_ID_OFFSET);
    }

    /**
     * symbol
     *
     * @return the value
     */
    public int symbol() {
        return Codec.getIntLE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * bidPx
     *
     * @return the raw integer, the value times ten to the power of BID_PX_DECIMALS
     */
    public long bidPx() {
        return Codec.getLongLE(buffer, offset + BID_PX_OFFSET);
    }

    /**
     * offerPx
     *
     * @return the raw integer, the value times ten to the power of OFFER_PX_DECIMALS
     */
    public long offerPx() {
        return Codec.getLongLE(buffer, offset + OFFER_PX_OFFSET);
    }

    /**
     * bidSz
     *
     * @return the raw integer, the value times ten to the power of BID_SZ_DECIMALS
     */
    public long bidSz() {
        return Codec.getLongLE(buffer, offset + BID_SZ_OFFSET);
    }

    /**
     * offerSz
     *
     * @return the raw integer, the value times ten to the power of OFFER_SZ_DECIMALS
     */
    public long offerSz() {
        return Codec.getLongLE(buffer, offset + OFFER_SZ_OFFSET);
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
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", quoteEntryId=").append(quoteEntryId());
        builder.append(", symbol=").append(symbol());
        builder.append(", bidPx=").append(bidPx());
        builder.append(", offerPx=").append(offerPx());
        builder.append(", bidSz=").append(bidSz());
        builder.append(", offerSz=").append(offerSz());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
