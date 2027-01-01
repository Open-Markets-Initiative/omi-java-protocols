package omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.messages.application;

import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.enums.MarketState;
import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.Codec;
import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.Flyweight;
import omi.flyweights.tmx.tsxalpha.level1.qrtmd.v2_1.types.Message;

/**
 * Represents the MarketStateMessage message from the Level1 protocol.
 *
 * <p>
 * The indication of the current market state for a stock group.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market State Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 0;

    /**
     * Where {@link #stockGroup()} starts, from the message's start.
     */
    public static final int STOCK_GROUP_OFFSET = 23;

    /**
     * Where {@link #marketState()} starts, from the message's start.
     */
    public static final int MARKET_STATE_OFFSET = 25;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStateMessage() {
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
     * The time at which the business action occurred.
     *
     * @return nanoseconds since 1970-01-01T00:00, the date and time read as though at UTC, or {@link Codec#NOT_SPELLED} when the characters are not a valid date and time or one outside the years 1677 to 2262 a long of nanoseconds reaches
     */
    public long tradingSystemTimeStamp() {
        return Codec.getClock(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23, "yyyyooddhhiissfffffffff");
    }

    /**
     * An indicator of stock group.
     *
     * @return the number the digits spell, or -1 when the characters are blank or not digits
     */
    public long stockGroup() {
        return Codec.getDigits(buffer, offset + STOCK_GROUP_OFFSET, 2);
    }

    /**
     * The indication of the current market state.
     *
     * @return the value, or null when the protocol declares none for {@link #marketStateRaw()}
     */
    public MarketState marketState() {
        return MarketState.get(marketStateRaw());
    }

    /**
     * The indication of the current market state.
     *
     * @return the value as it was sent
     */
    public char marketStateRaw() {
        return (char) (buffer.getByte(offset + MARKET_STATE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingSystemTimeStamp=");
        Codec.appendText(builder, buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET, 23);
        builder.append(", stockGroup=");
        Codec.appendText(builder, buffer, offset + STOCK_GROUP_OFFSET, 2);
        MarketState marketState = marketState();
        if (marketState == null) {
            builder.append(", marketState=").append(marketStateRaw());
        }
        else {
            builder.append(", marketState=").append(marketState.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
