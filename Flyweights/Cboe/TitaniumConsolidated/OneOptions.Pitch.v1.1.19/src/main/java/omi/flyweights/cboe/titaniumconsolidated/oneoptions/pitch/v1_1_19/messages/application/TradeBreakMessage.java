package omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.enums.MarketCenter;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.oneoptions.pitch.v1_1_19.types.TextView;

/**
 * Represents the TradeBreakMessage message from the OneOptions protocol.
 *
 * <p>
 * The Trade Break message is sent whenever an execution on a Cboe exchange is broken. Trade breaks are rare and only affect applications that rely upon Cboe execution based data.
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
     * Where {@link #marketCenter()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_OFFSET = 16;

    /**
     * Where {@link #marketCenterExecutionId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_EXECUTION_ID_OFFSET = 17;

    /**
     * Where {@link #cboeCumulativeExecutedVolumeLong()} starts, from the message's start.
     */
    public static final int CBOE_CUMULATIVE_EXECUTED_VOLUME_LONG_OFFSET = 25;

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
     * The time the trade occurred on the specified Market Center. Encoded as the number of nanoseconds since midnight.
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
     * Market Center identifier.
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterRaw()}
     */
    public MarketCenter marketCenter() {
        return MarketCenter.get(marketCenterRaw());
    }

    /**
     * Market Center identifier.
     *
     * @return the value as it was sent
     */
    public char marketCenterRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_OFFSET) & 0xFF);
    }

    /**
     * Market center specific execution identifier of this Execution. Execution ID is also referenced in the Trade Break message.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long marketCenterExecutionId() {
        return Codec.getLongLE(buffer, offset + MARKET_CENTER_EXECUTION_ID_OFFSET);
    }

    /**
     * Cumulative number of shares traded today across all applicable Cboe books.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long cboeCumulativeExecutedVolumeLong() {
        return Codec.getLongLE(buffer, offset + CBOE_CUMULATIVE_EXECUTED_VOLUME_LONG_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(Long.toUnsignedString(transactionTime()));
        builder.append(", symbol=").append(symbol());
        MarketCenter marketCenter = marketCenter();
        if (marketCenter == null) {
            builder.append(", marketCenter=").append(marketCenterRaw());
        }
        else {
            builder.append(", marketCenter=").append(marketCenter.name());
        }
        builder.append(", marketCenterExecutionId=").append(Long.toUnsignedString(marketCenterExecutionId()));
        builder.append(", cboeCumulativeExecutedVolumeLong=").append(Long.toUnsignedString(cboeCumulativeExecutedVolumeLong()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
