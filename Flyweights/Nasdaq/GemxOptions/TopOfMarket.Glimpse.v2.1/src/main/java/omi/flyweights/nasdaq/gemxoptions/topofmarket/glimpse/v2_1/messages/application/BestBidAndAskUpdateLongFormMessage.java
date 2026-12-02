package omi.flyweights.nasdaq.gemxoptions.topofmarket.glimpse.v2_1.messages.application;

import omi.flyweights.nasdaq.gemxoptions.topofmarket.glimpse.v2_1.enums.QuoteCondition;
import omi.flyweights.nasdaq.gemxoptions.topofmarket.glimpse.v2_1.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.topofmarket.glimpse.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.topofmarket.glimpse.v2_1.types.Message;

/**
 * Represents the BestBidAndAskUpdateLongFormMessage message from the TopOfMarket protocol.
 *
 * <p>
 * Best Bid AND Ask Update message with 4 byte Price and Size fields.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestBidAndAskUpdateLongFormMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Bid And Ask Update Long Form Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 55;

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
     * Where {@link #bidMarketOrderSizeLong()} starts, from the message's start.
     */
    public static final int BID_MARKET_ORDER_SIZE_LONG_OFFSET = 15;

    /**
     * Where {@link #bidPriceLong()} starts, from the message's start.
     */
    public static final int BID_PRICE_LONG_OFFSET = 19;

    /**
     * The decimal places of {@link #bidPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #bidSizeLong()} starts, from the message's start.
     */
    public static final int BID_SIZE_LONG_OFFSET = 23;

    /**
     * Where {@link #bidCustSizeLong()} starts, from the message's start.
     */
    public static final int BID_CUST_SIZE_LONG_OFFSET = 27;

    /**
     * Where {@link #bidProcustSizeLong()} starts, from the message's start.
     */
    public static final int BID_PROCUST_SIZE_LONG_OFFSET = 31;

    /**
     * Where {@link #askMarketOrderSizeLong()} starts, from the message's start.
     */
    public static final int ASK_MARKET_ORDER_SIZE_LONG_OFFSET = 35;

    /**
     * Where {@link #askPriceLong()} starts, from the message's start.
     */
    public static final int ASK_PRICE_LONG_OFFSET = 39;

    /**
     * The decimal places of {@link #askPriceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int ASK_PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #askSizeLong()} starts, from the message's start.
     */
    public static final int ASK_SIZE_LONG_OFFSET = 43;

    /**
     * Where {@link #askCustSizeLong()} starts, from the message's start.
     */
    public static final int ASK_CUST_SIZE_LONG_OFFSET = 47;

    /**
     * Where {@link #askProcustSizeLong()} starts, from the message's start.
     */
    public static final int ASK_PROCUST_SIZE_LONG_OFFSET = 51;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestBidAndAskUpdateLongFormMessage() {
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
    public long bidMarketOrderSizeLong() {
        return Codec.getIntBE(buffer, offset + BID_MARKET_ORDER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best bid price in fixed point format with 6 whole number places followed by 4 decimal digits
     *
     * @return the raw integer, the value times ten to the power of BID_PRICE_LONG_DECIMALS
     */
    public int bidPriceLong() {
        return Codec.getIntBE(buffer, offset + BID_PRICE_LONG_OFFSET);
    }

    /**
     * Aggregated number of contracts on the bid side being displayed in the options market at the current time.
     *
     * @return the value
     */
    public long bidSizeLong() {
        return Codec.getIntBE(buffer, offset + BID_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer quantity on the bid side. Not supported on Nasdaq Texas Options (Nasdaq Texas Options is an anonymous market). Always set to "0"
     *
     * @return the value
     */
    public long bidCustSizeLong() {
        return Codec.getIntBE(buffer, offset + BID_CUST_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer professional quantity on the bid side. Not supported on Nasdaq Texas Options (Nasdaq Texas Options is an anonymous market). Always set to "0"
     *
     * @return the value
     */
    public long bidProcustSizeLong() {
        return Codec.getIntBE(buffer, offset + BID_PROCUST_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of market order contracts on the ask side
     *
     * @return the value
     */
    public long askMarketOrderSizeLong() {
        return Codec.getIntBE(buffer, offset + ASK_MARKET_ORDER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best ask price in fixed point format with 6 whole number places followed by 4 decimal digits
     *
     * @return the raw integer, the value times ten to the power of ASK_PRICE_LONG_DECIMALS
     */
    public int askPriceLong() {
        return Codec.getIntBE(buffer, offset + ASK_PRICE_LONG_OFFSET);
    }

    /**
     * Aggregated number of contracts on the ask side being displayed in the options market at the current time.
     *
     * @return the value
     */
    public long askSizeLong() {
        return Codec.getIntBE(buffer, offset + ASK_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer quantity on the ask side. Not supported on Nasdaq Texas Options (Nasdaq Texas Options is an anonymous market). Always set to "0"
     *
     * @return the value
     */
    public long askCustSizeLong() {
        return Codec.getIntBE(buffer, offset + ASK_CUST_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer professional quantity on the ask side. Not supported on Nasdaq Texas Options (Nasdaq Texas Options is an anonymous market). Always set to "0"
     *
     * @return the value
     */
    public long askProcustSizeLong() {
        return Codec.getIntBE(buffer, offset + ASK_PROCUST_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", bidMarketOrderSizeLong=").append(bidMarketOrderSizeLong());
        builder.append(", bidPriceLong=").append(bidPriceLong());
        builder.append(", bidSizeLong=").append(bidSizeLong());
        builder.append(", bidCustSizeLong=").append(bidCustSizeLong());
        builder.append(", bidProcustSizeLong=").append(bidProcustSizeLong());
        builder.append(", askMarketOrderSizeLong=").append(askMarketOrderSizeLong());
        builder.append(", askPriceLong=").append(askPriceLong());
        builder.append(", askSizeLong=").append(askSizeLong());
        builder.append(", askCustSizeLong=").append(askCustSizeLong());
        builder.append(", askProcustSizeLong=").append(askProcustSizeLong());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
