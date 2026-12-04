package omi.flyweights.cboe.edgaequities.summarydepth.csdp.v1_0_10.enums;

/**
 * Halt Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HaltStatus {

    /**
     * Accepting Orders For Queuing
     */
    ACCEPTING_ORDERS_FOR_QUEUING('A'),

    /**
     * Early Trading (BYX, BZX, and EDGA only) (Effective 02/01/27)
     */
    EARLY_TRADING('E'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Late / Post-Market Trading (Effective 02/01/27)
     */
    LATE_POST_MARKET_TRADING('L'),

    /**
     * Pre-Market Trading (Effective 02/01/27)
     */
    PRE_MARKET_TRADING('P'),

    /**
     * Quote-Only (Cboe listings)
     */
    QUOTE_ONLY('Q'),

    /**
     * Exchange Specific Suspension
     */
    EXCHANGE_SPECIFIC_SUSPENSION('S'),

    /**
     * Trading (Effective 02/01/27, Regular Trading Hours)
     */
    TRADING('T');

    private static final HaltStatus[] BY_WIRE = new HaltStatus[256];

    static {
        for (HaltStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HaltStatus(char wire) {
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
    public static HaltStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
