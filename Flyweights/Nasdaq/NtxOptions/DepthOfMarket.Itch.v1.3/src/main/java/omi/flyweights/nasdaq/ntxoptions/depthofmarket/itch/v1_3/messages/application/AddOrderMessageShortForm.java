package omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.messages.application;

import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.enums.MarketSide;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Codec;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Flyweight;
import omi.flyweights.nasdaq.ntxoptions.depthofmarket.itch.v1_3.types.Message;

/**
 * Represents the AddOrderMessageShortForm message from the DepthOfMarket protocol.
 *
 * <p>
 * An Add Order Message indicates that a new order has been accepted by the BX Option system and was added to the displayable book. The message includes a day-unique Order Reference Number used by BX to track the order.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderMessageShortForm extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Message Short Form";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 17;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #orderReferenceNumberDelta()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_DELTA_OFFSET = 4;

    /**
     * Where {@link #marketSide()} starts, from the message's start.
     */
    public static final int MARKET_SIDE_OFFSET = 8;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 9;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 2;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 15;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderMessageShortForm() {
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
     * Nanoseconds portion of timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique reference number delta assigned to the new order. The order reference number is Increasing, but not necessarily sequential.
     *
     * @return the value
     */
    public long orderReferenceNumberDelta() {
        return Codec.getIntBE(buffer, offset + ORDER_REFERENCE_NUMBER_DELTA_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The type of order being added.
     *
     * @return the value, or null when the protocol declares none for {@link #marketSideRaw()}
     */
    public MarketSide marketSide() {
        return MarketSide.get(marketSideRaw());
    }

    /**
     * The type of order being added.
     *
     * @return the value as it was sent
     */
    public char marketSideRaw() {
        return (char) (buffer.getByte(offset + MARKET_SIDE_OFFSET) & 0xFF);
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
     * The display price of the new order being added to the book. NOTE: When converted to a decimal format, this price is in fixed point format with 3 whole number places followed by 2 decimal digits.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public int price() {
        return Codec.getShortBE(buffer, offset + PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * The total number of contracts of the new order being added to the book.
     *
     * @return the value
     */
    public int volume() {
        return Codec.getShortBE(buffer, offset + VOLUME_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", orderReferenceNumberDelta=").append(orderReferenceNumberDelta());
        MarketSide marketSide = marketSide();
        if (marketSide == null) {
            builder.append(", marketSide=").append(marketSideRaw());
        }
        else {
            builder.append(", marketSide=").append(marketSide.name());
        }
        builder.append(", optionId=").append(optionId());
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
