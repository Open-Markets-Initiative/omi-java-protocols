package omi.flyweights.cboe.c2options.binaryorderentry.boe.v2_10.enums;

/**
 * Defines the ExecInst values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecInst {

    /**
     * Not Held
     */
    NOT_HELD('1'),

    /**
     * Intermarket Sweep
     */
    INTERMARKET_SWEEP('f'),

    /**
     * Settlement Liquidity
     */
    SETTLEMENT_LIQUIDITY('r'),

    /**
     * All Or None
     */
    ALL_OR_NONE('G'),

    /**
     * Sweep
     */
    SWEEP('s');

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
