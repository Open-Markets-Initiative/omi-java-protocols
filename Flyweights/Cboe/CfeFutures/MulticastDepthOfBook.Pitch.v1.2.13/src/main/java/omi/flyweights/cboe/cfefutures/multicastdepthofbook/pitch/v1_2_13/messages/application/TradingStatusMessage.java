package omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_13.messages.application;

import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_13.enums.TradingStatus;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_13.types.Codec;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_13.types.Flyweight;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_13.types.Message;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_13.types.TextView;

/**
 * Represents the TradingStatusMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * The Trading Status message is used to indicate the current trading status of a Futures contract.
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
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #reserved2()} starts, from the message's start.
     */
    public static final int RESERVED_2_OFFSET = 10;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 12;

    /**
     * Where {@link #reserved3()} starts, from the message's start.
     */
    public static final int RESERVED_3_OFFSET = 13;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    private final TextView reserved2View = new TextView(2, (byte) ' ', false, true);

    private final TextView reserved3View = new TextView(3, (byte) ' ', false, true);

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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Six character, base 62 symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Six character, base 62 symbol.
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
     * Reserved
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved2() {
        return reserved2View.wrap(buffer, offset + RESERVED_2_OFFSET);
    }

    /**
     * Reserved
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reserved2Raw() {
        return (Codec.getShortBE(buffer, offset + RESERVED_2_OFFSET) & 0xFFFFL);
    }

    /**
     * Trading Status Values
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * Trading Status Values
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reserved
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView reserved3() {
        return reserved3View.wrap(buffer, offset + RESERVED_3_OFFSET);
    }

    /**
     * Reserved
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long reserved3Raw() {
        return Codec.getUnsigned3BE(buffer, offset + RESERVED_3_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        builder.append(", reserved2=").append(reserved2());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        builder.append(", reserved3=").append(reserved3());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
