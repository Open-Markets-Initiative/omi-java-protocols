package omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.messages.application;

import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.types.Codec;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.types.Flyweight;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.types.Message;
import omi.flyweights.cboe.cfefutures.multicastdepthofbook.pitch.v1_2_19.types.TextView;

/**
 * Represents the OpenInterestMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * The Open Interest message is sent to communicate a symbol's open interest, usually for the prior trading date.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OpenInterestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Open Interest Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 18;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 10;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 14;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OpenInterestMessage() {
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
     * Current Trade Date
     *
     * @return the value
     */
    public long tradeDate() {
        return Codec.getIntLE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Open Interest for this symbol.
     *
     * @return the value
     */
    public long openInterest() {
        return Codec.getIntLE(buffer, offset + OPEN_INTEREST_OFFSET) & 0xFFFFFFFFL;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", openInterest=").append(openInterest());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
