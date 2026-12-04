package omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.enums.Side;
import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.replayfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the OrderExecute message from the ReplayFullDepth protocol.
 *
 * <p>
 * Execution report
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecute extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Execute";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 8;

    /**
     * Where {@link #publicOrderId()} starts, from the message's start.
     */
    public static final int PUBLIC_ORDER_ID_OFFSET = 12;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 20;

    /**
     * Where {@link #executionPrice()} starts, from the message's start.
     */
    public static final int EXECUTION_PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #executionPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTION_PRICE_DECIMALS = 8;

    /**
     * Where {@link #executionQuantity()} starts, from the message's start.
     */
    public static final int EXECUTION_QUANTITY_OFFSET = 32;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 40;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecute() {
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
     * Auction quantity (final auction volume)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quantity() {
        return Codec.getLongLE(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * ID of financial instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order identifier (ID)
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long publicOrderId() {
        return Codec.getLongLE(buffer, offset + PUBLIC_ORDER_ID_OFFSET);
    }

    /**
     * ID of the trade
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getIntLE(buffer, offset + TRADE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price at which the order was executed
     *
     * @return the raw integer, the value times ten to the power of EXECUTION_PRICE_DECIMALS
     */
    public long executionPrice() {
        return Codec.getLongLE(buffer, offset + EXECUTION_PRICE_OFFSET);
    }

    /**
     * The order’s executed quantity
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionQuantity() {
        return Codec.getLongLE(buffer, offset + EXECUTION_QUANTITY_OFFSET);
    }

    /**
     * Side (buy or sell)
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side (buy or sell)
     *
     * @return the value as it was sent
     */
    public short sideRaw() {
        return (short) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("quantity=").append(Long.toUnsignedString(quantity()));
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", publicOrderId=").append(Long.toUnsignedString(publicOrderId()));
        builder.append(", tradeId=").append(tradeId());
        builder.append(", executionPrice=").append(executionPrice());
        builder.append(", executionQuantity=").append(Long.toUnsignedString(executionQuantity()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
