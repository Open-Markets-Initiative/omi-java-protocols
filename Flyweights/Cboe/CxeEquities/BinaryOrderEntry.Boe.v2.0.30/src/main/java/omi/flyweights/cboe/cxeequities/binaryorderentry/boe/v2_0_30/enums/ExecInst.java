package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_30.enums;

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
     * Primary Peg (peg buy to PBBO bid, peg sell to PBBO offer)
     */
    PRIMARY_PEG('R'),

    /**
     * Alternate Midpoint (less aggressive of midpoint and 1 tick inside PBBO) for Periodic Auction Orders:5
     */
    ALTERNATE_MIDPOINT('L'),

    /**
     * Midpoint (peg to PBBO midpoint)
     */
    MIDPOINT('M'),

    /**
     * Guarded Midpoint (peg to Bats EBBO midpoint but sus- pend order if primary market quote becomes one-sided or dis- appears) for Smart Order Routing:
     */
    GUARDED_MIDPOINT('G'),

    /**
     * Bats + External Dark Only
     */
    BATS_EXTERNAL_DARK_ONLY('u'),

    /**
     * Bats + External Dark + Lit
     */
    BATS_EXTERNAL_DARK_LIT('v'),

    /**
     * Bats + External Lit Only ASCII NUL (0x00) = no special handling Default = ASCII NUL (0x00)
     */
    BATS_EXTERNAL_LIT_ONLY('w');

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
