package omi.flyweights.cboe.cxaequities.binaryorderentry.boe3.v1_0_20.enums;

/**
 * All values not defined below are rejected. Ignored if blank (0x00)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecInst {

    /**
     * peg Buy [Sell] to NBBO Offer [Bid], one tick within NBBO
     */
    MARKET_PEG('P'),

    /**
     * peg Buy [Sell] to NBBO Bid [Offer], one tick within NBBO
     */
    PRIMARY_PEG('R'),

    /**
     * peg to NBBO Midpoint
     */
    MIDPOINT('M'),

    /**
     * insert the limit order at the best visible price on same side. Not applicable to IOC or FOK.
     */
    BEST_X_ORDER('j'),

    /**
     * insert the limit order against the best visible price on opposite side
     */
    MARKET_X_ORDER('k');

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
