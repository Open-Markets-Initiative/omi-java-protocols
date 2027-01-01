package omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.messages.application;

import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.Codec;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.Flyweight;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.Message;
import omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.types.TextView;

/**
 * Represents the OrderExecutedMessage message from the TcpDepthOfBook protocol.
 *
 * <p>
 * Order Executed messages are sent when a visible order on the Cboe book is executed in whole or in part.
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
    public static final int BYTE_LENGTH = 30;

    /**
     * Where {@link #orderId()} starts, from the message's start.
     */
    public static final int ORDER_ID_OFFSET = 0;

    /**
     * Where {@link #executedShares()} starts, from the message's start.
     */
    public static final int EXECUTED_SHARES_OFFSET = 12;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 18;

    private final TextView orderIdView = new TextView(12, (byte) '0', true, false);

    private final TextView executionIdView = new TextView(12, (byte) '0', true, false);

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
     * Day-specific identifier assigned to this order
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView orderId() {
        return orderIdView.wrap(buffer, offset + ORDER_ID_OFFSET);
    }

    /**
     * Number of shares executed
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long executedShares() {
        return Codec.getDigits(buffer, offset + EXECUTED_SHARES_OFFSET, 6);
    }

    /**
     * Cboe generated day-unique execution identifier of this execution. Execution ID is also referenced in the Trade Break message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView executionId() {
        return executionIdView.wrap(buffer, offset + EXECUTION_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderId=").append(orderId());
        builder.append(", executedShares=");
        Codec.appendText(builder, buffer, offset + EXECUTED_SHARES_OFFSET, 6);
        builder.append(", executionId=").append(executionId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
