package omi.flyweights.miax.emeraldoptions.orderfeed.mach.v1_1_b.enums;

/**
 * Route instruction that came with the order.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RouteInstruction {

    /**
     * Routable
     */
    ROUTABLE('R'),

    /**
     * Do Not Route (DNR)
     */
    DO_NOT_ROUTE('D'),

    /**
     * Post-Only
     */
    POST_ONLY('P');

    private static final RouteInstruction[] BY_WIRE = new RouteInstruction[256];

    static {
        for (RouteInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RouteInstruction(char wire) {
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
    public static RouteInstruction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
