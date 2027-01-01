package omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.messages.application;

import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.Codec;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.Flyweight;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.Message;
import omi.flyweights.cixats.cixaspen.marketdatafeed.aspen.v1_4.types.TextView;

/**
 * Represents the TradeCorrectMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * Sent whenever an execution on CIX ATS is amended
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCorrectMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Correct Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 84;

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
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 19;

    /**
     * Where {@link #executionId()} starts, from the message's start.
     */
    public static final int EXECUTION_ID_OFFSET = 30;

    /**
     * Where {@link #broker()} starts, from the message's start.
     */
    public static final int BROKER_OFFSET = 38;

    /**
     * Where {@link #contraBroker()} starts, from the message's start.
     */
    public static final int CONTRA_BROKER_OFFSET = 41;

    /**
     * Where {@link #originalExecutionId()} starts, from the message's start.
     */
    public static final int ORIGINAL_EXECUTION_ID_OFFSET = 44;

    /**
     * Where {@link #originalTradePrice()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_PRICE_OFFSET = 52;

    /**
     * The decimal places of {@link #originalTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #originalTradeQuantity()} starts, from the message's start.
     */
    public static final int ORIGINAL_TRADE_QUANTITY_OFFSET = 60;

    /**
     * The decimal places of {@link #originalTradeQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int ORIGINAL_TRADE_QUANTITY_DECIMALS = 6;

    /**
     * Where {@link #correctedTradePrice()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_PRICE_OFFSET = 68;

    /**
     * The decimal places of {@link #correctedTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_TRADE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #correctedTradeQuantity()} starts, from the message's start.
     */
    public static final int CORRECTED_TRADE_QUANTITY_OFFSET = 76;

    /**
     * The decimal places of {@link #correctedTradeQuantity()}: its raw integer is the value times ten to this power.
     */
    public static final int CORRECTED_TRADE_QUANTITY_DECIMALS = 6;

    private final TextView symbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView brokerView = new TextView(3, (byte) ' ', false, true);

    private final TextView contraBrokerView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCorrectMessage() {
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

    /**
     * Execution ID of the original trade being corrected
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long originalExecutionId() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_EXECUTION_ID_OFFSET);
    }

    /**
     * Price of the trade being corrected
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_TRADE_PRICE_DECIMALS
     */
    public long originalTradePrice() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_TRADE_PRICE_OFFSET);
    }

    /**
     * Quantity of the trade being corrected
     *
     * @return the raw integer, the value times ten to the power of ORIGINAL_TRADE_QUANTITY_DECIMALS
     */
    public long originalTradeQuantity() {
        return Codec.getLongLE(buffer, offset + ORIGINAL_TRADE_QUANTITY_OFFSET);
    }

    /**
     * Price the trade is being amended/corrected to
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_TRADE_PRICE_DECIMALS
     */
    public long correctedTradePrice() {
        return Codec.getLongLE(buffer, offset + CORRECTED_TRADE_PRICE_OFFSET);
    }

    /**
     * Quantity the trade is being amended/corrected to
     *
     * @return the raw integer, the value times ten to the power of CORRECTED_TRADE_QUANTITY_DECIMALS
     */
    public long correctedTradeQuantity() {
        return Codec.getLongLE(buffer, offset + CORRECTED_TRADE_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("symbolId=").append(symbolId());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", reserved8=").append(Long.toUnsignedString(reserved8()));
        builder.append(", reserved1=").append(reserved1());
        builder.append(", symbol=").append(symbol());
        builder.append(", executionId=").append(Long.toUnsignedString(executionId()));
        builder.append(", broker=").append(broker());
        builder.append(", contraBroker=").append(contraBroker());
        builder.append(", originalExecutionId=").append(Long.toUnsignedString(originalExecutionId()));
        builder.append(", originalTradePrice=").append(originalTradePrice());
        builder.append(", originalTradeQuantity=").append(Long.toUnsignedString(originalTradeQuantity()));
        builder.append(", correctedTradePrice=").append(correctedTradePrice());
        builder.append(", correctedTradeQuantity=").append(Long.toUnsignedString(correctedTradeQuantity()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
