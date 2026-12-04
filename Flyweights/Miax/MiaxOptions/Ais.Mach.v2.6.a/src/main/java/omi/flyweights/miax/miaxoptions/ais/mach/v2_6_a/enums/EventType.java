package omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.enums;

/**
 * Type of Event
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventType {

    /**
     * Liquidity Refresh Mechanism
     */
    LIQUIDITY_REFRESH_MECHANISM('L'),

    /**
     * Opening Reopening Imbalance Mechanism
     */
    OPENING_REOPENING_IMBALANCE_MECHANISM('O'),

    /**
     * Route Mechanism
     */
    ROUTE_MECHANISM('R'),

    /**
     * Miax Prime Paired Order
     */
    MIAX_PRIME_PAIRED_ORDER('P'),

    /**
     * Settlement Opening Imbalance Mechanism
     */
    SETTLEMENT_OPENING_IMBALANCE_MECHANISM('S'),

    /**
     * Liquidity Exposure Process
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
