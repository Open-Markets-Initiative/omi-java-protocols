package omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.messages.application;

import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.enums.TradingState;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.types.Codec;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.types.Flyweight;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.types.Message;
import omi.flyweights.tradelogiq.omegaats.multicastlevel1.itch.v1_01.types.TextView;

/**
 * Represents the StockStatusMessage message from the MulticastLevel1 protocol.
 *
 * <p>
 * This message indicates the current trading status of a stock.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class StockStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Stock Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 23;

    /**
     * Where {@link #tradingState()} starts, from the message's start.
     */
    public static final int TRADING_STATE_OFFSET = 0;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 1;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 11;

    /**
     * Where {@link #reason()} starts, from the message's start.
     */
    public static final int REASON_OFFSET = 19;

    private final TextView stockView = new TextView(10, (byte) ' ', false, true);

    private final TextView reasonView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public StockStatusMessage() {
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
     * The current trading state for the issue
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStateRaw()}
     */
    public TradingState tradingState() {
        return TradingState.get(tradingStateRaw());
    }

    /**
     * The current trading state for the issue
     *
     * @return the value as it was sent
     */
    public char tradingStateRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATE_OFFSET) & 0xFF);
    }

    /**
     * Denotes the security symbol on Omega ATS and Lynx ATS
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Reason the security is halted. Note: Field may be blank
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reason() {
        return reasonView.wrap(buffer, offset + REASON_OFFSET);
    }

    /**
     * Reason the security is halted. Note: Field may be blank
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reasonRaw() {
        return (Codec.getIntBE(buffer, offset + REASON_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        TradingState tradingState = tradingState();
        if (tradingState == null) {
            builder.append("tradingState=").append(tradingStateRaw());
        }
        else {
            builder.append("tradingState=").append(tradingState.name());
        }
        builder.append(", stock=").append(stock());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", reason=").append(reason());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
