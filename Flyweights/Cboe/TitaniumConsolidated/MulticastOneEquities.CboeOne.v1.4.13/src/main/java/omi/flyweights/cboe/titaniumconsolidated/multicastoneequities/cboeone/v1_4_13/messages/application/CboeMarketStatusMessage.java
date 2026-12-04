package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.enums.MarketCenter;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.enums.MarketStatus;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.enums.SessionIndicator;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_13.types.Message;

/**
 * Represents the CboeMarketStatusMessage message from the MulticastOneEquities protocol.
 *
 * <p>
 * The Cboe Market Status message is disseminated to reflect a change in the status of a market.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CboeMarketStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cboe Market Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 11;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #marketCenter()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_OFFSET = 8;

    /**
     * Where {@link #marketStatus()} starts, from the message's start.
     */
    public static final int MARKET_STATUS_OFFSET = 9;

    /**
     * Where {@link #sessionIndicator()} starts, from the message's start.
     */
    public static final int SESSION_INDICATOR_OFFSET = 10;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CboeMarketStatusMessage() {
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
     * Timestamp of when the Market Status changed for the specified Market Center. Encoded as the number of nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * All Cboe Markets for this feed
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterRaw()}
     */
    public MarketCenter marketCenter() {
        return MarketCenter.get(marketCenterRaw());
    }

    /**
     * All Cboe Markets for this feed
     *
     * @return the value as it was sent
     */
    public char marketCenterRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_OFFSET) & 0xFF);
    }

    /**
     * Market status indicator
     *
     * @return the value, or null when the protocol declares none for {@link #marketStatusRaw()}
     */
    public MarketStatus marketStatus() {
        return MarketStatus.get(marketStatusRaw());
    }

    /**
     * Market status indicator
     *
     * @return the value as it was sent
     */
    public char marketStatusRaw() {
        return (char) (buffer.getByte(offset + MARKET_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Session indicator
     *
     * @return the value, or null when the protocol declares none for {@link #sessionIndicatorRaw()}
     */
    public SessionIndicator sessionIndicator() {
        return SessionIndicator.get(sessionIndicatorRaw());
    }

    /**
     * Session indicator
     *
     * @return the value as it was sent
     */
    public char sessionIndicatorRaw() {
        return (char) (buffer.getByte(offset + SESSION_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(Long.toUnsignedString(timestamp()));
        MarketCenter marketCenter = marketCenter();
        if (marketCenter == null) {
            builder.append(", marketCenter=").append(marketCenterRaw());
        }
        else {
            builder.append(", marketCenter=").append(marketCenter.name());
        }
        MarketStatus marketStatus = marketStatus();
        if (marketStatus == null) {
            builder.append(", marketStatus=").append(marketStatusRaw());
        }
        else {
            builder.append(", marketStatus=").append(marketStatus.name());
        }
        SessionIndicator sessionIndicator = sessionIndicator();
        if (sessionIndicator == null) {
            builder.append(", sessionIndicator=").append(sessionIndicatorRaw());
        }
        else {
            builder.append(", sessionIndicator=").append(sessionIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
