package omi.flyweights.odx.odxsecuritytoken.pts.itch.v1_0.enums;

/**
 * Restriction of Market Order.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestrictionOfMarketOrder {

    /**
     * True
     */
    TRUE('Y'),

    /**
     * False
     */
    FALSE('N');

    private static final RestrictionOfMarketOrder[] BY_WIRE = new RestrictionOfMarketOrder[256];

    static {
        for (RestrictionOfMarketOrder value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RestrictionOfMarketOrder(char wire) {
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
    public static RestrictionOfMarketOrder get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
