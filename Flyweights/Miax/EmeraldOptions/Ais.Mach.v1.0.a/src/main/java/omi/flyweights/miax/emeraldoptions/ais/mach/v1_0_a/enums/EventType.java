package omi.flyweights.miax.emeraldoptions.ais.mach.v1_0_a.enums;

/**
 * Type of Event
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventType {

    /**
     * Opening Reopening Imbalance Mechanism
     */
    OPENING_REOPENING_IMBALANCE_MECHANISM('O'),

    /**
     * Opening Route Mechanism
     */
    OPENING_ROUTE_MECHANISM('R'),

    /**
     * Emerald Prime Paired Order
     */
    EMERALD_PRIME_PAIRED_ORDER('P'),

    /**
     * Future use
     */
    SETTLEMENT_OPENING_IMBALANCE_MECHANISM('S'),

    /**
     * Future use
     */
    LIQUIDITY_EXPOSURE_PROCESS('E'),

    /**
     * Complex Order Auction
     */
    COMPLEX_ORDER_AUCTION('C');

    private static final EventType[] BY_WIRE = new EventType[256];

    static {
        for (EventType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EventType(char wire) {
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
    public static EventType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
