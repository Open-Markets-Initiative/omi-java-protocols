package omi.flyweights.nasdaq.gemxoptions.topofmarket.glimpse.v2_1.messages.application;

import omi.flyweights.nasdaq.gemxoptions.topofmarket.glimpse.v2_1.enums.QuoteCondition;
import omi.flyweights.nasdaq.gemxoptions.topofmarket.glimpse.v2_1.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.topofmarket.glimpse.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.topofmarket.glimpse.v2_1.types.Message;

/**
 * Represents the BestBidAndAskUpdateShortFormMessage message from the TopOfMarket protocol.
 *
 * <p>
 * Best Bid AND Ask Update message with 2 byte Price and Size fields.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestBidAndAskUpdateShortFormMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Bid And Ask Update Short Form Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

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
     * Where {@link #bidMarketOrderSizeShort()} starts, from the message's start.
     */
    public static final int BID_MARKET_ORDER_SIZE_SHORT_OFFSET = 15;

    /**
     * Where {@link #bidPriceShort()} starts, from the message's start.
     */
    public static final int BID_PRICE_SHORT_OFFSET = 17;

    /**
     * The decimal places of {@link #bidPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #bidSizeShort()} starts, from the message's start.
     */
    public static final int BID_SIZE_SHORT_OFFSET = 19;

    /**
     * Where {@link #bidCustSizeShort()} starts, from the message's start.
     */
    public static final int BID_CUST_SIZE_SHORT_OFFSET = 21;

    /**
     * Where {@link #bidProcustSizeShort()} starts, from the message's start.
     */
    public static final int BID_PROCUST_SIZE_SHORT_OFFSET = 23;

    /**
     * Where {@link #askMarketOrderSizeShort()} starts, from the message's start.
     */
    public static final int ASK_MARKET_ORDER_SIZE_SHORT_OFFSET = 25;

    /**
     * Where {@link #askPriceShort()} starts, from the message's start.
     */
    public static final int ASK_PRICE_SHORT_OFFSET = 27;

    /**
     * The decimal places of {@link #askPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #askSizeShort()} starts, from the message's start.
     */
    public static final int ASK_SIZE_SHORT_OFFSET = 29;

    /**
     * Where {@link #askCustSizeShort()} starts, from the message's start.
     */
    public static final int ASK_CUST_SIZE_SHORT_OFFSET = 31;

    /**
     * Where {@link #askProcustSizeShort()} starts, from the message's start.
     */
    public static final int ASK_PROCUST_SIZE_SHORT_OFFSET = 33;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestBidAndAskUpdateShortFormMessage() {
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
     * Quote Condition
     *
     * @return the value, or null when the protocol declares none for {@link #quoteConditionRaw()}
     */
    public QuoteCondition quoteCondition() {
        return QuoteCondition.get(quoteConditionRaw());
    }

    /**
     * Quote Condition
     *
     * @return the value as it was sent
     */
    public char quoteConditionRaw() {
        return (char) (buffer.getByte(offset + QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Number of market order contracts on the bid side
     *
     * @return the value
     */
    public int bidMarketOrderSizeShort() {
        return Codec.getShortBE(buffer, offset + BID_MARKET_ORDER_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Best bid price in fixed point format with 3 whole number places followed by 2 decimal digits
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_SHORT_DECIMALS
     */
    public int bidPriceShort() {
        return Codec.getShortBE(buffer, offset + BID_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregated number of contracts on the bid side being displayed in the options market at the current time.
     *
     * @return the value
     */
    public int bidSizeShort() {
        return Codec.getShortBE(buffer, offset + BID_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Customer quantity on the bid side. Not supported on Nasdaq Texas Options (Nasdaq Texas Options is an anonymous market). Always set to "0"
     *
     * @return the value
     */
    public int bidCustSizeShort() {
        return Codec.getShortBE(buffer, offset + BID_CUST_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Customer professional quantity on the bid side. Not supported on Nasdaq Texas Options (Nasdaq Texas Options is an anonymous market). Always set to "0"
     *
     * @return the value
     */
    public int bidProcustSizeShort() {
        return Codec.getShortBE(buffer, offset + BID_PROCUST_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Number of market order contracts on the ask side
     *
     * @return the value
     */
    public int askMarketOrderSizeShort() {
        return Codec.getShortBE(buffer, offset + ASK_MARKET_ORDER_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Best ask price in fixed point format with 3 whole number places followed by 2 decimal digits
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_SHORT_DECIMALS
     */
    public int askPriceShort() {
        return Codec.getShortBE(buffer, offset + ASK_PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Aggregated number of contracts on the ask side being displayed in the options market at the current time.
     *
     * @return the value
     */
    public int askSizeShort() {
        return Codec.getShortBE(buffer, offset + ASK_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Customer quantity on the ask side. Not supported on Nasdaq Texas Options (Nasdaq Texas Options is an anonymous market). Always set to "0"
     *
     * @return the value
     */
    public int askCustSizeShort() {
        return Codec.getShortBE(buffer, offset + ASK_CUST_SIZE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * Customer professional quantity on the ask side. Not supported on Nasdaq Texas Options (Nasdaq Texas Options is an anonymous market). Always set to "0"
     *
     * @return the value
     */
    public int askProcustSizeShort() {
        return Codec.getShortBE(buffer, offset + ASK_PROCUST_SIZE_SHORT_OFFSET) & 0xFFFF;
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
        builder.append(", bidMarketOrderSizeShort=").append(bidMarketOrderSizeShort());
        builder.append(", bidPriceShort=").append(bidPriceShort());
        builder.append(", bidSizeShort=").append(bidSizeShort());
        builder.append(", bidCustSizeShort=").append(bidCustSizeShort());
        builder.append(", bidProcustSizeShort=").append(bidProcustSizeShort());
        builder.append(", askMarketOrderSizeShort=").append(askMarketOrderSizeShort());
        builder.append(", askPriceShort=").append(askPriceShort());
        builder.append(", askSizeShort=").append(askSizeShort());
        builder.append(", askCustSizeShort=").append(askCustSizeShort());
        builder.append(", askProcustSizeShort=").append(askProcustSizeShort());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
