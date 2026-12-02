package omi.flyweights.nasdaq.phlxoptions.topofmarket.glimpse.v2_1.messages.application;

import omi.flyweights.nasdaq.phlxoptions.topofmarket.glimpse.v2_1.enums.QuoteCondition;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.glimpse.v2_1.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.glimpse.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.glimpse.v2_1.types.Message;

/**
 * Represents the BestBidOrAskUpdateLongFormMessage message from the TopOfMarket protocol.
 *
 * <p>
 * Best Bid OR Ask Update message with 4 byte Price and Size fields, bid side.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class BestBidOrAskUpdateLongFormMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Best Bid Or Ask Update Long Form Message";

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
     * Where {@link #marketOrderSizeLong()} starts, from the message's start.
     */
    public static final int MARKET_ORDER_SIZE_LONG_OFFSET = 15;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 19;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #sizeLong()} starts, from the message's start.
     */
    public static final int SIZE_LONG_OFFSET = 23;

    /**
     * Where {@link #custSizeLong()} starts, from the message's start.
     */
    public static final int CUST_SIZE_LONG_OFFSET = 27;

    /**
     * Where {@link #procustSizeLong()} starts, from the message's start.
     */
    public static final int PROCUST_SIZE_LONG_OFFSET = 31;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public BestBidOrAskUpdateLongFormMessage() {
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
     * Number of market order contracts on the bid or ask side
     *
     * @return the value
     */
    public long marketOrderSizeLong() {
        return Codec.getIntBE(buffer, offset + MARKET_ORDER_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Best bid or ask price in fixed point format with 6 whole number places followed by 4 decimal digits, the side determined by Message Type.
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public int priceLong() {
        return Codec.getIntBE(buffer, offset + PRICE_LONG_OFFSET);
    }

    /**
     * Aggregated number of contracts on the bid or ask side being displayed in the options market at the current time.
     *
     * @return the value
     */
    public long sizeLong() {
        return Codec.getIntBE(buffer, offset + SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer quantity on the bid or ask side. Not supported on Nasdaq Texas Options (Nasdaq Texas Options is an anonymous market). Always set to "0"
     *
     * @return the value
     */
    public long custSizeLong() {
        return Codec.getIntBE(buffer, offset + CUST_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Customer professional quantity on the bid or ask side. Not supported on Nasdaq Texas Options (Nasdaq Texas Options is an anonymous market). Always set to "0"
     *
     * @return the value
     */
    public long procustSizeLong() {
        return Codec.getIntBE(buffer, offset + PROCUST_SIZE_LONG_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", marketOrderSizeLong=").append(marketOrderSizeLong());
        builder.append(", priceLong=").append(priceLong());
        builder.append(", sizeLong=").append(sizeLong());
        builder.append(", custSizeLong=").append(custSizeLong());
        builder.append(", procustSizeLong=").append(procustSizeLong());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
