package omi.flyweights.nyse.arcaoptions.complexfeed.pillar.v1_0_d.enums;

/**
 * The new status that this series is transitioning to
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
     * Pre Opening
     */
    PRE_OPENING('P'),

    /**
     * Begin Accepting Orders
     */
    BEGIN_ACCEPTING_ORDERS('B'),

    /**
     * Core Session
     */
    CORE_SESSION('O'),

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
