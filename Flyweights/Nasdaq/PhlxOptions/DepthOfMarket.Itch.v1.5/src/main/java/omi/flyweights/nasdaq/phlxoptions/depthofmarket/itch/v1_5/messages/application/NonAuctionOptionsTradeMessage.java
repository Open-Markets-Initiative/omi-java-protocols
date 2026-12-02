package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application;

import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.enums.TradeIndicator;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.types.Message;

/**
 * Represents the NonAuctionOptionsTradeMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This Options Trade Message is designed to provide execution details for match events involving non-displayable order types and Complex orders. (Note: There is a separate message for Option auction events.)
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NonAuctionOptionsTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Non Auction Options Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeIndicator()} starts, from the message's start.
     */
    public static final int TRADE_INDICATOR_OFFSET = 4;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 5;

    /**
     * Where {@link #crossNumber()} starts, from the message's start.
     */
    public static final int CROSS_NUMBER_OFFSET = 9;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 13;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 21;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NonAuctionOptionsTradeMessage() {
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
     * Nanoseconds portion of the timestamp.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #tradeIndicatorRaw()}
     */
    public TradeIndicator tradeIndicator() {
        return TradeIndicator.get(tradeIndicatorRaw());
    }

    /**
     * Trade Indicator
     *
     * @return the value as it was sent
     */
    public char tradeIndicatorRaw() {
        return (char) (buffer.getByte(offset + TRADE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Option ID assigned daily, valid for trading day.
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Execution Id. Identifies the component of an execution. Unique for a given day. The match number is also referenced in the Trade Break Message.
     *
     * @return the value
     */
    public long matchNumber() {
        return Codec.getIntBE(buffer, offset + MATCH_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * NOTE: When converted to a decimal format, this price is in fixed point format with 6 whole number places followed by 4 decimal digits. The display price of the new order being added to the book.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The total number of contracts of the new order being added to the book.
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntBE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        TradeIndicator tradeIndicator = tradeIndicator();
        if (tradeIndicator == null) {
            builder.append(", tradeIndicator=").append(tradeIndicatorRaw());
        }
        else {
            builder.append(", tradeIndicator=").append(tradeIndicator.name());
        }
        builder.append(", optionId=").append(optionId());
        builder.append(", crossNumber=").append(crossNumber());
        builder.append(", matchNumber=").append(matchNumber());
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
