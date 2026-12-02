package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Cboe may add additional values without notice. Members must gracefully ignore unknown values. ASCII NUL ( 0x00) = No additional information S = Execution from order that set the NBBO B = Step Up Mechanism (C1 and EDGX Only) U = Market Turner (C1 Only) b = AIM (C1 and EDGX Only) s = SAM (C1 and EDGX Only)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubLiquidityIndicato {

    /**
     * Execution from order that set the NBBO
     */
    EXECUTION_FROM_ORDER_THAT_SET_THE_NBBO('S'),

    /**
     * Step Up Mechanism (C1 and EDGX Only)
     */
    STEP_UP_MECHANISM('B'),

    /**
     * Market Turner (C1 Only)
     */
    MARKET_TURNER('U'),

    /**
     * AIM (C1 and EDGX Only)
     */
    AIM('b'),

    /**
     * SAM (C1 and EDGX Only)
     */
    SAM('s');

    private static final SubLiquidityIndicato[] BY_WIRE = new SubLiquidityIndicato[256];

    static {
        for (SubLiquidityIndicato value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SubLiquidityIndicato(char wire) {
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
    public static SubLiquidityIndicato get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
