package omi.flyweights.nasdaq.phlxoptions.spreadorders.itch.v2_1.messages.application;

import omi.flyweights.nasdaq.phlxoptions.spreadorders.itch.v2_1.enums.OrderCapacity;
import omi.flyweights.nasdaq.phlxoptions.spreadorders.itch.v2_1.enums.OrderStatus;
import omi.flyweights.nasdaq.phlxoptions.spreadorders.itch.v2_1.enums.OrderType;
import omi.flyweights.nasdaq.phlxoptions.spreadorders.itch.v2_1.enums.Scope;
import omi.flyweights.nasdaq.phlxoptions.spreadorders.itch.v2_1.enums.Side;
import omi.flyweights.nasdaq.phlxoptions.spreadorders.itch.v2_1.enums.TimeInForce;
import omi.flyweights.nasdaq.phlxoptions.spreadorders.itch.v2_1.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.spreadorders.itch.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.spreadorders.itch.v2_1.types.Message;
import omi.flyweights.nasdaq.phlxoptions.spreadorders.itch.v2_1.types.TextView;

/**
 * Represents the ComplexAddOrderMessage message from the SpreadOrders protocol.
 *
 * <p>
 * A Complex Add Order message is generated for all the following situations whenever an order free from any display restrictions is reported by the matching engine.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexAddOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Add Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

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
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 22;

    /**
     * Where {@link #originalOrderVolume()} starts, from the message's start.
     */
    public static final int ORIGINAL_ORDER_VOLUME_OFFSET = 23;

    /**
     * Where {@link #executableOrderVolume()} starts, from the message's start.
     */
    public static final int EXECUTABLE_ORDER_VOLUME_OFFSET = 27;

    /**
     * Where {@link #orderStatus()} starts, from the message's start.
     */
    public static final int ORDER_STATUS_OFFSET = 31;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 32;

    /**
     * Where {@link #limitPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #limitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_DECIMALS = 4;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 37;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 38;

    /**
     * Where {@link #scope()} starts, from the message's start.
     */
    public static final int SCOPE_OFFSET = 39;

    /**
     * Where {@link #ownerId()} starts, from the message's start.
     */
    public static final int OWNER_ID_OFFSET = 40;

    /**
     * Where {@link #giveup()} starts, from the message's start.
     */
    public static final int GIVEUP_OFFSET = 46;

    /**
     * Where {@link #cmta()} starts, from the message's start.
     */
    public static final int CMTA_OFFSET = 52;

    private final TextView ownerIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView giveupView = new TextView(6, (byte) ' ', false, true);

    private final TextView cmtaView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexAddOrderMessage() {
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
     * Indicates the side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Indicates the side of the order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Original Order Volume for this order
     *
     * @return the value
     */
    public long originalOrderVolume() {
        return Codec.getIntBE(buffer, offset + ORIGINAL_ORDER_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Volume available for execution.
     *
     * @return the value
     */
    public long executableOrderVolume() {
        return Codec.getIntBE(buffer, offset + EXECUTABLE_ORDER_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates the current status of the order
     *
     * @return the value, or null when the protocol declares none for {@link #orderStatusRaw()}
     */
    public OrderStatus orderStatus() {
        return OrderStatus.get(orderStatusRaw());
    }

    /**
     * Indicates the current status of the order
     *
     * @return the value as it was sent
     */
    public char orderStatusRaw() {
        return (char) (buffer.getByte(offset + ORDER_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Indicates the type of order
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Indicates the type of order
     *
     * @return the value as it was sent
     */
    public char orderTypeRaw() {
        return (char) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price of the order in fixed point format with 6 whole number places followed Integer by 4 decimal digits.
     *
     * @return the raw integer, the value times ten to the power of LIMIT_PRICE_DECIMALS
     */
    public int limitPrice() {
        return Codec.getIntBE(buffer, offset + LIMIT_PRICE_OFFSET);
    }

    /**
     * Indicates duration of the order
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Indicates duration of the order
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Indicates the order capacity
     *
     * @return the value, or null when the protocol declares none for {@link #orderCapacityRaw()}
     */
    public OrderCapacity orderCapacity() {
        return OrderCapacity.get(orderCapacityRaw());
    }

    /**
     * Indicates the order capacity
     *
     * @return the value as it was sent
     */
    public char orderCapacityRaw() {
        return (char) (buffer.getByte(offset + ORDER_CAPACITY_OFFSET) & 0xFF);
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

    /**
     * Attributable Order may provide Firm ID to disseminate with order; Spaces when not set
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ownerId() {
        return ownerIdView.wrap(buffer, offset + OWNER_ID_OFFSET);
    }

    /**
     * Attributable Order may provide Firm ID to disseminate with order; Spaces when not set
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long ownerIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + OWNER_ID_OFFSET);
    }

    /**
     * Attributable Order may provide Give-up to disseminate with order; Spaces when not set
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView giveup() {
        return giveupView.wrap(buffer, offset + GIVEUP_OFFSET);
    }

    /**
     * Attributable Order may provide Give-up to disseminate with order; Spaces when not set
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long giveupRaw() {
        return Codec.getUnsigned6BE(buffer, offset + GIVEUP_OFFSET);
    }

    /**
     * Attributable Order may provide CMTA to disseminate with order; Spaces when not set
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView cmta() {
        return cmtaView.wrap(buffer, offset + CMTA_OFFSET);
    }

    /**
     * Attributable Order may provide CMTA to disseminate with order; Spaces when not set
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long cmtaRaw() {
        return Codec.getUnsigned6BE(buffer, offset + CMTA_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", strategyId=").append(strategyId());
        builder.append(", orderReferenceNumber=").append(Long.toUnsignedString(orderReferenceNumber()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", originalOrderVolume=").append(originalOrderVolume());
        builder.append(", executableOrderVolume=").append(executableOrderVolume());
        OrderStatus orderStatus = orderStatus();
        if (orderStatus == null) {
            builder.append(", orderStatus=").append(orderStatusRaw());
        }
        else {
            builder.append(", orderStatus=").append(orderStatus.name());
        }
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        builder.append(", limitPrice=").append(limitPrice());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        OrderCapacity orderCapacity = orderCapacity();
        if (orderCapacity == null) {
            builder.append(", orderCapacity=").append(orderCapacityRaw());
        }
        else {
            builder.append(", orderCapacity=").append(orderCapacity.name());
        }
        Scope scope = scope();
        if (scope == null) {
            builder.append(", scope=").append(scopeRaw());
        }
        else {
            builder.append(", scope=").append(scope.name());
        }
        builder.append(", ownerId=").append(ownerId());
        builder.append(", giveup=").append(giveup());
        builder.append(", cmta=").append(cmta());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
