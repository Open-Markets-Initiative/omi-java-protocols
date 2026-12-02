package omi.flyweights.miax.pearlequities.expressorders.meo.v2_7_b.enums;

/**
 * As specified in the New Order Request
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OriginalOrderCapacity {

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
    RISKLESS_PRINCIPAL('R');

    private static final OriginalOrderCapacity[] BY_WIRE = new OriginalOrderCapacity[256];

    static {
        for (OriginalOrderCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OriginalOrderCapacity(char wire) {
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
    public static OriginalOrderCapacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
