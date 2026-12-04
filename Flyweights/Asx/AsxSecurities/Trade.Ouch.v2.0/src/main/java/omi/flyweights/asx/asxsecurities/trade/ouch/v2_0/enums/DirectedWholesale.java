package omi.flyweights.asx.asxsecurities.trade.ouch.v2_0.enums;

/**
 * Directed wholesale indicator for agency orders and transactions.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DirectedWholesale {

    /**
     * True
     */
    TRUE('Y'),

    /**
     * False (default)
     */
    FALSE_DEFAULT('N');

    private static final DirectedWholesale[] BY_WIRE = new DirectedWholesale[256];

    static {
        for (DirectedWholesale value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DirectedWholesale(char wire) {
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
    public static DirectedWholesale get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
