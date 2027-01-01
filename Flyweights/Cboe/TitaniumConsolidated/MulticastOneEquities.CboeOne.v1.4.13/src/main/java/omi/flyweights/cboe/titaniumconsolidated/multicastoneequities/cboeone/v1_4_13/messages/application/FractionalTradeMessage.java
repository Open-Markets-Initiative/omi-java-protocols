package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.enums.MarketCenter;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.TextView;

/**
 * Represents the FractionalTradeMessage message from the MulticastOneEquities protocol.
 *
 * <p>
 * Fractional Trade messages are sent when an order is executed in whole or in part on a Cboe exchange.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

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
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 4;

    /**
     * Where {@link #lastQuantity()} starts, from the message's start.
     */
    public static final int LAST_QUANTITY_OFFSET = 33;

    /**
     * Where {@link #cboeCumulativeExecutedVolume()} starts, from the message's start.
     */
    public static final int CBOE_CUMULATIVE_EXECUTED_VOLUME_OFFSET = 41;

    /**
     * Where {@link #nationalCumulativeVolume()} starts, from the message's start.
     */
    public static final int NATIONAL_CUMULATIVE_VOLUME_OFFSET = 49;

    /**
     * The decimal places of {@link #nationalCumulativeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int NATIONAL_CUMULATIVE_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #fractionalTradeFlags()} starts, from the message's start.
     */
    public static final int FRACTIONAL_TRADE_FLAGS_OFFSET = 57;

    private final TextView symbolShortView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalTradeMessage() {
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
     * Last trade price.
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public long lastPrice() {
        return Codec.getLongLE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * Last trade quantity.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long lastQuantity() {
        return Codec.getLongLE(buffer, offset + LAST_QUANTITY_OFFSET);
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
     * Fractional Trade Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte fractionalTradeFlags() {
        return buffer.getByte(offset + FRACTIONAL_TRADE_FLAGS_OFFSET);
    }

    /**
     * National Volume Status
     *
     * @return bit 0 of {@link #fractionalTradeFlags()}
     */
    public boolean fractionalTradeFlagsNationalVolumeStatus() {
        return (fractionalTradeFlags() & 1L) != 0L;
    }

    /**
     * Last Sale Eligible
     *
     * @return bit 1 of {@link #fractionalTradeFlags()}
     */
    public boolean fractionalTradeFlagsLastSaleEligible() {
        return ((fractionalTradeFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 2 through 7 of {@link #fractionalTradeFlags()}
     */
    public int fractionalTradeFlagsUnused() {
        return (int) ((fractionalTradeFlags() >>> 2) & 0x3FL);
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
        builder.append(", lastPrice=").append(Long.toUnsignedString(lastPrice()));
        builder.append(", lastQuantity=").append(Long.toUnsignedString(lastQuantity()));
        builder.append(", cboeCumulativeExecutedVolume=").append(Long.toUnsignedString(cboeCumulativeExecutedVolume()));
        builder.append(", nationalCumulativeVolume=").append(Long.toUnsignedString(nationalCumulativeVolume()));
        builder.append(", fractionalTradeFlags=").append(fractionalTradeFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
