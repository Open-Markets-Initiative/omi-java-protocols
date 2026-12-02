package omi.flyweights.cboe.c1options.binaryorderentry.boe3.v1_1_23.enums;

/**
 * Additional information about an execution
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubLiquidityIndicator {

    /**
     * Execution From Order That Set The Nbbo
     */
    EXECUTION_FROM_ORDER_THAT_SET_THE_NBBO('S'),

    /**
     * Nbbo Joiner
     */
    NBBO_JOINER('J'),

    /**
     * Step Up Mechanism
     */
    STEP_UP_MECHANISM('B'),

    /**
     * Market Turner
     */
    MARKET_TURNER('U'),

    /**
     * Aim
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
     * Qcc
     */
    QCC('Q'),

    /**
     * Sam
     */
    SAM('s'),

    /**
     * Pcc
     */
    PCC('P'),

    /**
     * Rfc
     */
    RFC('F'),

    /**
     * NULL (0x00), No Additional Information
     */
    NO_ADDITIONAL_INFORMATION('0');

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
