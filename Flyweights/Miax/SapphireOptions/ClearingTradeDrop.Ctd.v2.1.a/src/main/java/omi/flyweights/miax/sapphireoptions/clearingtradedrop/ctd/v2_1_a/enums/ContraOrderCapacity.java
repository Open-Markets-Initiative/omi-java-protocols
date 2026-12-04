package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * Order Capacity
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraOrderCapacity {

    /**
     * Option leg: ‘ ‘ (space) = Not applicable
     */
    NOT_APPLICABLE(' '),

    /**
     * Stock leg: Principal
     */
    PRINCIPAL('P'),

    /**
     * Stock leg: Agency
     */
    AGENCY('A'),

    /**
     * Stock leg: Riskless Principal
     */
    RISKLESS_PRINCIPAL('R');

    private static final ContraOrderCapacity[] BY_WIRE = new ContraOrderCapacity[256];

    static {
        for (ContraOrderCapacity value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ContraOrderCapacity(char wire) {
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
    public static ContraOrderCapacity get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
