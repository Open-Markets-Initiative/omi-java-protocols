package omi.flyweights.cboe.bxeequities.binaryorderentry.boe3.v1_4.enums;

/**
 * Execution instruction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecInst {

    /**
     * Peg buy to PBBO offer, peg sell to PBBO bid. Periodic Auction orders: far-touch peg, with offset specified in PegDifference
     */
    MARKET_PEG('P'),

    /**
     * Peg buy to PBBO bid, peg sell to PBBO offer. Periodic Auction orders: near-touch peg, with offset specified in PegDifference
     */
    PRIMARY_PEG('R'),

    /**
     * Peg to PBBO midpoint. Periodic Auction orders: peg to Cboe EBBO midpoint
     */
    MIDPOINT('M'),

    /**
     * Less aggressive of midpoint and 1 tick inside PBBO
     */
    ALTERNATE_MIDPOINT('L'),

    /**
     * Periodic Auction orders: peg to Cboe EBBO midpoint but suspend order if primary market quote becomes one-sided or disappears
     */
    GUARDED_MIDPOINT('G'),

    /**
     * NULL (0x00), no special handling
     */
    NO_SPECIAL_HANDLING('0');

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
