package omi.flyweights.eurex.t7.eti.fbe.v14_0.groups;

import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.MdBookType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.MdSubBookType;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Order Book Item Grp Comp.
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class OrderBookItemGrpCompEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #securityId()} starts, from the entry's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #bestBidPx()} starts, from the entry's start.
     */
    public static final int BEST_BID_PX_OFFSET = 8;

    /**
     * The decimal places of {@link #bestBidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_PX_DECIMALS = 8;

    /**
     * Where {@link #bestBidSize()} starts, from the entry's start.
     */
    public static final int BEST_BID_SIZE_OFFSET = 16;

    /**
     * The decimal places of {@link #bestBidSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_SIZE_DECIMALS = 4;

    /**
     * Where {@link #bestOfferPx()} starts, from the entry's start.
     */
    public static final int BEST_OFFER_PX_OFFSET = 24;

    /**
     * The decimal places of {@link #bestOfferPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_OFFER_PX_DECIMALS = 8;

    /**
     * Where {@link #bestOfferSize()} starts, from the entry's start.
     */
    public static final int BEST_OFFER_SIZE_OFFSET = 32;

    /**
     * The decimal places of {@link #bestOfferSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_OFFER_SIZE_DECIMALS = 4;

    /**
     * Where {@link #mdBookType()} starts, from the entry's start.
     */
    public static final int MD_BOOK_TYPE_OFFSET = 40;

    /**
     * Where {@link #mdSubBookType()} starts, from the entry's start.
     */
    public static final int MD_SUB_BOOK_TYPE_OFFSET = 41;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public OrderBookItemGrpCompEntry() {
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
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Best Bid Px
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_PX_DECIMALS
     */
    public long bestBidPx() {
        return Codec.getLongLE(buffer, offset + BEST_BID_PX_OFFSET);
    }

    /**
     * Best Bid Size
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_SIZE_DECIMALS
     */
    public long bestBidSize() {
        return Codec.getLongLE(buffer, offset + BEST_BID_SIZE_OFFSET);
    }

    /**
     * Best Offer Px
     *
     * @return the raw integer, the value times ten to the power of BEST_OFFER_PX_DECIMALS
     */
    public long bestOfferPx() {
        return Codec.getLongLE(buffer, offset + BEST_OFFER_PX_OFFSET);
    }

    /**
     * Best Offer Size
     *
     * @return the raw integer, the value times ten to the power of BEST_OFFER_SIZE_DECIMALS
     */
    public long bestOfferSize() {
        return Codec.getLongLE(buffer, offset + BEST_OFFER_SIZE_OFFSET);
    }

    /**
     * Md Book Type
     *
     * @return the value, or null when the protocol declares none for {@link #mdBookTypeRaw()}
     */
    public MdBookType mdBookType() {
        return MdBookType.get(mdBookTypeRaw());
    }

    /**
     * Md Book Type
     *
     * @return the value as it was sent
     */
    public short mdBookTypeRaw() {
        return (short) (buffer.getByte(offset + MD_BOOK_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Md Sub Book Type
     *
     * @return the value, or null when the protocol declares none for {@link #mdSubBookTypeRaw()}
     */
    public MdSubBookType mdSubBookType() {
        return MdSubBookType.get(mdSubBookTypeRaw());
    }

    /**
     * Md Sub Book Type
     *
     * @return the value as it was sent
     */
    public short mdSubBookTypeRaw() {
        return (short) (buffer.getByte(offset + MD_SUB_BOOK_TYPE_OFFSET) & 0xFF);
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
        builder.append(", bestBidPx=").append(bestBidPx());
        builder.append(", bestBidSize=").append(bestBidSize());
        builder.append(", bestOfferPx=").append(bestOfferPx());
        builder.append(", bestOfferSize=").append(bestOfferSize());
        MdBookType mdBookType = mdBookType();
        if (mdBookType == null) {
            builder.append(", mdBookType=").append(mdBookTypeRaw());
        }
        else {
            builder.append(", mdBookType=").append(mdBookType.name());
        }
        MdSubBookType mdSubBookType = mdSubBookType();
        if (mdSubBookType == null) {
            builder.append(", mdSubBookType=").append(mdSubBookTypeRaw());
        }
        else {
            builder.append(", mdSubBookType=").append(mdSubBookType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
