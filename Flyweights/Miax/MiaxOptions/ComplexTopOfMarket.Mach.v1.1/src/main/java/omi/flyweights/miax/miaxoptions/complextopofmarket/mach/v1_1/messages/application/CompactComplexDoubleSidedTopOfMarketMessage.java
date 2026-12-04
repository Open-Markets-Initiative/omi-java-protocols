package omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.messages.application;

import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.enums.BidCondition;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.enums.OfferCondition;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.types.Codec;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.types.Flyweight;
import omi.flyweights.miax.miaxoptions.complextopofmarket.mach.v1_1.types.Message;

/**
 * Represents the CompactComplexDoubleSidedTopOfMarketMessage message from the ComplexTopOfMarket protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate both sides of the MIAX top of market for strategies (cMBBO) with low net price and small aggregate size.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CompactComplexDoubleSidedTopOfMarketMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Compact Complex Double Sided Top Of Market Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 22;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 4;

    /**
     * Where {@link #compactBidPrice()} starts, from the message's start.
     */
    public static final int COMPACT_BID_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #compactBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int COMPACT_BID_PRICE_DECIMALS = 2;

    /**
     * Where {@link #compactBidSize()} starts, from the message's start.
     */
    public static final int COMPACT_BID_SIZE_OFFSET = 10;

    /**
     * Where {@link #bidCondition()} starts, from the message's start.
     */
    public static final int BID_CONDITION_OFFSET = 14;

    /**
     * Where {@link #compactOfferPrice()} starts, from the message's start.
     */
    public static final int COMPACT_OFFER_PRICE_OFFSET = 15;

    /**
     * The decimal places of {@link #compactOfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int COMPACT_OFFER_PRICE_DECIMALS = 2;

    /**
     * Where {@link #compactOfferSize()} starts, from the message's start.
     */
    public static final int COMPACT_OFFER_SIZE_OFFSET = 17;

    /**
     * Where {@link #offerCondition()} starts, from the message's start.
     */
    public static final int OFFER_CONDITION_OFFSET = 21;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CompactComplexDoubleSidedTopOfMarketMessage() {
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
     * Time at which this product is added/updated on MIAX system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MIAX Strategy ID is assigned per trading day and is valid only for that day.
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntLE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MIAX Best Bid net price.
     *
     * @return the raw integer, the value times ten to the power of COMPACT_BID_PRICE_DECIMALS
     */
    public short compactBidPrice() {
        return Codec.getShortLE(buffer, offset + COMPACT_BID_PRICE_OFFSET);
    }

    /**
     * Aggregate size at MIAX Best Bid Net Price
     *
     * @return the value
     */
    public int compactBidSize() {
        return Codec.getShortLE(buffer, offset + COMPACT_BID_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * Top of Strategy Market Quote Conditions
     *
     * @return the value, or null when the protocol declares none for {@link #bidConditionRaw()}
     */
    public BidCondition bidCondition() {
        return BidCondition.get(bidConditionRaw());
    }

    /**
     * Top of Strategy Market Quote Conditions
     *
     * @return the value as it was sent
     */
    public char bidConditionRaw() {
        return (char) (buffer.getByte(offset + BID_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * MIAX Best Offer net price
     *
     * @return the raw integer, the value times ten to the power of COMPACT_OFFER_PRICE_DECIMALS
     */
    public short compactOfferPrice() {
        return Codec.getShortLE(buffer, offset + COMPACT_OFFER_PRICE_OFFSET);
    }

    /**
     * Aggregate size at MIAX Best Bid Net Price
     *
     * @return the value
     */
    public int compactOfferSize() {
        return Codec.getShortLE(buffer, offset + COMPACT_OFFER_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * Top of Strategy Market Quote Conditions
     *
     * @return the value, or null when the protocol declares none for {@link #offerConditionRaw()}
     */
    public OfferCondition offerCondition() {
        return OfferCondition.get(offerConditionRaw());
    }

    /**
     * Top of Strategy Market Quote Conditions
     *
     * @return the value as it was sent
     */
    public char offerConditionRaw() {
        return (char) (buffer.getByte(offset + OFFER_CONDITION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", strategyId=").append(strategyId());
        builder.append(", compactBidPrice=").append(compactBidPrice());
        builder.append(", compactBidSize=").append(compactBidSize());
        BidCondition bidCondition = bidCondition();
        if (bidCondition == null) {
            builder.append(", bidCondition=").append(bidConditionRaw());
        }
        else {
            builder.append(", bidCondition=").append(bidCondition.name());
        }
        builder.append(", compactOfferPrice=").append(compactOfferPrice());
        builder.append(", compactOfferSize=").append(compactOfferSize());
        OfferCondition offerCondition = offerCondition();
        if (offerCondition == null) {
            builder.append(", offerCondition=").append(offerConditionRaw());
        }
        else {
            builder.append(", offerCondition=").append(offerCondition.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
