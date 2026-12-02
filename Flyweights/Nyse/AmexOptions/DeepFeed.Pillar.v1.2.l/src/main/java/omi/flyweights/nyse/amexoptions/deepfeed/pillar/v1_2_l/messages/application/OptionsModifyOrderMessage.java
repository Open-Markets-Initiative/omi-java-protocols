package omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_l.messages.application;

import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_l.enums.CustIndicator;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_l.enums.Side;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_l.types.Codec;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_l.types.Flyweight;
import omi.flyweights.nyse.amexoptions.deepfeed.pillar.v1_2_l.types.Message;

/**
 * Represents the OptionsModifyOrderMessage message from the DeepFeed protocol.
 *
 * <p>
 * Sent when the price or volume of an order is changed due to an event other than a cancel-replace, or full or partial execution.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OptionsModifyOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Options Modify Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #sourceTimeNs()} starts, from the message's start.
     */
    public static final int SOURCE_TIME_NS_OFFSET = 0;

    /**
     * Where {@link #seriesIndex()} starts, from the message's start.
     */
    public static final int SERIES_INDEX_OFFSET = 4;

    /**
     * Where {@link #seriesSeqNum()} starts, from the message's start.
     */
    public static final int SERIES_SEQ_NUM_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 20;

    /**
     * Where {@link #volume()} starts, from the message's start.
     */
    public static final int VOLUME_OFFSET = 24;

    /**
     * Where {@link #positionChange()} starts, from the message's start.
     */
    public static final int POSITION_CHANGE_OFFSET = 28;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 29;

    /**
     * Where {@link #custIndicator()} starts, from the message's start.
     */
    public static final int CUST_INDICATOR_OFFSET = 30;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OptionsModifyOrderMessage() {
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
     * The nanosecond offset (UTC Time) from the Time Reference message.
     *
     * @return the value
     */
    public long sourceTimeNs() {
        return Codec.getIntLE(buffer, offset + SOURCE_TIME_NS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID of this series within this market.
     *
     * @return the value
     */
    public long seriesIndex() {
        return Codec.getIntLE(buffer, offset + SERIES_INDEX_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The sequence number of this message in the set of all messages for this series
     *
     * @return the value
     */
    public long seriesSeqNum() {
        return Codec.getIntLE(buffer, offset + SERIES_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The unique ID assigned by the matching engine to this order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * The order price. Use with the Price Scale from the series index mapping.
     *
     * @return the value
     */
    public int price() {
        return Codec.getIntLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * The order quantity in contracts
     *
     * @return the value
     */
    public long volume() {
        return Codec.getIntLE(buffer, offset + VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Defaulted to '0'. If the price didn't change, order keeps position. If price changed, order loses position.
     *
     * @return the value
     */
    public short positionChange() {
        return (short) (buffer.getByte(offset + POSITION_CHANGE_OFFSET) & 0xFF);
    }

    /**
     * The side of the order (Buy/Sell).
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * The side of the order (Buy/Sell).
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Capacity of the order.
     *
     * @return the value, or null when the protocol declares none for {@link #custIndicatorRaw()}
     */
    public CustIndicator custIndicator() {
        return CustIndicator.get(custIndicatorRaw());
    }

    /**
     * Capacity of the order.
     *
     * @return the value as it was sent
     */
    public char custIndicatorRaw() {
        return (char) (buffer.getByte(offset + CUST_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sourceTimeNs=").append(sourceTimeNs());
        builder.append(", seriesIndex=").append(seriesIndex());
        builder.append(", seriesSeqNum=").append(seriesSeqNum());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", price=").append(price());
        builder.append(", volume=").append(volume());
        builder.append(", positionChange=").append(positionChange());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        CustIndicator custIndicator = custIndicator();
        if (custIndicator == null) {
            builder.append(", custIndicator=").append(custIndicatorRaw());
        }
        else {
            builder.append(", custIndicator=").append(custIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
