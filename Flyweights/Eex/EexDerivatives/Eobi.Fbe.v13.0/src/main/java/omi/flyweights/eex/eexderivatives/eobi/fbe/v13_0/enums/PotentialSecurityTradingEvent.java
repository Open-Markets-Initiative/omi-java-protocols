package omi.flyweights.eex.eexderivatives.eobi.fbe.v13_0.enums;

/**
 * Defines the PotentialSecurityTradingEvent values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PotentialSecurityTradingEvent {

    /**
     * None
     */
    NONE((short) 0),

    /**
     * Price volatility, auction is extended
     */
    PRICE_VOLATILITY_AUCTION_IS_EXTENDED((short) 10),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final PotentialSecurityTradingEvent[] BY_WIRE = new PotentialSecurityTradingEvent[256];

    static {
        for (PotentialSecurityTradingEvent value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PotentialSecurityTradingEvent(short wire) {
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
    public static PotentialSecurityTradingEvent get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
