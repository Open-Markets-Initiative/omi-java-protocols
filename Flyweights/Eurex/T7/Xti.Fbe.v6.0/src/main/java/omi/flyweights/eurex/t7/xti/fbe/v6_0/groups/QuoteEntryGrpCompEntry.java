package omi.flyweights.eurex.t7.xti.fbe.v6_0.groups;

import omi.flyweights.eurex.t7.xti.fbe.v6_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v6_0.types.Flyweight;

/**
 * One entry of Quote Entry Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class QuoteEntryGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #bidPx()} starts, from the entry's start.
     */
    public static final int BID_PX_OFFSET = 8;

    /**
     * The decimal places of {@link #bidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_DECIMALS = 8;

    /**
     * Where {@link #offerPx()} starts, from the entry's start.
     */
    public static final int OFFER_PX_OFFSET = 16;

    /**
     * The decimal places of {@link #offerPx()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PX_DECIMALS = 8;

    /**
     * Where {@link #bidSize()} starts, from the entry's start.
     */
    public static final int BID_SIZE_OFFSET = 24;

    /**
     * Where {@link #offerSize()} starts, from the entry's start.
     */
    public static final int OFFER_SIZE_OFFSET = 28;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public QuoteEntryGrpCompEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Bid Px
     *
     * @return the raw integer, the value times ten to the power of BID_PX_DECIMALS
     */
    public long bidPx() {
        return Codec.getLongLE(buffer, offset + BID_PX_OFFSET);
    }

    /**
     * Offer Px
     *
     * @return the raw integer, the value times ten to the power of OFFER_PX_DECIMALS
     */
    public long offerPx() {
        return Codec.getLongLE(buffer, offset + OFFER_PX_OFFSET);
    }

    /**
     * Bid Size
     *
     * @return the value
     */
    public int bidSize() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_OFFSET);
    }

    /**
     * Offer Size
     *
     * @return the value
     */
    public int offerSize() {
        return Codec.getIntLE(buffer, offset + OFFER_SIZE_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", bidPx=").append(bidPx());
        builder.append(", offerPx=").append(offerPx());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", offerSize=").append(offerSize());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
