package omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.messages.application;

import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums.OrderType;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.enums.Scope;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.spreaddepthofmarket.itch.v2_1.types.Message;

/**
 * Represents the SingleSideReplaceShortFormMessage message from the SpreadDepthOfMarket protocol.
 *
 * <p>
 * This message is sent whenever an order on the book is replaced. The replacement has a new sequence number and replaces the prior sequence number.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SingleSideReplaceShortFormMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Single Side Replace Short Form Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 39;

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
     * Where {@link #originalOrderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORIGINAL_ORDER_REFERENCE_NUMBER_OFFSET = 14;

    /**
     * Where {@link #newOrderReferenceNumber()} starts, from the message's start.
     */
    public static final int NEW_ORDER_REFERENCE_NUMBER_OFFSET = 22;

    /**
     * Where {@link #priceShort()} starts, from the message's start.
     */
    public static final int PRICE_SHORT_OFFSET = 30;

    /**
     * The decimal places of {@link #priceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_SHORT_DECIMALS = 2;

    /**
     * Where {@link #volumeShort()} starts, from the message's start.
     */
    public static final int VOLUME_SHORT_OFFSET = 32;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 34;

    /**
     * Where {@link #scope()} starts, from the message's start.
     */
    public static final int SCOPE_OFFSET = 35;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SingleSideReplaceShortFormMessage() {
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
     * The original reference number associated with the order being replaced.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalOrderReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORIGINAL_ORDER_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * The new reference number associated with the new order
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long newOrderReferenceNumber() {
        return Codec.getLongBE(buffer, offset + NEW_ORDER_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * The display price of the new order being added to the book.
     *
     * @return the raw integer, the value times ten to the power of PRICE_SHORT_DECIMALS
     */
    public int priceShort() {
        return Codec.getShortBE(buffer, offset + PRICE_SHORT_OFFSET) & 0xFFFF;
    }

    /**
     * The total quantity of the new order being added to the book
     *
     * @return the value
     */
    public int volumeShort() {
        return Codec.getShortBE(buffer, offset + VOLUME_SHORT_OFFSET) & 0xFFFF;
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

    /**
     * Scope
     *
     * @return the value, or null when the protocol declares none for {@link #scopeRaw()}
     */
    public Scope scope() {
        return Scope.get(scopeRaw());
    }

    /**
     * Scope
     *
     * @return the value as it was sent
     */
    public char scopeRaw() {
        return (char) (buffer.getByte(offset + SCOPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", strategyId=").append(strategyId());
        builder.append(", originalOrderReferenceNumber=").append(Long.toUnsignedString(originalOrderReferenceNumber()));
        builder.append(", newOrderReferenceNumber=").append(Long.toUnsignedString(newOrderReferenceNumber()));
        builder.append(", priceShort=").append(priceShort());
        builder.append(", volumeShort=").append(volumeShort());
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        Scope scope = scope();
        if (scope == null) {
            builder.append(", scope=").append(scopeRaw());
        }
        else {
            builder.append(", scope=").append(scope.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
