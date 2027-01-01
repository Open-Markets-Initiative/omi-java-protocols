package omi.flyweights.nasdaq.gemxoptions.orderfeed.itch.v2_1.messages.application;

import omi.flyweights.nasdaq.gemxoptions.orderfeed.itch.v2_1.enums.AllOrNone;
import omi.flyweights.nasdaq.gemxoptions.orderfeed.itch.v2_1.enums.OpenCloseIndicator;
import omi.flyweights.nasdaq.gemxoptions.orderfeed.itch.v2_1.enums.OrderCapacity;
import omi.flyweights.nasdaq.gemxoptions.orderfeed.itch.v2_1.enums.OrderQualifier;
import omi.flyweights.nasdaq.gemxoptions.orderfeed.itch.v2_1.enums.OrderStatus;
import omi.flyweights.nasdaq.gemxoptions.orderfeed.itch.v2_1.enums.OrderType;
import omi.flyweights.nasdaq.gemxoptions.orderfeed.itch.v2_1.enums.Side;
import omi.flyweights.nasdaq.gemxoptions.orderfeed.itch.v2_1.enums.TimeInForce;
import omi.flyweights.nasdaq.gemxoptions.orderfeed.itch.v2_1.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.orderfeed.itch.v2_1.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.orderfeed.itch.v2_1.types.Message;
import omi.flyweights.nasdaq.gemxoptions.orderfeed.itch.v2_1.types.TextView;

/**
 * Represents the AddOrderMessage message from the OrderFeed protocol.
 *
 * <p>
 * The Order Message indicates a new order has been accepted and was added to the displayable book.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 60;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 10;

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
     * Where {@link #orderQualifier()} starts, from the message's start.
     */
    public static final int ORDER_QUALIFIER_OFFSET = 33;

    /**
     * Where {@link #limitPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #limitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_DECIMALS = 4;

    /**
     * Where {@link #allOrNone()} starts, from the message's start.
     */
    public static final int ALL_OR_NONE_OFFSET = 38;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 39;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 40;

    /**
     * Where {@link #openCloseIndicator()} starts, from the message's start.
     */
    public static final int OPEN_CLOSE_INDICATOR_OFFSET = 41;

    /**
     * Where {@link #ownerId()} starts, from the message's start.
     */
    public static final int OWNER_ID_OFFSET = 42;

    /**
     * Where {@link #giveup()} starts, from the message's start.
     */
    public static final int GIVEUP_OFFSET = 48;

    /**
     * Where {@link #cmta()} starts, from the message's start.
     */
    public static final int CMTA_OFFSET = 54;

    private final TextView ownerIdView = new TextView(6, (byte) ' ', false, true);

    private final TextView giveupView = new TextView(6, (byte) ' ', false, true);

    private final TextView cmtaView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddOrderMessage() {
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
     * Integer ID of the option, as defined in the Options Directory Message.
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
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
     * Volume available for execution at the venue.
     *
     * @return the value
     */
    public long executableOrderVolume() {
        return Codec.getIntBE(buffer, offset + EXECUTABLE_ORDER_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Status
     *
     * @return the value, or null when the protocol declares none for {@link #orderStatusRaw()}
     */
    public OrderStatus orderStatus() {
        return OrderStatus.get(orderStatusRaw());
    }

    /**
     * Order Status
     *
     * @return the value as it was sent
     */
    public char orderStatusRaw() {
        return (char) (buffer.getByte(offset + ORDER_STATUS_OFFSET) & 0xFF);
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
     * Order Qualifier
     *
     * @return the value, or null when the protocol declares none for {@link #orderQualifierRaw()}
     */
    public OrderQualifier orderQualifier() {
        return OrderQualifier.get(orderQualifierRaw());
    }

    /**
     * Order Qualifier
     *
     * @return the value as it was sent
     */
    public char orderQualifierRaw() {
        return (char) (buffer.getByte(offset + ORDER_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Original Limit Price of Limit or Stop Order, will not include repricing updates. Otherwise field is zero.
     *
     * @return the raw integer, the value times ten to the power of LIMIT_PRICE_DECIMALS
     */
    public int limitPrice() {
        return Codec.getIntBE(buffer, offset + LIMIT_PRICE_OFFSET);
    }

    /**
     * All or None
     *
     * @return the value, or null when the protocol declares none for {@link #allOrNoneRaw()}
     */
    public AllOrNone allOrNone() {
        return AllOrNone.get(allOrNoneRaw());
    }

    /**
     * All or None
     *
     * @return the value as it was sent
     */
    public char allOrNoneRaw() {
        return (char) (buffer.getByte(offset + ALL_OR_NONE_OFFSET) & 0xFF);
    }

    /**
     * Time in Force
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * Time in Force
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * Order Capacity
     *
     * @return the value, or null when the protocol declares none for {@link #orderCapacityRaw()}
     */
    public OrderCapacity orderCapacity() {
        return OrderCapacity.get(orderCapacityRaw());
    }

    /**
     * Order Capacity
     *
     * @return the value as it was sent
     */
    public char orderCapacityRaw() {
        return (char) (buffer.getByte(offset + ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * Open Close Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #openCloseIndicatorRaw()}
     */
    public OpenCloseIndicator openCloseIndicator() {
        return OpenCloseIndicator.get(openCloseIndicatorRaw());
    }

    /**
     * Open Close Indicator
     *
     * @return the value as it was sent
     */
    public char openCloseIndicatorRaw() {
        return (char) (buffer.getByte(offset + OPEN_CLOSE_INDICATOR_OFFSET) & 0xFF);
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
        builder.append(", instrumentId=").append(instrumentId());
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
        OrderQualifier orderQualifier = orderQualifier();
        if (orderQualifier == null) {
            builder.append(", orderQualifier=").append(orderQualifierRaw());
        }
        else {
            builder.append(", orderQualifier=").append(orderQualifier.name());
        }
        builder.append(", limitPrice=").append(limitPrice());
        AllOrNone allOrNone = allOrNone();
        if (allOrNone == null) {
            builder.append(", allOrNone=").append(allOrNoneRaw());
        }
        else {
            builder.append(", allOrNone=").append(allOrNone.name());
        }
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
        OpenCloseIndicator openCloseIndicator = openCloseIndicator();
        if (openCloseIndicator == null) {
            builder.append(", openCloseIndicator=").append(openCloseIndicatorRaw());
        }
        else {
            builder.append(", openCloseIndicator=").append(openCloseIndicator.name());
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
