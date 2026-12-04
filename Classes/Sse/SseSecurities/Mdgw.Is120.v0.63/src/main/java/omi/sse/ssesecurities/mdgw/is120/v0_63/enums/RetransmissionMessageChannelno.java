package omi.sse.ssesecurities.mdgw.is120.v0_63.enums;

import java.util.Optional;

/**
 * Channel number
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum RetransmissionMessageChannelno {

    /**
     * Non-matched trading tick-by-tick market data
     */
    NONMATCHED_TRADING_TICKBYTICK_MARKET_DATA(100, "Non-matched trading tick-by-tick market data");

    private final int wire;

    private final String description;

    RetransmissionMessageChannelno(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<RetransmissionMessageChannelno> fromWire(int wire) {
        return wire == 100 ? Optional.of(NONMATCHED_TRADING_TICKBYTICK_MARKET_DATA) : Optional.empty();
    }
}
