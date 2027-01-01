package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the OrdType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrdType {

    /**
     * Limit
     */
    LIMIT((short) 2),

    /**
     * Stop Market
     */
    STOP((short) 3),

    /**
     * Stop Limit
     */
    STOP_LIMIT((short) 4),

    /**
     * Market
     */
    MARKET_TO_LIMIT((short) 5),

    /**
     * Block Deal
     */
    BLOCK_DEAL((short) 6),

    /**
     * Quote
     */
    QUOTE((short) 7),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final OrdType[] BY_WIRE = new OrdType[256];

    static {
        for (OrdType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OrdType(short wire) {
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
    public static OrdType get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
