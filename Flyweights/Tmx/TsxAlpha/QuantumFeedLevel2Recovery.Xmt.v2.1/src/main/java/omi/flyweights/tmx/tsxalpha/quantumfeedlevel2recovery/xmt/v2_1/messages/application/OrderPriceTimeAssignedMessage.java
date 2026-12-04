package omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.messages.application;

import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.enums.OrderSide;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.types.Codec;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.types.Flyweight;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.types.Message;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_1.types.TextView;

/**
 * Represents the OrderPriceTimeAssignedMessage message from the QuantumFeedLevel2Recovery protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderPriceTimeAssignedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Price Time Assigned Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 0;

    /**
     * Where {@link #brokerNumber()} starts, from the message's start.
     */
    public static final int BROKER_NUMBER_OFFSET = 12;

    /**
     * Where {@link #orderSide()} starts, from the message's start.
     */
    public static final int ORDER_SIDE_OFFSET = 14;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 15;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 23;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 31;

    /**
     * Where {@link #priorityTimeStamp()} starts, from the message's start.
     */
    public static final int PRIORITY_TIME_STAMP_OFFSET = 35;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 43;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderPriceTimeAssignedMessage() {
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
     * A Unique Alphanumeric Identifier For A Security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * An Exchange Assigned Public Number Uniquely Identifying A Participating Organization
     *
     * @return the value
     */
    public int brokerNumber() {
        return Codec.getShortLE(buffer, offset + BROKER_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Market Side Of An Order
     *
     * @return the value, or null when the protocol declares none for {@link #orderSideRaw()}
     */
    public OrderSide orderSide() {
        return OrderSide.get(orderSideRaw());
    }

    /**
     * Market Side Of An Order
     *
     * @return the value as it was sent
     */
    public char orderSideRaw() {
        return (char) (buffer.getByte(offset + ORDER_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Public Numeric Identifier Assigned To An Order By The Trading System
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * The Price In A Valid Currency
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The Quantity Of Shares For An Order Or Fill
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Time Stamp Assigned By The Trading Engine To Specify Time Priority Of An Order Orders Are Sequenced In The Order Book Based On Symbol Price And Priority Time Stamp
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long priorityTimeStamp() {
        return Codec.getLongLE(buffer, offset + PRIORITY_TIME_STAMP_OFFSET);
    }

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradingSystemTimeStamp() {
        return Codec.getLongLE(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbol=").append(symbol());
        builder.append(", brokerNumber=").append(brokerNumber());
        OrderSide orderSide = orderSide();
        if (orderSide == null) {
            builder.append(", orderSide=").append(orderSideRaw());
        }
        else {
            builder.append(", orderSide=").append(orderSide.name());
        }
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", volume=").append(volume());
        builder.append(", priorityTimeStamp=").append(Long.toUnsignedString(priorityTimeStamp()));
        builder.append(", tradingSystemTimeStamp=").append(tradingSystemTimeStamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
