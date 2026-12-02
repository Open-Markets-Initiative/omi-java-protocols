package omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application;

import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Message;

/**
 * Represents the SingleSideExecutedWithPriceMessage message from the SpreadDepthOfMarket protocol.
 *
 * <p>
 * This message is sent whenever an incoming Side order is executed against the book in whole or in part at a price different from the initial display price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SingleSideExecutedWithPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Single Side Executed With Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 44;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 10;

    /**
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 14;

    /**
     * Where {@link #crossNumber()} starts, from the message's start.
     */
    public static final int CROSS_NUMBER_OFFSET = 22;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 26;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 31;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #volumeLong()} starts, from the message's start.
     */
    public static final int VOLUME_LONG_OFFSET = 35;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 39;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 40;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SingleSideExecutedWithPriceMessage() {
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
     * Option ID assigned daily. Valid for trading day
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntBE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique reference number assigned to the new order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Trade Group Id. Ties together all trades of a given atomic transaction in the matching engine.
     *
     * @return the value
     */
    public long crossNumber() {
        return Codec.getIntBE(buffer, offset + CROSS_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Execution Id. Identifies the component of an execution. Unique for a given day.
     *
     * @return the value
     */
    public long matchNumber() {
        return Codec.getIntBE(buffer, offset + MATCH_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The display price of the new order being added to the book.
     *
     * @return the raw integer, the value times ten to the power of PRICE_LONG_DECIMALS
     */
    public int priceLong() {
        return Codec.getIntBE(buffer, offset + PRICE_LONG_OFFSET);
    }

    /**
     * The total quantity of the new order being added to the book
     *
     * @return the value
     */
    public long volumeLong() {
        return Codec.getIntBE(buffer, offset + VOLUME_LONG_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Trade Condition is the same as defined in the OPRA specification.
     *
     * @return the character
     */
    public char tradeCondition() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Uniquely identifies the Auction for the trading day.
     *
     * @return the value
     */
    public long auctionId() {
        return Codec.getIntBE(buffer, offset + AUCTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", strategyId=").append(strategyId());
        builder.append(", orderReferenceNumber=").append(Long.toUnsignedString(orderReferenceNumber()));
        builder.append(", crossNumber=").append(crossNumber());
        builder.append(", matchNumber=").append(matchNumber());
        builder.append(", priceLong=").append(priceLong());
        builder.append(", volumeLong=").append(volumeLong());
        builder.append(", tradeCondition=").append(tradeCondition());
        builder.append(", auctionId=").append(auctionId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
