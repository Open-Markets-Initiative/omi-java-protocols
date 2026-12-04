package omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.messages.application;

import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Codec;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Flyweight;
import omi.flyweights.ltse.ltseequities.memoirtopofbook.sbe.v2_0_a.types.Message;

/**
 * Represents the BestBidOfferMessage message from the MemoirTopOfBook protocol.
 *
 * <p>
 * BestBidOfferMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestBidOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Bid Offer Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 8;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 10;

    /**
     * Where {@link #bidPrice()} starts, from the message's start.
     */
    public static final int BID_PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #bidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #offerSize()} starts, from the message's start.
     */
    public static final int OFFER_SIZE_OFFSET = 22;

    /**
     * Where {@link #offerPrice()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #offerPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PRICE_DECIMALS = 6;

    /**
     * Where {@link #bidFlags()} starts, from the message's start.
     */
    public static final int BID_FLAGS_OFFSET = 34;

    /**
     * Where {@link #offerFlags()} starts, from the message's start.
     */
    public static final int OFFER_FLAGS_OFFSET = 35;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestBidOfferMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Timestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * SecurityID
     *
     * @return the value
     */
    public int securityId() {
        return Codec.getShortBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFF;
    }

    /**
     * BidSize
     *
     * @return the value
     */
    public long bidSize() {
        return Codec.getIntBE(buffer, offset + BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * BidPrice
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_DECIMALS
     */
    public long bidPrice() {
        return Codec.getLongBE(buffer, offset + BID_PRICE_OFFSET);
    }

    /**
     * OfferSize
     *
     * @return the value
     */
    public long offerSize() {
        return Codec.getIntBE(buffer, offset + OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * OfferPrice
     *
     * @return the raw integer, the value times ten to the power of OFFER_PRICE_DECIMALS
     */
    public long offerPrice() {
        return Codec.getLongBE(buffer, offset + OFFER_PRICE_OFFSET);
    }

    /**
     * BidFlagsType bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte bidFlags() {
        return buffer.getByte(offset + BID_FLAGS_OFFSET);
    }

    /**
     * RetailPresentOnBid
     *
     * @return bit 0 of {@link #bidFlags()}
     */
    public boolean bidFlagsRetailPresentOnBid() {
        return (bidFlags() & 1L) != 0L;
    }

    /**
     * 7 reserved bits
     *
     * @return bits 1 through 7 of {@link #bidFlags()}
     */
    public int bidFlagsReserved2To() {
        return (int) ((bidFlags() >>> 1) & 0x7FL);
    }

    /**
     * OfferFlagsType bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte offerFlags() {
        return buffer.getByte(offset + OFFER_FLAGS_OFFSET);
    }

    /**
     * RetailPresentOnOffer
     *
     * @return bit 0 of {@link #offerFlags()}
     */
    public boolean offerFlagsRetailPresentOnOffer() {
        return (offerFlags() & 1L) != 0L;
    }

    /**
     * 7 reserved bits
     *
     * @return bits 1 through 7 of {@link #offerFlags()}
     */
    public int offerFlagsReserved2To() {
        return (int) ((offerFlags() >>> 1) & 0x7FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", securityId=").append(securityId());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", bidPrice=").append(bidPrice());
        builder.append(", offerSize=").append(offerSize());
        builder.append(", offerPrice=").append(offerPrice());
        builder.append(", bidFlags=").append(bidFlags());
        builder.append(", offerFlags=").append(offerFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
