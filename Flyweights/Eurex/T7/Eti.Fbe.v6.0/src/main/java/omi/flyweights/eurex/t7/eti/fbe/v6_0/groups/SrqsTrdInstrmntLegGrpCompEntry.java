package omi.flyweights.eurex.t7.eti.fbe.v6_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v6_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v6_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Srqs Trd Instrmnt Leg Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SrqsTrdInstrmntLegGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #legSecurityId()} starts, from the entry's start.
     */
    public static final int LEG_SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #legBestBidPx()} starts, from the entry's start.
     */
    public static final int LEG_BEST_BID_PX_OFFSET = 8;

    /**
     * The decimal places of {@link #legBestBidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_BEST_BID_PX_DECIMALS = 8;

    /**
     * Where {@link #legBestOfferPx()} starts, from the entry's start.
     */
    public static final int LEG_BEST_OFFER_PX_OFFSET = 16;

    /**
     * The decimal places of {@link #legBestOfferPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LEG_BEST_OFFER_PX_DECIMALS = 8;

    /**
     * Where {@link #legBestBidSize()} starts, from the entry's start.
     */
    public static final int LEG_BEST_BID_SIZE_OFFSET = 24;

    /**
     * Where {@link #legBestOfferSize()} starts, from the entry's start.
     */
    public static final int LEG_BEST_OFFER_SIZE_OFFSET = 28;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SrqsTrdInstrmntLegGrpCompEntry() {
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
     * Leg Security Id
     *
     * @return the value
     */
    public long legSecurityId() {
        return Codec.getLongLE(buffer, offset + LEG_SECURITY_ID_OFFSET);
    }

    /**
     * Leg Best Bid Px
     *
     * @return the raw integer, the value times ten to the power of LEG_BEST_BID_PX_DECIMALS
     */
    public long legBestBidPx() {
        return Codec.getLongLE(buffer, offset + LEG_BEST_BID_PX_OFFSET);
    }

    /**
     * Leg Best Offer Px
     *
     * @return the raw integer, the value times ten to the power of LEG_BEST_OFFER_PX_DECIMALS
     */
    public long legBestOfferPx() {
        return Codec.getLongLE(buffer, offset + LEG_BEST_OFFER_PX_OFFSET);
    }

    /**
     * Leg Best Bid Size
     *
     * @return the value
     */
    public int legBestBidSize() {
        return Codec.getIntLE(buffer, offset + LEG_BEST_BID_SIZE_OFFSET);
    }

    /**
     * Leg Best Offer Size
     *
     * @return the value
     */
    public int legBestOfferSize() {
        return Codec.getIntLE(buffer, offset + LEG_BEST_OFFER_SIZE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("legSecurityId=").append(legSecurityId());
        builder.append(", legBestBidPx=").append(legBestBidPx());
        builder.append(", legBestOfferPx=").append(legBestOfferPx());
        builder.append(", legBestBidSize=").append(legBestBidSize());
        builder.append(", legBestOfferSize=").append(legBestOfferSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
