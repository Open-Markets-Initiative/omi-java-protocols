package omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.messages.application;

import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.types.Codec;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.types.Flyweight;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.types.Message;

/**
 * Represents the WideTopOfMarketBestBidAndOfferMessage message from the TopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to publish MIAX Pearl Best Bid and Offer (MPBBO) of a security with MPBBO values that will not fit in the compact format.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class WideTopOfMarketBestBidAndOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Wide Top Of Market Best Bid And Offer Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 4;

    /**
     * Where {@link #bidPriceLong()} starts, from the message's start.
     */
    public static final int BID_PRICE_LONG_OFFSET = 8;

    /**
     * The decimal places of {@link #bidPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_LONG_DECIMALS = 6;

    /**
     * Where {@link #bidSizeLong()} starts, from the message's start.
     */
    public static final int BID_SIZE_LONG_OFFSET = 16;

    /**
     * Where {@link #offerPriceLong()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_LONG_OFFSET = 20;

    /**
     * The decimal places of {@link #offerPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PRICE_LONG_DECIMALS = 6;

    /**
     * Where {@link #offerSizeLong()} starts, from the message's start.
     */
    public static final int OFFER_SIZE_LONG_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public WideTopOfMarketBestBidAndOfferMessage() {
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
     * Nanosecond part of Matching Engine time.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol ID mapped to a given symbol. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Displayed bid price.
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_LONG_DECIMALS
     */
    public long bidPriceLong() {
        return Codec.getLongLE(buffer, offset + BID_PRICE_LONG_OFFSET);
    }

    /**
     * Aggregate size in shares at the displayed bid price.
     *
     * @return the value
     */
    public long bidSizeLong() {
        return Codec.getIntLE(buffer, offset + BID_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Displayed offer price.
     *
     * @return the raw integer, the value times ten to the power of OFFER_PRICE_LONG_DECIMALS
     */
    public long offerPriceLong() {
        return Codec.getLongLE(buffer, offset + OFFER_PRICE_LONG_OFFSET);
    }

    /**
     * Aggregate size in shares at the displayed offer price.
     *
     * @return the value
     */
    public long offerSizeLong() {
        return Codec.getIntLE(buffer, offset + OFFER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", bidPriceLong=").append(Long.toUnsignedString(bidPriceLong()));
        builder.append(", bidSizeLong=").append(bidSizeLong());
        builder.append(", offerPriceLong=").append(Long.toUnsignedString(offerPriceLong()));
        builder.append(", offerSizeLong=").append(offerSizeLong());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
