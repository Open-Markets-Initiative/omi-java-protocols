package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.enums.Side;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_8.types.Message;

/**
 * Represents the NewOrderMessage message from the OrdersApi protocol.
 *
 * <p>
 * NewOrderMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 36;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #correlationId()} starts, from the message's start.
     */
    public static final int CORRELATION_ID_OFFSET = 8;

    /**
     * Where {@link #limitPrice()} starts, from the message's start.
     */
    public static final int LIMIT_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #limitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 24;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 28;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 32;

    /**
     * Where {@link #newOrderFlags()} starts, from the message's start.
     */
    public static final int NEW_ORDER_FLAGS_OFFSET = 33;

    /**
     * Where {@link #goodTilDate()} starts, from the message's start.
     */
    public static final int GOOD_TIL_DATE_OFFSET = 34;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderMessage() {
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
     * limitPrice
     *
     * @return the raw integer, the value times ten to the power of LIMIT_PRICE_DECIMALS
     */
    public long limitPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_PRICE_OFFSET);
    }

    /**
     * Quantity with 0 decimal places
     *
     * @return the value
     */
    public int quantity() {
        return Codec.getIntLE(buffer, offset + QUANTITY_OFFSET);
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
     * 1 buy, -1 sell
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * 1 buy, -1 sell
     *
     * @return the value as it was sent
     */
    public byte sideRaw() {
        return buffer.getByte(offset + SIDE_OFFSET);
    }

    /**
     * NewOrderFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte newOrderFlags() {
        return buffer.getByte(offset + NEW_ORDER_FLAGS_OFFSET);
    }

    /**
     * postOnly
     *
     * @return bit 0 of {@link #newOrderFlags()}
     */
    public boolean newOrderFlagsPostOnly() {
        return (newOrderFlags() & 1L) != 0L;
    }

    /**
     * 7 reserved bits
     *
     * @return bits 1 through 7 of {@link #newOrderFlags()}
     */
    public int newOrderFlagsReserved2To() {
        return (int) ((newOrderFlags() >>> 1) & 0x7FL);
    }

    /**
     * goodTilDate
     *
     * @return the value
     */
    public int goodTilDate() {
        return Codec.getShortLE(buffer, offset + GOOD_TIL_DATE_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientOrderId=").append(clientOrderId());
        builder.append(", correlationId=").append(correlationId());
        builder.append(", limitPrice=").append(limitPrice());
        builder.append(", quantity=").append(quantity());
        builder.append(", instrumentId=").append(instrumentId());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", newOrderFlags=").append(newOrderFlags());
        builder.append(", goodTilDate=").append(goodTilDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
