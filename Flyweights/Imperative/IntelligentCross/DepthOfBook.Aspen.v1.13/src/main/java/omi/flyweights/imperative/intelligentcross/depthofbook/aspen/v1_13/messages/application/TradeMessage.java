package omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.messages.application;

import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.types.Codec;
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.types.Flyweight;
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.types.Message;
import omi.flyweights.imperative.intelligentcross.depthofbook.aspen.v1_13.types.TextView;

/**
 * Represents the TradeMessage message from the DepthOfBook protocol.
 *
 * <p>
 * Sent when a hidden order is executed
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #reserved8()} starts, from the message's start.
     */
    public static final int RESERVED_8_OFFSET = 10;

    /**
     * Where {@link #reserved1()} starts, from the message's start.
     */
    public static final int RESERVED_1_OFFSET = 18;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 19;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 23;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 42;

    private final TextView symbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeMessage() {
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
     * Symbol Index
     *
     * @return the value
     */
    public int symbolId() {
        return Codec.getShortLE(buffer, offset + SYMBOL_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds Since Epoch (UTC)
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long reserved8() {
        return Codec.getLongLE(buffer, offset + RESERVED_8_OFFSET);
    }

    /**
     * Reserved for future use
     *
     * @return the character
     */
    public char reserved1() {
        return (char) (buffer.getByte(offset + RESERVED_1_OFFSET) & 0xFF);
    }

    /**
     * Qty
     *
     * @return the value
     */
    public long shares() {
        return Codec.getIntLE(buffer, offset + SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Stock Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Price -6 implied decimals
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Market Issued Unique Execution ID
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executionId() {
        return Codec.getLongLE(buffer, offset + EXECUTION_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolId=").append(symbolId());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", reserved8=").append(Long.toUnsignedString(reserved8()));
        builder.append(", reserved1=").append(reserved1());
        builder.append(", shares=").append(shares());
        builder.append(", symbol=").append(symbol());
        builder.append(", price=").append(price());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
