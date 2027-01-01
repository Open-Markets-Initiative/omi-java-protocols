package omi.flyweights.cboe.edgxequities.binaryorderentry.boe3.v1_0_19.enums;

/**
 * 2nd character, for use with RoutStrategy = DIRC, TRIM, SLIM, SLIM+ only
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoutingModifier {

    /**
     * Eligible to route to DRT
     */
    ELIGIBLE_TO_ROUTE_TO_DRT('D'),

    /**
     * Route to displayed markets only
     */
    ROUTE_TO_DISPLAYED_MARKETS_ONLY('L');

    private static final RoutingModifier[] BY_WIRE = new RoutingModifier[256];

    static {
        for (RoutingModifier value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RoutingModifier(char wire) {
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
    public static RoutingModifier get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
