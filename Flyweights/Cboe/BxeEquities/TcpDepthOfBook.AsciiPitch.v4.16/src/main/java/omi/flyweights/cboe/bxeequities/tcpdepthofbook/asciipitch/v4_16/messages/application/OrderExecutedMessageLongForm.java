package omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.messages.application;

import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.Codec;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.Flyweight;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.Message;
import omi.flyweights.cboe.bxeequities.tcpdepthofbook.asciipitch.v4_16.types.TextView;

/**
 * Represents the OrderExecutedMessageLongForm message from the TcpDepthOfBook protocol.
 *
 * <p>
 * Only used on the Cboe European platform. As Order Executed Message above, but with a longer field for Executed Shares.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderExecutedMessageLongForm extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Executed Message Long Form";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #executedSharesLong()} starts, from the message's start.
     */
    public static final int EXECUTED_SHARES_LONG_OFFSET = 12;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 22;

    /**
     * Where {@link #executionFlags()} starts, from the message's start.
     */
    public static final int EXECUTION_FLAGS_OFFSET = 34;

    private final TextView orderIdView = new TextView(12, (byte) '0', true, false);

    private final TextView executionIdView = new TextView(12, (byte) '0', true, false);

    private final TextView executionFlagsView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderExecutedMessageLongForm() {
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
     * Day-specific identifier assigned to this order.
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
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long executedSharesLong() {
        return Codec.getDigits(buffer, offset + EXECUTED_SHARES_LONG_OFFSET, 10);
    }

    /**
     * Cboe generated day-unique execution identifier of this execution. Execution ID is also reference in the Trade Break Message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionId() {
        return executionIdView.wrap(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Type flags based on MMT v3.04 standard
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionFlags() {
        return executionFlagsView.wrap(buffer, offset + EXECUTION_FLAGS_OFFSET);
    }

    /**
     * Type flags based on MMT v3.04 standard
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long executionFlagsRaw() {
        return (Codec.getIntBE(buffer, offset + EXECUTION_FLAGS_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderId=").append(orderId());
        builder.append(", executedSharesLong=");
        Codec.appendText(builder, buffer, offset + EXECUTED_SHARES_LONG_OFFSET, 10);
        builder.append(", executionId=").append(executionId());
        builder.append(", executionFlags=").append(executionFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
