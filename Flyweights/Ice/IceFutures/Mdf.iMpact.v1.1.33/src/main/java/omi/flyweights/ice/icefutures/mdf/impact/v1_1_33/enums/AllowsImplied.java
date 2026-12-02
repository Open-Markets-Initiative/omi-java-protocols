package omi.flyweights.ice.icefutures.mdf.impact.v1_1_33.enums;

/**
 * ‘Y’ indicates this is a spread market, and, implied is allowed in this market
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AllowsImplied {

    /**
     * Implieds Are Allowed In This Market
     */
    YES('Y'),

    /**
     * Implieds Are Not Allowed In This Market
     */
    NO('N');

    private static final AllowsImplied[] BY_WIRE = new AllowsImplied[256];

    static {
        for (AllowsImplied value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AllowsImplied(char wire) {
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
    public static AllowsImplied get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
