package omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.messages.application;

import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.enums.MarketState;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.Codec;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.Flyweight;
import omi.flyweights.tmx.tsxalpha.quantumfeedlevel2recovery.xmt.v2_2.types.Message;

/**
 * Represents the MarketStateUpdateMessage message from the QuantumFeedLevel2Recovery protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStateUpdateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market State Update Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #marketState()} starts, from the message's start.
     */
    public static final int MARKET_STATE_OFFSET = 0;

    /**
     * Where {@link #stockGroup()} starts, from the message's start.
     */
    public static final int STOCK_GROUP_OFFSET = 1;

    /**
     * Where {@link #tradingSystemTimeStamp()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TIME_STAMP_OFFSET = 2;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStateUpdateMessage() {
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
     * Indicates The Current Market State
     *
     * @return the value, or null when the protocol declares none for {@link #marketStateRaw()}
     */
    public MarketState marketState() {
        return MarketState.get(marketStateRaw());
    }

    /**
     * Indicates The Current Market State
     *
     * @return the value as it was sent
     */
    public char marketStateRaw() {
        return (char) (buffer.getByte(offset + MARKET_STATE_OFFSET) & 0xFF);
    }

    /**
     * An Identifier Of The Stock Group
     *
     * @return the value
     */
    public short stockGroup() {
        return (short) (buffer.getByte(offset + STOCK_GROUP_OFFSET) & 0xFF);
    }

    /**
     * The Time At Which The Event Being Reported Occurred In The Trading Engine
     *
     * @return nanoseconds since the Unix epoch
     */
    public long tradingSystemTimeStamp() {
        return Codec.getLongLE(buffer, offset + TRADING_SYSTEM_TIME_STAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketState marketState = marketState();
        if (marketState == null) {
            builder.append("marketState=").append(marketStateRaw());
        }
        else {
            builder.append("marketState=").append(marketState.name());
        }
        builder.append(", stockGroup=").append(stockGroup());
        builder.append(", tradingSystemTimeStamp=").append(tradingSystemTimeStamp());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
