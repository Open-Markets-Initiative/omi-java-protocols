package omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.groups;

import omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.enums.PriceTerms;
import omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.enums.TierStatus;
import omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.types.Codec;
import omi.flyweights.tmx.tsx.globalfx.gfx.v1_0.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Size Tier.
 *
 * <p>
 * Bid and offer reference prices at one pre-configured size tier
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class SizeTierEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #tierStatus()} starts, from the entry's start.
     */
    public static final int TIER_STATUS_OFFSET = 0;

    /**
     * Where {@link #tierSize()} starts, from the entry's start.
     */
    public static final int TIER_SIZE_OFFSET = 1;

    /**
     * Where {@link #priceTerms()} starts, from the entry's start.
     */
    public static final int PRICE_TERMS_OFFSET = 5;

    /**
     * Where {@link #bidPriceMantissa()} starts, from the entry's start.
     */
    public static final int BID_PRICE_MANTISSA_OFFSET = 6;

    /**
     * Where {@link #bidPriceExponent()} starts, from the entry's start.
     */
    public static final int BID_PRICE_EXPONENT_OFFSET = 10;

    /**
     * Where {@link #offerPriceMantissa()} starts, from the entry's start.
     */
    public static final int OFFER_PRICE_MANTISSA_OFFSET = 11;

    /**
     * Where {@link #offerPriceExponent()} starts, from the entry's start.
     */
    public static final int OFFER_PRICE_EXPONENT_OFFSET = 15;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public SizeTierEntry() {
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
     * Whether a reference price is available at this size tier
     *
     * @return the value, or null when the protocol declares none for {@link #tierStatusRaw()}
     */
    public TierStatus tierStatus() {
        return TierStatus.get(tierStatusRaw());
    }

    /**
     * Whether a reference price is available at this size tier
     *
     * @return the value as it was sent
     */
    public char tierStatusRaw() {
        return (char) (buffer.getByte(offset + TIER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Size Tier, not shifted
     *
     * @return the value
     */
    public long tierSize() {
        return Codec.getIntBE(buffer, offset + TIER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Which currency the Tier Size is in and which way the prices are quoted. The section 3.3 example leaves it zero in every tier, though section 3 states only D and I
     *
     * @return the value, or null when the protocol declares none for {@link #priceTermsRaw()}
     */
    public PriceTerms priceTerms() {
        return PriceTerms.get(priceTermsRaw());
    }

    /**
     * Which currency the Tier Size is in and which way the prices are quoted. The section 3.3 example leaves it zero in every tier, though section 3 states only D and I
     *
     * @return the value as it was sent
     */
    public char priceTermsRaw() {
        return (char) (buffer.getByte(offset + PRICE_TERMS_OFFSET) & 0xFF);
    }

    /**
     * Bid Price mantissa, which Bid Price Exponent scales. Zero for Tier Status Z
     *
     * @return the value
     */
    public int bidPriceMantissa() {
        return Codec.getIntBE(buffer, offset + BID_PRICE_MANTISSA_OFFSET);
    }

    /**
     * Power of ten the Bid Price mantissa is multiplied by, for example -5 for 0.00001
     *
     * @return the value
     */
    public byte bidPriceExponent() {
        return buffer.getByte(offset + BID_PRICE_EXPONENT_OFFSET);
    }

    /**
     * Offer Price mantissa, which Offer Price Exponent scales. Zero for Tier Status Z
     *
     * @return the value
     */
    public int offerPriceMantissa() {
        return Codec.getIntBE(buffer, offset + OFFER_PRICE_MANTISSA_OFFSET);
    }

    /**
     * Power of ten the Offer Price mantissa is multiplied by
     *
     * @return the value
     */
    public byte offerPriceExponent() {
        return buffer.getByte(offset + OFFER_PRICE_EXPONENT_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        TierStatus tierStatus = tierStatus();
        if (tierStatus == null) {
            builder.append("tierStatus=").append(tierStatusRaw());
        }
        else {
            builder.append("tierStatus=").append(tierStatus.name());
        }
        builder.append(", tierSize=").append(tierSize());
        PriceTerms priceTerms = priceTerms();
        if (priceTerms == null) {
            builder.append(", priceTerms=").append(priceTermsRaw());
        }
        else {
            builder.append(", priceTerms=").append(priceTerms.name());
        }
        builder.append(", bidPriceMantissa=").append(bidPriceMantissa());
        builder.append(", bidPriceExponent=").append(bidPriceExponent());
        builder.append(", offerPriceMantissa=").append(offerPriceMantissa());
        builder.append(", offerPriceExponent=").append(offerPriceExponent());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
