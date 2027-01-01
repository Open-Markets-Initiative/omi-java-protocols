package omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.messages.application;

import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.types.Codec;
import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.types.Flyweight;
import omi.flyweights.nseindia.nseix.recovery.tbt.v1_4.types.Message;

/**
 * Represents the TradeMessage message from the Recovery protocol.
 *
 * <p>
 * Sent whenever an order in the order book gets executed fully or partially (section 6.2). Either Buy Order ID or Sell Order ID can be zero, in which case that Order ID should be ignored; both are never zero at the same time.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #buyOrderId()} starts, from the message's start.
     */
    public static final int BUY_ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #sellOrderId()} starts, from the message's start.
     */
    public static final int SELL_ORDER_ID_OFFSET = 16;

    /**
     * Where {@link #token()} starts, from the message's start.
     */
    public static final int TOKEN_OFFSET = 24;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #tradeQuantity()} starts, from the message's start.
     */
    public static final int TRADE_QUANTITY_OFFSET = 32;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Time in nanoseconds from 01-Jan-1980 00:00:00
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Day Unique Order Reference Number for Buy-Side Order
     *
     * @return the whole number the double carries, or -1 when {@link #buyOrderIdRaw()} is no whole number from 0 to 2^53
     */
    public long buyOrderId() {
        double carried = buyOrderIdRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Day Unique Order Reference Number for Buy-Side Order
     *
     * @return the double as it was sent
     */
    public double buyOrderIdRaw() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + BUY_ORDER_ID_OFFSET));
    }

    /**
     * Day Unique Order Reference Number for Sell-Side Order
     *
     * @return the whole number the double carries, or -1 when {@link #sellOrderIdRaw()} is no whole number from 0 to 2^53
     */
    public long sellOrderId() {
        double carried = sellOrderIdRaw();
        return carried >= 0 && carried <= 0x1p53 && carried == Math.rint(carried) ? (long) carried : -1L;
    }

    /**
     * Day Unique Order Reference Number for Sell-Side Order
     *
     * @return the double as it was sent
     */
    public double sellOrderIdRaw() {
        return Double.longBitsToDouble(Codec.getLongLE(buffer, offset + SELL_ORDER_ID_OFFSET));
    }

    /**
     * Unique Contract Identifier
     *
     * @return the value
     */
    public int token() {
        return Codec.getIntLE(buffer, offset + TOKEN_OFFSET);
    }

    /**
     * Trade Price (In cents), at which the trade took place, in multiples of the tick size; divided by 10000 for converting into USD
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public int tradePrice() {
        return Codec.getIntLE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Trade Quantity
     *
     * @return the value
     */
    public int tradeQuantity() {
        return Codec.getIntLE(buffer, offset + TRADE_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        long buyOrderId = buyOrderId();
        if (buyOrderId < 0) {
            builder.append(", buyOrderId=").append(buyOrderIdRaw());
        }
        else {
            builder.append(", buyOrderId=").append(buyOrderId);
        }
        long sellOrderId = sellOrderId();
        if (sellOrderId < 0) {
            builder.append(", sellOrderId=").append(sellOrderIdRaw());
        }
        else {
            builder.append(", sellOrderId=").append(sellOrderId);
        }
        builder.append(", token=").append(token());
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", tradeQuantity=").append(tradeQuantity());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
