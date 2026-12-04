package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.messages.application;

import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums.MarketStatus;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Flyweight;
import omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.types.Message;

/**
 * Represents the MarketStatusMessage message from the RealTime protocol.
 *
 * <p>
 * Transmitted whenever the market changes its status
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #marketId()} starts, from the message's start.
     */
    public static final int MARKET_ID_OFFSET = 0;

    /**
     * Where {@link #marketStatus()} starts, from the message's start.
     */
    public static final int MARKET_STATUS_OFFSET = 1;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketStatusMessage() {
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
     * The Market's ID
     *
     * @return the character
     */
    public char marketId() {
        return (char) (buffer.getByte(offset + MARKET_ID_OFFSET) & 0xFF);
    }

    /**
     * The Market status
     *
     * @return the value, or null when the protocol declares none for {@link #marketStatusRaw()}
     */
    public MarketStatus marketStatus() {
        return MarketStatus.get(marketStatusRaw());
    }

    /**
     * The Market status
     *
     * @return the value as it was sent
     */
    public char marketStatusRaw() {
        return (char) (buffer.getByte(offset + MARKET_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("marketId=").append(marketId());
        MarketStatus marketStatus = marketStatus();
        if (marketStatus == null) {
            builder.append(", marketStatus=").append(marketStatusRaw());
        }
        else {
            builder.append(", marketStatus=").append(marketStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
