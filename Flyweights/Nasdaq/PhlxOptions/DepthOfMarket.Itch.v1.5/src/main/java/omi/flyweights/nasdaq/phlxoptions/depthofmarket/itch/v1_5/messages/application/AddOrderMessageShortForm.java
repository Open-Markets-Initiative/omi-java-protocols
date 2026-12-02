package omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.messages.application;

import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.enums.MarketSide;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.depthofmarket.itch.v1_5.types.Message;

/**
 * Represents the AddOrderMessageShortForm message from the DepthOfMarket protocol.
 *
 * <p>
 * An Add Order Message indicates that a new order has been accepted by the options system and was added to the displayable book. The message includes a day-unique Order Reference Number used by options system to track the order.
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
    public static final int BYTE_LENGTH = 21;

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
     * Where {@link #shortPrice()} starts, from the message's start.
     */
    public static final int SHORT_PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #shortPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SHORT_PRICE_DECIMALS = 2;

    /**
     * Where {@link #shortVolume()} starts, from the message's start.
     */
    public static final int SHORT_VOLUME_OFFSET = 15;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 17;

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
     * Nanoseconds portion of the timestamp.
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
     * The type of order being added. Note: AON order is not posted on the option’s book. Hence it should not be used to calculate the best bid/ask.
     *
     * @return the value, or null when the protocol declares none for {@link #marketSideRaw()}
     */
    public MarketSide marketSide() {
        return MarketSide.get(marketSideRaw());
    }

    /**
     * The type of order being added. Note: AON order is not posted on the option’s book. Hence it should not be used to calculate the best bid/ask.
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
     * @return the raw integer, the value times ten to the power of SHORT_PRICE_DECIMALS
     */
    public int shortPrice() {
        return Codec.getShortBE(buffer, offset + SHORT_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * The total number of contracts of the new order being added to the book.
     *
     * @return the value
     */
    public int shortVolume() {
        return Codec.getShortBE(buffer, offset + SHORT_VOLUME_OFFSET) & 0xFFFF;
    }

    /**
     * PHLX ® assigned order ID.
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntBE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", shortPrice=").append(shortPrice());
        builder.append(", shortVolume=").append(shortVolume());
        builder.append(", orderId=").append(orderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
