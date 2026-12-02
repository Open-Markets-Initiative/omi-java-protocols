package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums;

/**
 * This field will include the applicable Auto RFQ Execution Strategy ‘Sub LIS Auction with Order Book Sweep or LIS Winner Takes All’ model.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum AutoRfqExecStrategy {

    /**
     * Sub Lis Auction
     */
    SUB_LIS_AUCTION((short) 1),

    /**
     * Lis Winner Takes All
     */
    LIS_WINNER_TAKES_ALL((short) 4);

    private static final AutoRfqExecStrategy[] BY_WIRE = new AutoRfqExecStrategy[256];

    static {
        for (AutoRfqExecStrategy value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    AutoRfqExecStrategy(short wire) {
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
    public static AutoRfqExecStrategy get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
