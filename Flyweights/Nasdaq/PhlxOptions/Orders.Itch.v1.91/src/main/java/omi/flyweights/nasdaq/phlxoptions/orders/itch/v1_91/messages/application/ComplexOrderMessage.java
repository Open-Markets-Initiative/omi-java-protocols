package omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.messages.application;

import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.AllOrNone;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.CustomerFirmIndicator;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.DebitOrCredit;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.OrderStatus;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.OrderType;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.Side;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.enums.TimeInForce;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.groups.ComplexOrderLegEntry;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.groups.ComplexOrderLegList;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Codec;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Flyweight;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.Message;
import omi.flyweights.nasdaq.phlxoptions.orders.itch.v1_91.types.TextView;

/**
 * Represents the ComplexOrderMessage message from the Orders protocol.
 *
 * <p>
 * When a Complex Order is received or any change is made to a complex order for an underlying, a Complex Order Message containing the order information will be sent.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ComplexOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Complex Order Message";

    /**
     * The least length of the message in bytes, with no Complex Order Leg entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 49;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 0;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 4;

    /**
     * Where {@link #strategyId()} starts, from the message's start.
     */
    public static final int STRATEGY_ID_OFFSET = 8;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 16;

    /**
     * Where {@link #originalOrderVolume()} starts, from the message's start.
     */
    public static final int ORIGINAL_ORDER_VOLUME_OFFSET = 17;

    /**
     * Where {@link #executableOrderVolume()} starts, from the message's start.
     */
    public static final int EXECUTABLE_ORDER_VOLUME_OFFSET = 21;

    /**
     * Where {@link #orderStatus()} starts, from the message's start.
     */
    public static final int ORDER_STATUS_OFFSET = 25;

    /**
     * Where {@link #orderType()} starts, from the message's start.
     */
    public static final int ORDER_TYPE_OFFSET = 26;

    /**
     * Where {@link #limitPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_OFFSET = 27;

    /**
     * The decimal places of {@link #limitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_DECIMALS = 4;

    /**
     * Where {@link #debitOrCredit()} starts, from the message's start.
     */
    public static final int DEBIT_OR_CREDIT_OFFSET = 31;

    /**
     * Where {@link #allOrNone()} starts, from the message's start.
     */
    public static final int ALL_OR_NONE_OFFSET = 32;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 33;

    /**
     * Where {@link #customerFirmIndicator()} starts, from the message's start.
     */
    public static final int CUSTOMER_FIRM_INDICATOR_OFFSET = 34;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 35;

    /**
     * Where {@link #numberOfLegs()} starts, from the message's start.
     */
    public static final int NUMBER_OF_LEGS_OFFSET = 48;

    /**
     * Where {@link #complexOrderLeg()} starts, from the message's start.
     */
    public static final int COMPLEX_ORDER_LEG_OFFSET = 49;

    private final TextView underlyingSymbolView = new TextView(13, (byte) ' ', false, true);

    private final ComplexOrderLegList complexOrderLegList = new ComplexOrderLegList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ComplexOrderMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Complex Order Leg entries as {@link #numberOfLegs()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = COMPLEX_ORDER_LEG_OFFSET + (long) numberOfLegs() * ComplexOrderLegEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Seconds portion of the timestamp
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanoseconds portion of the timestamp
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * PHLX Strategy ID assigned daily, valid while there are any open complex orders for the day
     *
     * @return the value
     */
    public long strategyId() {
        return Codec.getIntBE(buffer, offset + STRATEGY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * PHLX assigned order id
     *
     * @return the value
     */
    public long orderId() {
        return Codec.getIntBE(buffer, offset + ORDER_ID_OFFSET) & 0xFFFFFFFFL;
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
     * Volume available for execution at PHLX.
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
     * Limit Price of Limit or Stop Order. Otherwise field is zero.
     *
     * @return the raw integer, the value times ten to the power of LIMIT_PRICE_DECIMALS
     */
    public long limitPrice() {
        return Codec.getIntBE(buffer, offset + LIMIT_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price Debit or Credit value
     *
     * @return the value, or null when the protocol declares none for {@link #debitOrCreditRaw()}
     */
    public DebitOrCredit debitOrCredit() {
        return DebitOrCredit.get(debitOrCreditRaw());
    }

    /**
     * Price Debit or Credit value
     *
     * @return the value as it was sent
     */
    public char debitOrCreditRaw() {
        return (char) (buffer.getByte(offset + DEBIT_OR_CREDIT_OFFSET) & 0xFF);
    }

    /**
     * Indicates if order is All or None Order:
     *
     * @return the value, or null when the protocol declares none for {@link #allOrNoneRaw()}
     */
    public AllOrNone allOrNone() {
        return AllOrNone.get(allOrNoneRaw());
    }

    /**
     * Indicates if order is All or None Order:
     *
     * @return the value as it was sent
     */
    public char allOrNoneRaw() {
        return (char) (buffer.getByte(offset + ALL_OR_NONE_OFFSET) & 0xFF);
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
     * Indicates whether this is a Customer/Firm
     *
     * @return the value, or null when the protocol declares none for {@link #customerFirmIndicatorRaw()}
     */
    public CustomerFirmIndicator customerFirmIndicator() {
        return CustomerFirmIndicator.get(customerFirmIndicatorRaw());
    }

    /**
     * Indicates whether this is a Customer/Firm
     *
     * @return the value as it was sent
     */
    public char customerFirmIndicatorRaw() {
        return (char) (buffer.getByte(offset + CUSTOMER_FIRM_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Underlying Symbol for the strategy. All legs in this strategy belong to this Underlying
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Number of legs in the strategy
     *
     * @return the value
     */
    public short numberOfLegs() {
        return (short) (buffer.getByte(offset + NUMBER_OF_LEGS_OFFSET) & 0xFF);
    }

    /**
     * Complex Order Leg Information
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfLegs()} counts
     */
    public ComplexOrderLegList complexOrderLeg() {
        return complexOrderLegList.wrap(buffer, offset + COMPLEX_ORDER_LEG_OFFSET, (int) numberOfLegs());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", strategyId=").append(strategyId());
        builder.append(", orderId=").append(orderId());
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
        DebitOrCredit debitOrCredit = debitOrCredit();
        if (debitOrCredit == null) {
            builder.append(", debitOrCredit=").append(debitOrCreditRaw());
        }
        else {
            builder.append(", debitOrCredit=").append(debitOrCredit.name());
        }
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
        CustomerFirmIndicator customerFirmIndicator = customerFirmIndicator();
        if (customerFirmIndicator == null) {
            builder.append(", customerFirmIndicator=").append(customerFirmIndicatorRaw());
        }
        else {
            builder.append(", customerFirmIndicator=").append(customerFirmIndicator.name());
        }
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        builder.append(", numberOfLegs=").append(numberOfLegs());
        builder.append(", complexOrderLeg=[");
        ComplexOrderLegList entries = complexOrderLeg();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
