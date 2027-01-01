package omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.messages.application;

import omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.types.Codec;
import omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.types.Flyweight;
import omi.flyweights.tadawul.saudiexchange.orderentry.ouch.v0_7.types.Message;

/**
 * Represents the ReplaceOrderMessage message from the OrderEntry protocol.
 *
 * <p>
 * Client-generated replace order request. New Price and Quantity for the order must be specified in the message (these are the only values that can be amended)
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReplaceOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Replace Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #existingOrderToken()} starts, from the message's start.
     */
    public static final int EXISTING_ORDER_TOKEN_OFFSET = 0;

    /**
     * Where {@link #replacementOrderToken()} starts, from the message's start.
     */
    public static final int REPLACEMENT_ORDER_TOKEN_OFFSET = 4;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 8;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReplaceOrderMessage() {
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
     * The token to match exactly with the original Enter Order or Replace Order message
     *
     * @return the value
     */
    public long existingOrderToken() {
        return Codec.getIntBE(buffer, offset + EXISTING_ORDER_TOKEN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Token must be unique for each OUCH user per trading cycle
     *
     * @return the value
     */
    public long replacementOrderToken() {
        return Codec.getIntBE(buffer, offset + REPLACEMENT_ORDER_TOKEN_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Total number of shares. Maximum value 9223372036854775807
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * The price of this order. 2147483647 represents a `market` order
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("existingOrderToken=").append(existingOrderToken());
        builder.append(", replacementOrderToken=").append(replacementOrderToken());
        builder.append(", quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", price=").append(price());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
