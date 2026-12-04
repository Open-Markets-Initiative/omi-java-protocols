package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums;

/**
 * haltReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum HaltReason {

    /**
     * SCHEDULED
     */
    SCHEDULED((short) 1),

    /**
     * PRICE_FLUCTUATION_EVENT
     */
    PRICE_FLUCTUATION_EVENT((short) 2),

    /**
     * SYSTEM_DISRUPTION
     */
    SYSTEM_DISRUPTION((short) 3),

    /**
     * FAST_MARKET_EVENT
     */
    FAST_MARKET_EVENT((short) 4),

    /**
     * haltReason
     */
    NO_VALUE((short) 255);

    private static final HaltReason[] BY_WIRE = new HaltReason[256];

    static {
        for (HaltReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    HaltReason(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static HaltReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
