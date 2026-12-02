package omi.flyweights.cme.globex.derived.sbe.v12_0.enums;

/**
 * The associated region market hours considered for the calculation of the element. The element is calculated from market events occurring during the region's open-close hours
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradingSessionId {

    /**
     * The associated region market hours considered for the calculation of the element. The element is calculated from market events occurring during the region's open-close hours
     */
    NO_VALUE((short) 255),

    /**
     * Global
     */
    GL((short) 0),

    /**
     * Sydney
     */
    SY((short) 1),

    /**
     * Tokyo
     */
    TK((short) 2),

    /**
     * Hong Kong/ Singapore
     */
    HK((short) 3),

    /**
     * London
     */
    LN((short) 4),

    /**
     * New York
     */
    NY((short) 5);

    private static final TradingSessionId[] BY_WIRE = new TradingSessionId[256];

    static {
        for (TradingSessionId value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradingSessionId(short wire) {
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
    public static TradingSessionId get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
