package omi.flyweights.nasdaq.ntxequities.rash.asciirash.v1_1.enums;

/**
 * Inter-market sweep eligibility.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InterMarketSweepEligibility {

    /**
     * Eligible
     */
    ELIGIBLE('Y'),

    /**
     * Not eligible
     */
    NOT_ELIGIBLE('N'),

    /**
     * Trade-at Intermarket Sweep Order
     */
    TRADE_AT_INTERMARKET_SWEEP_ORDER('y');

    private static final InterMarketSweepEligibility[] BY_WIRE = new InterMarketSweepEligibility[256];

    static {
        for (InterMarketSweepEligibility value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InterMarketSweepEligibility(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static InterMarketSweepEligibility get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
