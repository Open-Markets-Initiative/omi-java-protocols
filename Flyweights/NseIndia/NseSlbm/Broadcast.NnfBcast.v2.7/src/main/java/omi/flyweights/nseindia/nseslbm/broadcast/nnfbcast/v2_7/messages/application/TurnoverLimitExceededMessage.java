package omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.messages.application;

import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums.WarningType;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.Codec;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.Flyweight;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.Message;
import omi.flyweights.nseindia.nseslbm.broadcast.nnfbcast.v2_7.types.TextView;

/**
 * Represents the TurnoverLimitExceededMessage message from the Broadcast protocol.
 *
 * <p>
 * Sent as BCAST_TURNOVER_EXCEEDED when a broker's turnover is about to exceed or has exceeded its limit
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TurnoverLimitExceededMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Turnover Limit Exceeded Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #brokerCode()} starts, from the message's start.
     */
    public static final int BROKER_CODE_OFFSET = 0;

    /**
     * Where {@link #counterBrokerCode()} starts, from the message's start.
     */
    public static final int COUNTER_BROKER_CODE_OFFSET = 5;

    /**
     * Where {@link #warningType()} starts, from the message's start.
     */
    public static final int WARNING_TYPE_OFFSET = 10;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 12;

    /**
     * Where {@link #series()} starts, from the message's start.
     */
    public static final int SERIES_OFFSET = 22;

    /**
     * Where {@link #tradeNumber()} starts, from the message's start.
     */
    public static final int TRADE_NUMBER_OFFSET = 24;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 2;

    /**
     * Where {@link #tradeVolume()} starts, from the message's start.
     */
    public static final int TRADE_VOLUME_OFFSET = 32;

    /**
     * Where {@link #finalValue()} starts, from the message's start.
     */
    public static final int FINAL_OFFSET = 36;

    private final TextView brokerCodeView = new TextView(5, (byte) ' ', false, true);

    private final TextView counterBrokerCodeView = new TextView(5, (byte) ' ', false, true);

    private final TextView symbolView = new TextView(10, (byte) ' ', false, true);

    private final TextView seriesView = new TextView(2, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TurnoverLimitExceededMessage() {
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
     * Broker about to exceed or exceeding its turnover limit, or reactivated
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView brokerCode() {
        return brokerCodeView.wrap(buffer, offset + BROKER_CODE_OFFSET);
    }

    /**
     * Broker about to exceed or exceeding its turnover limit, or reactivated
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long brokerCodeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + BROKER_CODE_OFFSET);
    }

    /**
     * Not in use
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView counterBrokerCode() {
        return counterBrokerCodeView.wrap(buffer, offset + COUNTER_BROKER_CODE_OFFSET);
    }

    /**
     * Not in use
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long counterBrokerCodeRaw() {
        return Codec.getUnsigned5BE(buffer, offset + COUNTER_BROKER_CODE_OFFSET);
    }

    /**
     * Whether the turnover limit is about to be exceeded or exceeded
     *
     * @return the value, or null when the protocol declares none for {@link #warningTypeRaw()}
     */
    public WarningType warningType() {
        return WarningType.get(warningTypeRaw());
    }

    /**
     * Whether the turnover limit is about to be exceeded or exceeded
     *
     * @return the value as it was sent
     */
    public short warningTypeRaw() {
        return Codec.getShortBE(buffer, offset + WARNING_TYPE_OFFSET);
    }

    /**
     * Symbol of a security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Series of a security
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView series() {
        return seriesView.wrap(buffer, offset + SERIES_OFFSET);
    }

    /**
     * Series of a security
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long seriesRaw() {
        return (Codec.getShortBE(buffer, offset + SERIES_OFFSET) & 0xFFFFL);
    }

    /**
     * Trade in which the broker last traded
     *
     * @return the value
     */
    public int tradeNumber() {
        return Codec.getIntBE(buffer, offset + TRADE_NUMBER_OFFSET);
    }

    /**
     * Price of the trade
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public int tradePrice() {
        return Codec.getIntBE(buffer, offset + TRADE_PRICE_OFFSET);
    }

    /**
     * Trade quantity of the trade
     *
     * @return the value
     */
    public int tradeVolume() {
        return Codec.getIntBE(buffer, offset + TRADE_VOLUME_OFFSET);
    }

    /**
     * Whether it is the final auction trade
     *
     * @return the character
     */
    public char finalValue() {
        return (char) (buffer.getByte(offset + FINAL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("brokerCode=").append(brokerCode());
        builder.append(", counterBrokerCode=").append(counterBrokerCode());
        WarningType warningType = warningType();
        if (warningType == null) {
            builder.append(", warningType=").append(warningTypeRaw());
        }
        else {
            builder.append(", warningType=").append(warningType.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", series=").append(series());
        builder.append(", tradeNumber=").append(tradeNumber());
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", tradeVolume=").append(tradeVolume());
        builder.append(", finalValue=").append(finalValue());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
