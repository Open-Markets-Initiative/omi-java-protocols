package omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.messages.application;

import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.enums.TradingStatus;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.types.Codec;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.types.Flyweight;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.types.Message;
import omi.flyweights.cboe.cxaequities.multicastdepthofbook.pitch.v1_0_12.types.TextView;

/**
 * Represents the TradingStatusMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * Indicates the current trading status of a security. A Trading Status message will be sent whenever trading status changes for a security.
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
    public static final int BYTE_LENGTH = 20;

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
     * Where {@link #marketIdCode()} starts, from the message's start.
     */
    public static final int MARKET_ID_CODE_OFFSET = 15;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 19;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView marketIdCodeView = new TextView(4, (byte) ' ', false, true);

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
     * Market Identifier Code (right padded with spaces).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketIdCode() {
        return marketIdCodeView.wrap(buffer, offset + MARKET_ID_CODE_OFFSET);
    }

    /**
     * Market Identifier Code (right padded with spaces).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long marketIdCodeRaw() {
        return (Codec.getIntBE(buffer, offset + MARKET_ID_CODE_OFFSET) & 0xFFFFFFFFL);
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
        builder.append(", symbol=").append(symbol());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", marketIdCode=").append(marketIdCode());
        builder.append(", reserved=").append(reserved());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
