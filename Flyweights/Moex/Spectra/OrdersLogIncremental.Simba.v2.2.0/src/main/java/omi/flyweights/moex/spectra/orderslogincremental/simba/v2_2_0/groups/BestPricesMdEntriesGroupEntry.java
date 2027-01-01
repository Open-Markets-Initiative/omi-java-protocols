package omi.flyweights.moex.spectra.orderslogincremental.simba.v2_2_0.groups;

import omi.flyweights.moex.spectra.orderslogincremental.simba.v2_2_0.types.Codec;
import omi.flyweights.moex.spectra.orderslogincremental.simba.v2_2_0.types.Flyweight;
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
    public static final int BYTE_LENGTH = 21;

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
     * Where {@link #bpFlags()} starts, from the entry's start.
     */
    public static final int BP_FLAGS_OFFSET = 16;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 17;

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
     * BPFlagsSet bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte bpFlags() {
        return buffer.getByte(offset + BP_FLAGS_OFFSET);
    }

    /**
     * BidEmptyBook
     *
     * @return bit 0 of {@link #bpFlags()}
     */
    public boolean bpFlagsBidEmptyBook() {
        return (bpFlags() & 1L) != 0L;
    }

    /**
     * OfferEmptyBook
     *
     * @return bit 1 of {@link #bpFlags()}
     */
    public boolean bpFlagsOfferEmptyBook() {
        return ((bpFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * 6 reserved bits
     *
     * @return bits 2 through 7 of {@link #bpFlags()}
     */
    public int bpFlagsReserved3To() {
        return (int) ((bpFlags() >>> 2) & 0x3FL);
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
        builder.append(", bpFlags=").append(bpFlags());
        builder.append(", securityId=").append(securityId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
