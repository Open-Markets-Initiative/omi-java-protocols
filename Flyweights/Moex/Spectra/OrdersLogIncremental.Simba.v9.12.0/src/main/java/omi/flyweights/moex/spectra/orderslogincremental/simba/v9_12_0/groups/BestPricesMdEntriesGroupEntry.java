package omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.groups;

import omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.types.Codec;
import omi.flyweights.moex.spectra.orderslogincremental.simba.v9_12_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Best Prices Md Entries Group.
 *
 * <p>
 * NoMDEntries
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class BestPricesMdEntriesGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #mktBidPx()} starts, from the entry's start.
     */
    public static final int MKT_BID_PX_OFFSET = 0;

    /**
     * The decimal places of {@link #mktBidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int MKT_BID_PX_DECIMALS = 5;

    /**
     * Where {@link #mktOfferPx()} starts, from the entry's start.
     */
    public static final int MKT_OFFER_PX_OFFSET = 8;

    /**
     * The decimal places of {@link #mktOfferPx()}: its raw integer is the value times ten to this power.
     */
    public static final int MKT_OFFER_PX_DECIMALS = 5;

    /**
     * Where {@link #mktBidSize()} starts, from the entry's start.
     */
    public static final int MKT_BID_SIZE_OFFSET = 16;

    /**
     * Where {@link #mktOfferSize()} starts, from the entry's start.
     */
    public static final int MKT_OFFER_SIZE_OFFSET = 24;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 32;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public BestPricesMdEntriesGroupEntry() {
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
     * Best bid price
     *
     * @return the raw integer, the value times ten to the power of MKT_BID_PX_DECIMALS
     */
    public long mktBidPx() {
        return Codec.getLongLE(buffer, offset + MKT_BID_PX_OFFSET);
    }

    /**
     * Best offer price
     *
     * @return the raw integer, the value times ten to the power of MKT_OFFER_PX_DECIMALS
     */
    public long mktOfferPx() {
        return Codec.getLongLE(buffer, offset + MKT_OFFER_PX_OFFSET);
    }

    /**
     * Total qty in best bid
     *
     * @return the value
     */
    public long mktBidSize() {
        return Codec.getLongLE(buffer, offset + MKT_BID_SIZE_OFFSET);
    }

    /**
     * Total qty in best offer
     *
     * @return the value
     */
    public long mktOfferSize() {
        return Codec.getLongLE(buffer, offset + MKT_OFFER_SIZE_OFFSET);
    }

    /**
     * SecurityID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getIntLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("mktBidPx=").append(mktBidPx());
        builder.append(", mktOfferPx=").append(mktOfferPx());
        builder.append(", mktBidSize=").append(mktBidSize());
        builder.append(", mktOfferSize=").append(mktOfferSize());
        builder.append(", securityId=").append(securityId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
