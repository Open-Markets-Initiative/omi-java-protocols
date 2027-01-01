package omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.messages.application;

import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.enums.Side;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.Codec;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.Flyweight;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.Message;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.TextView;

/**
 * Represents the TradeMessage message from the MarketDataFeed protocol.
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
    public static final int BYTE_LENGTH = 60;

    /**
     * Where {@link #symbolId()} starts, from the message's start.
     */
    public static final int SYMBOL_ID_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #reserved()} starts, from the message's start.
     */
    public static final int RESERVED_OFFSET = 10;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 18;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 19;

    /**
     * The decimal places of {@link #shares()}: its raw integer is the value times ten to this power.
     */
    public static final int SHARES_DECIMALS = 6;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 27;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 38;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 46;

    /**
     * Where {@link #broker()} starts, from the message's start.
     */
    public static final int BROKER_OFFSET = 54;

    /**
     * Where {@link #contraBroker()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_OFFSET = 57;

    private final TextView symbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView brokerView = new TextView(3, (byte) ' ', false, true);

    private final TextView contraBrokerView = new TextView(3, (byte) ' ', false, true);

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
    public long reserved() {
        return Codec.getLongLE(buffer, offset + RESERVED_OFFSET);
    }

    /**
     * Side of the order
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side of the order
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * Qty Executed - 6 implied decimals
     *
     * @return the raw integer, the value times ten to the power of SHARES_DECIMALS
     */
    public long shares() {
        return Codec.getLongLE(buffer, offset + SHARES_OFFSET);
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
     * Price - 6 implied decimals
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

    /**
     * Three digit number Broker Number or 001 for anonymous
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView broker() {
        return brokerView.wrap(buffer, offset + BROKER_OFFSET);
    }

    /**
     * Three digit number Broker Number or 001 for anonymous
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brokerRaw() {
        return Codec.getUnsigned3BE(buffer, offset + BROKER_OFFSET);
    }

    /**
     * Three digit number Broker Number of the contra order or 001 for anonymous
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView contraBroker() {
        return contraBrokerView.wrap(buffer, offset + CONTRA_BROKER_OFFSET);
    }

    /**
     * Three digit number Broker Number of the contra order or 001 for anonymous
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long contraBrokerRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CONTRA_BROKER_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolId=").append(symbolId());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", reserved=").append(Long.toUnsignedString(reserved()));
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", shares=").append(Long.toUnsignedString(shares()));
        builder.append(", symbol=").append(symbol());
        builder.append(", price=").append(price());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", broker=").append(broker());
        builder.append(", contraBroker=").append(contraBroker());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
