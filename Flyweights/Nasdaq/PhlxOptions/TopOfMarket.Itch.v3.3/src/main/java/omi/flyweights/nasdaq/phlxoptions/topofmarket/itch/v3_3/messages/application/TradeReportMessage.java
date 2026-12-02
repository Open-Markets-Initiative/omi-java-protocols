package omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_3.messages.application;

import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_3.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_3.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.topofmarket.itch.v3_3.types.Message;

/**
 * Represents the TradeReportMessage message from the TopOfMarket protocol.
 *
 * <p>
 * The Trade Report message will be used to relay execution system transactions that are reported during the current business day. The options system only reports one-side of a trade execution on the feed and other data feed products.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeReportMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Report Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 21;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #optionId()} starts, from the message's start.
     */
    public static final int OPTION_ID_OFFSET = 4;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 8;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 17;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeReportMessage() {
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
     * The sub-second portion of the time, in nanoseconds (0-999999999). The second portion of the time is obtained from the most recent timestamp message.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Option ID for this option, assigned daily, valid for trading day.
     *
     * @return the value
     */
    public long optionId() {
        return Codec.getIntBE(buffer, offset + OPTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the internal control number (cross id) associated with the given option trade transaction.
     *
     * @return the value
     */
    public long crossId() {
        return Codec.getIntBE(buffer, offset + CROSS_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * To obtain a list of Trade Conditions, refer to the NOTE below.
     *
     * @return the character
     */
    public char tradeCondition() {
        return (char) (buffer.getByte(offset + TRADE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Best bid or ask price, the side determined by the Message Type.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reflects the number of contracts traded for an option in one trade.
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
        builder.append(", optionId=").append(optionId());
        builder.append(", crossId=").append(crossId());
        builder.append(", tradeCondition=").append(tradeCondition());
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
