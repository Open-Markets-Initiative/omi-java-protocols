package omi.flyweights.siac.cqs.output.cta.v2_10_hft.messages.application;

import omi.flyweights.siac.cqs.output.cta.v2_10_hft.enums.MarketWideCircuitBreakerLevelIndicator;
import omi.flyweights.siac.cqs.output.cta.v2_10_hft.types.Flyweight;
import omi.flyweights.siac.cqs.output.cta.v2_10_hft.types.Message;

/**
 * Represents the MarketWideCircuitBreakerStatusMessage message from the Output protocol.
 *
 * <p>
 * Reports the Market-Wide Circuit Breaker threshold Level that has been breached
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketWideCircuitBreakerStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Wide Circuit Breaker Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #marketWideCircuitBreakerLevelIndicator()} starts, from the message's start.
     */
    public static final int MARKET_WIDE_CIRCUIT_BREAKER_LEVEL_INDICATOR_OFFSET = 0;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketWideCircuitBreakerStatusMessage() {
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
     * Identifies the threshold level that was breached
     *
     * @return the value, or null when the protocol declares none for {@link #marketWideCircuitBreakerLevelIndicatorRaw()}
     */
    public MarketWideCircuitBreakerLevelIndicator marketWideCircuitBreakerLevelIndicator() {
        return MarketWideCircuitBreakerLevelIndicator.get(marketWideCircuitBreakerLevelIndicatorRaw());
    }

    /**
     * Identifies the threshold level that was breached
     *
     * @return the value as it was sent
     */
    public char marketWideCircuitBreakerLevelIndicatorRaw() {
        return (char) (buffer.getByte(offset + MARKET_WIDE_CIRCUIT_BREAKER_LEVEL_INDICATOR_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        MarketWideCircuitBreakerLevelIndicator marketWideCircuitBreakerLevelIndicator = marketWideCircuitBreakerLevelIndicator();
        if (marketWideCircuitBreakerLevelIndicator == null) {
            builder.append("marketWideCircuitBreakerLevelIndicator=").append(marketWideCircuitBreakerLevelIndicatorRaw());
        }
        else {
            builder.append("marketWideCircuitBreakerLevelIndicator=").append(marketWideCircuitBreakerLevelIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
