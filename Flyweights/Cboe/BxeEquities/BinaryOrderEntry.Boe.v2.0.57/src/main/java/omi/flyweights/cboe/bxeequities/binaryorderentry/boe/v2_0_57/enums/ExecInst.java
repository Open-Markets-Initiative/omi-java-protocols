package omi.flyweights.cboe.bxeequities.binaryorderentry.boe.v2_0_57.enums;

/**
 * Defines the ExecInst values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecInst {

    /**
     * Market Peg (peg buy to PBBO offer, peg sell to PBBO bid)
     */
    MARKET_PEG('P'),

    /**
     * Alternate Midpoint (less aggressive of midpoint and 1 tick inside PBBO) for Periodic Auction Orders:5
     */
    ALTERNATE_MIDPOINT('L'),

    /**
     * Midpoint (peg to PBBO midpoint)
     */
    MIDPOINT('M'),

    /**
     * Guarded Midpoint (peg to Cboe EBBO midpoint but suspend order if primary market quote becomes one-sided or disappears)
     */
    GUARDED_MIDPOINT('G'),

    /**
     * Primary Peg (peg buy to PBBO bid, peg sell to PBBO offer)
     */
    PRIMARY_PEG('R');

    private static final ExecInst[] BY_WIRE = new ExecInst[256];

    static {
        for (ExecInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExecInst(char wire) {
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
    public static ExecInst get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
