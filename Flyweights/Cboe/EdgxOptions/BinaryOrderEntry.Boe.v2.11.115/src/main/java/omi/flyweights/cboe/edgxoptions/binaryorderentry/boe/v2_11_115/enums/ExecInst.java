package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the ExecInst values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecInst {

    /**
     * Not held. Must be routed to the floor. (C1 only)
     */
    NOT_HELD('1'),

    /**
     * Intermarket Sweep (Directed or Cboe)
     */
    INTERMARKET_SWEEP('f'),

    /**
     * Settlement Liquidity1 (C1 only)
     */
    SETTLEMENT_LIQUIDITY_1('r'),

    /**
     * All or None (AON)(C1 and EDGX only)
     */
    ALL_OR_NONE('G'),

    /**
     * Sweep2(C1 and EDGX only) ASCII NULL (0x00) = no special handling 1Requires TimeInForce = 2 and Price. 2Used for New Order Cross and New Order Cross Multileg messages only. Requires CrossType = 1 (AIM).
     */
    SWEEP_2('s');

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
