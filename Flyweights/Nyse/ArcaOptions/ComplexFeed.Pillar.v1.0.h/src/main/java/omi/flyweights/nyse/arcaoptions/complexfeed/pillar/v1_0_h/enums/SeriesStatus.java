package omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_h.enums;

/**
 * The new status that this series is transitioning to.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SeriesStatus {

    /**
     * Trading Halt
     */
    TRADING_HALT('4'),

    /**
     * Resume
     */
    RESUME('5'),

    /**
     * Suspend
     */
    SUSPEND('6'),

    /**
     * Core Pre Opening Eth Eligible Only
     */
    CORE_PRE_OPENING_ETH_ELIGIBLE_ONLY('7'),

    /**
     * Pre Opening
     */
    PRE_OPENING('P'),

    /**
     * Begin Accepting Orders
     */
    BEGIN_ACCEPTING_ORDERS('B'),

    /**
     * Early Session Eth Eligible Only
     */
    EARLY_SESSION_ETH_ELIGIBLE_ONLY('E'),

    /**
     * Core Session
     */
    CORE_SESSION('O'),

    /**
     * Late Session Eth Eligible Only
     */
    LATE_SESSION_ETH_ELIGIBLE_ONLY('L'),

    /**
     * Closed
     */
    CLOSED('X');

    private static final SeriesStatus[] BY_WIRE = new SeriesStatus[256];

    static {
        for (SeriesStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SeriesStatus(char wire) {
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
    public static SeriesStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
