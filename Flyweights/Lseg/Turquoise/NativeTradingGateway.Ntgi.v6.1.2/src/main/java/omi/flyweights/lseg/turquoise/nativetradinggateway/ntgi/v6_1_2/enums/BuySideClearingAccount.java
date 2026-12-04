package omi.flyweights.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

/**
 * Clearing Account Type.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BuySideClearingAccount {

    /**
     * Client
     */
    CLIENT((short) 1),

    /**
     * House
     */
    HOUSE((short) 3);

    private static final BuySideClearingAccount[] BY_WIRE = new BuySideClearingAccount[256];

    static {
        for (BuySideClearingAccount value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BuySideClearingAccount(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static BuySideClearingAccount get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
