package omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.messages.application;

import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.enums.OrderState;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.enums.OrderVerb;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Codec;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Flyweight;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Message;

/**
 * Represents the ReplacedMessage message from the OrderEntry protocol.
 *
 * <p>
 * Replaced message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplacedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replaced Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #replacementOrderToken()} starts, from the message's start.
     */
    public static final int REPLACEMENT_ORDER_TOKEN_OFFSET = 8;

    /**
     * Where {@link #orderVerb()} starts, from the message's start.
     */
    public static final int ORDER_VERB_OFFSET = 12;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 13;

    /**
     * Where {@link #orderbook()} starts, from the message's start.
     */
    public static final int ORDERBOOK_OFFSET = 21;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 25;

    /**
     * Where {@link #orderReferenceNumber()} starts, from the message's start.
     */
    public static final int ORDER_REFERENCE_NUMBER_OFFSET = 29;

    /**
     * Where {@link #orderState()} starts, from the message's start.
     */
    public static final int ORDER_STATE_OFFSET = 37;

    /**
     * Where {@link #previousOrderToken()} starts, from the message's start.
     */
    public static final int PREVIOUS_ORDER_TOKEN_OFFSET = 38;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplacedMessage() {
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
     * Number of nanoseconds past midnight
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Token must be unique for each Ouch user per trading cycle
     *
     * @return the value
     */
    public long replacementOrderToken() {
        return Codec.getIntBE(buffer, offset + REPLACEMENT_ORDER_TOKEN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #orderVerbRaw()}
     */
    public OrderVerb orderVerb() {
        return OrderVerb.get(orderVerbRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public char orderVerbRaw() {
        return (char) (buffer.getByte(offset + ORDER_VERB_OFFSET) & 0xFF);
    }

    /**
     * Total number of shares
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * Unique orderbook identifier
     *
     * @return the value
     */
    public long orderbook() {
        return Codec.getIntBE(buffer, offset + ORDERBOOK_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The price of this order, 0x7FFFFFFF for a market order
     *
     * @return the value
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day unique order reference number
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderReferenceNumber() {
        return Codec.getLongBE(buffer, offset + ORDER_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Order state upon acceptance
     *
     * @return the value, or null when the protocol declares none for {@link #orderStateRaw()}
     */
    public OrderState orderState() {
        return OrderState.get(orderStateRaw());
    }

    /**
     * Order state upon acceptance
     *
     * @return the value as it was sent
     */
    public char orderStateRaw() {
        return (char) (buffer.getByte(offset + ORDER_STATE_OFFSET) & 0xFF);
    }

    /**
     * The order token of the order that was replaced
     *
     * @return the value
     */
    public long previousOrderToken() {
        return Codec.getIntBE(buffer, offset + PREVIOUS_ORDER_TOKEN_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", replacementOrderToken=").append(replacementOrderToken());
        OrderVerb orderVerb = orderVerb();
        if (orderVerb == null) {
            builder.append(", orderVerb=").append(orderVerbRaw());
        }
        else {
            builder.append(", orderVerb=").append(orderVerb.name());
        }
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", orderbook=").append(orderbook());
        builder.append(", price=").append(price());
        builder.append(", orderReferenceNumber=").append(Long.toUnsignedString(orderReferenceNumber()));
        OrderState orderState = orderState();
        if (orderState == null) {
            builder.append(", orderState=").append(orderStateRaw());
        }
        else {
            builder.append(", orderState=").append(orderState.name());
        }
        builder.append(", previousOrderToken=").append(previousOrderToken());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
