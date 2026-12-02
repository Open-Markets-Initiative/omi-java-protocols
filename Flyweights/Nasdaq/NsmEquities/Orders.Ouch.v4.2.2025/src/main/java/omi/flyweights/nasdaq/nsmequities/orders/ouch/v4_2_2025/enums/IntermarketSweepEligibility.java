package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2025.enums;

/**
 * Defines the IntermarketSweepEligibility values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IntermarketSweepEligibility {

    /**
     * eligible
     */
    ELIGIBLE('Y'),

    /**
     * not eligible
     */
    NOT_ELIGIBLE('N'),

    /**
     * Trade-at Intermarket Sweep Order
     */
    TRADE_AT('y');

    private static final IntermarketSweepEligibility[] BY_WIRE = new IntermarketSweepEligibility[256];

    static {
        for (IntermarketSweepEligibility value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IntermarketSweepEligibility(char wire) {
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
    public static IntermarketSweepEligibility get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
