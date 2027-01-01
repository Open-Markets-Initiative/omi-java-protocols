package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe3.v1_0_10.enums;

/**
 * 2nd character (C1, C2, and EDGX only for simple instruments)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RoutingModifier {

    /**
     * Do Not Expose order via Step-Up Mechanism (SUM), or via Complex Options Auction (COA) for complex instruments
     */
    DO_NOT_EXPOSE_ORDER('L'),

    /**
     * Expose order via Step Up Mechanism (SUM), or via Complex Options Auction (COA) for complex instruments
     */
    EXPOSE_ORDER('S');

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
