package omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_b.messages.application;

import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_b.enums.Action;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_b.enums.OpencloseIndicator;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_b.enums.OrderSide;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_b.enums.OrderType;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_b.enums.Origin;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_b.enums.RouteInstruction;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_b.enums.TimeInForceTif;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_b.types.Codec;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_b.types.Flyweight;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_b.types.Message;
import omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_b.types.TextView;

/**
 * Represents the SimpleOrderMessage message from the OrderFeed protocol.
 *
 * <p>
 * This is the message format that will be used to disseminate Emerald Options Simple Orders.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SimpleOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Simple Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 71;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #action()} starts, from the message's start.
     */
    public static final int ACTION_OFFSET = 4;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 5;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 9;

    /**
     * Where {@link #orderSide()} starts, from the message's start.
     */
    public static final int ORDER_SIDE_OFFSET = 17;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 18;

    /**
     * Where {@link #orderPriceShort()} starts, from the message's start.
     */
    public static final int ORDER_PRICE_SHORT_OFFSET = 19;

    /**
     * The decimal places of {@link #orderPriceShort()}: its raw integer is the value times ten to this power.
     */
    public static final int ORDER_PRICE_SHORT_DECIMALS = 4;

    /**
     * Where {@link #orderOriginalVolume()} starts, from the message's start.
     */
    public static final int ORDER_ORIGINAL_VOLUME_OFFSET = 23;

    /**
     * Where {@link #remainingVolumeOpen()} starts, from the message's start.
     */
    public static final int REMAINING_VOLUME_OPEN_OFFSET = 27;

    /**
     * Where {@link #timeInForceTif()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_TIF_OFFSET = 31;

    /**
     * Where {@link #origin()} starts, from the message's start.
     */
    public static final int ORIGIN_OFFSET = 32;

    /**
     * Where {@link #opencloseIndicator()} starts, from the message's start.
     */
    public static final int OPENCLOSE_INDICATOR_OFFSET = 33;

    /**
     * Where {@link #routeInstruction()} starts, from the message's start.
     */
    public static final int ROUTE_INSTRUCTION_OFFSET = 34;

    /**
     * Where {@link #attributedId()} starts, from the message's start.
     */
    public static final int ATTRIBUTED_ID_OFFSET = 35;

    /**
     * Where {@link #priorityCustomerVolume()} starts, from the message's start.
     */
    public static final int PRIORITY_CUSTOMER_VOLUME_OFFSET = 39;

    private final TextView attributedIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SimpleOrderMessage() {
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
     * Time at which this product is added/updated on Emerald system today.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Status.
     *
     * @return the value, or null when the protocol declares none for {@link #actionRaw()}
     */
    public Action action() {
        return Action.get(actionRaw());
    }

    /**
     * Order Status.
     *
     * @return the value as it was sent
     */
    public char actionRaw() {
        return (char) (buffer.getByte(offset + ACTION_OFFSET) & 0xFF);
    }

    /**
     * Emerald Product ID mapped to a given option. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long productId() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Emerald assigned Order ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Side of order.
     *
     * @return the value, or null when the protocol declares none for {@link #orderSideRaw()}
     */
    public OrderSide orderSide() {
        return OrderSide.get(orderSideRaw());
    }

    /**
     * Side of order.
     *
     * @return the value as it was sent
     */
    public char orderSideRaw() {
        return (char) (buffer.getByte(offset + ORDER_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Order price type.
     *
     * @return the value, or null when the protocol declares none for {@link #orderTypeRaw()}
     */
    public OrderType orderType() {
        return OrderType.get(orderTypeRaw());
    }

    /**
     * Order price type.
     *
     * @return the value as it was sent
     */
    public char orderTypeRaw() {
        return (char) (buffer.getByte(offset + ORDER_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Original limit price of the order. Zero for market orders.
     *
     * @return the raw integer, the value times ten to the power of ORDER_PRICE_SHORT_DECIMALS
     */
    public long orderPriceShort() {
        return Codec.getIntLE(buffer, offset + ORDER_PRICE_SHORT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of contracts specified on the order.
     *
     * @return the value
     */
    public long orderOriginalVolume() {
        return Codec.getIntLE(buffer, offset + ORDER_ORIGINAL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of contracts that are still open for trading at Emerald.
     *
     * @return the value
     */
    public long remainingVolumeOpen() {
        return Codec.getIntLE(buffer, offset + REMAINING_VOLUME_OPEN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Specifies how long the order remains in effect.
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceTifRaw()}
     */
    public TimeInForceTif timeInForceTif() {
        return TimeInForceTif.get(timeInForceTifRaw());
    }

    /**
     * Specifies how long the order remains in effect.
     *
     * @return the value as it was sent
     */
    public char timeInForceTifRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_TIF_OFFSET) & 0xFF);
    }

    /**
     * Specifies the order origin type.
     *
     * @return the value, or null when the protocol declares none for {@link #originRaw()}
     */
    public Origin origin() {
        return Origin.get(originRaw());
    }

    /**
     * Specifies the order origin type.
     *
     * @return the value as it was sent
     */
    public char originRaw() {
        return (char) (buffer.getByte(offset + ORIGIN_OFFSET) & 0xFF);
    }

    /**
     * Specifies if this order opens a position or closes a position. N/A when Origin is set to 4 = Market Maker or 5 = Non-Member Market Maker
     *
     * @return the value, or null when the protocol declares none for {@link #opencloseIndicatorRaw()}
     */
    public OpencloseIndicator opencloseIndicator() {
        return OpencloseIndicator.get(opencloseIndicatorRaw());
    }

    /**
     * Specifies if this order opens a position or closes a position. N/A when Origin is set to 4 = Market Maker or 5 = Non-Member Market Maker
     *
     * @return the value as it was sent
     */
    public char opencloseIndicatorRaw() {
        return (char) (buffer.getByte(offset + OPENCLOSE_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Route instruction that came with the order.
     *
     * @return the value, or null when the protocol declares none for {@link #routeInstructionRaw()}
     */
    public RouteInstruction routeInstruction() {
        return RouteInstruction.get(routeInstructionRaw());
    }

    /**
     * Route instruction that came with the order.
     *
     * @return the value as it was sent
     */
    public char routeInstructionRaw() {
        return (char) (buffer.getByte(offset + ROUTE_INSTRUCTION_OFFSET) & 0xFF);
    }

    /**
     * Emerald assigned Attributable ID (Executing Broker MPID) of an Order. Otherwise, it is space filled.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView attributedId() {
        return attributedIdView.wrap(buffer, offset + ATTRIBUTED_ID_OFFSET);
    }

    /**
     * Emerald assigned Attributable ID (Executing Broker MPID) of an Order. Otherwise, it is space filled.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long attributedIdRaw() {
        return (Codec.getIntBE(buffer, offset + ATTRIBUTED_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Number of Priority Customer contracts when Origin = “ “ (Derived Order)
     *
     * @return the value
     */
    public long priorityCustomerVolume() {
        return Codec.getIntLE(buffer, offset + PRIORITY_CUSTOMER_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        Action action = action();
        if (action == null) {
            builder.append(", action=").append(actionRaw());
        }
        else {
            builder.append(", action=").append(action.name());
        }
        builder.append(", productId=").append(productId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        OrderSide orderSide = orderSide();
        if (orderSide == null) {
            builder.append(", orderSide=").append(orderSideRaw());
        }
        else {
            builder.append(", orderSide=").append(orderSide.name());
        }
        OrderType orderType = orderType();
        if (orderType == null) {
            builder.append(", orderType=").append(orderTypeRaw());
        }
        else {
            builder.append(", orderType=").append(orderType.name());
        }
        builder.append(", orderPriceShort=").append(orderPriceShort());
        builder.append(", orderOriginalVolume=").append(orderOriginalVolume());
        builder.append(", remainingVolumeOpen=").append(remainingVolumeOpen());
        TimeInForceTif timeInForceTif = timeInForceTif();
        if (timeInForceTif == null) {
            builder.append(", timeInForceTif=").append(timeInForceTifRaw());
        }
        else {
            builder.append(", timeInForceTif=").append(timeInForceTif.name());
        }
        Origin origin = origin();
        if (origin == null) {
            builder.append(", origin=").append(originRaw());
        }
        else {
            builder.append(", origin=").append(origin.name());
        }
        OpencloseIndicator opencloseIndicator = opencloseIndicator();
        if (opencloseIndicator == null) {
            builder.append(", opencloseIndicator=").append(opencloseIndicatorRaw());
        }
        else {
            builder.append(", opencloseIndicator=").append(opencloseIndicator.name());
        }
        RouteInstruction routeInstruction = routeInstruction();
        if (routeInstruction == null) {
            builder.append(", routeInstruction=").append(routeInstructionRaw());
        }
        else {
            builder.append(", routeInstruction=").append(routeInstruction.name());
        }
        builder.append(", attributedId=").append(attributedId());
        builder.append(", priorityCustomerVolume=").append(priorityCustomerVolume());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
