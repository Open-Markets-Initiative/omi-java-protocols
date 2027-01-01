package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.enums.MarketCenter;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.TextView;

/**
 * Represents the FractionalTradeBreakMessage message from the MulticastOneEquities protocol.
 *
 * <p>
 * The Fractional Trade Break message is sent whenever an execution on a Cboe exchange is broken.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalTradeBreakMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Trade Break Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 0;

    /**
     * Where {@link #symbolShort()} starts, from the message's start.
     */
    public static final int SYMBOL_SHORT_OFFSET = 8;

    /**
     * Where {@link #marketCenter()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_OFFSET = 16;

    /**
     * Where {@link #marketCenterExecutionId()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_EXECUTION_ID_OFFSET = 17;

    /**
     * Where {@link #cboeCumulativeExecutedVolume()} starts, from the message's start.
     */
    public static final int CBOE_CUMULATIVE_EXECUTED_VOLUME_OFFSET = 25;

    /**
     * Where {@link #nationalCumulativeVolume()} starts, from the message's start.
     */
    public static final int NATIONAL_CUMULATIVE_VOLUME_OFFSET = 33;

    /**
     * The decimal places of {@link #nationalCumulativeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int NATIONAL_CUMULATIVE_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #fractionalTradeBreakFlags()} starts, from the message's start.
     */
    public static final int FRACTIONAL_TRADE_BREAK_FLAGS_OFFSET = 41;

    private final TextView symbolShortView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalTradeBreakMessage() {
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
    public TextView symbolShort() {
        return symbolShortView.wrap(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolShortRaw() {
        return Codec.getLongBE(buffer, offset + SYMBOL_SHORT_OFFSET);
    }

    /**
     * All Cboe Markets for this feed
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterRaw()}
     */
    public MarketCenter marketCenter() {
        return MarketCenter.get(marketCenterRaw());
    }

    /**
     * All Cboe Markets for this feed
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
    public long cboeCumulativeExecutedVolume() {
        return Codec.getLongLE(buffer, offset + CBOE_CUMULATIVE_EXECUTED_VOLUME_OFFSET);
    }

    /**
     * In the US, cumulative number of shares traded today as reported to the CTA and UTP SIPs.
     *
     * @return the raw integer, the value times ten to the power of NATIONAL_CUMULATIVE_VOLUME_DECIMALS
     */
    public long nationalCumulativeVolume() {
        return Codec.getLongLE(buffer, offset + NATIONAL_CUMULATIVE_VOLUME_OFFSET);
    }

    /**
     * Fractional Trade Break Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte fractionalTradeBreakFlags() {
        return buffer.getByte(offset + FRACTIONAL_TRADE_BREAK_FLAGS_OFFSET);
    }

    /**
     * Sip Volume Status
     *
     * @return bit 0 of {@link #fractionalTradeBreakFlags()}
     */
    public boolean fractionalTradeBreakFlagsSipVolumeStatus() {
        return (fractionalTradeBreakFlags() & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 1 through 7 of {@link #fractionalTradeBreakFlags()}
     */
    public int fractionalTradeBreakFlagsUnused() {
        return (int) ((fractionalTradeBreakFlags() >>> 1) & 0x7FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("transactionTime=").append(Long.toUnsignedString(transactionTime()));
        builder.append(", symbolShort=").append(symbolShort());
        MarketCenter marketCenter = marketCenter();
        if (marketCenter == null) {
            builder.append(", marketCenter=").append(marketCenterRaw());
        }
        else {
            builder.append(", marketCenter=").append(marketCenter.name());
        }
        builder.append(", marketCenterExecutionId=").append(Long.toUnsignedString(marketCenterExecutionId()));
        builder.append(", cboeCumulativeExecutedVolume=").append(Long.toUnsignedString(cboeCumulativeExecutedVolume()));
        builder.append(", nationalCumulativeVolume=").append(Long.toUnsignedString(nationalCumulativeVolume()));
        builder.append(", fractionalTradeBreakFlags=").append(fractionalTradeBreakFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
