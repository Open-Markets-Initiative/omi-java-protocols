package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the SubLiquidityIndicator values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubLiquidityIndicator {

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
     * Carried
     */
    CARRIED('C'),

    /**
     * Done For Day
     */
    DONE_FOR_DAY('D'),

    /**
     * QCC (C1 and EDGX Only)
     */
    QCC('Q'),

    /**
     * SAM (C1 and EDGX Only)
     */
    SAM('s');

    private static final SubLiquidityIndicator[] BY_WIRE = new SubLiquidityIndicator[256];

    static {
        for (SubLiquidityIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SubLiquidityIndicator(char wire) {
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
    public static SubLiquidityIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
