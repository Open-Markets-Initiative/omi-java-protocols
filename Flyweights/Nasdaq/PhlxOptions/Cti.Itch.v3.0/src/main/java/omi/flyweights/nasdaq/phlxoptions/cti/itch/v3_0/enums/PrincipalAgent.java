package omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums;

/**
 * Capacity for a stock leg: A = Agency Order, P = Principle, R = Riskless Principle, space = Not a stock leg
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PrincipalAgent {

    /**
     * Agency Order
     */
    AGENCY('A'),

    /**
     * Principle
     */
    PRINCIPAL('P'),

    /**
     * Riskless Principle
     */
    RISKLESS_PRINCIPAL('R'),

    /**
     * Not a stock leg
     */
    NOT_A_STOCK_LEG(' ');

    private static final PrincipalAgent[] BY_WIRE = new PrincipalAgent[256];

    static {
        for (PrincipalAgent value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PrincipalAgent(char wire) {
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
    public static PrincipalAgent get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
