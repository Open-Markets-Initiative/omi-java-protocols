package omi.flyweights.miax.emeraldoptions.ais.mach.v1_0_a.enums;

/**
 * This is the side of the excess liquidity that is waiting to get matched. Please refer to Appendix C for details.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ImbalanceSide {

    /**
     * Bid
     */
    BID('B'),

    /**
     * Ask
     */
    ASK('A');

    private static final ImbalanceSide[] BY_WIRE = new ImbalanceSide[256];

    static {
        for (ImbalanceSide value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ImbalanceSide(char wire) {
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
    public static ImbalanceSide get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
