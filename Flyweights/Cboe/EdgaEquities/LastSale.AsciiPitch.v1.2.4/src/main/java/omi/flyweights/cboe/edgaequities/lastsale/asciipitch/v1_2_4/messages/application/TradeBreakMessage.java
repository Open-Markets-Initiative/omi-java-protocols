package omi.flyweights.cboe.edgaequities.lastsale.asciipitch.v1_2_4.messages.application;

import omi.flyweights.cboe.edgaequities.lastsale.asciipitch.v1_2_4.types.Flyweight;
import omi.flyweights.cboe.edgaequities.lastsale.asciipitch.v1_2_4.types.Message;
import omi.flyweights.cboe.edgaequities.lastsale.asciipitch.v1_2_4.types.TextView;

/**
 * Represents the TradeBreakMessage message from the LastSale protocol.
 *
 * <p>
 * The Trade Break message is sent whenever an execution on Cboe is broken. Trade breaks are rare and only affect applications that rely upon Cboe execution-based data.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeBreakMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Break Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 12;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 0;

    private final TextView executionIdView = new TextView(12, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeBreakMessage() {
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
     * Cboe generated day-unique execution identifier of this execution. Execution Id is also referenced in the Trade Break message.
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
        builder.append("executionId=").append(executionId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
