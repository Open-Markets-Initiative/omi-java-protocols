package omi.flyweights.currenex.currenexforex.now.cbp.v10.messages.application;

import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Codec;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Flyweight;
import omi.flyweights.currenex.currenexforex.now.cbp.v10.types.Message;

/**
 * Represents the WamrWithConfidenceFactorMessage message from the Now protocol.
 *
 * <p>
 * Weighted average mid-rate with confidence factors
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class WamrWithConfidenceFactorMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Wamr With Confidence Factor Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #instrumentIndex()} starts, from the message's start.
     */
    public static final int INSTRUMENT_INDEX_OFFSET = 0;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 2;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #confFactor75BidPrice()} starts, from the message's start.
     */
    public static final int CONF_FACTOR_75_BID_PRICE_OFFSET = 6;

    /**
     * The decimal places of {@link #confFactor75BidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONF_FACTOR_75_BID_PRICE_DECIMALS = 5;

    /**
     * Where {@link #confFactor75OfferPrice()} starts, from the message's start.
     */
    public static final int CONF_FACTOR_75_OFFER_PRICE_OFFSET = 10;

    /**
     * The decimal places of {@link #confFactor75OfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONF_FACTOR_75_OFFER_PRICE_DECIMALS = 5;

    /**
     * Where {@link #confFactor50BidPrice()} starts, from the message's start.
     */
    public static final int CONF_FACTOR_50_BID_PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #confFactor50BidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONF_FACTOR_50_BID_PRICE_DECIMALS = 5;

    /**
     * Where {@link #confFactor50OfferPrice()} starts, from the message's start.
     */
    public static final int CONF_FACTOR_50_OFFER_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #confFactor50OfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONF_FACTOR_50_OFFER_PRICE_DECIMALS = 5;

    /**
     * Where {@link #confFactor25BidPrice()} starts, from the message's start.
     */
    public static final int CONF_FACTOR_25_BID_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #confFactor25BidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONF_FACTOR_25_BID_PRICE_DECIMALS = 5;

    /**
     * Where {@link #confFactor25OfferPrice()} starts, from the message's start.
     */
    public static final int CONF_FACTOR_25_OFFER_PRICE_OFFSET = 26;

    /**
     * The decimal places of {@link #confFactor25OfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONF_FACTOR_25_OFFER_PRICE_DECIMALS = 5;

    /**
     * Where {@link #calculationTimestamp()} starts, from the message's start.
     */
    public static final int CALCULATION_TIMESTAMP_OFFSET = 30;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public WamrWithConfidenceFactorMessage() {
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
     * Instrument numeric index
     *
     * @return the value
     */
    public short instrumentIndex() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_INDEX_OFFSET);
    }

    /**
     * WAMR scaled six decimals
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * bid price
     *
     * @return the raw integer, the value times ten to the power of CONF_FACTOR_75_BID_PRICE_DECIMALS
     */
    public int confFactor75BidPrice() {
        return Codec.getIntBE(buffer, offset + CONF_FACTOR_75_BID_PRICE_OFFSET);
    }

    /**
     * offer price
     *
     * @return the raw integer, the value times ten to the power of CONF_FACTOR_75_OFFER_PRICE_DECIMALS
     */
    public int confFactor75OfferPrice() {
        return Codec.getIntBE(buffer, offset + CONF_FACTOR_75_OFFER_PRICE_OFFSET);
    }

    /**
     * bid price
     *
     * @return the raw integer, the value times ten to the power of CONF_FACTOR_50_BID_PRICE_DECIMALS
     */
    public int confFactor50BidPrice() {
        return Codec.getIntBE(buffer, offset + CONF_FACTOR_50_BID_PRICE_OFFSET);
    }

    /**
     * offer price
     *
     * @return the raw integer, the value times ten to the power of CONF_FACTOR_50_OFFER_PRICE_DECIMALS
     */
    public int confFactor50OfferPrice() {
        return Codec.getIntBE(buffer, offset + CONF_FACTOR_50_OFFER_PRICE_OFFSET);
    }

    /**
     * bid price
     *
     * @return the raw integer, the value times ten to the power of CONF_FACTOR_25_BID_PRICE_DECIMALS
     */
    public int confFactor25BidPrice() {
        return Codec.getIntBE(buffer, offset + CONF_FACTOR_25_BID_PRICE_OFFSET);
    }

    /**
     * offer price
     *
     * @return the raw integer, the value times ten to the power of CONF_FACTOR_25_OFFER_PRICE_DECIMALS
     */
    public int confFactor25OfferPrice() {
        return Codec.getIntBE(buffer, offset + CONF_FACTOR_25_OFFER_PRICE_OFFSET);
    }

    /**
     * Epoch microseconds of WAMR calc
     *
     * @return the value
     */
    public long calculationTimestamp() {
        return Codec.getLongBE(buffer, offset + CALCULATION_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentIndex=").append(instrumentIndex());
        builder.append(", price=").append(price());
        builder.append(", confFactor75BidPrice=").append(confFactor75BidPrice());
        builder.append(", confFactor75OfferPrice=").append(confFactor75OfferPrice());
        builder.append(", confFactor50BidPrice=").append(confFactor50BidPrice());
        builder.append(", confFactor50OfferPrice=").append(confFactor50OfferPrice());
        builder.append(", confFactor25BidPrice=").append(confFactor25BidPrice());
        builder.append(", confFactor25OfferPrice=").append(confFactor25OfferPrice());
        builder.append(", calculationTimestamp=").append(calculationTimestamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
