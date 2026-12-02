package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.messages.application;

import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.types.Codec;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.types.Flyweight;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_d.types.Message;

/**
 * Represents the OrderExecutionMessage message from the DepthOfMarket protocol.
 *
 * <p>
 * This message format is used when a displayed order on the book executes in whole or in part. The execution is identified by a unique Trade ID that is unique across the exchange for the trading day. Subsequent partial executions of the order would be published with the same Order ID but different Trade ID.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutionMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Execution Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 4;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 16;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 24;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #size()} starts, from the message's start.
     */
    public static final int SIZE_OFFSET = 32;

    /**
     * Where {@link #orderExecutionFlags()} starts, from the message's start.
     */
    public static final int ORDER_EXECUTION_FLAGS_OFFSET = 36;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutionMessage() {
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
     * Nanosecond part of Matching Engine time.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntLE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol ID mapped to a given symbol. It is assigned per trading session and is valid for that session.
     *
     * @return the value
     */
    public long symbolId() {
        return Codec.getIntLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Matching engine assigned Order ID.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Unique ID assigned by the Matching Engine.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Displayed price.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Number of displayed shares of the order.
     *
     * @return the value
     */
    public long size() {
        return Codec.getIntLE(buffer, offset + SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Order Execution flags. Bit 0 indicates SIP reportability; bit 1 indicates Traded Against Retail; bits 2-7 are reserved.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte orderExecutionFlags() {
        return buffer.getByte(offset + ORDER_EXECUTION_FLAGS_OFFSET);
    }

    /**
     * 0 - Not reportable to the SIP; 1 - Reportable to the SIP.
     *
     * @return bit 0 of {@link #orderExecutionFlags()}
     */
    public boolean orderExecutionFlagsSipReporting() {
        return (orderExecutionFlags() & 1L) != 0L;
    }

    /**
     * 0 - Did not trade against Retail; 1 - Traded against Retail.
     *
     * @return bit 1 of {@link #orderExecutionFlags()}
     */
    public boolean orderExecutionFlagsTradedAgainstRetail() {
        return ((orderExecutionFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Reserved for future use.
     *
     * @return bits 2 through 7 of {@link #orderExecutionFlags()}
     */
    public int orderExecutionFlagsReserved() {
        return (int) ((orderExecutionFlags() >>> 2) & 0x3FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", symbolId=").append(symbolId());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", size=").append(size());
        builder.append(", orderExecutionFlags=").append(orderExecutionFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
