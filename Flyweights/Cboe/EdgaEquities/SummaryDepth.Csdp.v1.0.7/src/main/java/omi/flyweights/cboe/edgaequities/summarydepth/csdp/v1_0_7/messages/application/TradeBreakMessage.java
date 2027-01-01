package omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_7.messages.application;

import omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_7.types.Codec;
import omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_7.types.Flyweight;
import omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_7.types.Message;
import omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_7.types.TextView;

/**
 * Represents the TradeBreakMessage message from the SummaryDepth protocol.
 *
 * <p>
 * The Trade Break message is sent whenever an execution on the Cboe exchange is broken.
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
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 17;

    /**
     * Where {@link #cboeCumulativeExecutedVolume()} starts, from the message's start.
     */
    public static final int CBOE_CUMULATIVE_EXECUTED_VOLUME_OFFSET = 25;

    /**
     * Where {@link #tradeBreakFlags()} starts, from the message's start.
     */
    public static final int TRADE_BREAK_FLAGS_OFFSET = 41;

    private final TextView symbolView = new TextView(8, (byte) ' ', false, true);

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
     * The time the trade occurred, encoded as the number of nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Execution identifier of this trade. Execution ID is also referenced in the Trade Break message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    /**
     * Cumulative number of shares traded today.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long cboeCumulativeExecutedVolume() {
        return Codec.getLongLE(buffer, offset + CBOE_CUMULATIVE_EXECUTED_VOLUME_OFFSET);
    }

    /**
     * Trade Break Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeBreakFlags() {
        return buffer.getByte(offset + TRADE_BREAK_FLAGS_OFFSET);
    }

    /**
     * Reserved
     *
     * @return bits 0 through 7 of {@link #tradeBreakFlags()}
     */
    public int tradeBreakFlagsUnused() {
        return (int) (tradeBreakFlags() & 0xFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(Long.toUnsignedString(transactionTime()));
        builder.append(", symbol=").append(symbol());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", cboeCumulativeExecutedVolume=").append(Long.toUnsignedString(cboeCumulativeExecutedVolume()));
        builder.append(", tradeBreakFlags=").append(tradeBreakFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
