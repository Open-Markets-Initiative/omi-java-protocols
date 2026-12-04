package omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.messages.application;

import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.types.Codec;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.types.Flyweight;
import omi.flyweights.miax.pearlequities.topofmarket.mach.v1_1_b.types.Message;

/**
 * Represents the CompactTopOfMarketBestBidAndOfferMessage message from the TopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to publish MIAX Pearl Best Bid and Offer (MPBBO) of a security with MPBBO values that can fit in this compact format. In the compact format both bid and offer prices have 2 decimal places and are limited to a maximum value of $655.35. Bid and Offer sizes are limited to 65,535 shares.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CompactTopOfMarketBestBidAndOfferMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Compact Top Of Market Best Bid And Offer Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 4;

    /**
     * Where {@link #bidPriceShort()} starts, from the message's start.
     */
    public static final int BID_PRICE_SHORT_OFFSET = 8;

    /**
     * The decimal places of {@link #bidPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #bidSizeShort()} starts, from the message's start.
     */
    public static final int BID_SIZE_SHORT_OFFSET = 10;

    /**
     * Where {@link #offerPriceShort()} starts, from the message's start.
     */
    public static final int OFFER_PRICE_SHORT_OFFSET = 12;

    /**
     * The decimal places of {@link #offerPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #offerSizeShort()} starts, from the message's start.
     */
    public static final int OFFER_SIZE_SHORT_OFFSET = 14;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CompactTopOfMarketBestBidAndOfferMessage() {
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
     * @return the raw integer, the value times ten to the power of BID_PRICE_SHORT_DECIMALS
     */
    public int bidPriceShort() {
        return Codec.getShortLE(buffer, offset + BID_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size in shares at the displayed bid price.
     *
     * @return the value
     */
    public int bidSizeShort() {
        return Codec.getShortLE(buffer, offset + BID_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Displayed offer price.
     *
     * @return the raw integer, the value times ten to the power of OFFER_PRICE_SHORT_DECIMALS
     */
    public int offerPriceShort() {
        return Codec.getShortLE(buffer, offset + OFFER_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregate size in shares at the displayed offer price.
     *
     * @return the value
     */
    public int offerSizeShort() {
        return Codec.getShortLE(buffer, offset + OFFER_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", bidPriceShort=").append(bidPriceShort());
        builder.append(", bidSizeShort=").append(bidSizeShort());
        builder.append(", offerPriceShort=").append(offerPriceShort());
        builder.append(", offerSizeShort=").append(offerSizeShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
