package omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.messages.application;

import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.depthofmarket.itch.v2_1_2026.types.Message;

/**
 * Represents the SingleSideExecutedMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This message is sent whenever a Side order is executed in whole or in part.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SingleSideExecutedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Single Side Executed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 43;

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
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 14;

    /**
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 18;

    /**
     * Where {@link #executedVolume()} starts, from the message's start.
     */
    public static final int EXECUTED_VOLUME_OFFSET = 26;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 30;

    /**
     * Where {@link #auctionId()} starts, from the message's start.
     */
    public static final int AUCTION_ID_OFFSET = 31;

    /**
     * Where {@link #crossNumber()} starts, from the message's start.
     */
    public static final int CROSS_NUMBER_OFFSET = 35;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 39;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SingleSideExecutedMessage() {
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
     * Complex Strategy ID in case of a leg execution. Not supported on ISE or MRX Options at this time. Always set to '0'.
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
     * The total quantity executed
     *
     * @return the value
     */
    public long executedVolume() {
        return Codec.getIntBE(buffer, offset + EXECUTED_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Trade Condition as defined in the OPRA specification.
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", strategyId=").append(strategyId());
        builder.append(", orderReferenceNumber=").append(Long.toUnsignedString(orderReferenceNumber()));
        builder.append(", executedVolume=").append(executedVolume());
        builder.append(", tradeCondition=").append(tradeCondition());
        builder.append(", auctionId=").append(auctionId());
        builder.append(", crossNumber=").append(crossNumber());
        builder.append(", matchNumber=").append(matchNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
