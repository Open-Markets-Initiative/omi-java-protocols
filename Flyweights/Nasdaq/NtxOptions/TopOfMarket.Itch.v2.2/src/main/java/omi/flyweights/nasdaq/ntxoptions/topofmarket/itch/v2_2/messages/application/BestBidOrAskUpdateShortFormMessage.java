package omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.messages.application;

import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.enums.QuoteCondition;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.types.Codec;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.types.Flyweight;
import omi.flyweights.nasdaq.ntxoptions.topofmarket.itch.v2_2.types.Message;

/**
 * Represents the BestBidOrAskUpdateShortFormMessage message from the TopOfMarket protocol.
 *
 * <p>
 * The options system will continuously calculate its best bid and offer position for active options contracts on the options market during the trading day. Whenever the best bid or ask position changes on one side but not the other side, the options system will send its best bid or ask update via this data feed for the affected security.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestBidOrAskUpdateShortFormMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Bid Or Ask Update Short Form Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 10;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 14;

    /**
     * Where {@link #marketOrderSizeShort()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_SIZE_SHORT_OFFSET = 15;

    /**
     * Where {@link #priceShort()} starts, from the message's start.
     */
    public static final int PRICE_SHORT_OFFSET = 17;

    /**
     * The decimal places of {@link #priceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #sizeShort()} starts, from the message's start.
     */
    public static final int SIZE_SHORT_OFFSET = 19;

    /**
     * Where {@link #custSizeShort()} starts, from the message's start.
     */
    public static final int CUST_SIZE_SHORT_OFFSET = 21;

    /**
     * Where {@link #procustSizeShort()} starts, from the message's start.
     */
    public static final int PROCUST_SIZE_SHORT_OFFSET = 23;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestBidOrAskUpdateShortFormMessage() {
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
     * Internal system tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Integer ID of the option, as defined in the Options Directory Message.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quote condition
     *
     * @return the value, or null when the protocol declares none for {@link #quoteConditionRaw()}
     */
    public QuoteCondition quoteCondition() {
        return QuoteCondition.get(quoteConditionRaw());
    }

    /**
     * Quote condition
     *
     * @return the value as it was sent
     */
    public char quoteConditionRaw() {
        return (char) (buffer.getByte(offset + QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Number of market order contracts on the bid or ask side
     *
     * @return the value
     */
    public int marketOrderSizeShort() {
        return Codec.getShortBE(buffer, offset + MARKET_ORDER_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Best bid or Ask price in fixed point format with 3 whole number places followed by 2 decimal digits
     *
     * @return the raw integer, the value times ten to the power of PRICE_SHORT_DECIMALS
     */
    public int priceShort() {
        return Codec.getShortBE(buffer, offset + PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregated number of contracts on the bid or ask side being displayed in the options market at the current time.
     *
     * @return the value
     */
    public int sizeShort() {
        return Codec.getShortBE(buffer, offset + SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Customer quantity on the bid or ask side.
     *
     * @return the value
     */
    public int custSizeShort() {
        return Codec.getShortBE(buffer, offset + CUST_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Customer professional quantity on the bid or ask side.
     *
     * @return the value
     */
    public int procustSizeShort() {
        return Codec.getShortBE(buffer, offset + PROCUST_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", instrumentId=").append(instrumentId());
        QuoteCondition quoteCondition = quoteCondition();
        if (quoteCondition == null) {
            builder.append(", quoteCondition=").append(quoteConditionRaw());
        }
        else {
            builder.append(", quoteCondition=").append(quoteCondition.name());
        }
        builder.append(", marketOrderSizeShort=").append(marketOrderSizeShort());
        builder.append(", priceShort=").append(priceShort());
        builder.append(", sizeShort=").append(sizeShort());
        builder.append(", custSizeShort=").append(custSizeShort());
        builder.append(", procustSizeShort=").append(procustSizeShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
