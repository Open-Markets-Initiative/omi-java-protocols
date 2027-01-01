package omi.flyweights.cboe.cxjequities.multicastdepthofbook.pitch.v1_0_6.messages.application;

import omi.flyweights.cboe.cxjequities.multicastdepthofbook.pitch.v1_0_6.enums.TradingStatus;
import omi.flyweights.cboe.cxjequities.multicastdepthofbook.pitch.v1_0_6.types.Codec;
import omi.flyweights.cboe.cxjequities.multicastdepthofbook.pitch.v1_0_6.types.Flyweight;
import omi.flyweights.cboe.cxjequities.multicastdepthofbook.pitch.v1_0_6.types.Message;
import omi.flyweights.cboe.cxjequities.multicastdepthofbook.pitch.v1_0_6.types.TextView;

/**
 * Represents the TradingStatusMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Used to indicate the current trading status of a security. A Trading Status message will be sent whenever trading status changes for a security.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 14;

    /**
     * Where {@link #tradingStatusFlags()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_FLAGS_OFFSET = 15;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingStatusMessage() {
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
     * Symbol (right padded with spaces).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol (right padded with spaces).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Trading status of the session for the symbol.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * Trading status of the session for the symbol.
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Trading status flags.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradingStatusFlags() {
        return buffer.getByte(offset + TRADING_STATUS_FLAGS_OFFSET);
    }

    /**
     * 0 = Short sell price check not in effect, 1 = Short sell price check in effect.
     *
     * @return bit 0 of {@link #tradingStatusFlags()}
     */
    public boolean tradingStatusFlagsShortSellPriceCheck() {
        return (tradingStatusFlags() & 1L) != 0L;
    }

    /**
     * Unused.
     *
     * @return bits 1 through 7 of {@link #tradingStatusFlags()}
     */
    public int tradingStatusFlagsUnused() {
        return (int) ((tradingStatusFlags() >>> 1) & 0x7FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", tradingStatusFlags=").append(tradingStatusFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
