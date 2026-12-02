package omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application;

import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums.ChangeReason;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums.OrderType;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Message;

/**
 * Represents the SingleSideUpdateMessage message from the SpreadDepthOfMarket protocol.
 *
 * <p>
 * This message is sent whenever an order is being updated for price and (or) contracts. The reference number associated with the order is unchanged.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SingleSideUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Single Side Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 32;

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
     * Where {@link #changeReason()} starts, from the message's start.
     */
    public static final int CHANGE_REASON_OFFSET = 22;

    /**
     * Where {@link #priceLong()} starts, from the message's start.
     */
    public static final int PRICE_LONG_OFFSET = 23;

    /**
     * The decimal places of {@link #priceLong()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_LONG_DECIMALS = 4;

    /**
     * Where {@link #volumeLong()} starts, from the message's start.
     */
    public static final int VOLUME_LONG_OFFSET = 27;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 31;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SingleSideUpdateMessage() {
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
     * Change Reason
     *
     * @return the value, or null when the protocol declares none for {@link #changeReasonRaw()}
     */
    public ChangeReason changeReason() {
        return ChangeReason.get(changeReasonRaw());
    }

    /**
     * Change Reason
     *
     * @return the value as it was sent
     */
    public char changeReasonRaw() {
        return (char) (buffer.getByte(offset + CHANGE_REASON_OFFSET) & 0xFF);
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
     * Order Type
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Order Type
     *
     * @return the value as it was sent
     */
    public char orderTypeRaw() {
        return (char) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", strategyId=").append(strategyId());
        builder.append(", orderReferenceNumber=").append(Long.toUnsignedString(orderReferenceNumber()));
        ChangeReason changeReason = changeReason();
        if (changeReason == null) {
            builder.append(", changeReason=").append(changeReasonRaw());
        }
        else {
            builder.append(", changeReason=").append(changeReason.name());
        }
        builder.append(", priceLong=").append(priceLong());
        builder.append(", volumeLong=").append(volumeLong());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
