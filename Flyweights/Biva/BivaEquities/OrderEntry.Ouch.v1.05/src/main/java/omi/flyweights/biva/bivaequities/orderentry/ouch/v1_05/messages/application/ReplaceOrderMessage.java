package omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.messages.application;

import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Codec;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Flyweight;
import omi.flyweights.biva.bivaequities.orderentry.ouch.v1_05.types.Message;

/**
 * Represents the ReplaceOrderMessage message from the OrderEntry protocol.
 *
 * <p>
 * Replace order message, the account id orderbook client id and order verb are inherited from the original order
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
     * The token to match exactly with the original Enter Order or Replace Order Message
     *
     * @return the value
     */
    public long existingOrderToken() {
        return Codec.getIntBE(buffer, offset + EXISTING_ORDER_TOKEN_OFFSET) & 0xFFFFFFFFL;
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
     * Total number of shares
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongBE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * The price of this order, 0x7FFFFFFF for a market order
     *
     * @return the value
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
