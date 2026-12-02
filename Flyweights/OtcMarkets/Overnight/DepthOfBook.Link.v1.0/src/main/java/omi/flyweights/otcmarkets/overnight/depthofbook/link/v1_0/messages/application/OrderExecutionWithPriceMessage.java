package omi.flyweights.otcmarkets.overnight.depthofbook.link.v1_0.messages.application;

import omi.flyweights.otcmarkets.overnight.depthofbook.link.v1_0.types.Codec;
import omi.flyweights.otcmarkets.overnight.depthofbook.link.v1_0.types.Flyweight;
import omi.flyweights.otcmarkets.overnight.depthofbook.link.v1_0.types.Message;
import omi.flyweights.otcmarkets.overnight.depthofbook.link.v1_0.types.TextView;

/**
 * Represents the OrderExecutionWithPriceMessage message from the DepthOfBook protocol.
 *
 * <p>
 * This message appears on the DOB channel. An Order Executed with Price message will be published when all or some of the displayed quantity of a previously published order executes at a price different than the published price.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutionWithPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Execution With Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #time()} starts, from the message's start.
     */
    public static final int TIME_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 4;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 18;

    /**
     * Where {@link #remainingQuantity()} starts, from the message's start.
     */
    public static final int REMAINING_QUANTITY_OFFSET = 22;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 26;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    private final TextView orderIdView = new TextView(14, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutionWithPriceMessage() {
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
     * Milliseconds from midnight.
     *
     * @return the value
     */
    public long time() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day-specific identifier assigned to this order. The Order ID consists of 14 alphanumeric characters; use the first 12 characters and convert them from base-36 to a 64-bit integer.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderId() {
        return orderIdView.wrap(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Number of shares executed.
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntBE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Number of shares remaining after the execution. Will be zero if fully filled.
     *
     * @return the value
     */
    public long remainingQuantity() {
        return Codec.getIntBE(buffer, offset + REMAINING_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * System generated day-unique execution identifier of this execution.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongBE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * The limit order price. The long value represents the price scaled by 1,000,000 (6 decimal places).
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("time=").append(time());
        builder.append(", orderId=").append(orderId());
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", remainingQuantity=").append(remainingQuantity());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", price=").append(Long.toUnsignedString(price()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
