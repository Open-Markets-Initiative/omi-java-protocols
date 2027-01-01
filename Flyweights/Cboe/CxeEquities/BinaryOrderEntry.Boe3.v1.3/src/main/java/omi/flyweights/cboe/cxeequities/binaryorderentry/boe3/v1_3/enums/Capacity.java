package omi.flyweights.cboe.cxeequities.binaryorderentry.boe3.v1_3.enums;

/**
 * Capacity of the order; sent on New Order only
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Capacity {

    /**
     * Agency (maps to 'AOTC')
     */
    AGENCY('A'),

    /**
     * Principal (maps to 'DEAL')
     */
    PRINCIPAL('P'),

    /**
     * Riskless Principal (maps to 'MTCH')
     */
    RISKLESS_PRINCIPAL('R');

    private static final Capacity[] BY_WIRE = new Capacity[256];

    static {
        for (Capacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Capacity(char wire) {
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
    public static Capacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
