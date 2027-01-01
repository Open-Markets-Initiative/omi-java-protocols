package omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application;

import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.enums.ExecutionType;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.types.Codec;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.types.Flyweight;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.types.Message;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.types.TextView;

/**
 * Represents the OrderExecutedAtPriceMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Used to update lit orders that have fully or partially executed in an auction. There is one Order Executed at Price message per auction trade, which includes the order IDs of both resting orders matched in the trade. Each message is followed by either a Reduce Size message (if the contra order has partially executed) or a Delete Order message (if the contra order has fully executed).
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedAtPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed At Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 8;

    /**
     * Where {@link #executedQuantity()} starts, from the message's start.
     */
    public static final int EXECUTED_QUANTITY_OFFSET = 16;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 20;

    /**
     * Where {@link #contraOrderId()} starts, from the message's start.
     */
    public static final int CONTRA_ORDER_ID_OFFSET = 28;

    /**
     * Where {@link #contraPid()} starts, from the message's start.
     */
    public static final int CONTRA_PID_OFFSET = 36;

    /**
     * Where {@link #executionType()} starts, from the message's start.
     */
    public static final int EXECUTION_TYPE_OFFSET = 40;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 7;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 49;

    private final TextView contraPidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedAtPriceMessage() {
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
     * Nanoseconds since epoch.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Day-specific identifier assigned to this order. Order Ids received on PITCH may be compared to those received on order acknowledgements in FIX or BOE by converting the decimal value to a base 36 value.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long orderId() {
        return Codec.getLongLE(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Number of shares executed.
     *
     * @return the value
     */
    public long executedQuantity() {
        return Codec.getIntLE(buffer, offset + EXECUTED_QUANTITY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * CXA generated day-unique execution identifier of this execution. Execution Id is also referenced in the Trade Break message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Order Id of the contra order that matched with this order.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long contraOrderId() {
        return Codec.getLongLE(buffer, offset + CONTRA_ORDER_ID_OFFSET);
    }

    /**
     * Contra Participant ID (right padded with spaces). Blank (spaces) if not attributed.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraPid() {
        return contraPidView.wrap(buffer, offset + CONTRA_PID_OFFSET);
    }

    /**
     * Contra Participant ID (right padded with spaces). Blank (spaces) if not attributed.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraPidRaw() {
        return (Codec.getIntBE(buffer, offset + CONTRA_PID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Type of auction execution.
     *
     * @return the value, or null when the protocol declares none for {@link #executionTypeRaw()}
     */
    public ExecutionType executionType() {
        return ExecutionType.get(executionTypeRaw());
    }

    /**
     * Type of auction execution.
     *
     * @return the value as it was sent
     */
    public char executionTypeRaw() {
        return (char) (buffer.getByte(offset + EXECUTION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The display price of the order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Reserved (undefined).
     *
     * @return the value
     */
    public short reserved() {
        return (short) (buffer.getByte(offset + RESERVED_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", orderId=").append(Long.toUnsignedString(orderId()));
        builder.append(", executedQuantity=").append(executedQuantity());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", contraOrderId=").append(Long.toUnsignedString(contraOrderId()));
        builder.append(", contraPid=").append(contraPid());
        ExecutionType executionType = executionType();
        if (executionType == null) {
            builder.append(", executionType=").append(executionTypeRaw());
        }
        else {
            builder.append(", executionType=").append(executionType.name());
        }
        builder.append(", price=").append(Long.toUnsignedString(price()));
        builder.append(", reserved=").append(reserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
