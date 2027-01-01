package omi.flyweights.jse.itac.marketdata.mitch.v4_07.messages.application;

import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Codec;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Flyweight;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.Message;
import omi.flyweights.jse.itac.marketdata.mitch.v4_07.types.TextView;

/**
 * Represents the OrderExecutedMessage message from the MarketData protocol.
 *
 * <p>
 * Sent when an order on the book executes in full or in part at its display price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #nanosecond()} starts, from the message's start.
     */
    public static final int NANOSECOND_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 12;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 16;

    /**
     * Where {@link #lastOptPx()} starts, from the message's start.
     */
    public static final int LAST_OPT_PX_OFFSET = 24;

    /**
     * The decimal places of {@link #lastOptPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_OPT_PX_DECIMALS = 8;

    /**
     * Where {@link #volatility()} starts, from the message's start.
     */
    public static final int VOLATILITY_OFFSET = 32;

    /**
     * The decimal places of {@link #volatility()}: its raw integer is the value times ten to this power.
     */
    public static final int VOLATILITY_DECIMALS = 8;

    /**
     * Where {@link #underlyingReferencePrice()} starts, from the message's start.
     */
    public static final int UNDERLYING_REFERENCE_PRICE_OFFSET = 40;

    /**
     * The decimal places of {@link #underlyingReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int UNDERLYING_REFERENCE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #venueOfExecution()} starts, from the message's start.
     */
    public static final int VENUE_OF_EXECUTION_OFFSET = 48;

    private final TextView venueOfExecutionView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedMessage() {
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
     * Nanoseconds since the last Time message.
     *
     * @return the value
     */
    public long nanosecond() {
        return Codec.getIntLE(buffer, offset + NANOSECOND_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier of the order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Quantity executed.
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntLE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Unique identifier of the trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Converted price of the executed volatility of the options instrument. Blank for equity instruments.
     *
     * @return the raw integer, the value times ten to the power of LAST_OPT_PX_DECIMALS
     */
    public long lastOptPx() {
        return Codec.getLongLE(buffer, offset + LAST_OPT_PX_OFFSET);
    }

    /**
     * Converted volatility of the executed price of the options instrument. Blank for equity instruments.
     *
     * @return the raw integer, the value times ten to the power of VOLATILITY_DECIMALS
     */
    public long volatility() {
        return Codec.getLongLE(buffer, offset + VOLATILITY_OFFSET);
    }

    /**
     * Underlying reference price related to the converted value calculated upon an options instrument trade execution. Blank for equity instruments.
     *
     * @return the raw integer, the value times ten to the power of UNDERLYING_REFERENCE_PRICE_DECIMALS
     */
    public long underlyingReferencePrice() {
        return Codec.getLongLE(buffer, offset + UNDERLYING_REFERENCE_PRICE_OFFSET);
    }

    /**
     * Identification of the venue where the trade was executed, derived from the instrument level parameter Security Exchange.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueOfExecution() {
        return venueOfExecutionView.wrap(buffer, offset + VENUE_OF_EXECUTION_OFFSET);
    }

    /**
     * Identification of the venue where the trade was executed, derived from the instrument level parameter Security Exchange.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long venueOfExecutionRaw() {
        return (Codec.getIntBE(buffer, offset + VENUE_OF_EXECUTION_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanosecond=").append(nanosecond());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", lastOptPx=").append(lastOptPx());
        builder.append(", volatility=").append(volatility());
        builder.append(", underlyingReferencePrice=").append(underlyingReferencePrice());
        builder.append(", venueOfExecution=").append(venueOfExecution());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
