package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_30.enums;

/**
 * The reason for this Order Restated message. R = Reroute X = Locked in cross W = Wash L = Reload Q = Liquidity Updated Bats reserves the right to add new values as nec- essary without prior notice.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestatementReason {

    /**
     * Reroute
     */
    REROUTE('R'),

    /**
     * Locked in cross
     */
    LOCKED_IN_CROSS('X'),

    /**
     * Wash
     */
    WASH('W'),

    /**
     * Reload
     */
    RELOAD('L'),

    /**
     * Liquidity Updated Bats reserves the right to add new values as nec- essary without prior notice.
     */
    LIQUIDITY_UPDATED('Q');

    private static final RestatementReason[] BY_WIRE = new RestatementReason[256];

    static {
        for (RestatementReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RestatementReason(char wire) {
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
    public static RestatementReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
