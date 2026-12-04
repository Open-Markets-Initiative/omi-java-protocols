package omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_18.enums;

/**
 * Order capacity
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Capacity {

    /**
     * Agency
     */
    AGENCY('A'),

    /**
     * Principal
     */
    PRINCIPAL('P'),

    /**
     * Riskless Principal
     */
    RISKLESS_PRINCIPAL('R'),

    /**
     * NotSet (0, 0x00)
     */
    NOT_SET('0');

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
