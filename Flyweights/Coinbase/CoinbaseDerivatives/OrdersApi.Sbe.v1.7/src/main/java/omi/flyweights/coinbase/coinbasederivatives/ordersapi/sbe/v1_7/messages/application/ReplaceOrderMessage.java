package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.enums.TimeInForce;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_7.types.Message;

/**
 * Represents the ReplaceOrderMessage message from the OrdersApi protocol.
 *
 * <p>
 * ReplaceOrderMessage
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
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 8;

    /**
     * Where {@link #newLimitPrice()} starts, from the message's start.
     */
    public static final int NEW_LIMIT_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #newLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEW_LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #newQuantity()} starts, from the message's start.
     */
    public static final int NEW_QUANTITY_OFFSET = 24;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 28;

    /**
     * Where {@link #goodTilDate()} starts, from the message's start.
     */
    public static final int GOOD_TIL_DATE_OFFSET = 32;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 34;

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
     * clientOrderId
     *
     * @return the value
     */
    public long clientOrderId() {
        return Codec.getLongLE(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    /**
     * correlationId
     *
     * @return the value
     */
    public long correlationId() {
        return Codec.getLongLE(buffer, offset + CORRELATION_ID_OFFSET);
    }

    /**
     * newLimitPrice
     *
     * @return the raw integer, the value times ten to the power of NEW_LIMIT_PRICE_DECIMALS
     */
    public long newLimitPrice() {
        return Codec.getLongLE(buffer, offset + NEW_LIMIT_PRICE_OFFSET);
    }

    /**
     * newQuantity
     *
     * @return the value
     */
    public int newQuantity() {
        return Codec.getIntLE(buffer, offset + NEW_QUANTITY_OFFSET);
    }

    /**
     * instrumentId
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * goodTilDate
     *
     * @return the value
     */
    public int goodTilDate() {
        return Codec.getShortLE(buffer, offset + GOOD_TIL_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * timeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * timeInForce
     *
     * @return the value as it was sent
     */
    public byte timeInForceRaw() {
        return buffer.getByte(offset + TIME_IN_FORCE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientOrderId=").append(clientOrderId());
        builder.append(", correlationId=").append(correlationId());
        builder.append(", newLimitPrice=").append(newLimitPrice());
        builder.append(", newQuantity=").append(newQuantity());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", goodTilDate=").append(goodTilDate());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
