package omi.flyweights.cboe.neoequities.orderentry.boe3.v1_0_19.enums;

/**
 * Execution Instruction for the order
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecInst {

    /**
     * Trade At The Pnbbo Midpoint Only
     */
    TRADE_AT_THE_PNBBO_MIDPOINT_ONLY('M'),

    /**
     * Trade At The Near Side Pnbbo
     */
    TRADE_AT_THE_NEAR_SIDE_PNBBO('R'),

    /**
     * Trade At The Less Aggressive Of Pnbbo Midpoint Or Minimum Improvement From The Pnbbo
     */
    TRADE_AT_THE_LESS_AGGRESSIVE_OF_PNBBO_MIDPOINT_OR_MINIMUM_IMPROVEMENT_FROM_THE_PNBBO('p'),

    /**
     * Late Used With Time In Force 7 To Enter A Late Limit On Close Lloc
     */
    LATE_USED_WITH_TIME_IN_FORCE_7_TO_ENTER_A_LATE_LIMIT_ON_CLOSE_LLOC('r'),

    /**
     * NULL (0x00), No ExecInst
     */
    NO_EXECINST('0');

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
